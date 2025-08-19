package com.bytedance.android.live.impl.service;

import X.C08EE;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.InterfaceC911040Zhr;
import com.bytedance.android.livehostapi.platform.IHostAction;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS36S2000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePortraitCenterService implements InterfaceC911040Zhr {
    public static final LivePortraitCenterService LIZ = new LivePortraitCenterService();
    public static long LIZIZ;
    public static ConcurrentHashMap<String, String> LIZJ;

    static {
        new ArrayList();
        new ConcurrentHashMap();
    }

    public static void LIZIZ() {
        IHostAction iHostActionAction;
        boolean z = C08EE.LIZ;
        C08EE.LIZLLL("LFM-LivePortraitCenter", AFLambdaS320S0000000_22.get$arr$(367));
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ != null && (iHostActionAction = c1486130ofQ.action()) != null) {
            iHostActionAction.portraitCenterServiceSetup();
        }
    }

    @Override // X.InterfaceC911040Zhr
    public final String getPortrait(String name) {
        String portrait;
        IHostAction iHostActionAction;
        Intrinsics.checkNotNullParameter(name, "name");
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ != null && (iHostActionAction = c1486130ofQ.action()) != null) {
            portrait = iHostActionAction.getPortrait(name);
        } else {
            portrait = null;
        }
        boolean z = C08EE.LIZ;
        C08EE.LIZ("LFM-LivePortraitCenter", new ALambdaS36S2000000_4(name, portrait, 2));
        return portrait;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    @Override // X.InterfaceC911040Zhr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> LIZ(int r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG r2 = com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG.INSTANCE     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L9c
            com.bytedance.android.live.feature.config.LiveFeatureConfig r0 = (com.bytedance.android.live.feature.config.LiveFeatureConfig) r0     // Catch: java.lang.Throwable -> L9c
            java.util.List r1 = r0.getPortraitCenterGetTypeList()     // Catch: java.lang.Throwable -> L9c
            if (r1 == 0) goto L1b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L9c
            boolean r1 = r1.contains(r0)     // Catch: java.lang.Throwable -> L9c
            r0 = 1
            if (r1 != r0) goto L1b
            goto L1c
        L1b:
            r0 = 0
        L1c:
            r3 = 0
            if (r0 != 0) goto L21
            monitor-exit(r6)
            return r3
        L21:
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9c
            long r0 = com.bytedance.android.live.impl.service.LivePortraitCenterService.LIZIZ     // Catch: java.lang.Throwable -> L9c
            long r4 = r4 - r0
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L9c
            com.bytedance.android.live.feature.config.LiveFeatureConfig r0 = (com.bytedance.android.live.feature.config.LiveFeatureConfig) r0     // Catch: java.lang.Throwable -> L9c
            long r1 = r0.getPortraitCenterUpdateInterval()     // Catch: java.lang.Throwable -> L9c
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L98
            X.0ofQ r0 = X.C1606010rmm.LIZIZ     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto L44
            com.bytedance.android.livehostapi.platform.IHostAction r0 = r0.action()     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto L44
            java.util.concurrent.ConcurrentHashMap r3 = r0.getPortraits()     // Catch: java.lang.Throwable -> L9c
        L44:
            if (r3 == 0) goto L88
            org.json.JSONObject r5 = com.bytedance.android.live.impl.utils.json.JsonHelper.LIZLLL(r3)     // Catch: java.lang.Throwable -> L9c
            com.bytedance.android.live.impl.service.FeatureManager r2 = com.bytedance.android.live.impl.service.FeatureManager.LIZ     // Catch: java.lang.Throwable -> L9c
            java.lang.String r1 = "solaria_features"
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9c
            r0.<init>()     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r4 = r2.getFeature(r1, r0)     // Catch: java.lang.Throwable -> L9c
            org.json.JSONObject r4 = (org.json.JSONObject) r4     // Catch: java.lang.Throwable -> L9c
            java.util.Iterator r2 = r5.keys()     // Catch: java.lang.Throwable -> L9c
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L9c
        L62:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto L76
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L9c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L9c
            java.lang.String r0 = r5.optString(r1)     // Catch: java.lang.Throwable -> L9c
            r4.putOpt(r1, r0)     // Catch: java.lang.Throwable -> L9c
            goto L62
        L76:
            com.bytedance.android.live.impl.service.FeatureManager r2 = com.bytedance.android.live.impl.service.FeatureManager.LIZ     // Catch: java.lang.Throwable -> L9c
            java.lang.String r1 = "solaria_features"
            com.bytedance.android.live.feature.api.FeatureType r0 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC     // Catch: java.lang.Throwable -> L9c
            boolean r0 = r2.LJIILL(r1, r4, r0)     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto L88
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9c
            com.bytedance.android.live.impl.service.LivePortraitCenterService.LIZIZ = r0     // Catch: java.lang.Throwable -> L9c
        L88:
            boolean r0 = X.C08EE.LIZ     // Catch: java.lang.Throwable -> L9c
            java.lang.String r1 = "LFM-LivePortraitCenter"
            com.bytedance.android.live.impl.service.LivePortraitCenterService$getPortraits$2 r0 = new com.bytedance.android.live.impl.service.LivePortraitCenterService$getPortraits$2     // Catch: java.lang.Throwable -> L9c
            r0.<init>()     // Catch: java.lang.Throwable -> L9c
            X.C08EE.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L9c
            com.bytedance.android.live.impl.service.LivePortraitCenterService.LIZJ = r3     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r6)
            return r3
        L98:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = com.bytedance.android.live.impl.service.LivePortraitCenterService.LIZJ     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r6)
            return r0
        L9c:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.service.LivePortraitCenterService.LIZ(int):java.util.concurrent.ConcurrentHashMap");
    }
}
