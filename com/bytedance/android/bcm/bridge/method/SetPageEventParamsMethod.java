package com.bytedance.android.bcm.bridge.method;

import X.InterfaceC2303361Ez5;
import android.view.View;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.method.MethodCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SetPageEventParamsMethod extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "btm.setBTMPageShowEventParams";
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
        ALogger.INSTANCE.btmApi("FE_setBTMPageShowEventParams", false, new ALambdaS862S0100000_31(xReadableMap, 52));
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory != null) {
            viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
        } else {
            viewObtainView = null;
        }
        try {
            XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "params", null);
            if (xReadableMapOptMap != null) {
                InterfaceC2303361Ez5 interfaceC2303361Ez5 = BcmSDK.LIZ;
                PageFinder pageFinderVia = PageFinder.via(viewObtainView);
                Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(view)");
                interfaceC2303361Ez5.setPageEventParams(pageFinderVia, xReadableMapOptMap.toMap());
            }
            MethodCallback.INSTANCE.onSuccess(this, callback, new LinkedHashMap());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bc.br.met.SetPageEventParamsMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
            MethodCallback.INSTANCE.onFailure(this, callback, "failed");
        }
    }
}
