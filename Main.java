import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class BankAccountRecord {
    private final String accountId;
    private final String customerName;
    private double balance;

    BankAccountRecord(String accountId, String customerName, double balance) {
        this.accountId = accountId;
        this.customerName = customerName;
        this.balance = Math.max(0.0, balance);
    }

    String getAccountId() {
        return accountId;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited Rs.%.2f. Current Balance: Rs.%.2f%n", amount, balance);
    }

    void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
            return;
        }
        balance -= amount;
        System.out.printf("Withdrawn Rs.%.2f. Current Balance: Rs.%.2f%n", amount, balance);
    }

    void printSummary() {
        System.out.printf("ID: %s | Name: %s | Balance: Rs.%.2f%n",
                accountId, customerName, balance);
    }
}

public class Main {
    private static BankAccountRecord findAccount(List<BankAccountRecord> accounts, String id) {
        for (BankAccountRecord acc : accounts) {
            if (acc.getAccountId().equalsIgnoreCase(id)) {
                return acc;
            }
        }
        return null;
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Try again.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<BankAccountRecord> accounts = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\n--- Bank Management Menu ---");
            System.out.println("1. Add Account  2. Deposit  3. Withdraw  4. View All  5. Exit");
            int choice = readInt(sc, "Enter choice: ");

            switch (choice) {
                case 1: {
                    System.out.print("Enter Account ID: ");
                    String id = sc.nextLine().trim();
                    if (id.isEmpty() || findAccount(accounts, id) != null) {
                        System.out.println("Invalid or duplicate Account ID.");
                        break;
                    }
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine().trim();
                    double bal = readDouble(sc, "Enter Initial Balance: ");
                    if (bal < 0) {
                        System.out.println("Balance cannot be negative.");
                        break;
                    }
                    accounts.add(new BankAccountRecord(id, name, bal));
                    System.out.println("Account added.");
                    break;
                }
                case 2: {
                    System.out.print("Enter Account ID: ");
                    BankAccountRecord acc = findAccount(accounts, sc.nextLine().trim());
                    if (acc == null) {
                        System.out.println("Account not found.");
                    } else {
                        acc.deposit(readDouble(sc, "Enter Deposit Amount: "));
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter Account ID: ");
                    BankAccountRecord acc = findAccount(accounts, sc.nextLine().trim());
                    if (acc == null) {
                        System.out.println("Account not found.");
                    } else {
                        acc.withdraw(readDouble(sc, "Enter Withdrawal Amount: "));
                    }
                    break;
                }
                case 4:
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts found.");
                    } else {
                        for (BankAccountRecord acc : accounts) {
                            acc.printSummary();
                        }
                    }
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
