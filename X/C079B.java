package X;

/* renamed from: X.079B, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C079B {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.ies.sdk.widgets.DataCenter r7, java.lang.String r8, java.lang.String r9, java.util.HashMap r10) {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r4.putAll(r10)
            java.lang.String r6 = "1"
            r5 = 0
            if (r7 == 0) goto L2b
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.middlewareRoom(r7)
            java.lang.String r1 = r0.getAnchorId()
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r1)
            boolean r0 = X.C079C.LIZ(r7, r5)
            if (r0 == 0) goto L2e
            r1 = r6
        L26:
            java.lang.String r0 = "is_anchor"
            r4.put(r0, r1)
        L2b:
            if (r9 == 0) goto L31
            goto L33
        L2e:
            java.lang.String r1 = "0"
            goto L26
        L31:
            r0 = 0
            goto L41
        L33:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L45
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L45
            java.util.Map r0 = com.bytedance.android.live.core.utils.JsonUtil.jsonObjectToMap(r0)     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L31
            r4.putAll(r0)     // Catch: java.lang.Throwable -> L45
        L41:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L45
            goto L56
        L45:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.b.a.l.r.inc8.uti.roo34"
            java.lang.String r0 = "l"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r6)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
        L56:
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r1.sendLog(r8, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C079B.LIZ(com.bytedance.ies.sdk.widgets.DataCenter, java.lang.String, java.lang.String, java.util.HashMap):void");
    }
}
