package X;

/* renamed from: X.0EX3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EX3 {
    public static final boolean LIZIZ(long j) {
        float fLIZLLL = C0EYM.LIZLLL(j);
        if (!Float.isInfinite(fLIZLLL) && !Float.isNaN(fLIZLLL)) {
            float fLJ = C0EYM.LJ(j);
            if (!Float.isInfinite(fLJ) && !Float.isNaN(fLJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final long LIZ(float f, float f2) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = C0EYM.LJ;
        return jFloatToRawIntBits;
    }

    public static final long LIZJ(float f, long j, long j2) {
        return LIZ(C0ESY.LIZ(C0EYM.LIZLLL(j), C0EYM.LIZLLL(j2), f), C0ESY.LIZ(C0EYM.LJ(j), C0EYM.LJ(j2), f));
    }
}
