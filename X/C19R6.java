package X;

/* renamed from: X.19R6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19R6 {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0043 -> B:17:0x0046). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.google.gson.JsonObject r6) {
        /*
            com.ss.android.ugc.aweme.services.IExternalService$Companion r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            Y.AObjectS333S0100000_44 r1 = new Y.AObjectS333S0100000_44
            r0 = 20
            r1.<init>(r6, r0)
            r2.onPostLoaded(r1)
            java.lang.String r0 = "json"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "data"
            com.google.gson.JsonObject r1 = r6.getAsJsonObject(r0)
            r5 = 0
            if (r1 == 0) goto L48
            java.lang.String r0 = "tt_publish_enhancement"
            com.google.gson.JsonPrimitive r1 = r1.getAsJsonPrimitive(r0)     // Catch: java.lang.Exception -> L34
            if (r1 == 0) goto L43
            boolean r0 = r1.isBoolean()     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L2f
            boolean r0 = r1.getAsBoolean()     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L43
            goto L45
        L2f:
            int r0 = r1.getAsInt()     // Catch: java.lang.Exception -> L34
            goto L46
        L34:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sha.avs3"
            java.lang.String r0 = "gasint3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L43:
            r0 = 0
            goto L46
        L45:
            r0 = 1
        L46:
            X.C19R7.LIZ = r0
        L48:
            java.lang.Class<com.ss.android.ugc.aweme.main.service.IGetABTestHelper> r0 = com.ss.android.ugc.aweme.main.service.IGetABTestHelper.class
            java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r5)
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.main.service.IGetABTestHelper r0 = (com.ss.android.ugc.aweme.main.service.IGetABTestHelper) r0
        L52:
            r0.pickAndStoreAbTests(r6)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService r0 = r0.getExperimentService()
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService r0 = r0.getExperimentService()
            r0.LJJZZI()
        L70:
            return
        L71:
            com.ss.android.ugc.aweme.discover.services.GetABTestHelperImpl r0 = new com.ss.android.ugc.aweme.discover.services.GetABTestHelperImpl
            r0.<init>()
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19R6.LIZ(com.google.gson.JsonObject):void");
    }
}
