package com.bytedance.android.ec.hybrid.card.bridge;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class AppendEntranceInfoBridge implements IDLXBridgeMethod, StatefulMethod {
    public final Function0<View> a;
    public final String b;
    public final IDLXBridgeMethod.Access c;
    public final IDLXBridgeMethod.Compatibility d;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Compatibility getCompatibility() {
        return this.d;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppendEntranceInfoBridge(Function0<? extends View> obtainViewHandler) {
        Intrinsics.checkNotNullParameter(obtainViewHandler, "obtainViewHandler");
        this.a = obtainViewHandler;
        this.b = "appendEntranceInfo";
        this.c = IDLXBridgeMethod.Access.PUBLIC;
        this.d = IDLXBridgeMethod.Compatibility.Compatible;
    }

    public final void LIZ(IBDXBridgeContext bridgeContext, final Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        String string;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("entrance_info");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        ALogger.INSTANCE.btmApi("FE_appendEntranceInfo", false, new Function0<Object>() { // from class: com.bytedance.android.ec.hybrid.card.bridge.AppendEntranceInfoBridge.realHandle.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return params.toString();
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            try {
                jSONObject = new JSONObject(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.car.br.app53", "com_bytedance_android_ec_hybrid_card_bridge_AppendEntranceInfoBridge__realHandle$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            JSONObject jSONObjectAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo(PageFinder.via(this.a.invoke()), jSONObject);
            if (jSONObjectAppendEntranceInfo != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAppendEntranceInfo);
            }
            linkedHashMap.put("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.car.br.app53", "com_bytedance_android_ec_hybrid_card_bridge_AppendEntranceInfoBridge__realHandle$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.INSTANCE.btmApi("FE_appendEntranceInfo", false, new ALambdaS835S0100000_4(e2, 19));
            linkedHashMap.put("entrance_info", string);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("code", 1);
        linkedHashMap2.put("data", linkedHashMap);
        callback.invoke(linkedHashMap2);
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
            java.lang.Class<com.bytedance.android.ec.hybrid.card.bridge.AppendEntranceInfoBridge> r0 = com.bytedance.android.ec.hybrid.card.bridge.AppendEntranceInfoBridge.class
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
            java.lang.String r1 = "c.b.a.e.hy.car.br.app53"
            java.lang.String r0 = "com_bytedance_android_ec_hybrid_card_bridge_AppendEntranceInfoBridge_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.card.bridge.AppendEntranceInfoBridge.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }
}
