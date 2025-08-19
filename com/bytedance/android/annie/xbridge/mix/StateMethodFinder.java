package com.bytedance.android.annie.xbridge.mix;

import X.AbstractC1429360nBr;
import X.C1429170nBY;
import X.C305570Brc;
import X.InterfaceC1505790pB8;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public final class StateMethodFinder extends MethodFinder {
    public final ContextProviderFactory LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final LruCache<String, IDLXBridgeMethod> LJI;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "webcast";
    }

    public final List<AbstractC1429360nBr> LIZIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-jsb2BridgeMethods>(...)");
        return (List) value;
    }

    public final List<BaseStatefulMethod<?, ?>> LIZJ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-statefulMethods>(...)");
        return (List) value;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final void release() {
        Object objCreateFailure;
        super.release();
        try {
            Iterator<T> it = LIZJ().iterator();
            while (it.hasNext()) {
                ((BaseStatefulMethod) it.next()).terminateActualProxy();
            }
            LIZJ().clear();
            Iterator<T> it2 = LIZIZ().iterator();
            while (it2.hasNext()) {
                ((AbstractC1429360nBr) it2.next()).release();
            }
            LIZIZ().clear();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.xb.mix1.sta35", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            LIZJ().clear();
            LIZIZ().clear();
        }
        ((ConcurrentHashMap) this.LJ.getValue()).clear();
        Integer numLIZ = AnnieConfigSettingKeys.ANNIE_JSB_LEAK_OPT.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 2) {
            XBridgeMixRevealManager.INSTANCE.getClass();
            Iterator it3 = ((CopyOnWriteArraySet) XBridgeMixRevealManager.LIZJ).iterator();
            while (it3.hasNext()) {
                Reference reference = (Reference) it3.next();
                if (Intrinsics.areEqual(reference.get(), this)) {
                    ((CopyOnWriteArraySet) XBridgeMixRevealManager.LIZJ).remove(reference);
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final boolean canLoadWithBiz(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        return Intrinsics.areEqual(bizId, "webcast");
    }

    public StateMethodFinder(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.LIZ = contextProviderFactory;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(3));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(12));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(11));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(1));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(10));
        Integer numLIZ = AnnieConfigSettingKeys.ANNIE_JSB_LEAK_OPT.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 2) {
            XBridgeMixRevealManager.INSTANCE.getClass();
            ((CopyOnWriteArraySet) XBridgeMixRevealManager.LIZJ).add(new WeakReference(this));
        }
        this.LJI = new LruCache<>(100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Class<?> clsLIZ;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            clsLIZ = LIZ(methodName, "webcast");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.xb.mix1.sta35", "lomet", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (clsLIZ == null && (clsLIZ = LIZ(methodName, "webcast_sdk")) == null) {
            if (IConditionCallKt.enableAnnieXLiveMethodFactoryFix()) {
                return ((C1429170nBY) this.LJFF.getValue()).LIZ(this.LIZ, methodName);
            }
            XBridgeMixRevealManager xBridgeMixRevealManager = XBridgeMixRevealManager.INSTANCE;
            ContextProviderFactory contextProviderFactory = this.LIZ;
            xBridgeMixRevealManager.getClass();
            return XBridgeMixRevealManager.LIZ(contextProviderFactory, methodName);
        }
        Method declaredMethod = clsLIZ.getDeclaredMethod("create", ContextProviderFactory.class);
        declaredMethod.setAccessible(true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{this.LIZ});
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof AbstractC1429360nBr) {
            LIZIZ().add(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            return IDLBridgeTransformer.INSTANCE.StateBridge2IDLXBridgeMethod((InterfaceC1505790pB8) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        }
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof BridgeMethod) {
            return IDLBridgeTransformer.INSTANCE.bulletBridge2IDLXBridgeMethod((IBridgeMethod) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        }
        return null;
    }

    public final Class<?> LIZ(String methodName, String biz) {
        ConcurrentHashMap concurrentHashMap;
        if (((ConcurrentHashMap) this.LIZIZ.getValue()).get(biz) == null) {
            concurrentHashMap = new ConcurrentHashMap(100);
            ((ConcurrentHashMap) this.LIZIZ.getValue()).put(biz, concurrentHashMap);
        } else {
            Object obj = ((ConcurrentHashMap) this.LIZIZ.getValue()).get(biz);
            Intrinsics.checkNotNull(obj);
            concurrentHashMap = (ConcurrentHashMap) obj;
        }
        Class<?> cls = (Class) concurrentHashMap.get(methodName);
        if (cls == null) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(biz, "biz");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.bytedance.xbridge.cn.gen.");
            String str = String.format("%s_Creator_%s_%s", Arrays.copyOf(new Object[]{"webcast", StringsKt__StringsJVMKt.replace$default(methodName, ".", "_", false, 4, (Object) null), StringsKt__StringsJVMKt.replace$default(biz, ".", "_", false, 4, (Object) null)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            try {
                Class<?> creatorClassLoaded = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(creatorClassLoaded, "creatorClassLoaded");
                concurrentHashMap.put(methodName, creatorClassLoaded);
                return creatorClassLoaded;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.xb.mix1.sta35", "findCreatorClassWithCache", "java/lang/Throwable", ProfileManager.VERSION);
                MethodFinder.Companion.getClass();
                concurrentHashMap.put(methodName, MethodFinder.LOAD_FAILED_CLASS);
                return null;
            }
        }
        MethodFinder.Companion.getClass();
        if (Intrinsics.areEqual(cls, MethodFinder.LOAD_FAILED_CLASS)) {
            return null;
        }
        return cls;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod findMethod(String bizId, String methodName) {
        IDLXBridgeMethod iDLXBridgeMethodLoadMethod;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        BaseStatefulMethod.Provider provider = C305570Brc.LIZ.get(methodName);
        if (provider != null) {
            BaseStatefulMethod stateFulMethod = provider.provideMethod();
            List<BaseStatefulMethod<?, ?>> listLIZJ = LIZJ();
            Intrinsics.checkNotNullExpressionValue(stateFulMethod, "stateFulMethod");
            listLIZJ.add(stateFulMethod);
            return IDLBridgeTransformer.INSTANCE.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(methodName, (BaseStatefulMethod<?, ?>) stateFulMethod, this.LIZ));
        }
        BaseStatelessMethod baseStatelessMethod = (BaseStatelessMethod) ((ConcurrentHashMap) this.LJ.getValue()).get(methodName);
        if (baseStatelessMethod != null) {
            return IDLBridgeTransformer.INSTANCE.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(methodName, (BaseStatelessMethod<?, ?>) baseStatelessMethod, this.LIZ));
        }
        IDLXBridgeMethod iDLXBridgeMethod = getStatefulMethodCache().get(bizId, methodName);
        if (iDLXBridgeMethod != null) {
            return iDLXBridgeMethod;
        }
        if (!canLoadWithBiz(bizId) || (iDLXBridgeMethodLoadMethod = loadMethod(methodName)) == null) {
            return null;
        }
        if (iDLXBridgeMethodLoadMethod instanceof StatefulMethod) {
            getStatefulMethodCache().put(bizId, iDLXBridgeMethodLoadMethod);
        }
        if (Intrinsics.areEqual(AnnieConfigSettingKeys.ENABLE_ANNIEX_STATEFUL_JSB_CACHE.LIZ(), Boolean.TRUE)) {
            this.LJI.put(iDLXBridgeMethodLoadMethod.toString(), iDLXBridgeMethodLoadMethod);
        }
        return iDLXBridgeMethodLoadMethod;
    }
}
