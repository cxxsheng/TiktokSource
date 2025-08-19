package X;

/* renamed from: X.1EZR, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EZR {
    public static final C1EZR LIZJ;
    public static final C1EZR LIZLLL;
    public static final C1EZR LJ;
    public static final C1EZR LJFF;
    public static final C1EZR LJI;
    public static final C1EZR[] LJII;
    public final int LIZ;
    public final boolean LIZIZ;

    static {
        C1EZR c1ezr = new C1EZR(0, false);
        LIZJ = c1ezr;
        C1EZR c1ezr2 = new C1EZR(1, true);
        C1EZR c1ezr3 = new C1EZR(2, false);
        LIZLLL = c1ezr3;
        C1EZR c1ezr4 = new C1EZR(3, true);
        C1EZR c1ezr5 = new C1EZR(4, false);
        LJ = c1ezr5;
        C1EZR c1ezr6 = new C1EZR(5, true);
        C1EZR c1ezr7 = new C1EZR(6, false);
        LJFF = c1ezr7;
        C1EZR c1ezr8 = new C1EZR(7, true);
        C1EZR c1ezr9 = new C1EZR(8, false);
        C1EZR c1ezr10 = new C1EZR(9, true);
        LJI = c1ezr10;
        LJII = new C1EZR[]{c1ezr, c1ezr2, c1ezr3, c1ezr4, c1ezr5, c1ezr6, c1ezr7, c1ezr8, c1ezr9, c1ezr10, new C1EZR(10, false), new C1EZR(10, true)};
    }

    public final boolean LIZ(C1EZR c1ezr) {
        int i = this.LIZ;
        int i2 = c1ezr.LIZ;
        if (i >= i2) {
            if ((!this.LIZIZ || LJI == this) && i == i2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public C1EZR(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
