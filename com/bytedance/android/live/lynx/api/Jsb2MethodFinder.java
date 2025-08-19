package com.bytedance.android.live.lynx.api;

import X.InterfaceC1429480nC3;
import com.bytedance.android.annie.xbridge.mix.XBridgeConvertUtilsKt;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethodRepository;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class Jsb2MethodFinder extends AbsJsb2MethodFinder {
    public ContextProviderFactory LIZIZ;
    public final StatefulMethodRepository LIZ = new StatefulMethodRepository();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(298));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(299));
    public final String LJ = "webcast";

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "annie_live_finder";
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final void release() {
        super.release();
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL.getValue()).iterator();
        while (it.hasNext()) {
            ((BaseStatefulMethod) it.next()).terminateActualProxy();
        }
        ((CopyOnWriteArrayList) this.LIZLLL.getValue()).clear();
        this.LIZ.release();
        ((ConcurrentHashMap) this.LIZJ.getValue()).clear();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (Intrinsics.areEqual(InterfaceC1429480nC3.LIZJ.getValue(), Boolean.TRUE)) {
            if (((ConcurrentHashMap) this.LIZJ.getValue()).containsKey(methodName)) {
                BaseStatefulMethod.Provider provider = (BaseStatefulMethod.Provider) ((ConcurrentHashMap) this.LIZJ.getValue()).get(methodName);
                if (provider != null) {
                    BaseStatefulMethod baseStatefulMethodProvideMethod = provider.provideMethod();
                    ((CopyOnWriteArrayList) this.LIZLLL.getValue()).add(baseStatefulMethodProvideMethod);
                    IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
                    Intrinsics.checkNotNull(baseStatefulMethodProvideMethod);
                    ContextProviderFactory contextProviderFactory = this.LIZIZ;
                    if (contextProviderFactory == null) {
                        contextProviderFactory = new ContextProviderFactory();
                    }
                    return iDLBridgeTransformer.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(methodName, (BaseStatefulMethod<?, ?>) baseStatefulMethodProvideMethod, contextProviderFactory));
                }
                return null;
            }
            return this.LIZ.get(this.LJ, methodName);
        }
        return this.LIZ.get(this.LJ, methodName);
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public IDLXBridgeMethod findMethod(String bizId, String methodName) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return loadMethod(methodName);
    }

    @Override // com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder
    public <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        StatefulMethodRepository statefulMethodRepository = this.LIZ;
        String str = this.LJ;
        IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
        if (contextProviderFactory == null) {
            contextProviderFactory = new ContextProviderFactory();
        }
        statefulMethodRepository.put(str, iDLBridgeTransformer.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(name, (BaseStatelessMethod<?, ?>) method, contextProviderFactory)));
    }

    @Override // com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder
    public final void registerMethod(String name, IJavaMethod method, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        StatefulMethodRepository statefulMethodRepository = this.LIZ;
        String str = this.LJ;
        IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
        if (contextProviderFactory == null) {
            contextProviderFactory = new ContextProviderFactory();
        }
        statefulMethodRepository.put(str, iDLBridgeTransformer.bulletBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getIJavaMethodToXBridge(name, method, contextProviderFactory)));
    }

    @Override // com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder
    public final void registerMethod(String name, BaseStatefulMethod.Provider method, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        if (Intrinsics.areEqual(InterfaceC1429480nC3.LIZJ.getValue(), Boolean.TRUE)) {
            if (contextProviderFactory != null) {
                this.LIZIZ = contextProviderFactory;
            }
            ((ConcurrentHashMap) this.LIZJ.getValue()).put(name, method);
            return;
        }
        BaseStatefulMethod baseStatefulMethodProvideMethod = method.provideMethod();
        ((CopyOnWriteArrayList) this.LIZLLL.getValue()).add(baseStatefulMethodProvideMethod);
        StatefulMethodRepository statefulMethodRepository = this.LIZ;
        String str = this.LJ;
        IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
        Intrinsics.checkNotNull(baseStatefulMethodProvideMethod);
        if (contextProviderFactory == null) {
            contextProviderFactory = new ContextProviderFactory();
        }
        statefulMethodRepository.put(str, iDLBridgeTransformer.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(name, (BaseStatefulMethod<?, ?>) baseStatefulMethodProvideMethod, contextProviderFactory)));
    }
}
