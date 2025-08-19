package X;

/* renamed from: X.0FHJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHJ {
    public static final boolean LIZ(InterfaceC392670FLa interfaceC392670FLa, long j) {
        if (!interfaceC392670FLa.getNode().f1548m) {
            return false;
        }
        C392230FJi c392230FJi = C0FK2.LJ(interfaceC392670FLa).x.LIZIZ;
        if (!c392230FJi.isAttached()) {
            return false;
        }
        long j2 = c392230FJi.c;
        int i = (int) (j2 >> 32);
        int iLIZIZ = C0F47.LIZIZ(j2);
        long jLJIJI = c392230FJi.LJIJI(C0EYM.LIZIZ);
        float fLIZLLL = C0EYM.LIZLLL(jLJIJI);
        float fLJ = C0EYM.LJ(jLJIJI);
        float f = i + fLIZLLL;
        float f2 = iLIZIZ + fLJ;
        float fLIZLLL2 = C0EYM.LIZLLL(j);
        if (fLIZLLL > fLIZLLL2 || fLIZLLL2 > f) {
            return false;
        }
        float fLJ2 = C0EYM.LJ(j);
        if (fLJ > fLJ2 || fLJ2 > f2) {
            return false;
        }
        return true;
    }
}
