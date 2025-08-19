package X;

import com.google.common.base.Preconditions;

/* renamed from: X.186c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212715186c {
    static {
        Math.log(2.0d);
    }

    public static boolean LIZ(double d) {
        boolean z;
        long j;
        if (Math.getExponent(d) <= 1023) {
            if (d != 0.0d) {
                if (Math.getExponent(d) <= 1023) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkArgument(z, "not a normal value");
                int exponent = Math.getExponent(d);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
                if (exponent == -1023) {
                    j = jDoubleToRawLongBits << 1;
                } else {
                    j = jDoubleToRawLongBits | 4503599627370496L;
                }
                if (52 - Long.numberOfTrailingZeros(j) > Math.getExponent(d)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043 A[PHI: r5
      0x0043: PHI (r5v2 double) = (r5v1 double), (r5v3 double) binds: [B:12:0x003b, B:9:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(double r10, java.math.RoundingMode r12) {
        /*
            int r1 = java.lang.Math.getExponent(r10)
            r0 = 1023(0x3ff, float:1.434E-42)
            r9 = 1
            if (r1 > r0) goto La4
            int[] r1 = X.C212714186b.LIZ
            int r0 = r12.ordinal()
            r0 = r1[r0]
            r7 = 1
            r3 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r5 = 0
            switch(r0) {
                case 1: goto L69;
                case 2: goto L77;
                case 3: goto L5c;
                case 4: goto L84;
                case 5: goto L4a;
                case 6: goto L45;
                case 7: goto L2f;
                case 8: goto L20;
                default: goto L1a;
            }
        L1a:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L20:
            double r5 = java.lang.Math.rint(r10)
            double r0 = r10 - r5
            double r1 = java.lang.Math.abs(r0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L43
            goto L84
        L2f:
            double r5 = java.lang.Math.rint(r10)
            double r0 = r10 - r5
            double r1 = java.lang.Math.abs(r0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L43
            double r0 = java.lang.Math.copySign(r3, r10)
            double r10 = r10 + r0
            goto L84
        L43:
            r10 = r5
            goto L84
        L45:
            double r10 = java.lang.Math.rint(r10)
            goto L84
        L4a:
            boolean r0 = LIZ(r10)
            if (r0 != 0) goto L84
            long r2 = (long) r10
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 <= 0) goto L5a
            r0 = 1
        L56:
            long r0 = (long) r0
            long r2 = r2 + r0
            double r10 = (double) r2
            goto L84
        L5a:
            r0 = -1
            goto L56
        L5c:
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 <= 0) goto L84
            boolean r0 = LIZ(r10)
            if (r0 != 0) goto L84
            long r0 = (long) r10
            long r0 = r0 + r7
            goto L83
        L69:
            boolean r0 = LIZ(r10)
            if (r0 != 0) goto L84
            java.lang.ArithmeticException r1 = new java.lang.ArithmeticException
            java.lang.String r0 = "mode was UNNECESSARY, but rounding was necessary"
            r1.<init>(r0)
            throw r1
        L77:
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 >= 0) goto L84
            boolean r0 = LIZ(r10)
            if (r0 != 0) goto L84
            long r0 = (long) r10
            long r0 = r0 - r7
        L83:
            double r10 = (double) r0
        L84:
            r1 = -4476578029604175872(0xc1e0000000200000, double:-2.147483649E9)
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 <= 0) goto L9a
            r3 = 1
        L8e:
            r1 = 4746794007248502784(0x41e0000000000000, double:2.147483648E9)
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 < 0) goto L95
            r9 = 0
        L95:
            r3 = r3 & r9
            if (r3 == 0) goto L9c
            int r0 = (int) r10
            return r0
        L9a:
            r3 = 0
            goto L8e
        L9c:
            java.lang.ArithmeticException r1 = new java.lang.ArithmeticException
            java.lang.String r0 = "not in range"
            r1.<init>(r0)
            throw r1
        La4:
            java.lang.ArithmeticException r1 = new java.lang.ArithmeticException
            java.lang.String r0 = "input is infinite or NaN"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C212715186c.LIZIZ(double, java.math.RoundingMode):int");
    }
}
