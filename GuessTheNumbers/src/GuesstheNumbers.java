import java.util.Scanner;
import java.util.Random;



public class GuesstheNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("----- Welcome To The -----");
        System.out.println("(.....Guess The Number Game.....)");

        Random rc = new Random();
        int ci = rc.nextInt(100);
        int count = 0;
        int win = 0;

        while (win != 1) {
            System.out.println("Enter The Number For the result :");
            int num = sc.nextInt();

            if (num > ci) {
                System.out.println("Your Number is Bigger Than Computer's : ");
                count++;
            } else if (num < ci) {
                System.out.println("Your Number is Less than Computer's : ");
                count++;
            } else {
                System.out.println("You Won!");
                System.out.println("Total Guesses : " + count);
                win++;
            }



        }
        System.out.println("Thanks For Playing The Game");
    }
}
