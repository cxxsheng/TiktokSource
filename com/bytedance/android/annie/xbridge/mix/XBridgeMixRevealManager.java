package com.bytedance.android.annie.xbridge.mix;

import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XBridgeMixRevealManager {
    public static IExternalMethodInjector LIZ;
    public static final XBridgeMixRevealManager INSTANCE = new XBridgeMixRevealManager();
    public static final ConcurrentLinkedQueue<BaseJSBridgeMethodFactory> LIZIZ = new ConcurrentLinkedQueue<>();
    public static final Collection<WeakReference<StateMethodFinder>> LIZJ = new CopyOnWriteArraySet();
    public static final ConcurrentHashMap<BaseJSBridgeMethodFactory, Map<String, Object>> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Integer> LJ = new ConcurrentHashMap<>();

    public final IExternalMethodInjector getExternalMethodInjector() {
        return LIZ;
    }

    public final void setExternalMethodInjector(IExternalMethodInjector iExternalMethodInjector) {
        LIZ = iExternalMethodInjector;
    }

    public static void LIZIZ(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory, Map map) {
        ConcurrentHashMap<BaseJSBridgeMethodFactory, Map<String, Object>> concurrentHashMap = LIZLLL;
        if (!concurrentHashMap.containsKey(baseJSBridgeMethodFactory)) {
            concurrentHashMap.put(baseJSBridgeMethodFactory, new LinkedHashMap());
        }
        Map<String, Object> map2 = concurrentHashMap.get(baseJSBridgeMethodFactory);
        if (map2 != null) {
            map2.putAll(map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b A[EDGE_INSN: B:34:0x009b->B:26:0x009b BREAK  A[LOOP:1: B:19:0x007a->B:36:?], SYNTHETIC] */
    @kotlin.Deprecated(message = "该方法已经废弃，只作为实验兜底。findMethod 不走该单例的实现，已经使用实例级别的实现 MethodFactoryHolder.findMethodByManager")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod LIZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "contextProviderFactory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "methodName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class<com.bytedance.android.annie.bridge.JSBridgeManager> r0 = com.bytedance.android.annie.bridge.JSBridgeManager.class
            java.lang.Object r3 = r5.provideInstance(r0)
            com.bytedance.android.annie.bridge.JSBridgeManager r3 = (com.bytedance.android.annie.bridge.JSBridgeManager) r3
            boolean r0 = r3 instanceof com.bytedance.android.annie.bridge.JSBridgeManager
            r4 = 0
            if (r0 == 0) goto L22
            com.bytedance.android.annie.xbridge.mix.DefaultMixMethodCache r0 = r3.LJIJJLI
            if (r0 == 0) goto L24
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r0.LIZ(r5, r6)
            if (r0 == 0) goto L24
            return r0
        L22:
            if (r3 == 0) goto L70
        L24:
            java.util.concurrent.ConcurrentLinkedQueue<com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory> r0 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.LIZIZ
            java.util.Iterator r2 = r0.iterator()
        L2a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r1 = r2.next()
            com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory r1 = (com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory) r1
            com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager r0 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.INSTANCE
            r0.getClass()
            if (r1 == 0) goto L2a
            java.util.concurrent.ConcurrentHashMap<com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory, java.util.Map<java.lang.String, java.lang.Object>> r0 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.LIZLLL
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L2a
            java.util.Map r0 = r1.provideLegacySpecifiedMethods(r3)
            LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideLegacyMethods(r3)
            LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideStatefulSpecifiedMethods(r3)
            LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideStatefulMethods(r3)
            LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideStatelessSpecifiedMethods(r3)
            LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideStatelessMethods(r3)
            LIZIZ(r1, r0)
            goto L2a
        L70:
            java.util.concurrent.ConcurrentHashMap<com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory, java.util.Map<java.lang.String, java.lang.Object>> r0 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.LIZLLL
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L7a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L7a
            com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager r0 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.INSTANCE
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r0.getRealIDLBridgeMethod(r6, r1, r5)
            if (r0 == 0) goto L9b
            return r0
        L9b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.LIZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, java.lang.String):com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod");
    }

    public final IDLXBridgeMethod getRealIDLBridgeMethod(String methodName, Object method, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        if (method instanceof IJavaMethod) {
            return IDLBridgeTransformer.INSTANCE.bulletBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getIJavaMethodToXBridge(methodName, (IJavaMethod) method, contextProviderFactory));
        }
        if (method instanceof BaseStatelessMethod) {
            return IDLBridgeTransformer.INSTANCE.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(methodName, (BaseStatelessMethod<?, ?>) method, contextProviderFactory));
        }
        if (method instanceof BaseStatefulMethod) {
            return IDLBridgeTransformer.INSTANCE.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(methodName, (BaseStatefulMethod<?, ?>) method, contextProviderFactory));
        }
        if (method instanceof BaseStatefulMethod.Provider) {
            IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
            BaseStatefulMethod baseStatefulMethodProvideMethod = ((BaseStatefulMethod.Provider) method).provideMethod();
            Intrinsics.checkNotNullExpressionValue(baseStatefulMethodProvideMethod, "method.provideMethod()");
            return iDLBridgeTransformer.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(methodName, (BaseStatefulMethod<?, ?>) baseStatefulMethodProvideMethod, contextProviderFactory));
        }
        return null;
    }
}
