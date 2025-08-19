package com.bytedance.android.bcm.bridge.method;

import X.InterfaceC2303361Ez5;
import android.view.View;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.method.MethodCallback;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SetBcmParamsMethodV2 extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "setBcmPageParamsV2";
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
        ALogger.INSTANCE.btmApi("FE_SetBcmParamsMethodV2", false, new ALambdaS862S0100000_31(xReadableMap, 51));
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory != null) {
            viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
        } else {
            viewObtainView = null;
        }
        InterfaceC2303361Ez5 interfaceC2303361Ez5 = BcmSDK.LIZ;
        PageFinder pageFinderVia = PageFinder.via(viewObtainView);
        Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(view)");
        if (interfaceC2303361Ez5.setBcmParamsV2(pageFinderVia, xReadableMap.toMap())) {
            MethodCallback.INSTANCE.onSuccess(this, callback, new LinkedHashMap());
        } else {
            MethodCallback.INSTANCE.onFailure(this, callback, "failed");
        }
    }
}
