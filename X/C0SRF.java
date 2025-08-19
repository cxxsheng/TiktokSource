package X;

/* renamed from: X.0SRF, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRF {
    public static boolean LIZ;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #1 {all -> 0x0057, blocks: (B:15:0x0043, B:17:0x0049), top: B:34:0x0043, outer: #3 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized boolean LIZ(int r10) {
        /*
            java.lang.String r5 = "NLESoLoader load NLETemplateModelJni failed, "
            java.lang.String r8 = "NLESoLoader load NLEMediaPublic failed, "
            java.lang.String r9 = "NLESoLoader loadNLESo error: "
            java.lang.Class<X.0SRF> r7 = X.C0SRF.class
            monitor-enter(r7)
            r1 = 0
            if (r10 >= 0) goto Le
            monitor-exit(r7)
            return r1
        Le:
            r6 = 1
            boolean r0 = X.C0SRF.LIZ     // Catch: java.lang.Throwable -> L7c
            if (r0 != 0) goto L1a
            com.bytedance.ies.nleeditor.NLE r0 = com.bytedance.ies.nleeditor.NLE.LIZ     // Catch: java.lang.Throwable -> L7c
            r0.LIZIZ(r1)     // Catch: java.lang.Throwable -> L7c
            X.C0SRF.LIZ = r6     // Catch: java.lang.Throwable -> L7c
        L1a:
            X.0vxf r0 = X.C1766520vxf.LIZ     // Catch: java.lang.Throwable -> L20
            r0.LIZ()     // Catch: java.lang.Throwable -> L20
            goto L43
        L20:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.as.ed.nl.nle3"
            java.lang.String r2 = "lonleso"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lbd
            X.0RQu r2 = com.ss.android.ugc.tools.CukaieManifest.LJFF()     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbd
            r1.<init>(r8)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> Lbd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lbd
            r2.e(r0)     // Catch: java.lang.Throwable -> Lbd
        L43:
            com.bytedance.ies.nleeditor.NLE r0 = com.bytedance.ies.nleeditor.NLE.LIZ     // Catch: java.lang.Throwable -> L57
            X.0SRH r1 = com.bytedance.ies.nleeditor.NLE.LIZLLL     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L7a
            java.lang.String r0 = "NLETemplateModelJni"
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L57
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)     // Catch: java.lang.Throwable -> L57
            r1.LIZ(r0)     // Catch: java.lang.Throwable -> L57
            goto L7a
        L57:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.as.ed.nl.nle3"
            java.lang.String r2 = "lonleso"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lbd
            X.0RQu r2 = com.ss.android.ugc.tools.CukaieManifest.LJFF()     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbd
            r1.<init>(r5)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> Lbd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lbd
            r2.e(r0)     // Catch: java.lang.Throwable -> Lbd
        L7a:
            monitor-exit(r7)
            return r6
        L7c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.as.ed.nl.nle3"
            java.lang.String r2 = "lonleso"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lbd
            if (r10 == 0) goto Lbc
            X.0RQu r2 = com.ss.android.ugc.tools.CukaieManifest.LJFF()     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbd
            r1.<init>(r9)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> Lbd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            r0 = 32
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> Lbd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = " remaining retry count: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            r1.append(r10)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lbd
            r2.e(r0)     // Catch: java.lang.Throwable -> Lbd
            int r10 = r10 - r6
            boolean r0 = LIZ(r10)     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r7)
            return r0
        Lbc:
            throw r4     // Catch: java.lang.Throwable -> Lbd
        Lbd:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SRF.LIZ(int):boolean");
    }
}
