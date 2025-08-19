package com.bytedance.android.ecom.bcm.track.bridge.method;

import android.view.View;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.method.MethodCallback;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AppendEntranceInfoMethod extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "appendEntranceInfo";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        JSONObject jSONObject;
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmApi("FE_appendEntranceInfo", false, new ALambdaS862S0100000_31(xReadableMap, 59));
        String string = xReadableMap.getString("entrance_info");
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory != null) {
            View viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
            try {
                if (viewObtainView != null) {
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.br.met.app40", "h", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    JSONObject jSONObjectAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo(PageFinder.via(viewObtainView), jSONObject);
                    MethodCallback methodCallback = MethodCallback.INSTANCE;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("entrance_info", String.valueOf(jSONObjectAppendEntranceInfo));
                    methodCallback.onSuccess(this, callback, linkedHashMap);
                    return;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.eco.bc.tr.br.met.app40", "h", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.INSTANCE.btmApi("FE_appendEntranceInfo", false, new ALambdaS835S0100000_4(e2, 28));
                MethodCallback methodCallback2 = MethodCallback.INSTANCE;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("entrance_info", string);
                methodCallback2.onSuccess(this, callback, linkedHashMap2);
                return;
            }
        }
        aLogger.btmApi("FE_appendEntranceInfo", false, AFLambdaS329S0000000_31.get$arr$(64));
        MethodCallback methodCallback3 = MethodCallback.INSTANCE;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("entrance_info", string);
        methodCallback3.onSuccess(this, callback, linkedHashMap3);
    }
}
