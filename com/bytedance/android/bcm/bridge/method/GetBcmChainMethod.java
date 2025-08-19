package com.bytedance.android.bcm.bridge.method;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.PageFinder;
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
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GetBcmChainMethod extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "getBcmChain";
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
        JSONObject json;
        ALogger.INSTANCE.btmApi("FE_getBcmChain", false, new ALambdaS862S0100000_31(xReadableMap, 49));
        String string = xReadableMap.getString("biz");
        int i = xReadableMap.getInt("chain_length");
        if (!TextUtils.isEmpty(string)) {
            XContextProviderFactory contextProviderFactory = getContextProviderFactory();
            if (contextProviderFactory != null && (viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory)) != null) {
                BcmRawChain bcmRawChainLIZ = BcmSDK.LIZ(PageFinder.via(viewObtainView), CollectionsKt__CollectionsJVMKt.listOf(string), i);
                if (bcmRawChainLIZ != null && (json = bcmRawChainLIZ.toJSON()) != null) {
                    MethodCallback methodCallback = MethodCallback.INSTANCE;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(MiPushMessage.KEY_CONTENT, json);
                    methodCallback.onSuccess(this, callback, linkedHashMap);
                    return;
                }
            } else {
                IMonitor.DefaultImpls.monitor$default(BtmSDK.INSTANCE.getService().getMonitor(), 2025, string, null, null, false, AFLambdaS389S0000000_31.get$arr$(9), 28, null);
            }
        }
        MethodCallback.INSTANCE.onFailure(this, callback, "chain is null");
    }
}
