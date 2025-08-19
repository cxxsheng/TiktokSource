package X;

/* renamed from: X.0SRE, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRE {
    public static boolean LIZ;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #3 {all -> 0x005e, blocks: (B:15:0x004c, B:17:0x0050), top: B:36:0x004c, outer: #2 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized boolean LIZ(int r10) {
        /*
            java.lang.String r5 = "NLESoLoader load NLETemplateModelJni failed, "
            java.lang.String r8 = "NLESoLoader load NLEMediaPublic failed, "
            java.lang.String r7 = "NLESoLoader loadNLESo error: "
            java.lang.Class<X.0SRE> r9 = X.C0SRE.class
            monitor-enter(r9)
            r1 = 0
            if (r10 >= 0) goto Le
            monitor-exit(r9)
            return r1
        Le:
            r6 = 1
            boolean r0 = X.C0SRE.LIZ     // Catch: java.lang.Throwable -> L8c
            if (r0 != 0) goto L1a
            com.bytedance.ies.nleeditor.NLE r0 = com.bytedance.ies.nleeditor.NLE.LIZ     // Catch: java.lang.Throwable -> L8c
            r0.LIZIZ(r1)     // Catch: java.lang.Throwable -> L8c
            X.C0SRE.LIZ = r6     // Catch: java.lang.Throwable -> L8c
        L1a:
            X.0vxf r0 = X.C1766520vxf.LIZ     // Catch: java.lang.Throwable -> L20
            r0.LIZ()     // Catch: java.lang.Throwable -> L20
            goto L4c
        L20:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.inf.ba.pac.so.nle3"
            java.lang.String r2 = "lonleso"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lcd
            X.0SR3 r2 = X.C0SR3.LIZIZ     // Catch: java.lang.Throwable -> Lcd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcd
            r1.<init>(r8)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> Lcd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)     // Catch: java.lang.Throwable -> Lcd
            com.ss.android.ugc.aweme.log.ToolsLogger r2 = com.ss.android.ugc.aweme.log.ToolsLogger.LIZ     // Catch: java.lang.Throwable -> Lcd
            X.0SRI r1 = X.C0SRI.LIZIZ     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "nle"
            r2.LJIIIIZZ(r1, r0, r3)     // Catch: java.lang.Throwable -> Lcd
        L4c:
            X.0SRH r1 = com.bytedance.ies.nleeditor.NLE.LIZLLL     // Catch: java.lang.Throwable -> L5e
            if (r1 == 0) goto L8a
            java.lang.String r0 = "NLETemplateModelJni"
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)     // Catch: java.lang.Throwable -> L5e
            r1.LIZ(r0)     // Catch: java.lang.Throwable -> L5e
            goto L8a
        L5e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.inf.ba.pac.so.nle3"
            java.lang.String r2 = "lonleso"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lcd
            X.0SR3 r2 = X.C0SR3.LIZIZ     // Catch: java.lang.Throwable -> Lcd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcd
            r1.<init>(r5)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> Lcd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)     // Catch: java.lang.Throwable -> Lcd
            com.ss.android.ugc.aweme.log.ToolsLogger r2 = com.ss.android.ugc.aweme.log.ToolsLogger.LIZ     // Catch: java.lang.Throwable -> Lcd
            X.0SRI r1 = X.C0SRI.LIZIZ     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "nle"
            r2.LJIIIIZZ(r1, r0, r3)     // Catch: java.lang.Throwable -> Lcd
        L8a:
            monitor-exit(r9)
            return r6
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.inf.ba.pac.so.nle3"
            java.lang.String r2 = "lonleso"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lcd
            if (r10 == 0) goto Lcc
            com.ss.android.ugc.aweme.log.ToolsLogger r3 = com.ss.android.ugc.aweme.log.ToolsLogger.LIZ     // Catch: java.lang.Throwable -> Lcd
            X.0SR4 r2 = X.C0SR4.LIZIZ     // Catch: java.lang.Throwable -> Lcd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcd
            r1.<init>(r7)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> Lcd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            r0 = 32
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> Lcd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = " remaining retry count: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            r1.append(r10)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lcd
            r3.LIZIZ(r2, r0)     // Catch: java.lang.Throwable -> Lcd
            int r10 = r10 - r6
            boolean r0 = LIZ(r10)     // Catch: java.lang.Throwable -> Lcd
            monitor-exit(r9)
            return r0
        Lcc:
            throw r4     // Catch: java.lang.Throwable -> Lcd
        Lcd:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SRE.LIZ(int):boolean");
    }
}
