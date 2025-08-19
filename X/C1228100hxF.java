package X;

/* renamed from: X.0hxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228100hxF {
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.app.Activity r14, final X.C1228120hxH r15) {
        /*
            java.lang.String r9 = "1"
            java.lang.String r8 = "con1ttra10"
            java.lang.String r7 = "c.s.a.u.aw.l.ut.win3"
            boolean r0 = r14.isTaskRoot()
            r6 = 1
            if (r0 == 0) goto L10
            r15.LIZ = r6
            return
        L10:
            r5 = 0
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.Class[] r11 = r0.getDeclaredClasses()     // Catch: java.lang.Throwable -> L7d
            int r4 = r11.length     // Catch: java.lang.Throwable -> L7d
            r10 = 0
            r13 = r5
            r3 = 0
        L1b:
            if (r3 >= r4) goto L2f
            r2 = r11[r3]     // Catch: java.lang.Throwable -> L7d
            java.lang.String r1 = r2.getSimpleName()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "TranslucentConversionListener"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L2c
            r13 = r2
        L2c:
            int r3 = r3 + 1
            goto L1b
        L2f:
            if (r13 == 0) goto L43
            X.0hxG r2 = new X.0hxG     // Catch: java.lang.Throwable -> L7d
            r2.<init>()     // Catch: java.lang.Throwable -> L7d
            java.lang.ClassLoader r1 = r13.getClassLoader()     // Catch: java.lang.Throwable -> L7d
            java.lang.Class[] r0 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L7d
            r0[r10] = r13     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(r1, r0, r2)     // Catch: java.lang.Throwable -> L7d
            goto L44
        L43:
            r12 = r5
        L44:
            java.lang.Class<android.app.Activity> r2 = android.app.Activity.class
            java.lang.String r1 = "getActivityOptions"
            java.lang.Class[] r0 = new java.lang.Class[r10]     // Catch: java.lang.Exception -> L58 java.lang.Throwable -> L80
            java.lang.reflect.Method r1 = r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Exception -> L58 java.lang.Throwable -> L80
            r1.setAccessible(r6)     // Catch: java.lang.Exception -> L58 java.lang.Throwable -> L80
            java.lang.Object[] r0 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L58 java.lang.Throwable -> L80
            java.lang.Object r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r14, r0)     // Catch: java.lang.Exception -> L58 java.lang.Throwable -> L80
            goto L5f
        L58:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r8, r0, r9)     // Catch: java.lang.Throwable -> L80
            r11 = r5
        L5f:
            java.lang.Class<android.app.Activity> r4 = android.app.Activity.class
            java.lang.String r3 = "convertToTranslucent"
            r2 = 2
            java.lang.Class[] r1 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L80
            r1[r10] = r13     // Catch: java.lang.Throwable -> L80
            java.lang.Class<android.app.ActivityOptions> r0 = android.app.ActivityOptions.class
            r1[r6] = r0     // Catch: java.lang.Throwable -> L80
            java.lang.reflect.Method r1 = r4.getDeclaredMethod(r3, r1)     // Catch: java.lang.Throwable -> L80
            r1.setAccessible(r6)     // Catch: java.lang.Throwable -> L80
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L80
            r0[r10] = r12     // Catch: java.lang.Throwable -> L80
            r0[r6] = r11     // Catch: java.lang.Throwable -> L80
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r14, r0)     // Catch: java.lang.Throwable -> L80
            goto L88
        L7d:
            r1 = move-exception
            r12 = r5
            goto L81
        L80:
            r1 = move-exception
        L81:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r8, r0, r9)
            r15.LIZ = r6
        L88:
            if (r12 != 0) goto L8c
            r15.LIZ = r6
        L8c:
            android.view.Window r0 = r14.getWindow()
            r0.setBackgroundDrawable(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1228100hxF.LIZ(android.app.Activity, X.0hxH):void");
    }
}
