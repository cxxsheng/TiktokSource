package X;

/* renamed from: X.0HIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442870HIc {
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(byte[] r9, java.io.File r10, int r11) throws java.io.IOException {
        /*
            r8 = 0
            if (r9 == 0) goto L54
            if (r11 <= 0) goto L54
            boolean r0 = r10.exists()
            if (r0 == 0) goto L54
            long r3 = r10.length()
            long r1 = (long) r11
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L54
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L40
            r5.<init>(r10)     // Catch: java.lang.Exception -> L40
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r7 = new byte[r0]     // Catch: java.lang.Exception -> L3e
            r6 = 0
        L1e:
            int r0 = r5.read(r7)     // Catch: java.lang.Exception -> L3c
            if (r0 <= 0) goto L4e
            int r4 = r6 + r0
            if (r4 > r11) goto L4e
            r3 = 0
        L29:
            r2 = r7[r3]     // Catch: java.lang.Exception -> L3c
            int r1 = r6 + r3
            r1 = r9[r1]     // Catch: java.lang.Exception -> L3c
            if (r2 == r1) goto L35
            r5.close()     // Catch: java.lang.Exception -> L3c
            goto L3b
        L35:
            int r3 = r3 + 1
            if (r3 < r0) goto L29
            r6 = r4
            goto L1e
        L3b:
            return r8
        L3c:
            r4 = move-exception
            goto L43
        L3e:
            r4 = move-exception
            goto L42
        L40:
            r4 = move-exception
            r5 = 0
        L42:
            r6 = 0
        L43:
            java.lang.String r3 = "c.b.cr.pro66.CrashProtector"
            java.lang.String r2 = "compareFileContent"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L4e:
            X.C1265480ivX.LIZ(r5)
            if (r6 != r11) goto L54
            r8 = 1
        L54:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C442870HIc.LIZ(byte[], java.io.File, int):boolean");
    }
}
