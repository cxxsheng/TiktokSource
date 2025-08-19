package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1505690pAy implements IDLXBridgeMethod {
    public final com.bytedance.ies.xbridge.IDLXBridgeMethod a;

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
        com.bytedance.ies.xbridge.IDLXBridgeMethod iDLXBridgeMethod = this.a;
        if (iDLXBridgeMethod instanceof XCoreIDLBridgeMethod) {
            return ((XCoreIDLBridgeMethod) iDLXBridgeMethod).canRunInBackground();
        }
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        IDLXBridgeMethod.Access access;
        IDLXBridgeMethod.Access privilege = this.a.getAccess();
        Intrinsics.checkNotNullParameter(privilege, "privilege");
        int i = C1504750p9S.LIZJ[privilege.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        access = IDLXBridgeMethod.Access.SECURE;
                    }
                    return IDLXBridgeMethod.DefaultImpls.getAccess(this);
                }
                access = IDLXBridgeMethod.Access.PROTECT;
            } else {
                access = IDLXBridgeMethod.Access.PRIVATE;
            }
        } else {
            access = IDLXBridgeMethod.Access.PUBLIC;
        }
        if (access != null) {
            return access;
        }
        return IDLXBridgeMethod.DefaultImpls.getAccess(this);
    }

    public C1505690pAy(com.bytedance.ies.xbridge.IDLXBridgeMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.a = method;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, final IDLXBridgeMethod.Callback callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map<String, ? extends Object> mapTransformPlatformDataToMap = new WebPlatformDataProcessor().transformPlatformDataToMap(new JSONObject(params), this.a.getClass());
        if (mapTransformPlatformDataToMap == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", 0);
            linkedHashMap.put("msg", "XBridge2 IDL 数据转换失败");
            callback.invoke(linkedHashMap);
            return;
        }
        this.a.realHandle(mapTransformPlatformDataToMap, new IDLXBridgeMethod.Callback() { // from class: X.0p9Z
            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.Callback
            public final void invoke(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                callback.invoke(data);
            }
        }, C1505710pB0.LIZIZ(bridgeContext));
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
            java.lang.String r1 = "c.b.ie.bul.ba.br.XBridge2ToXBridge3"
            java.lang.String r0 = "com_bytedance_ies_bullet_base_bridge_XBridge2ToXBridge3_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1505690pAy.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }
}
