package club.app;
import club.model.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Membership[] members = new Membership[4];
        
        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }
         try {
            BasicMembership tina =
                new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
 String[] names = {"Meera", "Meera", "Karan", "Asha"};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < names.length; i++) {

            Membership current = null;

            for (Membership m : members) {
                if (m.getName().equals(names[i])) {
                    current = m;
                    break;
                }
            }

            if (current instanceof Freezable) {

                Freezable f = (Freezable) current;

                try {
                    f.freeze(days[i]);

                    System.out.println(
                        names[i] + ": frozen " +
                        days[i] + " day(s)"
                    );
                }
                catch (FreezeLimitException e) {
                    System.out.println(
                        names[i] + ": " + e.getMessage()
                    );
                }
            }
            else {
                System.out.println(
                    names[i] +
                    ": freezing not available for " +
                    current.type()
                );
            }
        }
        
        double total = 0;

        for (Membership m : members) {
            total = total + m.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}
