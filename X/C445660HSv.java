package X;

/* renamed from: X.0HSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445660HSv {
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        if (0 != 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r6, com.ixigua.downloader.pojo.BlockInfo r7) {
        /*
            if (r7 == 0) goto L22
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L22
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0 = 1
            java.lang.String r2 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "\r\n"
            java.lang.String r0 = r7.getString()
            java.lang.String r5 = O.O.C(r2, r1, r0)
            java.lang.Class<X.0HSu> r4 = X.C445650HSu.class
            monitor-enter(r4)
            if (r6 != 0) goto L23
            monitor-exit(r4)
        L22:
            return
        L23:
            if (r5 != 0) goto L27
            monitor-exit(r4)
            return
        L27:
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L61
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L61
            r1 = 0
            boolean r0 = r3.exists()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L55
            if (r0 != 0) goto L36
            X.C445650HSu.LJ(r3)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L55
        L36:
            java.io.FileWriter r2 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L55
            r0 = 0
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L55
            r2.write(r5)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L4d
            r2.flush()     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L4d
            r2.close()     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L61
            goto L5f
        L46:
            r1 = move-exception
            r2.close()     // Catch: java.io.IOException -> L4b java.lang.Throwable -> L61
            goto L54
        L4b:
            r0 = move-exception
            goto L51
        L4d:
            r1 = r2
            goto L57
        L4f:
            r1 = move-exception
            goto L54
        L51:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L61
        L54:
            throw r1     // Catch: java.lang.Throwable -> L61
        L55:
            if (r1 == 0) goto L5f
        L57:
            r1.close()     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L61
            goto L5f
        L5b:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L61
        L5f:
            monitor-exit(r4)
            return
        L61:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445660HSv.LIZ(java.lang.String, com.ixigua.downloader.pojo.BlockInfo):void");
    }
}
