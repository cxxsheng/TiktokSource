package X;

/* renamed from: X.0wGD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778020wGD {
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.webkit.WebView r10) {
        /*
            X.0wGE r8 = new X.0wGE
            r8.<init>()
            r7 = 0
            r6 = 1
            r5 = 3
            if (r10 == 0) goto La9
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            if (r1 != r0) goto La9
            boolean r9 = r10.isDrawingCacheEnabled()
            if (r9 != 0) goto L1d
            r10.setDrawingCacheEnabled(r6)     // Catch: java.lang.Throwable -> L8e
        L1d:
            android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L8e
            int r0 = r10.getWidth()     // Catch: java.lang.Throwable -> L8e
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L8e
            r4 = 1036831949(0x3dcccccd, float:0.1)
            float r0 = r0 * r4
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
            int r3 = (int) r0     // Catch: java.lang.Throwable -> L8e
            int r0 = r10.getHeight()     // Catch: java.lang.Throwable -> L8e
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L8e
            float r0 = r0 * r4
            float r0 = r0 + r1
            int r2 = (int) r0     // Catch: java.lang.Throwable -> L8e
            android.content.Context r0 = r10.getContext()     // Catch: java.lang.Throwable -> L8e
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Throwable -> L8e
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()     // Catch: java.lang.Throwable -> L8e
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L8e
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r1, r3, r2, r0)     // Catch: java.lang.Throwable -> L8e
            android.graphics.Canvas r2 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L8e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L8e
            r2.scale(r4, r4)     // Catch: java.lang.Throwable -> L8e
            r10.computeScroll()     // Catch: java.lang.Throwable -> L8e
            int r0 = r10.getScrollX()     // Catch: java.lang.Throwable -> L8e
            int r0 = -r0
            float r1 = (float) r0     // Catch: java.lang.Throwable -> L8e
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r10)     // Catch: java.lang.Throwable -> L8e
            int r0 = -r0
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L8e
            r2.translate(r1, r0)     // Catch: java.lang.Throwable -> L8e
            r10.draw(r2)     // Catch: java.lang.Throwable -> L8e
            android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L8e
            r2 = 2
            if (r3 == 0) goto Lac
            int r1 = r3.getWidth()     // Catch: java.lang.Throwable -> L8e
            int r0 = r3.getHeight()     // Catch: java.lang.Throwable -> L8e
            r3.getConfig()     // Catch: java.lang.Throwable -> L8e
            if (r1 <= 0) goto Lac
            if (r0 <= 0) goto Lac
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(r3, r7, r7)     // Catch: java.lang.Throwable -> L8e
            com.ss.android.ugc.aweme.hybrid.monitor.utils.PixBlankDetector r0 = new com.ss.android.ugc.aweme.hybrid.monitor.utils.PixBlankDetector     // Catch: java.lang.Throwable -> L8e
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8e
            boolean r0 = r0.doDetect(r3)     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L89
            r2 = 1
        L89:
            r8.LIZ = r2     // Catch: java.lang.Throwable -> L8e
            if (r9 != 0) goto Lb3
            goto L9e
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bul.ut.sea280"
            java.lang.String r2 = "isvpurcol"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La2
            r8.LIZ = r5     // Catch: java.lang.Throwable -> La2
            if (r9 != 0) goto Lb3
        L9e:
            r10.setDrawingCacheEnabled(r7)
            goto Lb3
        La2:
            r0 = move-exception
            if (r9 != 0) goto La8
            r10.setDrawingCacheEnabled(r7)
        La8:
            throw r0
        La9:
            r8.LIZ = r5
            goto Lb3
        Lac:
            if (r9 != 0) goto Lb1
            r10.setDrawingCacheEnabled(r7)
        Lb1:
            r8.LIZ = r2
        Lb3:
            int r0 = r8.LIZ
            if (r0 != r6) goto Lb8
            r7 = 1
        Lb8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1778020wGD.LIZ(android.webkit.WebView):boolean");
    }
}
