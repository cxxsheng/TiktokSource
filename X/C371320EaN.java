package X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.0EaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371320EaN {
    public static final boolean LIZ(C373240EdT c373240EdT) {
        if (!c373240EdT.LJII && c373240EdT.LIZLLL) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(C373240EdT c373240EdT) {
        if (c373240EdT.LJII && !c373240EdT.LIZLLL) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(C373240EdT c373240EdT) {
        if (!c373240EdT.LIZIZ() && c373240EdT.LJII && !c373240EdT.LIZLLL) {
            return true;
        }
        return false;
    }

    public static final long LJFF(C373240EdT c373240EdT, boolean z) {
        long jLJI = C0EYM.LJI(c373240EdT.LIZJ, c373240EdT.LJI);
        if (!z && c373240EdT.LIZIZ()) {
            int i = C0EYM.LJ;
            return C0EYM.LIZIZ;
        }
        return jLJI;
    }

    @Deprecated(message = "Use isOutOfBounds() that supports minimum touch target", replaceWith = @ReplaceWith(expression = "this.isOutOfBounds(size, extendedTouchPadding)", imports = {}))
    public static final boolean LIZLLL(C373240EdT c373240EdT, long j) {
        long j2 = c373240EdT.LIZJ;
        float fLIZLLL = C0EYM.LIZLLL(j2);
        float fLJ = C0EYM.LJ(j2);
        int i = (int) (j >> 32);
        int iLIZIZ = C0F47.LIZIZ(j);
        if (fLIZLLL >= 0.0f && fLIZLLL <= i && fLJ >= 0.0f && fLJ <= iLIZIZ) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(C373240EdT c373240EdT, long j, long j2) {
        if (c373240EdT.LJIIIIZZ == 1) {
            long j3 = c373240EdT.LIZJ;
            float fLIZLLL = C0EYM.LIZLLL(j3);
            float fLJ = C0EYM.LJ(j3);
            float f = -C387000Ezf.LIZLLL(j2);
            float fLIZLLL2 = ((int) (j >> 32)) + C387000Ezf.LIZLLL(j2);
            float f2 = -C387000Ezf.LIZIZ(j2);
            float fLIZIZ = C0F47.LIZIZ(j) + C387000Ezf.LIZIZ(j2);
            if (fLIZLLL >= f && fLIZLLL <= fLIZLLL2 && fLJ >= f2 && fLJ <= fLIZIZ) {
                return false;
            }
            return true;
        }
        return LIZLLL(c373240EdT, j);
    }
}
