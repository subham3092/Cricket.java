import java.util.Scanner;
import java.util.Random;
public class Cricket {
    static int inings(String player) {
        //static Scanner ab = new Scanner(System.in);
        Random cd = new Random();
        int run = 0;
        int ball = 12;
        int wickets = 0;
        System.out.println("\n" + player + "is batting----");
        for (int i = 1; i <= ball; i++) {
            int outcome = cd.nextInt(0, 8);
            if (outcome == 7) {
                wickets++;
                System.out.println("Balls" + i + ": WICKET! Total = " + run + "/" + wickets);
            } else {
                run += outcome;
                System.out.println("Ball " + i + ": " + outcome + " runs (Total = " + run + "/" + wickets + ")");
            }
        }
        System.out.println(player + " finished with " + run + "/" + wickets);
        return run;
    }

    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        Random cd = new Random();
        System.out.print("HEY GUY'S WELCOME TO THE CRICKET GAME\nThis is 2 over game between Player & computer\nIt's Toss time\n1 for HEAD\n2 for TAILS\n");
        int toss = cd.nextInt(1, 3);
        System.out.print("Enter your choice: ");
        int player = ab.nextInt();
        if (player == toss) {
            System.out.print("CONGRATULATION\nyou won the toss:\nWhat to do now?:-\n1 for BAT-\n2 for BALL-\n");
            System.out.print("Enter your choice: ");
            int choice = ab.nextInt();
            if (choice == 1) {
                System.out.print("Enter your choice: ");
                System.out.print("\nCHOICE YOUR BATSMAN\n1 for Sachin\n2 for Rohit\n3 for Kohli\n4 for Dhoni");
                System.out.print("\n" + "Enter your choice: ");
                int z = ab.nextInt();
                if (z == 1) {
                    System.out.println("\tSACHIN TENDULKAR\nAVG :- 18,426\nRUNS :- 44.83\nSR :- 86.23\n100s :- 49\n50s :- 96\nHR :- 200*\nFITNESS :- 75%");
                } else if (z == 2) {
                    System.out.println("\tROHIT SHARMA\nAVG :- 11,168\nRUNS :- 48.76\nSR :- 123.23\n100s :- 32\n50s :- 58\nHR :- 254*\nFITNESS :- 80%");
                } else if (z == 3) {
                    System.out.println("\tVIRAT KOHLI\nAVG :- 14,181\nRUNS :- 57.88\nSR :- 93.41\n100s :- 51\n50s :- 74\nHR :- 183\nFITNESS :- 95%");
                } else if (z == 4) {
                    System.out.println("\tM .S DHONI\nAVG :- 10,773\nRUNS :- 50.83\nSR :- 87.23\n100s :- 10\n50s :- 73\nHR :- 183*\nFITNESS :- 90%");
                } else {
                    System.out.println("NO FOUND");
                }
                boolean userBatsFirst = (player == toss);
                int user, computer;
                if (userBatsFirst && player == 1) {
                    user = inings("player");
                    computer = inings("Computer");
                } else {
                    computer = inings("Computer");
                    user = inings("player");
                }
                System.out.println("\n🏁 MATCH RESULT 🏁");
                if (user > computer) {
                    System.out.println("\n You WIN! (" + user + " vs " + computer + ")");
                } else if (user < computer) {
                    System.out.println("Computer WINS! (" + computer + " vs " + user + ")");
                } else {
                    System.out.println("🤝 It's a DRAW!");
                }
            } else if (choice == 2) {
                System.out.print("Enter your choice: ");
                System.out.print("\nCHOICE YOUR BOWLERS\n1 for Bumrah\n2 for Bhuvneshwar\n3 for Siraj\n4 for Shami");
                System.out.print("\n" + "Enter your choice: ");
                int z = ab.nextInt();
                if (z == 1) {
                    System.out.println("\tJ . BUMRAH\nWICKETS :- 149\nAVG :- 23.55\nECONOMY :- 4.60\nSR :- 30.74\nBEST :- 6/19\nFITNESS :- 92%");
                } else if (z == 2) {
                    System.out.println("\tBHUVNESHWAR KUMAR\nWICKETS :- 121\nAVG :- 35.11\nECONOMY :- 5.08\nSR :- 41.40\nBEST :- 5/42\nFITNESS :- 85%");
                } else if (z == 3) {
                    System.out.println("\tM . SIRAJ\nWICKETS :- 105\nAVG :- 24.0\nECONOMY :- 5.18\nSR :- 27.80\nBEST :- 6/21\nFITNESS :- 90%");
                } else if (z == 4) {
                    System.out.println("\tM . SHAMI\nWICKETS :- 108\nAVG :- 25.26\nECONOMY :- 5.00\nSR :- 32.40\nBEST :- 7/54\nFITNESS :- 88%");
                } else {
                    System.out.println("NO FOUND");
                }
                boolean userBatsFirst = (player == toss);
                int user, computer;
                if (userBatsFirst && player == 2) {
                    user = inings("player");
                    computer = inings("Computer");
                } else {
                    computer = inings("Computer");
                    user = inings("player");
                }
                System.out.println("\n🏁 MATCH RESULT 🏁");
                if (user > computer) {
                    System.out.println("\n You WIN! (" + user + " vs " + computer + ")");
                } else if (user < computer) {
                    System.out.println("Computer WINS! (" + computer + " vs " + user + ")");
                } else {
                    System.out.println("🤝 It's a DRAW!");
                }
            }
        } else {
            System.out.print("WOH NOO!\nyou loss the toss!!\nCOMPUTER will bat first:-\nCHOICE YOUR BOWLERS\n1 for Bumrah\n2 for Bhuvneshwar\n3 for Siraj\n4 for Shami");
            System.out.print("\n" + "Enter your choice: ");
            int z = ab.nextInt();
            if (z == 1) {
                System.out.println("\tJ . BUMRAH\nWICKETS :- 149\nAVG :- 23.55\nECONOMY :- 4.60\nSR :- 30.74\nBEST :- 6/19\nFITNESS :- 92%");
            } else if (z == 2) {
                System.out.println("\tBHUVNESHWAR KUMAR\nWICKETS :- 121\nAVG :- 35.11\nECONOMY :- 5.08\nSR :- 41.40\nBEST :- 5/42\nFITNESS :- 85%");
            } else if (z == 3) {
                System.out.println("\tM . SIRAJ\nWICKETS :- 105\nAVG :- 24.0\nECONOMY :- 5.18\nSR :- 27.80\nBEST :- 6/21\nFITNESS :- 90%");
            } else if (z == 4) {
                System.out.println("\tM . SHAMI\nWICKETS :- 108\nAVG :- 25.26\nECONOMY :- 5.00\nSR :- 32.40\nBEST :- 7/54\nFITNESS :- 88%");
            } else {
                System.out.println("NO FOUND");
            }
            boolean userBatsFirst = (player == toss);
            int user, computer;
            if (userBatsFirst && player == 1) {
                user = inings("player");
                computer = inings("Computer");
            } else {
                computer = inings("Computer");
                user = inings("player");
            }
            System.out.println("\n🏁 MATCH RESULT 🏁");
            if (user > computer) {
                System.out.println("\n You WIN! (" + user + " vs " + computer + ")");
            } else if (user < computer) {
                System.out.println("Computer WINS! (" + computer + " vs " + user + ")");
            } else {
                System.out.println("🤝 It's a DRAW!");
            }
        }
    }
}