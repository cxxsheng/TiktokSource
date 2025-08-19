package com.bytedance.android.btm.bridge.method;

import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MethodCallback {
    public static final MethodCallback INSTANCE = new MethodCallback();

    public final void onFailure(XCoreBridgeMethod xCoreBridgeMethod, XBridgeMethod.Callback callback, String str) {
        XCoreBridgeMethod.onFailure$default(xCoreBridgeMethod, callback, 0, str, null, 8, null);
    }

    public final void onSuccess(XCoreBridgeMethod xCoreBridgeMethod, XBridgeMethod.Callback callback, Map<String, Object> map) {
        Map<String, Object> map2;
        String containerType = HybridContainerContextManager.INSTANCE.getContainerType(xCoreBridgeMethod.getContextProviderFactory());
        if (!Intrinsics.areEqual(containerType, "live") && !Intrinsics.areEqual(containerType, "anniex_live")) {
            map2 = map;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("data", map);
            map2 = linkedHashMap;
        }
        XCoreBridgeMethod.onSuccess$default(xCoreBridgeMethod, callback, map2, null, 4, null);
    }
}
