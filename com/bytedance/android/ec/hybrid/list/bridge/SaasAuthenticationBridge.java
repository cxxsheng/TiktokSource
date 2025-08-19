package com.bytedance.android.ec.hybrid.list.bridge;

import android.app.Activity;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS96S1200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SaasAuthenticationBridge implements IDLXBridgeMethod, StatefulMethod {
    public final String a = "ec.saas.authentication";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.PUBLIC;
    public final IDLXBridgeMethod.Compatibility c = IDLXBridgeMethod.Compatibility.Compatible;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Compatibility getCompatibility() {
        return this.c;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }

    public static void LIZIZ(IDLXBridgeMethod.Callback callback, int i) {
        String accessToken;
        IHybridHostUserService iHybridHostUserService;
        String currentUserId;
        IHybridHostUserService iHybridHostUserService2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", 1);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("status", Integer.valueOf(i));
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
        String str = "";
        if (iHybridHostServiceObtainECHostService == null || (iHybridHostUserService2 = iHybridHostServiceObtainECHostService.getIHybridHostUserService()) == null || (accessToken = iHybridHostUserService2.getAccessToken()) == null) {
            accessToken = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bearer ");
        sb.append(accessToken);
        pairArr[1] = TuplesKt.to("authorization", StringBuilderCache.release(sb));
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 != null && (iHybridHostUserService = iHybridHostServiceObtainECHostService2.getIHybridHostUserService()) != null && (currentUserId = iHybridHostUserService.getCurrentUserId()) != null) {
            str = currentUserId;
        }
        pairArr[2] = TuplesKt.to("openId", str);
        linkedHashMap.put("data", MapsKt__MapsKt.mapOf(pairArr));
        callback.invoke(linkedHashMap);
    }

    public final void LIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        String str;
        IHybridHostService iHybridHostServiceObtainECHostService;
        IHybridHostUserService iHybridHostUserService;
        IHybridHostUserService iHybridHostUserService2;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("source");
        String accessToken = null;
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 != null && (iHybridHostUserService2 = iHybridHostServiceObtainECHostService2.getIHybridHostUserService()) != null) {
            accessToken = iHybridHostUserService2.getAccessToken();
        }
        if (loaderUtils.isNotNullOrEmpty(accessToken)) {
            LIZIZ(callback, 0);
            return;
        }
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity != null && (iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService()) != null && (iHybridHostUserService = iHybridHostServiceObtainECHostService.getIHybridHostUserService()) != null) {
            iHybridHostUserService.LJ(ownerActivity, str, "", null, new ALambdaS143S1200000_14(this, callback, str, 4), new ALambdaS96S1200000_14(this, callback, str, 6));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
        /*
            r10 = this;
            java.lang.String r7 = ""
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r8 = r0.getMethodName()
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r1 = r0.LIZLLL()
            r0 = 0
            r2.setCurrentJsbUrl(r8, r1, r0)
            com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            boolean r0 = r5.enableJsbHook()
            if (r0 != 0) goto L28
            r10.LIZ(r11, r12, r13)
        L27:
            return
        L28:
            java.lang.Class<com.bytedance.android.ec.hybrid.list.bridge.SaasAuthenticationBridge> r0 = com.bytedance.android.ec.hybrid.list.bridge.SaasAuthenticationBridge.class
            java.lang.String r6 = r0.getName()
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L46
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
            java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
            if (r9 != 0) goto L43
            r9 = r7
        L43:
            java.lang.String r7 = "webview"
            goto L6f
        L46:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
            if (r1 != r0) goto L5e
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
            java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
            if (r9 != 0) goto L5b
            r9 = r7
        L5b:
            java.lang.String r7 = "lynx"
            goto L6f
        L5e:
            r1 = r7
            goto L71
        L60:
            r4 = move-exception
            r9 = r7
            goto L64
        L63:
            r4 = move-exception
        L64:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.hy.lis.br.SaasAuthenticationBridge"
            java.lang.String r0 = "com_bytedance_android_ec_hybrid_list_bridge_SaasAuthenticationBridge_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6f:
            r1 = r7
            r7 = r9
        L71:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L7a
            r5.collectJSBInfo(r7, r1, r8, r6)
        L7a:
            r10.LIZ(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L27
            r5.removeJSBInfo()
            return
        L87:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L91
            r5.removeJSBInfo()
        L91:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.bridge.SaasAuthenticationBridge.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }
}
