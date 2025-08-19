package X;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeScope;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pBZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506060pBZ {
    public static BridgeScope LIZ(InterfaceC1506070pBa scopeProviderFactory, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(scopeProviderFactory, "scopeProviderFactory");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        String name = scopeProviderFactory.getName();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (InterfaceC1506070pBa interfaceC1506070pBa : scopeProviderFactory.LIZIZ().invoke(contextProviderFactory)) {
            linkedHashMap.put(interfaceC1506070pBa.getName(), LIZ(interfaceC1506070pBa, contextProviderFactory));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (IGenericBridgeMethod iGenericBridgeMethod : scopeProviderFactory.LIZ().invoke(contextProviderFactory)) {
            linkedHashMap2.put(iGenericBridgeMethod.getName(), iGenericBridgeMethod);
        }
        return new BridgeScope(name, linkedHashMap, linkedHashMap2);
    }
}
