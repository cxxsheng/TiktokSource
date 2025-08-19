package X;

/* renamed from: X.0DhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350200DhP {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C350370Dhg LIZ(android.content.Context r6) {
        /*
            if (r6 != 0) goto Le
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            android.app.Activity r6 = r0.getCurrentActivity()
            if (r6 != 0) goto Le
            android.content.Context r6 = r0.getApplicationContext()
        Le:
            r1 = 0
            r5 = 0
            if (r6 == 0) goto L18
            java.lang.String r0 = "window"
            java.lang.Object r1 = r6.getSystemService(r0)     // Catch: java.lang.Exception -> L49
        L18:
            boolean r0 = r1 instanceof android.view.WindowManager     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L38
            android.view.WindowManager r1 = (android.view.WindowManager) r1     // Catch: java.lang.Exception -> L49
            if (r1 == 0) goto L38
            android.view.Display r0 = r1.getDefaultDisplay()     // Catch: java.lang.Exception -> L49
            android.graphics.Point r1 = new android.graphics.Point     // Catch: java.lang.Exception -> L49
            r1.<init>()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L2e
            r0.getRealSize(r1)     // Catch: java.lang.Exception -> L49
        L2e:
            int r0 = r1.x     // Catch: java.lang.Exception -> L49
            if (r0 <= 0) goto L55
            int r0 = r1.y     // Catch: java.lang.Exception -> L49
            if (r0 <= 0) goto L55
            r5 = r0
            goto L55
        L38:
            if (r6 == 0) goto L55
            android.content.res.Resources r0 = r6.getResources()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L55
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L55
            int r5 = r0.heightPixels     // Catch: java.lang.Exception -> L49
            goto L55
        L49:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.buy.ut.buy11"
            java.lang.String r2 = "gscrsi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L55:
            X.0Dhg r0 = new X.0Dhg
            r0.<init>(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C350200DhP.LIZ(android.content.Context):X.0Dhg");
    }
}
