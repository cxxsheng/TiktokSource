package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XBridgeRegister;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.platform.web.WebPlatform;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506210pBo {
    @JvmStatic
    public static final void LIZ(final XContextProviderFactory xContextProviderFactory, C1506250pBs h5JsBridge) {
        Intrinsics.checkNotNullParameter(h5JsBridge, "h5JsBridge");
        XBridgePlatformType platform = XBridgePlatformType.WEB;
        Intrinsics.checkNotNullParameter(platform, "platform");
        XBridgeRegister xBridgeRegister = new XBridgeRegister();
        Map<String, Class<? extends XBridgeMethod>> methodList = XBridge.INSTANCE.getMethodList(platform, "DEFAULT");
        if (methodList != null) {
            for (final Map.Entry<String, Class<? extends XBridgeMethod>> entry : methodList.entrySet()) {
                xBridgeRegister.LIZJ(new InterfaceC1426230n6o() { // from class: X.0n81
                    @Override // X.InterfaceC1426230n6o
                    public final XBridgeMethod provideMethod() throws IllegalAccessException, InstantiationException {
                        XBridgeMethod xBridgeMethodNewInstance = entry.getValue().newInstance();
                        xBridgeMethodNewInstance.setProviderFactory(xContextProviderFactory);
                        return xBridgeMethodNewInstance;
                    }
                }, entry.getKey());
            }
        }
        Map<String, Class<? extends IDLXBridgeMethod>> iDLMethodList = XBridge.getIDLMethodList(platform, "DEFAULT");
        if (iDLMethodList != null) {
            for (final Map.Entry<String, Class<? extends IDLXBridgeMethod>> entry2 : iDLMethodList.entrySet()) {
                String name = entry2.getKey();
                InterfaceC1505270pAI interfaceC1505270pAI = new InterfaceC1505270pAI() { // from class: X.0pAH
                    @Override // X.InterfaceC1505270pAI
                    public final IDLXBridgeMethod provideMethod() throws IllegalAccessException, InstantiationException {
                        IDLXBridgeMethod iDLXBridgeMethodNewInstance = entry2.getValue().newInstance();
                        iDLXBridgeMethodNewInstance.setProviderFactory(xContextProviderFactory);
                        return iDLXBridgeMethodNewInstance;
                    }
                };
                Intrinsics.checkNotNullParameter(name, "name");
                C1479670oV0 c1479670oV0LIZIZ = xBridgeRegister.LIZIZ();
                c1479670oV0LIZIZ.getClass();
                c1479670oV0LIZIZ.LIZIZ.put(name, interfaceC1505270pAI);
            }
        }
        WebPlatform webPlatform = (WebPlatform) XBridge.INSTANCE.getPlatform(WebPlatform.class);
        if (webPlatform != null) {
            webPlatform.adapt(h5JsBridge, xBridgeRegister);
        }
    }
}
