package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pB6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1505770pB6 implements IDLXBridgeMethod {
    public final InterfaceC1505790pB8 a;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Compatibility getCompatibility() {
        return IDLXBridgeMethod.Compatibility.Compatible;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.a.getName();
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        InterfaceC1505790pB8 interfaceC1505790pB8 = this.a;
        if (interfaceC1505790pB8 instanceof AbstractC1429360nBr) {
            return ((AbstractC1429360nBr) interfaceC1505790pB8).canRunInBackground();
        }
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        IDLXBridgeMethod.Access accessLIZ = C1505710pB0.LIZ(this.a.getAccess());
        if (accessLIZ == null) {
            return IDLXBridgeMethod.DefaultImpls.getAccess(this);
        }
        return accessLIZ;
    }

    public C1505770pB6(InterfaceC1505790pB8 method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.a = method;
    }

    public final void LIZ(final IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, final IDLXBridgeMethod.Callback callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            InterfaceC1505790pB8 interfaceC1505790pB8 = this.a;
            ConvertUtils.INSTANCE.getClass();
            interfaceC1505790pB8.handle(ConvertUtils.LIZJ(0, params), new InterfaceC1429290nBk() { // from class: X.0pBG
                @Override // X.InterfaceC1429290nBk
                public final void LIZ(JSONObject jSONObject) throws JSONException {
                    boolean z;
                    if (jSONObject != null) {
                        IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                        IDLXBridgeMethod.Callback callback2 = callback;
                        if (IConditionCallKt.enableAnnieXIgnoreJSB2Failure()) {
                            BaseBridgeCall<?> bridgeCall = iBDXBridgeContext.getBridgeCall();
                            if (jSONObject.remove("ignoreJSB2Error") != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bridgeCall.LJJIJ = z;
                        }
                        if (iBDXBridgeContext.getPlatformType() == PlatformType.LYNX) {
                            Object objRemove = jSONObject.remove("code");
                            jSONObject.remove("__data");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("data", jSONObject);
                            jSONObject2.put("__msg_type", "callback");
                            String strOptString = jSONObject.optString("__callback_id", "0");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "_value.optString(\"__callback_id\", \"0\")");
                            jSONObject2.put("eventId", Long.parseLong(strOptString));
                            jSONObject2.put("__callback_id", "0");
                            jSONObject2.put("code", objRemove);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("__jsb2__data__", jSONObject2);
                            callback2.invoke(linkedHashMap);
                            return;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("__jsb2__data__", jSONObject);
                        callback2.invoke(linkedHashMap2);
                        return;
                    }
                    IDLXBridgeMethod.Callback callback3 = callback;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.put("__jsb2__data__", new JSONObject());
                    callback3.invoke(linkedHashMap3);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ba.br.sta68", "com_bytedance_ies_bullet_base_bridge_StateBridge2XBridge3__realHandle$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085 A[DONT_GENERATE] */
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
            java.lang.Class r0 = r10.getClass()
            java.lang.String r6 = r0.getName()
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L48
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L62
            java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L62
            if (r9 != 0) goto L45
            r9 = r7
        L45:
            java.lang.String r7 = "webview"
            goto L71
        L48:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L62
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L62
            if (r1 != r0) goto L60
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L62
            java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L62
            if (r9 != 0) goto L5d
            r9 = r7
        L5d:
            java.lang.String r7 = "lynx"
            goto L71
        L60:
            r1 = r7
            goto L73
        L62:
            r4 = move-exception
            r9 = r7
            goto L66
        L65:
            r4 = move-exception
        L66:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.bul.ba.br.sta68"
            java.lang.String r0 = "com_bytedance_ies_bullet_base_bridge_StateBridge2XBridge3_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L71:
            r1 = r7
            r7 = r9
        L73:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L7c
            r5.collectJSBInfo(r7, r1, r8, r6)
        L7c:
            r10.LIZ(r11, r12, r13)     // Catch: java.lang.Throwable -> L89
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L27
            r5.removeJSBInfo()
            return
        L89:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L93
            r5.removeJSBInfo()
        L93:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1505770pB6.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }
}
