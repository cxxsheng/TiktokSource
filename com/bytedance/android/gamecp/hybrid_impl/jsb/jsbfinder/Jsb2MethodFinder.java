package com.bytedance.android.gamecp.hybrid_impl.jsb.jsbfinder;

import X.AbstractC1429460nC1;
import X.InterfaceC1505790pB8;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethodRepository;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class Jsb2MethodFinder extends AbstractC1429460nC1 {
    public ContextProviderFactory LIZIZ;
    public final StatefulMethodRepository LIZ = new StatefulMethodRepository();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(15));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(16));
    public final String LJ = "webcast";

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "annie_live_finder";
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final void release() {
        super.release();
        Iterator it = ((List) this.LIZLLL.getValue()).iterator();
        while (it.hasNext()) {
            ((BaseStatefulMethod) it.next()).terminateActualProxy();
        }
        ((List) this.LIZLLL.getValue()).clear();
        this.LIZ.release();
        ((Map) this.LIZJ.getValue()).clear();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (((Map) this.LIZJ.getValue()).containsKey(methodName)) {
            BaseStatefulMethod.Provider provider = (BaseStatefulMethod.Provider) ((Map) this.LIZJ.getValue()).get(methodName);
            if (provider != null) {
                BaseStatefulMethod baseStatefulMethodProvideMethod = provider.provideMethod();
                List list = (List) this.LIZLLL.getValue();
                Intrinsics.checkNotNull(baseStatefulMethodProvideMethod);
                list.add(baseStatefulMethodProvideMethod);
                IBrowserService browserService = HostProxy.getHostService().getBrowserService();
                ContextProviderFactory contextProviderFactory = this.LIZIZ;
                if (contextProviderFactory == null) {
                    contextProviderFactory = new ContextProviderFactory();
                }
                Object objLLIIZ = browserService.LLIIZ(methodName, baseStatefulMethodProvideMethod, contextProviderFactory);
                if (objLLIIZ != null && (objLLIIZ instanceof InterfaceC1505790pB8)) {
                    return IDLBridgeTransformer.INSTANCE.StateBridge2IDLXBridgeMethod((InterfaceC1505790pB8) objLLIIZ);
                }
                return null;
            }
            return null;
        }
        return this.LIZ.get(this.LJ, methodName);
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod findMethod(String bizId, String methodName) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return loadMethod(methodName);
    }

    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method, ContextProviderFactory contextProviderFactory) {
        IDLXBridgeMethod iDLXBridgeMethodStateBridge2IDLXBridgeMethod;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        if (contextProviderFactory == null) {
            contextProviderFactory = new ContextProviderFactory();
        }
        Object objLJJII = browserService.LJJII(method, contextProviderFactory, name);
        if (objLJJII != null && (objLJJII instanceof InterfaceC1505790pB8) && (iDLXBridgeMethodStateBridge2IDLXBridgeMethod = IDLBridgeTransformer.INSTANCE.StateBridge2IDLXBridgeMethod((InterfaceC1505790pB8) objLJJII)) != null) {
            this.LIZ.put(this.LJ, iDLXBridgeMethodStateBridge2IDLXBridgeMethod);
        }
    }
}
