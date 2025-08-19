package X;

/* renamed from: X.0yKL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857460yKL {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final int LJFF;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iLJ;
        C1857470yKM c1857470yKM = C3089011o.LIZIZ;
        boolean zLIZ = c1857470yKM.LIZ();
        boolean z5 = true;
        if (zLIZ && c1857470yKM.LJI()) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (zLIZ && c1857470yKM.LJFF()) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (zLIZ && c1857470yKM.LIZLLL()) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZJ = z3;
        if (zLIZ && c1857470yKM.LIZIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        LIZLLL = z4;
        if (!zLIZ || c1857470yKM.LJ() <= 0) {
            z5 = false;
        }
        LJ = z5;
        if (!zLIZ) {
            iLJ = -1;
        } else {
            iLJ = c1857470yKM.LJ();
        }
        LJFF = iLJ;
    }
}
