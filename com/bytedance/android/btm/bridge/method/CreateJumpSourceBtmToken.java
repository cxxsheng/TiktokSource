package com.bytedance.android.btm.bridge.method;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmModelKt;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS205S1100000_29;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.ALambdaS96S1200000_14;

/* loaded from: classes26.dex */
public final class CreateJumpSourceBtmToken extends XCoreBridgeMethod implements StatefulMethod {
    public final String name = "btm.createJumpSourceBtmToken";
    public final XBridgeMethod.Access access = XBridgeMethod.Access.PROTECT;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public void release() {
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public XBridgeMethod.Access getAccess() {
        return this.access;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public String getName() {
        return this.name;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        View viewObtainView;
        String strOptString = XCollectionsKt.optString(xReadableMap, "btm", "");
        XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "bcm", null);
        ALogger.INSTANCE.btmApi("FE_createJumpSourceBtmToken", false, new ALambdaS205S1100000_29(strOptString, xReadableMapOptMap, 0));
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory != null && (viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory)) != null) {
            XReadableMap xReadableMapOptMap2 = XCollectionsKt.optMap(xReadableMap, "options", null);
            if (xReadableMapOptMap2 != null) {
                XCollectionsKt.optBoolean(xReadableMapOptMap2, "cache_btm_token", false);
            }
            String strCreateJumpSourceBtmTokenForJSB = BtmSDK.INSTANCE.createJumpSourceBtmTokenForJSB(BtmModelKt.BtmModel(new ALambdaS96S1200000_14(strOptString, xReadableMapOptMap, viewObtainView, 1)));
            if (strCreateJumpSourceBtmTokenForJSB != null && strCreateJumpSourceBtmTokenForJSB.length() != 0) {
                MethodCallback.INSTANCE.onSuccess(this, callback, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("source_btm_token", strCreateJumpSourceBtmTokenForJSB)));
                return;
            } else {
                MethodCallback.INSTANCE.onFailure(this, callback, "createJumpSourceBtmToken Fail.");
                return;
            }
        }
        IMonitor.DefaultImpls.monitor$default(BtmSDK.INSTANCE.getService().getMonitor(), 2024, strOptString, null, null, false, new ALambdaS82S1000000_31(strOptString, 2), 28, null);
        MethodCallback.INSTANCE.onFailure(this, callback, "Cannot find view");
    }
}
