package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;

/* renamed from: X.0KbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524840KbP extends AbstractC524820KbN {
    public static int d;
    public int c = 1;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final <T> T provideContext(Class<T> cls) {
        ContextProviderFactory contextProviderFactory;
        T t2;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (t2 = (T) contextProviderFactory.provideInstance(cls)) != null) {
            return t2;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (T) contextProviderFactory3.provideInstance(cls);
    }

    @Override // X.AbstractC524820KbN, com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        int iAsInt = 0;
        if (xReadableMap.hasKey("ability")) {
            XDynamic xDynamic = xReadableMap.get("ability");
            if (xDynamic.getType() == XReadableType.Int || xDynamic.getType() == XReadableType.Number) {
                iAsInt = xDynamic.asInt();
            }
        }
        d = iAsInt;
        int iAsInt2 = 1;
        if (xReadableMap.hasKey("maxCount")) {
            XDynamic xDynamic2 = xReadableMap.get("maxCount");
            if (xDynamic2.getType() == XReadableType.Int || xDynamic2.getType() == XReadableType.Number) {
                iAsInt2 = xDynamic2.asInt();
            }
        }
        this.c = iAsInt2;
        super.handle(xReadableMap, callback, xBridgePlatformType);
    }
}
