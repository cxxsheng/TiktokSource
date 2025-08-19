package X;

/* renamed from: X.1AVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184741AVp {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i, int i2, int i3) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 6;
        }
        if (i == 99) {
            return 7;
        }
        if (i3 == 2) {
            return 5;
        }
        if (i2 == 0) {
            return 3;
        }
        return i2 == 1 ? 4 : 5;
    }

    public static String LIZIZ(int i, int i2, int i3, boolean z) {
        if (z) {
            if (i2 == 2) {
                return i != 1 ? i != 2 ? "" : "return_gold_coins" : "receive_gold_coins";
            }
            if (i != 1) {
                if (i == 2 || i == 5) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            return "follow";
                        }
                        if (i3 == 2) {
                            return "follow_back";
                        }
                        if (i3 == 3) {
                            return "thanks_friends";
                        }
                        if (i3 == 4) {
                            return "private_chat";
                        }
                    } else if (i == 2) {
                        return "return_gold_coins";
                    }
                }
                return "";
            }
        }
        return "receive_gold_coins";
    }

    public static String LIZJ(int i, int i2) {
        return i == 0 ? "follow" : i == 1 ? "follow_back" : i2 == 1 ? "thanks_friends" : i2 == 2 ? "private_chat" : "null";
    }

    public static int LIZLLL(int i, int i2, int i3, int i4) {
        if (i2 == 0) {
            return 0;
        }
        if (i3 != 2 && (i4 == 0 || i4 == 2)) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i2 == 1) {
            return 3;
        }
        return i2 == 2 ? 4 : 0;
    }
}
