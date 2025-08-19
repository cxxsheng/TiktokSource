package X;

/* renamed from: X.15WS, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15WS {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(int r6, android.content.Context r7) {
        /*
            r5 = 0
            if (r7 == 0) goto L4
            goto L6
        L4:
            r2 = r5
            goto L10
        L6:
            android.content.res.Resources r0 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginResources(r7)     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L4
            java.lang.String r2 = r0.getString(r6)     // Catch: java.lang.Throwable -> L14
        L10:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L14
            goto L27
        L14:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.liv.ut.ECLiveResourceUtils"
            java.lang.String r2 = "safeGetResourceText"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L27:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 == 0) goto L3a
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "ECLiveResourceUtils"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r1.tag(r0)
            java.lang.String r0 = "safeGetResourceText error!!!"
            r1.i(r0)
        L3a:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 != 0) goto L41
            r5 = r2
        L41:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15WS.LIZ(int, android.content.Context):java.lang.String");
    }
}
