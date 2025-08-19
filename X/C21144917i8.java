package X;

/* renamed from: X.17i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21144917i8 {
    public static final long LIZ = C21145217iB.LIZ.getCacheTimeLimit();

    public static final boolean LIZ(C21145017i9 c21145017i9) {
        boolean z;
        boolean z2;
        boolean z3;
        if (c21145017i9 == null) {
            return false;
        }
        if (System.currentTimeMillis() - c21145017i9.LIZJ < LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (c21145017i9.LIZIZ.LJIILL() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c21145017i9.LIZ.LIZ <= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z || !z2 || !z3) {
            return false;
        }
        return true;
    }
}
