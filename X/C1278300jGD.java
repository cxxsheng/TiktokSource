package X;

/* renamed from: X.0jGD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278300jGD {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[Catch: all -> 0x0092, TryCatch #0 {, blocks: (B:6:0x0011, B:8:0x001f, B:10:0x0029, B:12:0x0039, B:16:0x0040, B:18:0x0046, B:20:0x0048, B:22:0x0056, B:24:0x005c, B:25:0x005f, B:27:0x0067, B:29:0x0071, B:31:0x0081, B:35:0x0088, B:37:0x008e, B:39:0x0090), top: B:48:0x0011, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            boolean r0 = X.C1211980hXF.LIZ
            if (r0 != 0) goto La4
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "mQueue"
            java.lang.Object r6 = X.C623902Os.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> L95
            android.os.MessageQueue r6 = (android.os.MessageQueue) r6     // Catch: java.lang.Throwable -> L95
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "mMessages"
            java.lang.Object r7 = X.C623902Os.LIZIZ(r6, r0)     // Catch: java.lang.Throwable -> L92
            android.os.Message r7 = (android.os.Message) r7     // Catch: java.lang.Throwable -> L92
            r5 = 159(0x9f, float:2.23E-43)
            r4 = 100
            if (r7 == 0) goto L48
            android.os.Handler r1 = r7.getTarget()     // Catch: java.lang.Throwable -> L92
            java.lang.Object r0 = X.C02TC.LIZLLL()     // Catch: java.lang.Throwable -> L92
            if (r1 != r0) goto L48
            java.util.Set<java.lang.Integer> r1 = X.C02TC.LJ     // Catch: java.lang.Throwable -> L92
            int r0 = r7.what     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L92
            java.util.HashSet r1 = (java.util.HashSet) r1     // Catch: java.lang.Throwable -> L92
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L48
            int r0 = r7.what     // Catch: java.lang.Throwable -> L92
            if (r0 == r4) goto L40
            if (r0 == r5) goto L40
            goto L48
        L40:
            android.content.Intent r0 = X.C1211980hXF.LIZ(r7)     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L48
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L92
            goto La4
        L48:
            java.lang.Class<android.os.Message> r1 = android.os.Message.class
            java.lang.String r0 = "next"
            java.lang.reflect.Field r3 = X.C623902Os.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L92
            r2 = 1
            r3.setAccessible(r2)     // Catch: java.lang.Throwable -> L92
            if (r7 == 0) goto L90
        L56:
            boolean r0 = r3.isAccessible()     // Catch: java.lang.Throwable -> L92
            if (r0 != 0) goto L5f
            r3.setAccessible(r2)     // Catch: java.lang.Throwable -> L92
        L5f:
            java.lang.Object r7 = r3.get(r7)     // Catch: java.lang.Throwable -> L92
            android.os.Message r7 = (android.os.Message) r7     // Catch: java.lang.Throwable -> L92
            if (r7 == 0) goto L90
            android.os.Handler r1 = r7.getTarget()     // Catch: java.lang.Throwable -> L92
            java.lang.Object r0 = X.C02TC.LIZLLL()     // Catch: java.lang.Throwable -> L92
            if (r1 != r0) goto L56
            java.util.Set<java.lang.Integer> r1 = X.C02TC.LJ     // Catch: java.lang.Throwable -> L92
            int r0 = r7.what     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L92
            java.util.HashSet r1 = (java.util.HashSet) r1     // Catch: java.lang.Throwable -> L92
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L56
            int r0 = r7.what     // Catch: java.lang.Throwable -> L92
            if (r0 == r4) goto L88
            if (r0 == r5) goto L88
            goto L56
        L88:
            android.content.Intent r0 = X.C1211980hXF.LIZ(r7)     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L56
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L92
            goto La4
        L90:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L92
            goto La4
        L92:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L92
            throw r0     // Catch: java.lang.Throwable -> L95
        L95:
            r4 = move-exception
            java.lang.String r3 = "c.b.apm.lau.LaunchSceneHelper"
            java.lang.String r2 = "getFirstActivityIntent"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        La4:
            com.bytedance.apm.core.ActivityLifeObserver r1 = com.bytedance.apm.core.ActivityLifeObserver.getInstance()
            X.0Hu7 r0 = new X.0Hu7
            r0.<init>()
            r1.register(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1278300jGD.LIZ():void");
    }
}
