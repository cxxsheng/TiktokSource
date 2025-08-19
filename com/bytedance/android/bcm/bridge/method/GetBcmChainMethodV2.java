package com.bytedance.android.bcm.bridge.method;

import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmModelKt;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.method.MethodCallback;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS96S1200000_14;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GetBcmChainMethodV2 extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "getBcmChainV2";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, android.view.View] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        JSONObject json;
        ALogger.INSTANCE.btmApi("FE_GetBcmChainV2", false, new ALambdaS862S0100000_31(xReadableMap, 50));
        int i = xReadableMap.getInt("chain_length");
        boolean z = xReadableMap.getBoolean("is_domain_standard");
        String string = xReadableMap.getString("btm");
        XReadableMap map = xReadableMap.getMap("bcm");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory != null) {
            objectRef.element = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
        }
        if (objectRef.element == 0) {
            IMonitor.DefaultImpls.monitor$default(BtmSDK.INSTANCE.getService().getMonitor(), 2025, null, null, null, false, AFLambdaS389S0000000_31.get$arr$(10), 30, null);
        } else {
            BcmRawChain bcmChainByBtmModel = BcmSDK.LIZ.getBcmChainByBtmModel(BtmModelKt.BtmModel(new ALambdaS96S1200000_14(objectRef, string, map, 0)), CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance"), i, z);
            if (bcmChainByBtmModel != null && (json = bcmChainByBtmModel.toJSON()) != null) {
                MethodCallback methodCallback = MethodCallback.INSTANCE;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(MiPushMessage.KEY_CONTENT, json);
                methodCallback.onSuccess(this, callback, linkedHashMap);
                return;
            }
        }
        MethodCallback.INSTANCE.onFailure(this, callback, "chain is null");
    }
}
