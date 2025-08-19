package X;

/* renamed from: X.0bG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970670bG2 {
    public static final long LIZ(long j, long j2) {
        boolean z;
        long j3 = j + j2;
        boolean z2 = true;
        if ((j2 ^ j) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j ^ j3) < 0) {
            z2 = false;
        }
        if (z | z2) {
            return j3;
        }
        throw new ArithmeticException();
    }

    public static final long LIZIZ(long j, long j2) {
        boolean z;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j2);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        if (iNumberOfLeadingZeros >= 64) {
            boolean z2 = true;
            if (j >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (j2 == Long.MIN_VALUE) {
                z2 = false;
            }
            if (z2 | z) {
                long j3 = j * j2;
                if (j == 0 || j3 / j == j2) {
                    return j3;
                }
            }
        }
        throw new ArithmeticException();
    }
}
