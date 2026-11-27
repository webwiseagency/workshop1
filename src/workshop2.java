void main() {
    // 1. Lexojmë llojin dhe e kthejmë në shkronjë të madhe
    String hyrja = IO.readln("Automjeti (M = motor, A = auto, K = kamion, E = elektrik): ").trim();
    char lloji = Character.toUpperCase(hyrja.charAt(0));

    // 2. Switch që jep vlerë: çmimi për orë
    double cmimi = switch (lloji) {
        case 'M' -> 0.50;
        case 'A' -> 1.00;
        case 'K' -> 2.50;
        case 'E' -> 0.80;
        default -> -1;
    };

    if (cmimi < 0) {
        System.out.println("Lloj i panjohur automjeti.");
    } else {
        // 3. Lexojmë orët
        int ore = Integer.parseInt(IO.readln("Sa orë? ").trim());

        if (ore < 1 || ore > 24) {
            System.out.println("Orët duhet të jenë nga 1 deri në 24.");
        } else {
            // 4. Fundjava
            String fundjave = IO.readln("Fundjavë? (po/jo) ").trim().toLowerCase();

            if (lloji == 'K' && fundjave.equals("po")) {
                System.out.println("Kamionët nuk parkojnë në fundjavë.");
            } else {
                // 5. Pas 8 orësh çmimi nuk rritet më
                if (ore > 8) {
                    ore = 8;
                    System.out.println("Çmimi ditor u aplikua.");
                }

                double total = cmimi * ore;
                total = fundjave.equals("po") ? total / 2 : total;

                System.out.printf("Për të paguar: %.2f €%n", total);
            }
        }
    }
}