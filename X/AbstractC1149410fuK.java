package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.IXContextProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0fuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1149410fuK extends XCoreBridgeMethod {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final <T> T provideContext(Class<T> cls) {
        IXContextProvider<T> provider;
        T t2 = (T) super.provideContext(cls);
        if (t2 == null) {
            XContextProviderFactory contextProviderFactory = getContextProviderFactory();
            if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(cls)) != null) {
                return provider.provideInstance();
            }
            return null;
        }
        return t2;
    }

    public static void LIZ(XBridgeMethod.Callback callback, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put("code", 1);
        linkedHashMap.put("msg", "SUCCESS");
        linkedHashMap.put("data", map);
        callback.invoke(linkedHashMap);
    }
}
