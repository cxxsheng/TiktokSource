package X;

/* renamed from: X.1AW3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AW3 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                return 4;
            }
            i2 = 3;
            if (i != 3) {
                i2 = 5;
                if (i != 4) {
                    return i != 5 ? -1 : 6;
                }
            }
        }
        return i2;
    }

    public static String LIZIZ(int i, boolean z) {
        return (!z || i == -1) ? "null" : i != 1 ? i != 2 ? i != 3 ? i != 4 ? i == 5 ? "unable_follow" : "null" : "followed" : "thanks_friends" : "follow_back" : "follow";
    }
}
