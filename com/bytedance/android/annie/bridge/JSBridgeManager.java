package com.bytedance.android.annie.bridge;

import X.AbstractC1520060pY9;
import X.C1422210n0K;
import X.C1423070n1i;
import X.C1429820nCb;
import X.C1429920nCl;
import X.C1429930nCm;
import X.C1429970nCq;
import X.C1482800oa3;
import X.C1520300pYX;
import X.C1538380q1h;
import X.C1538420q1l;
import X.InterfaceC1409360mfb;
import X.InterfaceC1423890n32;
import X.InterfaceC1426770n7g;
import X.InterfaceC1426800n7j;
import X.InterfaceC1429010nBI;
import X.InterfaceC1429950nCo;
import X.InterfaceC1430010nCu;
import X.InterfaceC1458630nx4;
import X.InterfaceC1482660oZp;
import Y.ACallableS417S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.annie.bridge.method.abs.ResultCodeEnumSerializer;
import com.bytedance.android.annie.card.base.HybridDomainUtils;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.xbridge.mix.DefaultMixMethodCache;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.JsBridge2IESSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.FutureTask;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS206S1100000_30;
import kotlin.jvm.internal.ALambdaS237S1100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class JSBridgeManager implements IJSBridgeManager {
    public final C1538380q1h LIZ;
    public AnnieXLiveContext LIZIZ;
    public JsBridge2 LIZJ;
    public JsBridge2IESSupport LIZLLL;
    public final ConcurrentLinkedQueue<String> LJ;
    public IHybridComponent LJFF;
    public WeakReference<IHybridComponent> LJI;
    public Context LJII;
    public WeakReference<Context> LJIIIIZZ;
    public ConcurrentLinkedQueue<InterfaceC1409360mfb> LJIIIZ;
    public RegisterPolicy LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public volatile boolean LJIILL;
    public final FutureTask<Unit> LJIILLIIL;
    public final String LJIIZILJ;
    public boolean LJIJ;
    public final C1423070n1i LJIJI;
    public boolean LJIJJ;
    public DefaultMixMethodCache LJIJJLI;

    public /* synthetic */ JSBridgeManager() {
        this(null);
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final JsBridge2IESSupport getJSBridge2IESSupport() {
        JsBridge2IESSupport jsBridge2IESSupportFrom = JsBridge2IESSupport.from(null, this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(jsBridge2IESSupportFrom, "from(null, mJSBridge2)");
        return jsBridge2IESSupportFrom;
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final void unRegisterForService() {
        this.LJIJ = true;
        JSBridgeService.INSTANCE.getClass();
        JSBridgeService.LLIL(this);
    }

    public final String LIZLLL() {
        String bizKey;
        C1538380q1h c1538380q1h = this.LIZ;
        if (c1538380q1h == null || (bizKey = c1538380q1h.getBizKey()) == null) {
            AnnieXLiveContext annieXLiveContext = this.LIZIZ;
            if (annieXLiveContext != null) {
                return annieXLiveContext.getBizKey();
            }
            return "host";
        }
        return bizKey;
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final IHybridComponent getHybridComponent() {
        IHybridComponent iHybridComponent = this.LJFF;
        if (iHybridComponent == null) {
            WeakReference<IHybridComponent> weakReference = this.LJI;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return iHybridComponent;
    }

    public final void LIZ() {
        IHybridComponent iHybridComponent;
        DefaultMixMethodCache defaultMixMethodCache;
        this.LJIJJ = true;
        this.LJIJJLI = new DefaultMixMethodCache();
        WeakReference<IHybridComponent> weakReference = this.LJI;
        if (weakReference != null && (iHybridComponent = weakReference.get()) != null && (defaultMixMethodCache = this.LJIJJLI) != null) {
            defaultMixMethodCache.LJ(this, iHybridComponent);
        }
        JSBridgeService.INSTANCE.getClass();
        JSBridgeService.LLIIZ(this);
    }

    public final void LJFF() {
        this.LJIJJLI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LIZIZ = null;
        this.LJFF = null;
        this.LJI = null;
        ConcurrentLinkedQueue<InterfaceC1409360mfb> concurrentLinkedQueue = this.LJIIIZ;
        if (concurrentLinkedQueue != null) {
            Iterator<InterfaceC1409360mfb> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                it.next().release();
            }
        }
        this.LJIIIZ = null;
        JSBridgeService.INSTANCE.getClass();
        JSBridgeService.LLIL(this);
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final Activity getActivity() {
        Context context;
        if (this.LJIJJ) {
            WeakReference<Context> weakReference = this.LJIIIIZZ;
            if (weakReference == null || (context = weakReference.get()) == null || !(context instanceof Activity)) {
                return null;
            }
            return (Activity) context;
        }
        Context context2 = this.LJII;
        if (!(context2 instanceof Activity)) {
            return null;
        }
        return (Activity) context2;
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final JsBridge2 getJSBridge2() {
        if (this.LJIJJ) {
            JsBridge2 jsBridge2 = this.LIZJ;
            if (jsBridge2 == null) {
                C1520300pYX c1520300pYX = JsBridge2.LJI;
                return new JsBridge2(new Environment(), Boolean.TRUE);
            }
            return jsBridge2;
        }
        JsBridge2 jsBridge22 = this.LIZJ;
        if (jsBridge22 == null) {
            C1520300pYX c1520300pYX2 = JsBridge2.LJI;
            JsBridge2 jsBridge2Build = new Environment().build();
            Intrinsics.checkNotNullExpressionValue(jsBridge2Build, "create().build()");
            return jsBridge2Build;
        }
        return jsBridge22;
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final void release() {
        C1538420q1l c1538420q1l;
        C1538380q1h c1538380q1h = this.LIZ;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            String str = this.LJIIZILJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===JSBridgeManager release url:");
            sb.append(this.LJIIL);
            sb.append(" ===");
            c1538420q1l.LJ(str, StringBuilderCache.release(sb));
        }
        unRegisterForService();
        this.LJIILLIIL.cancel(true);
        ConcurrentLinkedQueue<InterfaceC1409360mfb> concurrentLinkedQueue = this.LJIIIZ;
        if (concurrentLinkedQueue != null) {
            Iterator<InterfaceC1409360mfb> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                it.next().release();
            }
        }
        JsBridge2 jsBridge2 = this.LIZJ;
        if (jsBridge2 != null) {
            jsBridge2.release();
        }
        JsBridge2IESSupport jsBridge2IESSupport = this.LIZLLL;
        if (jsBridge2IESSupport != null) {
            jsBridge2IESSupport.LIZIZ.onDestroy();
        }
        JsBridge2 jsBridge22 = this.LIZJ;
        if (jsBridge22 != null) {
            Set<JsBridge2> set = C1429930nCm.LIZ;
            C1429930nCm.LIZ.remove(jsBridge22);
        }
    }

    public final void LJ() {
        WeakReference<IHybridComponent> weakReference;
        IHybridComponent iHybridComponent;
        JsBridge2 jsBridge2 = this.LIZJ;
        if (jsBridge2 != null) {
            jsBridge2.LJ = this.LIZLLL;
        }
        IHybridComponent iHybridComponent2 = this.LJFF;
        if (iHybridComponent2 != null) {
            for (Map.Entry<String, BaseStatelessMethod<?, ?>> entry : C1422210n0K.LIZJ(this, iHybridComponent2).entrySet()) {
                registerMethod(entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, BaseStatefulMethod.Provider> entry2 : C1422210n0K.LIZIZ(this, iHybridComponent2).entrySet()) {
                registerMethod(entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, IJavaMethod> entry3 : C1422210n0K.LIZ(this, iHybridComponent2).entrySet()) {
                registerMethod(entry3.getKey(), entry3.getValue());
            }
        }
        if (this.LJIJJ && (weakReference = this.LJI) != null && (iHybridComponent = weakReference.get()) != null) {
            for (Map.Entry<String, BaseStatelessMethod<?, ?>> entry4 : C1422210n0K.LIZJ(this, iHybridComponent).entrySet()) {
                registerMethod(entry4.getKey(), entry4.getValue());
            }
            for (Map.Entry<String, BaseStatefulMethod.Provider> entry5 : C1422210n0K.LIZIZ(this, iHybridComponent).entrySet()) {
                registerMethod(entry5.getKey(), entry5.getValue());
            }
            for (Map.Entry<String, IJavaMethod> entry6 : C1422210n0K.LIZ(this, iHybridComponent).entrySet()) {
                registerMethod(entry6.getKey(), entry6.getValue());
            }
        }
        JSBridgeService.INSTANCE.getClass();
        Iterator it = ((CopyOnWriteArraySet) JSBridgeService.LIZIZ).iterator();
        while (it.hasNext()) {
            BaseJSBridgeMethodFactory baseJSBridgeMethodFactory = (BaseJSBridgeMethodFactory) it.next();
            if (this.LJIIJ == RegisterPolicy.SPECIFIED) {
                Map<String, IJavaMethod> mapProvideLegacySpecifiedMethods = baseJSBridgeMethodFactory.provideLegacySpecifiedMethods(this);
                if (mapProvideLegacySpecifiedMethods.isEmpty()) {
                    for (Map.Entry<String, IJavaMethod> entry7 : baseJSBridgeMethodFactory.provideLegacyMethods(this).entrySet()) {
                        registerMethod(entry7.getKey(), entry7.getValue());
                    }
                } else {
                    for (Map.Entry<String, IJavaMethod> entry8 : mapProvideLegacySpecifiedMethods.entrySet()) {
                        registerMethod(entry8.getKey(), entry8.getValue());
                    }
                }
                Map<String, BaseStatefulMethod.Provider> mapProvideStatefulSpecifiedMethods = baseJSBridgeMethodFactory.provideStatefulSpecifiedMethods(this);
                if (mapProvideStatefulSpecifiedMethods.isEmpty()) {
                    for (Map.Entry<String, BaseStatefulMethod.Provider> entry9 : baseJSBridgeMethodFactory.provideStatefulMethods(this).entrySet()) {
                        registerMethod(entry9.getKey(), entry9.getValue());
                    }
                } else {
                    for (Map.Entry<String, BaseStatefulMethod.Provider> entry10 : mapProvideStatefulSpecifiedMethods.entrySet()) {
                        registerMethod(entry10.getKey(), entry10.getValue());
                    }
                }
                Map<String, BaseStatelessMethod<?, ?>> mapProvideStatelessSpecifiedMethods = baseJSBridgeMethodFactory.provideStatelessSpecifiedMethods(this);
                if (mapProvideStatelessSpecifiedMethods.isEmpty()) {
                    for (Map.Entry<String, BaseStatelessMethod<?, ?>> entry11 : baseJSBridgeMethodFactory.provideStatelessMethods(this).entrySet()) {
                        registerMethod(entry11.getKey(), entry11.getValue());
                    }
                } else {
                    for (Map.Entry<String, BaseStatelessMethod<?, ?>> entry12 : mapProvideStatelessSpecifiedMethods.entrySet()) {
                        registerMethod(entry12.getKey(), entry12.getValue());
                    }
                }
            } else {
                for (Map.Entry<String, IJavaMethod> entry13 : baseJSBridgeMethodFactory.provideLegacyMethods(this).entrySet()) {
                    registerMethod(entry13.getKey(), entry13.getValue());
                }
                for (Map.Entry<String, BaseStatefulMethod.Provider> entry14 : baseJSBridgeMethodFactory.provideStatefulMethods(this).entrySet()) {
                    registerMethod(entry14.getKey(), entry14.getValue());
                }
                for (Map.Entry<String, BaseStatelessMethod<?, ?>> entry15 : baseJSBridgeMethodFactory.provideStatelessMethods(this).entrySet()) {
                    registerMethod(entry15.getKey(), entry15.getValue());
                }
            }
        }
        InterfaceC1426770n7g interfaceC1426770n7g = (InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host");
        for (Map.Entry<String, BaseStatelessMethod<?, ?>> entry16 : interfaceC1426770n7g.provideDefaultStatelessMethods(this.LIZJ, this.LJIIJ).entrySet()) {
            registerMethod(entry16.getKey(), entry16.getValue());
        }
        for (Map.Entry<String, BaseStatefulMethod.Provider> entry17 : interfaceC1426770n7g.provideDefaultStatefulMethods(this.LIZJ, this.LJIIJ).entrySet()) {
            registerMethod(entry17.getKey(), entry17.getValue());
        }
        for (Map.Entry entry18 : interfaceC1426770n7g.LJJIII(this.LJIIJ).entrySet()) {
            registerMethod((String) entry18.getKey(), (IJavaMethod) entry18.getValue());
        }
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final void updateActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LJIJJ) {
            this.LJIIIIZZ = new WeakReference<>(activity);
        } else {
            this.LJII = activity;
        }
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final void registerMethodFromFactory(BaseJSBridgeMethodFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Iterator<T> it = factory.provideLegacyMethods(this).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            registerMethod((String) entry.getKey(), (IJavaMethod) entry.getValue());
        }
        Iterator<T> it2 = factory.provideStatelessMethods(this).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            registerMethod((String) entry2.getKey(), (BaseStatelessMethod) entry2.getValue());
        }
        Iterator<T> it3 = factory.provideStatefulMethods(this).entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it3.next();
            registerMethod((String) entry3.getKey(), (BaseStatefulMethod.Provider) entry3.getValue());
        }
    }

    public JSBridgeManager(C1538380q1h c1538380q1h) {
        this.LJ = new ConcurrentLinkedQueue<>();
        this.LJIIIZ = new ConcurrentLinkedQueue<>();
        this.LJIIJ = RegisterPolicy.DEFAULT;
        this.LJIIL = "";
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(1));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(2));
        this.LJIILL = true;
        this.LJIILLIIL = new FutureTask<>(new ACallableS417S0100000_30(this, 0));
        this.LJIIZILJ = "JSBridgeManager";
        this.LJIJI = new C1423070n1i();
        this.LIZ = c1538380q1h;
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final void unregisterFromFactory(BaseJSBridgeMethodFactory factory) {
        C1538380q1h c1538380q1h;
        C1538420q1l c1538420q1l;
        DefaultMixMethodCache defaultMixMethodCache;
        Intrinsics.checkNotNullParameter(factory, "factory");
        for (String str : SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set) factory.provideStatefulMethods(this).keySet(), (Iterable) factory.provideStatelessMethods(this).keySet()), (Iterable) factory.provideLegacyMethods(this).keySet())) {
            if ((Intrinsics.areEqual(str, "getStorage") || Intrinsics.areEqual(str, "setStorage")) && (c1538380q1h = this.LIZ) != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                String str2 = this.LJIIZILJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===unregisterMethod url:");
                sb.append(this.LJIIL);
                sb.append("  methodName:");
                sb.append(str);
                sb.append("===");
                c1538420q1l.LJ(str2, StringBuilderCache.release(sb));
            }
            JsBridge2 jsBridge2 = this.LIZJ;
            if (jsBridge2 != null) {
                jsBridge2.LJII(str);
            }
            Integer numLIZ = AnnieConfigSettingKeys.ANNIE_JSB_LEAK_OPT.LIZ();
            Intrinsics.checkNotNullExpressionValue(numLIZ, "ANNIE_JSB_LEAK_OPT.value");
            if (numLIZ.intValue() > 0 && this.LJIJJ && (defaultMixMethodCache = this.LJIJJLI) != null) {
                defaultMixMethodCache.LJFF(str);
            }
        }
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final void registerMethod(String name, IJavaMethod method) {
        DefaultMixMethodCache defaultMixMethodCache;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        if (!this.LJIJ) {
            JsBridge2IESSupport jsBridge2IESSupport = this.LIZLLL;
            if (jsBridge2IESSupport != null) {
                jsBridge2IESSupport.registerJavaMethod(name, method);
            }
            this.LJ.add(name);
        }
        if (this.LJIJJ && (defaultMixMethodCache = this.LJIJJLI) != null) {
            defaultMixMethodCache.LIZIZ(name, method);
        }
    }

    public final void LJI(String str, String str2) throws JSONException {
        C1538420q1l c1538420q1l;
        JsBridge2 jsBridge2;
        String str3;
        C1429820nCb c1429820nCb;
        C1538420q1l c1538420q1l2;
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-asyncJsbMethodAB>(...)");
        if (((Boolean) value).booleanValue()) {
            this.LJIILL = false;
            C1538380q1h c1538380q1h = this.LIZ;
            if (c1538380q1h != null && (c1538420q1l2 = c1538380q1h.LIZLLL) != null) {
                String str4 = this.LJIIZILJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===JSB futureTask execute:url:");
                sb.append(this.LJIIL);
                sb.append("===");
                c1538420q1l2.LJ(str4, StringBuilderCache.release(sb));
            }
            AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(this.LJIILLIIL);
        } else {
            C1538380q1h c1538380q1h2 = this.LIZ;
            if (c1538380q1h2 != null && (c1538420q1l = c1538380q1h2.LIZLLL) != null) {
                String str5 = this.LJIIZILJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("===JSB normal execute:url:");
                sb2.append(this.LJIIL);
                sb2.append("===");
                c1538420q1l.LJ(str5, StringBuilderCache.release(sb2));
            }
            LJ();
        }
        if (!Intrinsics.areEqual(str, "none")) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((InterfaceC1426800n7j) Annie.LJIIIZ(InterfaceC1426800n7j.class, "host")).LJLIIL(this, str);
            ((InterfaceC1426800n7j) Annie.LJIIIZ(InterfaceC1426800n7j.class, str2)).LJLIIL(this, str);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
            String str6 = this.LJIIL;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cost", jElapsedRealtime2);
            JSONObject jSONObject2 = new JSONObject();
            AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(LIZLLL());
            if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str3 = c1429820nCb.LIZ) == null) {
                str3 = "88888";
            }
            jSONObject2.put("virtual_aid", str3);
            interfaceC1458630nx4LJZ.LIZIZ(null, "latch_reg_xbridge_cost", str6, null, jSONObject, null, jSONObject2, 0, null);
        }
        if (!this.LJIIJJI && (jsBridge2 = this.LIZJ) != null) {
            ((InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host")).LJJLIIIJJI(jsBridge2);
        }
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        DefaultMixMethodCache defaultMixMethodCache;
        C1538380q1h c1538380q1h;
        C1538420q1l c1538420q1l;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JsBridge2 jsBridge2 = this.LIZJ;
        if (jsBridge2 != null) {
            Boolean boolValueOf = Boolean.valueOf(jsBridge2.LJFF);
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue() && !this.LJIJ) {
                if ((Intrinsics.areEqual(name, "getStorage") || Intrinsics.areEqual(name, "setStorage")) && (c1538380q1h = this.LIZ) != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                    String str = this.LJIIZILJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("===registerMethod url:");
                    sb.append(this.LJIIL);
                    sb.append("  methodName:");
                    sb.append(name);
                    sb.append("===");
                    c1538420q1l.LJFF(str, "register_method", StringBuilderCache.release(sb));
                }
                JsBridge2 jsBridge22 = this.LIZJ;
                if (jsBridge22 != null) {
                    jsBridge22.LJFF(name, method);
                }
                this.LJ.add(name);
                ((InterfaceC1430010nCu) Annie.LJIIIZ(InterfaceC1430010nCu.class, "host")).registerMethod(name, method);
            }
        }
        if (this.LJIJJ && (defaultMixMethodCache = this.LJIJJLI) != null) {
            defaultMixMethodCache.LIZLLL(name, method);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> void sendJSEvent(java.lang.String r14, T r15) throws org.json.JSONException {
        /*
            r13 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.bytedance.ies.web.jsbridge2.JsBridge2 r0 = r13.LIZJ
            if (r0 == 0) goto Lbc
            boolean r0 = r0.LJFF
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lbc
            boolean r0 = r13.LJIJ
            if (r0 != 0) goto Lbc
            com.bytedance.ies.web.jsbridge2.JsBridge2 r0 = r13.LIZJ
            if (r0 == 0) goto L23
            r0.LJI(r14, r15)
        L23:
            X.0q1h r0 = r13.LIZ
            if (r0 == 0) goto L4a
            X.0q1l r3 = r0.LIZLLL
            if (r3 == 0) goto L4a
            java.lang.String r2 = r13.LJIIZILJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "x, eventName:"
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = ", url:"
            r1.append(r0)
            java.lang.String r0 = r13.LJIIL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.LJ(r2, r0)
        L4a:
            java.lang.String r0 = "onDegradeHappened"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r14)
            if (r0 == 0) goto Lbc
            X.0q1h r0 = r13.LIZ
            r12 = 0
            if (r0 == 0) goto L88
            java.lang.String r0 = r0.getBizKey()
            if (r0 == 0) goto L88
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.annie.ng.AnnieBizConfig> r1 = X.C1482800oa3.LIZJ     // Catch: java.lang.Exception -> L7c
            X.0q1h r0 = r13.LIZ     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.getBizKey()     // Catch: java.lang.Exception -> L7c
            if (r0 != 0) goto L6b
        L69:
            java.lang.String r0 = "webcast"
        L6b:
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> L7c
            com.bytedance.android.annie.ng.AnnieBizConfig r0 = (com.bytedance.android.annie.ng.AnnieBizConfig) r0     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L88
            X.0nCb r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L88
            java.lang.String r2 = r0.LIZ     // Catch: java.lang.Exception -> L7c
            if (r2 != 0) goto L8a
            goto L88
        L7c:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ann.br.JSBridgeManager"
            java.lang.String r2 = "sendJSEvent"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L88:
            java.lang.String r2 = "88888"
        L8a:
            java.lang.Class<X.0oZp> r1 = X.InterfaceC1482660oZp.class
            java.lang.String r0 = "host"
            X.02Xl r0 = com.bytedance.android.annie.Annie.LJIIIZ(r1, r0)
            X.0oZp r0 = (X.InterfaceC1482660oZp) r0
            X.0nx4 r3 = r0.LJZ()
            r4 = 0
            java.lang.String r5 = "annie_container_degrade_event"
            java.lang.String r6 = r13.LJIIL
            boolean r0 = r15 instanceof org.json.JSONObject
            if (r0 == 0) goto Ld7
            r7 = r15
            org.json.JSONObject r7 = (org.json.JSONObject) r7
        La4:
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            java.lang.String r0 = "virtual_aid"
            r10.put(r0, r2)
            r11 = 0
            X.0q1h r0 = r13.LIZ
            if (r0 == 0) goto Lb7
            java.lang.String r12 = r0.getMonitorID()
        Lb7:
            r8 = r4
            r9 = r4
            r3.LIZIZ(r4, r5, r6, r7, r8, r9, r10, r11, r12)
        Lbc:
            boolean r0 = r13.LJIJJ
            if (r0 == 0) goto Ld6
            java.lang.ref.WeakReference<com.bytedance.android.annie.api.card.IHybridComponent> r0 = r13.LJI
            if (r0 == 0) goto Ld6
            java.lang.Object r0 = r0.get()
            com.bytedance.android.annie.api.card.IHybridComponent r0 = (com.bytedance.android.annie.api.card.IHybridComponent) r0
            if (r0 == 0) goto Ld6
            if (r15 != 0) goto Ld3
            java.lang.Object r15 = new java.lang.Object
            r15.<init>()
        Ld3:
            r0.sendJsEvent(r14, r15)
        Ld6:
            return
        Ld7:
            r7 = r12
            goto La4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.bridge.JSBridgeManager.sendJSEvent(java.lang.String, java.lang.Object):void");
    }

    @Override // com.bytedance.android.annie.api.bridge.IJSBridgeManager
    public final void registerMethod(String name, BaseStatefulMethod.Provider method) {
        ConcurrentLinkedQueue<InterfaceC1409360mfb> concurrentLinkedQueue;
        C1538380q1h c1538380q1h;
        C1538420q1l c1538420q1l;
        ConcurrentLinkedQueue<InterfaceC1409360mfb> concurrentLinkedQueue2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JsBridge2 jsBridge2 = this.LIZJ;
        if (jsBridge2 != null) {
            Intrinsics.checkNotNull(jsBridge2);
            if (!jsBridge2.LJFF && !this.LJIJ) {
                if ((Intrinsics.areEqual(name, "getStorage") || Intrinsics.areEqual(name, "setStorage")) && (c1538380q1h = this.LIZ) != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                    String str = this.LJIIZILJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("===registerMethod url:");
                    sb.append(this.LJIIL);
                    sb.append("  methodName:");
                    sb.append(name);
                    sb.append("===");
                    c1538420q1l.LJFF(str, "register_method", StringBuilderCache.release(sb));
                }
                if ((method instanceof InterfaceC1409360mfb) && (concurrentLinkedQueue2 = this.LJIIIZ) != null) {
                    concurrentLinkedQueue2.add(method);
                }
                JsBridge2 jsBridge22 = this.LIZJ;
                if (jsBridge22 != null) {
                    jsBridge22.LJ(name, method);
                }
                this.LJ.add(name);
                ((InterfaceC1430010nCu) Annie.LJIIIZ(InterfaceC1430010nCu.class, "host")).registerMethod(name, method);
            }
        }
        if (this.LJIJJ) {
            if ((method instanceof InterfaceC1409360mfb) && (concurrentLinkedQueue = this.LJIIIZ) != null) {
                concurrentLinkedQueue.add(method);
            }
            DefaultMixMethodCache defaultMixMethodCache = this.LJIJJLI;
            if (defaultMixMethodCache != null) {
                defaultMixMethodCache.LIZJ(name, method);
            }
        }
    }

    public JSBridgeManager(AnnieXLiveContext annieContext, IHybridComponent hybridComponent, Context context) {
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ = new ConcurrentLinkedQueue<>();
        this.LJIIIZ = new ConcurrentLinkedQueue<>();
        this.LJIIJ = RegisterPolicy.DEFAULT;
        this.LJIIL = "";
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(1));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(2));
        this.LJIILL = true;
        this.LJIILLIIL = new FutureTask<>(new ACallableS417S0100000_30(this, 0));
        this.LJIIZILJ = "JSBridgeManager";
        this.LJIJI = new C1423070n1i();
        this.LIZIZ = annieContext;
        this.LJI = new WeakReference<>(hybridComponent);
        this.LJIJJ = true;
        this.LJIIIIZZ = new WeakReference<>(context);
    }

    public final JsBridge2 LIZJ(Context context, Environment environment, AbstractBridge abstractBridge, List<? extends IMethodInvocationListener> list, String str) {
        String str2;
        boolean z;
        C1429920nCl c1429920nCl;
        C1429920nCl c1429920nCl2;
        C1429920nCl c1429920nCl3;
        String bizKey;
        String str3 = "host";
        ((InterfaceC1429010nBI) Annie.LJIIIZ(InterfaceC1429010nBI.class, "host")).P2();
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-asyncJsbMethodAB>(...)");
        if (((Boolean) value).booleanValue()) {
            ((InterfaceC1429950nCo) Annie.LJIIIZ(InterfaceC1429950nCo.class, "host")).LJJLIIIJ(environment, new ALambdaS206S1100000_30(this, str, 0));
        }
        C1538380q1h c1538380q1h = this.LIZ;
        if (c1538380q1h != null && (bizKey = c1538380q1h.getBizKey()) != null) {
            str3 = bizKey;
        }
        environment.LJIL = str3;
        environment.setDebug(C1482800oa3.LIZIZ().LIZ.LIZ);
        environment.LJFF = context;
        environment.LIZJ = abstractBridge;
        ConcurrentHashMap<String, AnnieBizConfig> concurrentHashMap = C1482800oa3.LIZJ;
        AnnieBizConfig annieBizConfig = concurrentHashMap.get(environment.LIZ());
        String str4 = null;
        if (annieBizConfig != null && (c1429920nCl3 = annieBizConfig.LIZJ) != null) {
            str2 = c1429920nCl3.LIZ;
        } else {
            str2 = null;
        }
        environment.LJIIJJI = str2;
        AnnieBizConfig annieBizConfig2 = concurrentHashMap.get(environment.LIZ());
        if (annieBizConfig2 != null && (c1429920nCl2 = annieBizConfig2.LIZJ) != null) {
            str4 = c1429920nCl2.LIZIZ;
        }
        environment.setJsObjectName(str4);
        AnnieBizConfig annieBizConfig3 = concurrentHashMap.get(environment.LIZ());
        if (annieBizConfig3 != null && (c1429920nCl = annieBizConfig3.LIZJ) != null) {
            z = c1429920nCl.LIZJ;
        } else {
            z = false;
        }
        environment.setShouldFlattenData(z);
        if (C1429970nCq.LIZ()) {
            environment.disableAllPermissionCheck();
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.JSB_USE_CORRECT_PERMISSION_SETTING.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "JSB_USE_CORRECT_PERMISSION_SETTING.value");
        if (boolLIZ.booleanValue()) {
            Boolean boolLIZ2 = AnnieConfigSettingKeys.JSB_ENABLE_PERMISSION_CHECK.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "JSB_ENABLE_PERMISSION_CHECK.value");
            environment.enablePermissionCheck(boolLIZ2.booleanValue());
        }
        environment.addSafeHost((List) HybridDomainUtils.LIZ.getValue());
        environment.setDataConverter(new IDataConverter() { // from class: X.0n9l
            public final IDataConverter LIZ = ((InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host")).LJJLIIIJJIZ();
            public final Gson LIZIZ;

            {
                GsonBuilder gsonBuilderNewBuilder = new Gson().newBuilder();
                gsonBuilderNewBuilder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
                this.LIZIZ = gsonBuilderNewBuilder.create();
            }

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> String toRawData(T value2) {
                String rawData;
                Intrinsics.checkNotNullParameter(value2, "value");
                Class<?> cls = value2.getClass();
                if (!Intrinsics.areEqual(cls, JsonObject.class) && !Intrinsics.areEqual(cls, JsonArray.class)) {
                    if (Intrinsics.areEqual(cls, String.class)) {
                        return value2.toString();
                    }
                    if (value2 instanceof IResultModel) {
                        rawData = GsonProtectorUtils.toJson(this.LIZIZ, value2);
                    } else {
                        rawData = this.LIZ.toRawData(value2);
                    }
                    Intrinsics.checkNotNullExpressionValue(rawData, "{\n                      …                        }");
                    return rawData;
                }
                return value2.toString();
            }

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> T fromRawData(String data, Type type) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(type, "type");
                return (T) GsonProtectorUtils.fromJson(this.LIZIZ, data, type);
            }
        });
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            environment.addMethodInvocationListener((IMethodInvocationListener) it.next());
        }
        JsBridge2 jsBridge2Build = environment.build();
        Object value2 = this.LJIILJJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "<get-jsbMethodCallbackAB>(...)");
        if (((Boolean) value2).booleanValue()) {
            String bizKey2 = jsBridge2Build.LIZJ.LIZ();
            Intrinsics.checkNotNullExpressionValue(bizKey2, "bizKey");
            ((InterfaceC1423890n32) Annie.LJIIIZ(InterfaceC1423890n32.class, bizKey2)).LJJJJJ(jsBridge2Build, new ALambdaS237S1100000_30(str, jsBridge2Build, 0));
        }
        Intrinsics.checkNotNullExpressionValue(jsBridge2Build, "environment.apply {\n    …}\n            }\n        }");
        return jsBridge2Build;
    }

    public final void LIZIZ(IHybridComponent hybridComponent, Context context, final AbstractBridge abstractBridge, List<? extends IMethodInvocationListener> jsbListeners, String str, String xBridgeRegisterStrategy) throws JSONException {
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsbListeners, "jsbListeners");
        Intrinsics.checkNotNullParameter(xBridgeRegisterStrategy, "xBridgeRegisterStrategy");
        this.LJFF = hybridComponent;
        this.LJII = context;
        this.LJIIL = str;
        AbstractC1520060pY9 abstractC1520060pY9 = new AbstractC1520060pY9() { // from class: X.0nCn
            @Override // X.AbstractC1520060pY9
            public final View LIZIZ() {
                AbstractBridge abstractBridge2 = abstractBridge;
                if (abstractBridge2 != null) {
                    return abstractBridge2.getHybridView();
                }
                return null;
            }
        };
        C1520300pYX c1520300pYX = JsBridge2.LJI;
        JsBridge2 jsBridge2LIZJ = LIZJ(context, new Environment(abstractC1520060pY9), abstractBridge, jsbListeners, str);
        this.LIZJ = jsBridge2LIZJ;
        this.LIZLLL = JsBridge2IESSupport.from(null, jsBridge2LIZJ);
        if (this.LIZJ != null) {
            Set<JsBridge2> set = C1429930nCm.LIZ;
        }
        LJI(xBridgeRegisterStrategy, hybridComponent.getBizKey());
        JSBridgeService.INSTANCE.getClass();
        JSBridgeService.LLIIZ(this);
    }
}
