package com.bytedance.android.annie.xbridge.mix;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class DefaultMixMethodCache {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(9));
    public final ConcurrentHashMap<String, BaseStatefulMethod.Provider> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, BaseStatelessMethod<?, ?>> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, IJavaMethod> LIZLLL = new ConcurrentHashMap<>();

    public final void LJFF(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZIZ.remove(name);
        this.LIZJ.remove(name);
        this.LIZLLL.remove(name);
    }

    public final void LIZIZ(String name, IJavaMethod method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZLLL.put(name, method);
    }

    public final void LIZJ(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZIZ.put(name, method);
    }

    public final <P, R> void LIZLLL(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZJ.put(name, method);
    }

    public final void LJ(JSBridgeManager jsBridgeManager, IHybridComponent hybridComponent) {
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        ((IMixMethodProvider) Annie.LJIIIZ(IMixMethodProvider.class, "host")).registerMethod(jsBridgeManager, hybridComponent);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod LIZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "contextProviderFactory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy r0 = r3.LIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L5a
            boolean r1 = r0.containsKey(r5)
            r0 = 1
            if (r1 != r0) goto L5a
        L1b:
            r2 = 0
            if (r0 == 0) goto L63
            kotlin.Lazy r0 = r3.LIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto Lc3
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto Lc3
            boolean r0 = r1 instanceof com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            if (r0 == 0) goto L5c
            com.bytedance.ies.web.jsbridge2.BaseStatefulMethod$Provider r1 = (com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider) r1
            com.bytedance.ies.web.jsbridge2.BaseStatefulMethod r2 = r1.provideMethod()
            java.lang.Class<com.bytedance.android.annie.api.container.HybridFragment> r0 = com.bytedance.android.annie.api.container.HybridFragment.class
            java.lang.Object r1 = r4.provideInstance(r0)
            com.bytedance.android.annie.api.container.HybridFragment r1 = (com.bytedance.android.annie.api.container.HybridFragment) r1
            if (r1 == 0) goto L4e
            boolean r0 = r2 instanceof X.InterfaceC1421450mz6
            if (r0 == 0) goto L4e
            r0 = r2
            X.0mz6 r0 = (X.InterfaceC1421450mz6) r0
            if (r0 == 0) goto L4e
            r0.LJII(r1)
        L4e:
            com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager r1 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.INSTANCE
            java.lang.String r0 = "method"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r1.getRealIDLBridgeMethod(r5, r2, r4)
            return r0
        L5a:
            r0 = 0
            goto L1b
        L5c:
            com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager r0 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.INSTANCE
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r0.getRealIDLBridgeMethod(r5, r1, r4)
            return r0
        L63:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.web.jsbridge2.BaseStatefulMethod$Provider> r0 = r3.LIZIZ
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L89
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.web.jsbridge2.BaseStatefulMethod$Provider> r0 = r3.LIZIZ
            java.lang.Object r0 = r0.get(r5)
            com.bytedance.ies.web.jsbridge2.BaseStatefulMethod$Provider r0 = (com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider) r0
            if (r0 == 0) goto Lc3
            com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer r2 = com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer.INSTANCE
            com.bytedance.ies.web.jsbridge2.BaseStatefulMethod r1 = r0.provideMethod()
            java.lang.String r0 = "it.provideMethod()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge r0 = com.bytedance.android.annie.xbridge.mix.XBridgeConvertUtilsKt.getJSB2ToXBridge(r5, r1, r4)
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r2.StateBridge2IDLXBridgeMethod(r0)
            return r0
        L89:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.web.jsbridge2.BaseStatelessMethod<?, ?>> r0 = r3.LIZJ
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto La6
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.web.jsbridge2.BaseStatelessMethod<?, ?>> r0 = r3.LIZJ
            java.lang.Object r0 = r0.get(r5)
            com.bytedance.ies.web.jsbridge2.BaseStatelessMethod r0 = (com.bytedance.ies.web.jsbridge2.BaseStatelessMethod) r0
            if (r0 == 0) goto Lc3
            com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer r1 = com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer.INSTANCE
            com.bytedance.android.annie.xbridge.mix.IStatelessToXBridge r0 = com.bytedance.android.annie.xbridge.mix.XBridgeConvertUtilsKt.getJSB2ToXBridge(r5, r0, r4)
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r1.StateBridge2IDLXBridgeMethod(r0)
            return r0
        La6:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.web.jsbridge.IJavaMethod> r0 = r3.LIZLLL
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto Lc3
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.web.jsbridge.IJavaMethod> r0 = r3.LIZLLL
            java.lang.Object r0 = r0.get(r5)
            com.bytedance.ies.web.jsbridge.IJavaMethod r0 = (com.bytedance.ies.web.jsbridge.IJavaMethod) r0
            if (r0 == 0) goto Lc3
            com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer r1 = com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer.INSTANCE
            com.bytedance.android.annie.xbridge.mix.IJavaMethod2Annie r0 = com.bytedance.android.annie.xbridge.mix.XBridgeConvertUtilsKt.getIJavaMethodToXBridge(r5, r0, r4)
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r1.bulletBridge2IDLXBridgeMethod(r0)
            return r0
        Lc3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.xbridge.mix.DefaultMixMethodCache.LIZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, java.lang.String):com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod");
    }
}
