package com.bytedance.android.btm.bridge.method;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.HybridSchemaHelper;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS13S2300000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class BtmPageRouteMethodHelper {
    public static final BtmPageRouteMethodHelper INSTANCE = new BtmPageRouteMethodHelper();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, android.view.View] */
    public final void handle(XCoreBridgeMethod xCoreBridgeMethod, XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        ALogger.INSTANCE.btmApi("FE_pageRoute", false, new ALambdaS862S0100000_31(xReadableMap, 53));
        String strOptString = XCollectionsKt.optString(xReadableMap, "btm", "");
        String strOptString2 = XCollectionsKt.optString(xReadableMap, "route_type", "");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        if (xCoreBridgeMethod.getContextProviderFactory() != null) {
            HybridContainerContextManager hybridContainerContextManager = HybridContainerContextManager.INSTANCE;
            XContextProviderFactory contextProviderFactory = xCoreBridgeMethod.getContextProviderFactory();
            if (contextProviderFactory == null) {
                Intrinsics.throwNpe();
            }
            objectRef.element = hybridContainerContextManager.obtainView(contextProviderFactory);
        }
        T t2 = objectRef.element;
        View view = (View) t2;
        if (view != null) {
            String strTryGetSourceBtmToken = HybridSchemaHelper.INSTANCE.tryGetSourceBtmToken((View) t2);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            if (btmSDK.getService().registerFEBtmPage(view, strOptString, strTryGetSourceBtmToken, Boolean.valueOf(Intrinsics.areEqual(strOptString2, "back")))) {
                MethodCallback.INSTANCE.onSuccess(xCoreBridgeMethod, callback, new LinkedHashMap());
            } else {
                MethodCallback methodCallback = MethodCallback.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("route btm page failed, route type: ");
                sb.append(strOptString2);
                methodCallback.onFailure(xCoreBridgeMethod, callback, StringBuilderCache.release(sb));
                IMonitor.DefaultImpls.monitor$default(btmSDK.getService().getMonitor(), 2024, null, null, null, false, new ALambdaS13S2300000_31(objectRef, strOptString, strOptString2, xCoreBridgeMethod, callback, 0), 30, null);
            }
            MethodCallback.INSTANCE.onSuccess(xCoreBridgeMethod, callback, new LinkedHashMap());
            return;
        }
        MethodCallback.INSTANCE.onFailure(xCoreBridgeMethod, callback, "view is null");
    }
}
