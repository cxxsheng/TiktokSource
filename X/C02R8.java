package X;

/* renamed from: X.02R8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02R8 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r6) {
        /*
            r5 = 0
            if (r6 == 0) goto Le
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(r6)     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto Le
            java.lang.String r2 = r0.getAbsolutePath()     // Catch: java.lang.Exception -> L49
            goto Lf
        Le:
            r2 = r5
        Lf:
            if (r2 != 0) goto L12
            return r5
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L49
            r0.<init>()     // Catch: java.lang.Exception -> L49
            java.lang.String r1 = java.io.File.separator     // Catch: java.lang.Exception -> L49
            java.lang.String r0 = "backtrack"
            java.lang.String r2 = O.O.C(r2, r1, r0)     // Catch: java.lang.Exception -> L49
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L49
            r1.<init>(r2)     // Catch: java.lang.Exception -> L49
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L31
            boolean r0 = r1.isDirectory()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L31
            goto L44
        L31:
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L3f
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1)     // Catch: java.lang.Exception -> L49
            if (r0 != 0) goto L3f
            r0 = 0
            goto L45
        L3f:
            boolean r0 = r1.mkdirs()     // Catch: java.lang.Exception -> L49
            goto L45
        L44:
            r0 = 1
        L45:
            if (r0 != 0) goto L48
            return r5
        L48:
            return r2
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.bac3.anc21"
            java.lang.String r0 = "gbac5cafipat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02R8.LIZ(android.content.Context):java.lang.String");
    }
}
