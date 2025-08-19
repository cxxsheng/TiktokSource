package X;

/* renamed from: X.0F8R, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8R {
    public static final boolean LIZ(C0F8Q c0f8q, float f, float f2) {
        C370530EXw c370530EXw = new C370530EXw(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        C0FJY c0fjyLIZ = C0F8Z.LIZ();
        c0fjyLIZ.LJIILL(c370530EXw);
        C0FJY c0fjyLIZ2 = C0F8Z.LIZ();
        c0fjyLIZ2.LJ(c0f8q, c0fjyLIZ, 1);
        boolean zLJIJ = c0fjyLIZ2.LJIJ();
        c0fjyLIZ2.reset();
        c0fjyLIZ.reset();
        return !zLJIJ;
    }

    public static final boolean LIZIZ(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fLIZIZ = C0F8G.LIZIZ(j);
        float fLIZJ = C0F8G.LIZJ(j);
        if (((f5 * f5) / (fLIZIZ * fLIZIZ)) + ((f6 * f6) / (fLIZJ * fLIZJ)) <= 1.0f) {
            return true;
        }
        return false;
    }
}
