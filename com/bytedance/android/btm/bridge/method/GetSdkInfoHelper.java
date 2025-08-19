package com.bytedance.android.btm.bridge.method;

import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public final class GetSdkInfoHelper {
    public static final GetSdkInfoHelper INSTANCE = new GetSdkInfoHelper();

    public final void handle(XCoreBridgeMethod xCoreBridgeMethod, XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        ALogger.INSTANCE.btmApi("FE_getBtmSdkInfo", false, new ALambdaS862S0100000_31(xReadableMap, 56));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btm_sdk_version", "2.0.4.i18n-rc.111");
        linkedHashMap.put("btm_sdk_version_int", 2000418161);
        linkedHashMap.put("debug", Boolean.FALSE);
        linkedHashMap.put("region", "cn");
        linkedHashMap.put("os", "Android");
        MethodCallback.INSTANCE.onSuccess(xCoreBridgeMethod, callback, linkedHashMap);
    }
}
