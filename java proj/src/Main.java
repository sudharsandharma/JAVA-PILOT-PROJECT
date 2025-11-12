import java.io.*;
import java.util.*;

class EasyATM {
    static final String FILE = "accounts.txt";
    static Map<Integer, Double> accounts = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        load();

        System.out.println("===== ATM Simulator =====");
        System.out.println("1. Login");
        System.out.println("2. Create Account");
        System.out.print("Choose: ");
        int opt = sc.nextInt();

        int pin;
        if (opt == 1) {
            System.out.print("Enter PIN: ");
            pin = sc.nextInt();
            if (!accounts.containsKey(pin)) {
                System.out.println("Invalid PIN!");
                return;
            }
        } else if (opt == 2) {
            System.out.print("Set a 4-digit PIN: ");
            pin = sc.nextInt();
            if (accounts.containsKey(pin)) {
                System.out.println("PIN already exists!");
                return;
            }
            System.out.print("Enter initial deposit: ₹");
            double amt = sc.nextDouble();
            accounts.put(pin, amt);
            save();
            System.out.println("Account created successfully!");
        } else {
            System.out.println("Invalid option.");
            return;
        }

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Balance: ₹" + accounts.get(pin));
                    break;
                case 2:
                    System.out.print("Deposit amount: ₹");
                    double dep = sc.nextDouble();
                    accounts.put(pin, accounts.get(pin) + dep);
                    save();
                    System.out.println("Deposited successfully!");
                    break;
                case 3:
                    System.out.print("Withdraw amount: ₹");
                    double wit = sc.nextDouble();
                    double bal = accounts.get(pin);
                    if (wit > bal) System.out.println("Insufficient balance!");
                    else {
                        accounts.put(pin, bal - wit);
                        save();
                        System.out.println("Withdrawal successful!");
                    }
                    break;
                case 4:
                    save();
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void load() {
        try (Scanner s = new Scanner(new File(FILE))) {
            while (s.hasNextLine()) {
                String[] p = s.nextLine().split(",");
                accounts.put(Integer.parseInt(p[0]), Double.parseDouble(p[1]));
            }
        } catch (Exception e) {
        }
    }

    static void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (int pin : accounts.keySet())
                pw.println(pin + "," + accounts.get(pin));
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }
}

