package X;

/* renamed from: X.1EZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287791EZy {
    public static final C2287791EZy LIZJ;
    public static final C2287791EZy LIZLLL;
    public static final C2287791EZy LJ;
    public static final C2287791EZy LJFF;
    public static final C2287791EZy LJI;
    public static final C2287791EZy LJII;
    public static final C2287791EZy[] LJIIIIZZ;
    public final int LIZ;
    public final boolean LIZIZ;

    public final C2287791EZy LIZIZ() {
        if (this.LIZIZ) {
            C2287791EZy c2287791EZy = LJIIIIZZ[this.LIZ - 1];
            if (!c2287791EZy.LIZIZ) {
                return c2287791EZy;
            }
            return LIZJ;
        }
        return this;
    }

    static {
        C2287791EZy c2287791EZy = new C2287791EZy(0, false);
        LIZJ = c2287791EZy;
        C2287791EZy c2287791EZy2 = new C2287791EZy(1, true);
        C2287791EZy c2287791EZy3 = new C2287791EZy(2, false);
        LIZLLL = c2287791EZy3;
        C2287791EZy c2287791EZy4 = new C2287791EZy(3, true);
        C2287791EZy c2287791EZy5 = new C2287791EZy(4, false);
        LJ = c2287791EZy5;
        C2287791EZy c2287791EZy6 = new C2287791EZy(5, true);
        C2287791EZy c2287791EZy7 = new C2287791EZy(6, false);
        LJFF = c2287791EZy7;
        C2287791EZy c2287791EZy8 = new C2287791EZy(7, true);
        C2287791EZy c2287791EZy9 = new C2287791EZy(8, false);
        LJI = c2287791EZy9;
        C2287791EZy c2287791EZy10 = new C2287791EZy(9, true);
        LJII = c2287791EZy10;
        LJIIIIZZ = new C2287791EZy[]{c2287791EZy, c2287791EZy2, c2287791EZy3, c2287791EZy4, c2287791EZy5, c2287791EZy6, c2287791EZy7, c2287791EZy8, c2287791EZy9, c2287791EZy10, new C2287791EZy(10, false), new C2287791EZy(10, true)};
    }

    public final boolean LIZ(C2287791EZy c2287791EZy) {
        int i = this.LIZ;
        int i2 = c2287791EZy.LIZ;
        if (i >= i2) {
            if ((!this.LIZIZ || LJII == this) && i == i2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public C2287791EZy(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
