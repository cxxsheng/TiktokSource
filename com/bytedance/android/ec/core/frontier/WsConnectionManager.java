package com.bytedance.android.ec.core.frontier;

import X.C2248371Csa;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.MsgSendListener;
import com.bytedance.common.wschannel.WsChannel;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes44.dex */
public final class WsConnectionManager {
    public static volatile WsChannel LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static final WsConnectionManager INSTANCE = new WsConnectionManager();
    public static final Map<SceneInfo, Set<OnECMessageReceiveListener>> LIZLLL = new HashMap();

    public static void LIZIZ(SceneInfo sceneInfo) {
        Gson gson = GsonHelper.get();
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        String json = GsonProtectorUtils.toJson(gson, new C2248371Csa(eCAppInfoService.getAppId(), eCAppInfoService.getAppVersion(), "android", null, "json", sceneInfo.LIZ, sceneInfo.LIZIZ, Integer.valueOf(SceneAction.SceneActionEnter.getNum()), null));
        json.toString();
        byte[] bytes = json.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        WsChannel wsChannel = LIZ;
        if (wsChannel != null) {
            WsChannelMsg.Builder builder = new WsChannelMsg.Builder(1060);
            builder.setLogId(bytes.hashCode());
            builder.setMethod(1);
            builder.setService(20177);
            builder.setPayloadType("json");
            builder.setPayload(bytes);
            wsChannel.sendMsg(builder.build(), new MsgSendListener() { // from class: X.155a
                @Override // com.bytedance.common.wschannel.MsgSendListener
                public final void onSendResult(WsChannelMsg wsChannelMsg, boolean z) {
                    byte[] payload;
                    if (wsChannelMsg != null && (payload = wsChannelMsg.getPayload()) != null) {
                        new String(payload, Charsets.UTF_8);
                    }
                }
            });
        }
    }

    public final void register(SceneInfo sceneInfo, OnECMessageReceiveListener receiver) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        HashMap map = (HashMap) LIZLLL;
        Set set = (Set) map.get(sceneInfo);
        if (set != null) {
            set.add(receiver);
        } else {
            map.put(sceneInfo, SetsKt__SetsKt.mutableSetOf(receiver));
        }
        if (!LIZJ) {
            try {
                LIZ(ECAppInfoService.INSTANCE.getApplicationContext(), sceneInfo, new ALambdaS879S0100000_48(sceneInfo, 4));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.fro.wsc3", "reg", "java/lang/Exception", ProfileManager.VERSION);
                ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                return;
            }
        }
        LIZIZ(sceneInfo);
    }

    public final void unregister(SceneInfo sceneInfo, OnECMessageReceiveListener receiver) {
        Boolean boolValueOf;
        Set set;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Map<SceneInfo, Set<OnECMessageReceiveListener>> map = LIZLLL;
        Set set2 = (Set) ((HashMap) map).get(sceneInfo);
        if (set2 != null) {
            boolValueOf = Boolean.valueOf(set2.remove(receiver));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (set = (Set) ((HashMap) map).get(sceneInfo)) != null && set.isEmpty()) {
            Gson gson = GsonHelper.get();
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            String json = GsonProtectorUtils.toJson(gson, new C2248371Csa(eCAppInfoService.getAppId(), eCAppInfoService.getAppVersion(), "android", null, "json", sceneInfo.LIZ, sceneInfo.LIZIZ, Integer.valueOf(SceneAction.SceneActionLeave.getNum()), null));
            json.toString();
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            WsChannel wsChannel = LIZ;
            if (wsChannel != null) {
                WsChannelMsg.Builder builder = new WsChannelMsg.Builder(1060);
                builder.setLogId(bytes.hashCode());
                builder.setMethod(1);
                builder.setService(20177);
                builder.setPayloadType("json");
                builder.setPayload(bytes);
                wsChannel.sendMsg(builder.build(), new MsgSendListener() { // from class: X.155c
                    @Override // com.bytedance.common.wschannel.MsgSendListener
                    public final void onSendResult(WsChannelMsg wsChannelMsg, boolean z) {
                        byte[] payload;
                        if (wsChannelMsg != null && (payload = wsChannelMsg.getPayload()) != null) {
                            new String(payload, Charsets.UTF_8);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a A[PHI: r0
      0x009a: PHI (r0v17 java.lang.Object) = (r0v10 java.lang.Object), (r0v19 java.lang.Object) binds: [B:49:0x00cb, B:36:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final android.content.Context r4, final com.bytedance.android.ec.core.frontier.SceneInfo r5, final kotlin.jvm.functions.Function0 r6) {
        /*
            if (r4 == 0) goto L4f
            boolean r0 = com.bytedance.android.ec.core.frontier.WsConnectionManager.LIZIZ
            if (r0 != 0) goto L4f
            r3 = 1
            com.bytedance.android.ec.core.frontier.WsConnectionManager.LIZIZ = r3
            com.bytedance.android.ec.core.frontier.WsConnectionManager$connect$action$1 r2 = new com.bytedance.android.ec.core.frontier.WsConnectionManager$connect$action$1
            r2.<init>()
            r0 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            java.lang.String r4 = "ec_store_async_launch_enable"
            if (r0 == 0) goto L82
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L50
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r0.getRawValue(r4)
            if (r0 == 0) goto L50
        L33:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r4, r0, r5)
        L37:
            java.lang.Number r5 = (java.lang.Number) r5
            int r0 = r5.intValue()
            if (r0 != r3) goto Lcf
            io.reactivex.Completable r0 = io.reactivex.Completable.fromAction(r2)
            io.reactivex.disposables.Disposable r1 = r0.subscribe()
            java.lang.String r0 = "subscribe(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.ec.core.async.DisposableScopeKt.globalScope(r1)
        L4f:
            return
        L50:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L6e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L68
            java.lang.Object r0 = r0.getValue(r4, r5, r3)
            if (r0 != 0) goto L69
        L68:
            r0 = r5
        L69:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r4, r0, r5)
            goto L33
        L6e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getValue(r4, r5, r3)
            if (r0 != 0) goto L33
        L80:
            r0 = r5
            goto L33
        L82:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L9c
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r0.getRawValue(r4)
            if (r0 == 0) goto L9c
        L9a:
            r5 = r0
            goto L37
        L9c:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto Lbb
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r0.getValue(r4, r5, r3)
            if (r0 != 0) goto Lb5
        Lb4:
            r0 = r5
        Lb5:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r4, r0, r5)
            goto L37
        Lbb:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L37
            java.lang.Object r0 = r0.getValue(r4, r5, r3)
            if (r0 != 0) goto L9a
            goto L37
        Lcf:
            r2.run()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.frontier.WsConnectionManager.LIZ(android.content.Context, com.bytedance.android.ec.core.frontier.SceneInfo, kotlin.jvm.functions.Function0):void");
    }
}
