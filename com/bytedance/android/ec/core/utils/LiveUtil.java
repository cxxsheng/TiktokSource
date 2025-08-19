package com.bytedance.android.ec.core.utils;

/* loaded from: classes53.dex */
public final class LiveUtil {
    public static final LiveUtil INSTANCE = new LiveUtil();
    public static boolean ispluginInstalled;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isLivePluginInstalled() {
        /*
            r5 = this;
            boolean r0 = com.bytedance.android.ec.core.utils.LiveUtil.ispluginInstalled
            r2 = 1
            if (r0 != 0) goto L27
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE     // Catch: java.lang.Exception -> L18
            java.lang.Class<com.bytedance.android.ec.adapter.api.IAdapterService> r0 = com.bytedance.android.ec.adapter.api.IAdapterService.class
            java.lang.Object r0 = r1.getService(r0)     // Catch: java.lang.Exception -> L18
            com.bytedance.android.ec.adapter.api.IAdapterService r0 = (com.bytedance.android.ec.adapter.api.IAdapterService) r0     // Catch: java.lang.Exception -> L18
            if (r0 == 0) goto L24
            boolean r0 = r0.isLiveServiceReady()     // Catch: java.lang.Exception -> L18
            if (r0 != r2) goto L24
            goto L25
        L18:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.ut.liv501"
            java.lang.String r0 = "isLivePluginInstalled"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L24:
            r2 = 0
        L25:
            com.bytedance.android.ec.core.utils.LiveUtil.ispluginInstalled = r2
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.utils.LiveUtil.isLivePluginInstalled():boolean");
    }
}
