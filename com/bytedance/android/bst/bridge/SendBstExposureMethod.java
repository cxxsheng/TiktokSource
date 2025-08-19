package com.bytedance.android.bst.bridge;

import X.C0O36;
import android.view.View;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.google.gson.Gson;
import kotlin.jvm.internal.ALambdaS641S0200000_31;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SendBstExposureMethod extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "sendBstExposureMethod";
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
        View viewObtainView;
        try {
            JSONObject jSONObject = new JSONObject(new Gson().toJson(XCollectionsKt.toObjectMap(xReadableMap)));
            ExtKt.LIZJ("SendBstExposureMethod", new ALambdaS856S0100000_25(jSONObject, 4));
            XContextProviderFactory contextProviderFactory = getContextProviderFactory();
            if (contextProviderFactory != null) {
                viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
            } else {
                viewObtainView = null;
            }
            C0O36.LIZ(jSONObject, viewObtainView, new ALambdaS641S0200000_31(this, callback, 0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bst.br.sen53", "h", "java/lang/Exception", ProfileManager.VERSION);
            ExtKt.bstLog("SendBstExposureMethod", ExtKt.LIZLLL(e));
        }
    }
}
