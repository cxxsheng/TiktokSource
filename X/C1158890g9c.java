package X;

import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IQrScanCallback;

/* renamed from: X.0g9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158890g9c {
    public IQrScanCallback LIZ;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LIZ(com.ss.android.ugc.aweme.qrcode.handler.ScanResult r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            r7 = 0
            if (r9 != 0) goto L6
            monitor-exit(r8)
            return r7
        L6:
            int r1 = r9.getPageFrom()     // Catch: java.lang.Throwable -> L4f
            r0 = 100010(0x186aa, float:1.40144E-40)
            if (r1 == r0) goto L11
            monitor-exit(r8)
            return r7
        L11:
            com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IQrScanCallback r0 = r8.LIZ     // Catch: java.lang.Throwable -> L4f
            if (r0 != 0) goto L17
            monitor-exit(r8)
            return r7
        L17:
            java.lang.String r6 = r9.getResult()     // Catch: java.lang.Throwable -> L4f
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L4f
            r5 = 1
            if (r0 != 0) goto L41
            android.net.Uri r0 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L41
            java.lang.String r0 = r0.getScheme()     // Catch: java.lang.Throwable -> L35
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L41
            r7 = 1
            r1 = r6
            goto L43
        L35:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.awe1.ut.pol12"
            java.lang.String r2 = "hint"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4f
        L41:
            java.lang.String r1 = ""
        L43:
            com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IQrScanCallback r0 = r8.LIZ     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4a
            r0.onSuccess(r7, r1, r6)     // Catch: java.lang.Throwable -> L4f
        L4a:
            r0 = 0
            r8.LIZ = r0     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r8)
            return r5
        L4f:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1158890g9c.LIZ(com.ss.android.ugc.aweme.qrcode.handler.ScanResult):boolean");
    }
}
