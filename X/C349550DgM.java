package X;

/* renamed from: X.0DgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349550DgM {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C349540DgL LIZ(android.app.Activity r7) {
        /*
            if (r7 != 0) goto Le
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            android.app.Activity r7 = r0.getCurrentActivity()
            if (r7 != 0) goto Le
            android.content.Context r7 = r0.getApplicationContext()
        Le:
            r1 = 0
            r6 = 0
            if (r7 == 0) goto L18
            java.lang.String r0 = "window"
            java.lang.Object r1 = r7.getSystemService(r0)     // Catch: java.lang.Exception -> L4c
        L18:
            boolean r0 = r1 instanceof android.view.WindowManager     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L37
            android.view.WindowManager r1 = (android.view.WindowManager) r1     // Catch: java.lang.Exception -> L4c
            if (r1 == 0) goto L37
            android.view.Display r0 = r1.getDefaultDisplay()     // Catch: java.lang.Exception -> L4c
            android.graphics.Point r1 = new android.graphics.Point     // Catch: java.lang.Exception -> L4c
            r1.<init>()     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L2e
            r0.getRealSize(r1)     // Catch: java.lang.Exception -> L4c
        L2e:
            int r0 = r1.x     // Catch: java.lang.Exception -> L4c
            if (r0 <= 0) goto L4a
            int r1 = r1.y     // Catch: java.lang.Exception -> L4c
            if (r1 <= 0) goto L4a
            goto L5e
        L37:
            if (r7 == 0) goto L4a
            android.content.res.Resources r0 = r7.getResources()     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L4a
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L4a
            int r5 = r0.widthPixels     // Catch: java.lang.Exception -> L4c
            int r6 = r0.heightPixels     // Catch: java.lang.Exception -> L4f
            goto L5b
        L4a:
            r1 = 0
            goto L5f
        L4c:
            r4 = move-exception
            r5 = 0
            goto L50
        L4f:
            r4 = move-exception
        L50:
            java.lang.String r3 = "c.b.a.sh.sk.com.ut.sku16"
            java.lang.String r2 = "gscrsi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L5b:
            r1 = r6
            r6 = r5
            goto L5f
        L5e:
            r6 = r0
        L5f:
            X.0DgL r0 = new X.0DgL
            r0.<init>(r6, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C349550DgM.LIZ(android.app.Activity):X.0DgL");
    }
}
