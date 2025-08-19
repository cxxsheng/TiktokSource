package X;

/* renamed from: X.0yRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862040yRj {
    public static boolean LIZ;

    public static String LIZ(int i) {
        if (i == 0 || i == 1) {
            return "chat_tab";
        }
        if (i == 2) {
            return "service_tab";
        }
        if (i == 5) {
            return "mute_tab";
        }
        switch (i) {
            case 7:
                return "mute_tab";
            case 8:
                return "fans_message";
            case 9:
                return "highly_prospective_client";
            case 10:
                return "left_contacts_client";
            case 11:
                return "unread";
            case 12:
                return "chat_tab";
            default:
                return "";
        }
    }

    public static void LIZIZ(int i, int i2, int i3) {
        String str;
        String str2;
        if (i3 != 1 && i3 != 2 && i3 == 3) {
            str = "grey_dot";
        } else {
            str = "number_dot";
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        switch (i) {
            case 100:
            case 103:
                str2 = "chat_tab";
                break;
            case 101:
                str2 = "service_tab";
                break;
            case 102:
                str2 = "interaction";
                break;
            case 104:
                str2 = "fans_message";
                break;
            case 105:
                str2 = "notification";
                break;
            case 106:
                str2 = "fans";
                break;
            case 107:
            case 109:
                str2 = "mute_tab";
                break;
            case 108:
                str2 = "call_tab";
                break;
            default:
                str2 = "";
                break;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("tab_name", str2);
        c1849320y7D.LJJIFFI("notice_type", str);
        c1849320y7D.LJIL(i2, "show_cnt");
        C1866710yZG.LJFF("message_tab_notice_show", c1849320y7D.builder());
    }
}
