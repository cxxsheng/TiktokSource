package com.bytedance.android.btm.bridge.method;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IBtmService;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.HybridSchemaHelper;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class RegisterBtmPageBridgeHelper {
    public static final RegisterBtmPageBridgeHelper INSTANCE = new RegisterBtmPageBridgeHelper();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, android.view.View] */
    public final void handle(XCoreBridgeMethod xCoreBridgeMethod, XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        ALogger.INSTANCE.btmApi("FE_registerBtmPage", false, new ALambdaS862S0100000_31(xReadableMap, 57));
        String strOptString = XCollectionsKt.optString(xReadableMap, "btm", "");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        XContextProviderFactory contextProviderFactory = xCoreBridgeMethod.getContextProviderFactory();
        if (contextProviderFactory != null) {
            objectRef.element = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
        }
        if (strOptString.length() == 0) {
            BtmSDK.INSTANCE.getService().monitorRegisterPageBtmEmpty(true, null, HybridContainerContextManager.INSTANCE.getPageUrl(xCoreBridgeMethod.getContextProviderFactory()));
        }
        T t2 = objectRef.element;
        if (t2 != 0) {
            String strTryGetSourceBtmToken = HybridSchemaHelper.INSTANCE.tryGetSourceBtmToken((View) t2);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            IBtmService service = btmSDK.getService();
            View view = (View) objectRef.element;
            if (view == null) {
                Intrinsics.throwNpe();
            }
            if (service.registerBtmPage(view, strOptString, strTryGetSourceBtmToken)) {
                MethodCallback.INSTANCE.onSuccess(xCoreBridgeMethod, callback, new LinkedHashMap());
                return;
            } else {
                MethodCallback.INSTANCE.onFailure(xCoreBridgeMethod, callback, "register btm page failed");
                IMonitor.DefaultImpls.monitor$default(btmSDK.getService().getMonitor(), 2024, null, null, null, false, new ALambdaS113S1200000_31(strOptString, xCoreBridgeMethod, objectRef, 2), 30, null);
                return;
            }
        }
        MethodCallback.INSTANCE.onFailure(xCoreBridgeMethod, callback, "Hybrid view is null");
        IMonitor.DefaultImpls.monitor$default(BtmSDK.INSTANCE.getService().getMonitor(), 2025, "registerBtmPage", null, null, false, new ALambdaS156S1100000_31(strOptString, xCoreBridgeMethod, 2), 28, null);
    }
}
