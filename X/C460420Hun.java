package X;

/* renamed from: X.0Hun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460420Hun {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] LIZ(int r7, byte[] r8, byte[] r9) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            int r0 = r8.length
            r3 = 24
            r2 = 16
            r1 = 8
            if (r0 == r1) goto L15
            int r0 = r8.length
            if (r0 == r2) goto L15
            int r0 = r8.length
            if (r0 == r3) goto L15
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L15:
            if (r9 == 0) goto L5f
            java.lang.String r0 = "DESede/ECB/NoPadding"
            javax.crypto.Cipher r5 = javax.crypto.Cipher.getInstance(r0)
            byte[] r4 = new byte[r3]
            int r0 = r8.length
            r6 = 0
            if (r0 != r1) goto L54
            java.lang.System.arraycopy(r8, r6, r4, r6, r1)
            java.lang.System.arraycopy(r8, r6, r4, r1, r1)
        L29:
            java.lang.System.arraycopy(r8, r6, r4, r2, r1)
        L2c:
            int r0 = r9.length
            int r0 = r0 % r1
            r3 = 1
            if (r0 == 0) goto L42
            int r0 = r9.length
            int r0 = r0 / r1
            int r0 = r0 + 1
            int r2 = r0 * 8
            byte[] r1 = new byte[r2]
            int r0 = r9.length
            java.lang.System.arraycopy(r9, r6, r1, r6, r0)
            int r0 = r9.length
            java.util.Arrays.fill(r1, r0, r2, r6)
            r9 = r1
        L42:
            if (r7 != 0) goto L45
            r3 = 2
        L45:
            javax.crypto.spec.SecretKeySpec r1 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r0 = "DESede"
            r1.<init>(r4, r0)
            r5.init(r3, r1)
            byte[] r0 = r5.doFinal(r9)
            return r0
        L54:
            int r0 = r8.length
            if (r0 != r2) goto L5b
            java.lang.System.arraycopy(r8, r6, r4, r6, r2)
            goto L29
        L5b:
            java.lang.System.arraycopy(r8, r6, r4, r6, r3)
            goto L2c
        L5f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460420Hun.LIZ(int, byte[], byte[]):byte[]");
    }
}
