package com.bytedance.android.btm.bridge.method;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.bridge.BtmBridgeProvider;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public final class CreateBtmIdHelper {
    public static final CreateBtmIdHelper INSTANCE = new CreateBtmIdHelper();

    public final void handle(XCoreBridgeMethod xCoreBridgeMethod, XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        ALogger.INSTANCE.btmApi("FE_createBtmId", false, new ALambdaS862S0100000_31(xReadableMap, 54));
        String strCreateBtmId = BtmBridgeProvider.INSTANCE.createBtmId(xReadableMap, xCoreBridgeMethod.getContextProviderFactory(), null);
        if (strCreateBtmId == null || strCreateBtmId.length() == 0) {
            IMonitor.DefaultImpls.monitor$default(BtmSDK.INSTANCE.getService().getMonitor(), 1113, null, null, null, false, 30, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (strCreateBtmId != null) {
            linkedHashMap.put("btm_id", strCreateBtmId);
        }
        MethodCallback.INSTANCE.onSuccess(xCoreBridgeMethod, callback, linkedHashMap);
    }
}
