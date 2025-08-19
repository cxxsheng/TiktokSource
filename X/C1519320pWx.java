package X;

import com.bytedance.ies.android.loki.ability.DefaultBridgeRegistry;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519320pWx extends MethodFinder {
    public final ContextProviderFactory LIZ;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "Loki";
    }

    public C1519320pWx(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.LIZ = contextProviderFactory;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(final String methodName) {
        LokiComponentContextHolder lokiComponentContextHolder;
        Class<? extends InterfaceC1519340pWz> cls;
        InterfaceC1519330pWy interfaceC1519330pWy;
        InterfaceC1519330pWy interfaceC1519330pWy2;
        Map<String, InterfaceC1519340pWz> mapLIZIZ;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Map<String, InterfaceC1519290pWu> map = C1095670eVe.LIZ;
        final InterfaceC1519290pWu newInstance = (InterfaceC1519290pWu) ((LinkedHashMap) map).get(methodName);
        if (newInstance == null) {
            Class cls2 = (Class) ((Map) DefaultBridgeRegistry.LIZ.getValue()).get(methodName);
            if (cls2 != null) {
                newInstance = (InterfaceC1519290pWu) cls2.newInstance();
                Intrinsics.checkNotNullExpressionValue(newInstance, "newInstance");
                map.put(methodName, newInstance);
            } else {
                newInstance = null;
            }
        }
        if (newInstance != null) {
            final ContextProviderFactory contextProviderFactory = this.LIZ;
            Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            AbstractC1519260pWr abstractC1519260pWr = new AbstractC1519260pWr(contextProviderFactory) { // from class: X.0pWv
                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final boolean getNeedCallback() {
                    return false;
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final String getName() {
                    return methodName;
                }

                @Override // X.AbstractC1519260pWr
                public final InterfaceC1519290pWu LIZ(ContextProviderFactory providerFactory) {
                    Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                    return newInstance;
                }
            };
            IDLBridgeTransformer.INSTANCE.getClass();
            if (abstractC1519260pWr instanceof StatefulMethod) {
                return new C1505830pBC(abstractC1519260pWr);
            }
            return new C1505800pB9(abstractC1519260pWr);
        }
        IContextProvider provider = this.LIZ.getProvider(LokiComponentContextHolder.class);
        if (provider != null && (lokiComponentContextHolder = (LokiComponentContextHolder) provider.provideInstance()) != null) {
            final InterfaceC1519340pWz interfaceC1519340pWzLIZ = lokiComponentContextHolder.LJ.LIZ().get(methodName);
            if (interfaceC1519340pWzLIZ == null) {
                C1525440pgp c1525440pgpLJIIIZ = lokiComponentContextHolder.LJ.LJIIIZ();
                if (c1525440pgpLJIIIZ != null && (((cls = c1525440pgpLJIIIZ.LIZ.get(methodName)) != null && (interfaceC1519340pWzLIZ = cls.newInstance()) != null) || (((interfaceC1519330pWy = c1525440pgpLJIIIZ.LIZJ) != null && (mapLIZIZ = interfaceC1519330pWy.LIZIZ()) != null && (interfaceC1519340pWzLIZ = mapLIZIZ.get(methodName)) != null) || ((interfaceC1519330pWy2 = c1525440pgpLJIIIZ.LIZJ) != null && (interfaceC1519340pWzLIZ = interfaceC1519330pWy2.LIZ(methodName)) != null)))) {
                    lokiComponentContextHolder.LJ.LIZ().put(methodName, interfaceC1519340pWzLIZ);
                    interfaceC1519340pWzLIZ.LIZ(c1525440pgpLJIIIZ.LIZIZ);
                }
            }
            final ContextProviderFactory contextProviderFactory2 = this.LIZ;
            Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            AbstractC1519280pWt abstractC1519280pWt = new AbstractC1519280pWt(contextProviderFactory2) { // from class: X.0pWw
                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final boolean getNeedCallback() {
                    return false;
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final String getName() {
                    return methodName;
                }

                @Override // X.AbstractC1519280pWt
                public final InterfaceC1519340pWz LIZ(ContextProviderFactory providerFactory) {
                    Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                    return interfaceC1519340pWzLIZ;
                }
            };
            IDLBridgeTransformer.INSTANCE.getClass();
            if (abstractC1519280pWt instanceof StatefulMethod) {
                return new C1505830pBC(abstractC1519280pWt);
            }
            return new C1505800pB9(abstractC1519280pWt);
        }
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod findMethod(String bizId, String methodName) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return loadMethod(methodName);
    }
}
