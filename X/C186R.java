package X;

/* renamed from: X.186R, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C186R {
    public static int LIZJ(Object obj) {
        int iHashCode;
        if (obj == null) {
            iHashCode = 0;
        } else {
            iHashCode = obj.hashCode();
        }
        return LIZIZ(iHashCode);
    }

    public static int LIZIZ(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    public static int LIZ(double d, int i) {
        int iMax = Math.max(i, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (d * iHighestOneBit))) {
            int i2 = iHighestOneBit << 1;
            if (i2 <= 0) {
                return 1073741824;
            }
            return i2;
        }
        return iHighestOneBit;
    }
}
