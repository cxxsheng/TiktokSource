package X;

/* renamed from: X.0WAU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WAU {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(org.json.JSONObject r3, org.json.JSONObject r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 == 0) goto L21
            java.util.Iterator r2 = r4.keys()     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L21
        Ld:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L23
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = r4.opt(r1)     // Catch: java.lang.Throwable -> L29
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L29
            goto Ld
        L21:
            r0 = 0
            goto L25
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
        L25:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L29
            goto L3c
        L29:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.bul.co.com.jso24"
            java.lang.String r2 = "wra"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L3c:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L55
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.String r1 = "JsonUtils.wrap "
            java.lang.String r0 = r0.getMessage()
            java.lang.String r2 = O.O.C(r1, r0)
            com.bytedance.ies.bullet.service.base.api.LogLevel r1 = com.bytedance.ies.bullet.service.base.api.LogLevel.E
            java.lang.String r0 = "Monitor"
            r3.printLog(r2, r1, r0)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WAU.LIZ(org.json.JSONObject, org.json.JSONObject):void");
    }
}
