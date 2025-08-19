package X;

/* renamed from: X.0Ck4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326370Ck4 {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO r6) {
        /*
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            if (r6 == 0) goto L43
            com.bytedance.android.shopping.anchorv4.dto.business.VO r0 = r6.getVo()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L43
            com.google.gson.JsonObject r1 = r0.getDisplay()     // Catch: java.lang.Throwable -> L48
            if (r1 == 0) goto L43
            java.lang.String r0 = "pendants"
            com.google.gson.JsonObject r4 = r1.getAsJsonObject(r0)     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L43
            java.util.Set r0 = r4.keySet()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L44
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L48
        L25:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L44
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L48
            com.google.gson.JsonElement r0 = r4.get(r2)     // Catch: java.lang.Throwable -> L48
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L48
            java.lang.Class<com.bytedance.android.shopping.anchorv4.components.PendantsComponentVO> r0 = com.bytedance.android.shopping.anchorv4.components.PendantsComponentVO.class
            java.lang.Object r0 = com.bytedance.android.ec.core.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L48
            r5.put(r2, r0)     // Catch: java.lang.Throwable -> L48
            goto L25
        L43:
            r4 = 0
        L44:
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L48
            goto L5b
        L48:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.anc1.com7.pen14"
            java.lang.String r2 = "pa"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L5b:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            if (r0 == 0) goto L64
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
        L64:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C326370Ck4.LIZ(com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO):java.util.Map");
    }
}
