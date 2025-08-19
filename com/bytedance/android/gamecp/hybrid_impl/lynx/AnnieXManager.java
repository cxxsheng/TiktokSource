package com.bytedance.android.gamecp.hybrid_impl.lynx;

import X.AbstractC1418470muI;
import X.AbstractC2323601Fqd;
import X.C1884220z1V;
import X.C1884350z1i;
import X.C19650711ni;
import X.C1EWE;
import X.C2323611Fqe;
import X.C965380b7V;
import X.InterfaceC19717211yR;
import Y.AConsumerS126S0100000_39;
import Y.AOSubscribeS763S0100000_12;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.jsbfinder.Jsb2MethodFinder;
import com.bytedance.android.gamecp.hybrid_impl.lynx.AnnieXManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public final class AnnieXManager {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final Map<String, BaseStatefulMethod.Provider> LIZJ = new LinkedHashMap();
    public static final Map<String, BaseStatelessMethod<?, ?>> LIZLLL = new LinkedHashMap();

    public static void LJ() {
        AtomicBoolean atomicBoolean = LIZIZ;
        if (atomicBoolean.get()) {
            return;
        }
        C1EWE.LIZIZ(4, "GameCpAnnieXManager", "registerMethodToLive");
        HostProxy.getHostService().getBrowserService().LJLJL(new AbstractC1418470muI() { // from class: X.0nC2
            @Override // X.AbstractC1418470muI
            public final Map LIZ(C1418110mti manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return AnnieXManager.LIZJ;
            }

            @Override // X.AbstractC1418470muI
            public final Map LIZIZ(C1418110mti manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return AnnieXManager.LIZLLL;
            }
        });
        atomicBoolean.compareAndSet(false, true);
    }

    public static void LIZJ(Context context) {
        AtomicBoolean atomicBoolean = LIZ;
        if (atomicBoolean.get()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HostProxy.getHostService().getBrowserService().initAnnie();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAnnie duration: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1EWE.LIZIZ(4, "GameCpAnnieXManager", StringBuilderCache.release(sb));
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initAnnie + ensureLynxInitialized duration: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1EWE.LIZIZ(4, "GameCpAnnieXManager", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("initAnnie + ensureLynxInitialized + initMethod duration: ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1EWE.LIZIZ(4, "GameCpAnnieXManager", StringBuilderCache.release(sb3));
        atomicBoolean.compareAndSet(false, true);
    }

    public static void LIZLLL(AnnieXLynxView annieXLynxView, Function1 function1) {
        Object objLJLIIL = HostProxy.getHostService().getBrowserService().LJLIIL(annieXLynxView);
        if (objLJLIIL == null) {
            objLJLIIL = new ContextProviderFactory();
        }
        if (!(objLJLIIL instanceof ContextProviderFactory)) {
            return;
        }
        if (C19650711ni.LIZ.getValue().LIZIZ()) {
            ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS556S0200000_31(function1, (Function1<? super ContextProviderFactory, Unit>) objLJLIIL, (Object) 4), 31, null);
        } else {
            function1.invoke(objLJLIIL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, io.reactivex.disposables.Disposable] */
    public static void LIZIZ(Context context, InterfaceC19717211yR interfaceC19717211yR) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C19650711ni.LIZ.getValue().LIZ()) {
            if (interfaceC19717211yR != null) {
                interfaceC19717211yR.LIZ("enableAnnieX = false", false);
            }
        } else if (LIZ.get()) {
            if (interfaceC19717211yR != null) {
                interfaceC19717211yR.LIZ("init success, hasInit = true", true);
            }
        } else {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = Observable.create(new AOSubscribeS763S0100000_12(context, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() { // from class: X.024r
                @Override // io.reactivex.functions.Action
                public final void run() {
                    Disposable disposable = objectRef.element;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            }).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(interfaceC19717211yR, 340), 77), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(interfaceC19717211yR, 341), 77));
        }
    }

    public static AnnieXLynxView LIZ(Context context, String schema, Map map, final Map map2, final Map map3, String str, Function1 function1, final AbstractC2323601Fqd abstractC2323601Fqd) throws NumberFormatException {
        boolean z;
        TemplateData templateDataFromMap;
        final C1884220z1V c1884220z1V;
        String str2 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!LIZ.get()) {
            C1EWE.LIZIZ(4, "GameCpAnnieXManager", "createAnnieXLynxView hasInit = false");
            LIZJ(context);
            UtilityKotlinExtentionsKt.LJI(0L, false, false, AFLambdaS337S0000000_39.get$arr$(158));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Uri uri = Uri.parse(schema);
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        Intrinsics.checkNotNull(uri);
        browserService.LJJIJ(context, uri);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter == null) {
                queryParameter = "";
            }
            linkedHashMap.put("location", queryParameter);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.ann76", "cannxlyvinn", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(linkedHashMap);
        LynxViewBuilderParams uri2 = LynxViewBuilderParams.Companion.parseUri(uri);
        ArrayList arrayList = new ArrayList();
        for (Object obj : HostProxy.getHostService().getBrowserService().getBehaviorList()) {
            if (obj instanceof Behavior) {
                arrayList.add(obj);
            }
        }
        arrayList.addAll(GameCpBehaviorProvider.getBehaviorList());
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("webcast", linkedHashMap2, LynxViewBuilderParams.copy$default(uri2, false, null, null, null, 0, 0, 0.0f, false, false, null, false, 0, 0, arrayList, null, null, null, false, false, false, false, null, false, 0.0f, 16769023, null), false);
        if (map != null && (!map.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        IAnnieXLifeCycle iAnnieXLifeCycle = null;
        if (z) {
            templateDataFromMap = TemplateData.fromMap(map);
        } else {
            templateDataFromMap = null;
        }
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, templateDataFromMap, linkedHashMap, "annieXCard");
        final AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApi.INSTANCE.createLynxView(context, annieXLynxModelBuild);
        final Jsb2MethodFinder jsb2MethodFinder = new Jsb2MethodFinder();
        final Function1<ContextProviderFactory, Unit> function12 = new Function1<ContextProviderFactory, Unit>() { // from class: com.bytedance.android.gamecp.hybrid_impl.lynx.AnnieXManager$createAnnieXLynxViewInner$registerMethodAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContextProviderFactory contextProviderFactory) {
                ContextProviderFactory factory = contextProviderFactory;
                Intrinsics.checkNotNullParameter(factory, "factory");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Map<String, BaseStatefulMethod.Provider> map4 = map2;
                if (map4 != null) {
                    Jsb2MethodFinder jsb2MethodFinder2 = jsb2MethodFinder;
                    for (Map.Entry<String, BaseStatefulMethod.Provider> entry : map4.entrySet()) {
                        String name = entry.getKey();
                        BaseStatefulMethod.Provider method = entry.getValue();
                        jsb2MethodFinder2.getClass();
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(method, "method");
                        jsb2MethodFinder2.LIZIZ = factory;
                        ((Map) jsb2MethodFinder2.LIZJ.getValue()).put(name, method);
                    }
                }
                Map<String, BaseStatelessMethod<?, ?>> map5 = map3;
                if (map5 != null) {
                    Jsb2MethodFinder jsb2MethodFinder3 = jsb2MethodFinder;
                    for (Map.Entry<String, BaseStatelessMethod<?, ?>> entry2 : map5.entrySet()) {
                        jsb2MethodFinder3.registerMethod(entry2.getKey(), entry2.getValue(), factory);
                    }
                }
                Jsb2MethodFinder jsb2MethodFinder4 = jsb2MethodFinder;
                for (Map.Entry entry3 : ((LinkedHashMap) AnnieXManager.LIZJ).entrySet()) {
                    Object name2 = entry3.getKey();
                    Object method2 = entry3.getValue();
                    jsb2MethodFinder4.getClass();
                    Intrinsics.checkNotNullParameter(name2, "name");
                    Intrinsics.checkNotNullParameter(method2, "method");
                    jsb2MethodFinder4.LIZIZ = factory;
                    ((Map) jsb2MethodFinder4.LIZJ.getValue()).put(name2, method2);
                }
                Jsb2MethodFinder jsb2MethodFinder5 = jsb2MethodFinder;
                for (Map.Entry entry4 : ((LinkedHashMap) AnnieXManager.LIZLLL).entrySet()) {
                    jsb2MethodFinder5.registerMethod((String) entry4.getKey(), (BaseStatelessMethod) entry4.getValue(), factory);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register method duration:  ");
                sb.append(jCurrentTimeMillis3);
                C1EWE.LIZIZ(4, "GameCpAnnieXManager", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        };
        annieXLynxViewCreateLynxView.addCustomMethodFinder(jsb2MethodFinder, 0);
        C965380b7V value = C1884350z1i.LIZ.getValue();
        if (!value.LIZ()) {
            GameCPLogger.LIZIZ("HybridCardRecyclePool", "hookImageInterceptor: fail, switch is close.");
            if (abstractC2323601Fqd != null) {
                iAnnieXLifeCycle = new AbstractC2323601Fqd() { // from class: X.11yP
                    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str3) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str3);
                        abstractC2323601Fqd.onLoadFailed(annieXLynxView, str3);
                    }

                    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri3, AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri3, annieXLynxView);
                        abstractC2323601Fqd.onLoadUriSuccess(uri3, annieXLynxView);
                        AnnieXManager.LIZLLL(annieXLynxView, function12);
                    }

                    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFail(Uri uri3, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri3, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onLoadFail(uri3, e);
                        abstractC2323601Fqd.onLoadFail(uri3, e);
                    }
                };
            }
        } else {
            Map<String, C1884220z1V> mapLIZLLL = value.LIZLLL();
            if (mapLIZLLL != null && (c1884220z1V = mapLIZLLL.get(str2)) != null && c1884220z1V.LIZIZ()) {
                final LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        Object value2 = entry.getValue();
                        if (value2 != null) {
                            linkedHashMap3.put(entry.getKey(), value2);
                        }
                    }
                }
                if (str2 == null) {
                    str2 = "";
                }
                final String str3 = str2;
                iAnnieXLifeCycle = new C2323611Fqe(abstractC2323601Fqd, c1884220z1V, linkedHashMap3, str3) { // from class: X.11yQ
                    @Override // X.C2323611Fqe, X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri3, AnnieXLynxView annieXLynxView) {
                        super.onLoadUriSuccess(uri3, annieXLynxViewCreateLynxView);
                        AnnieXManager.LIZLLL(annieXLynxViewCreateLynxView, function12);
                    }
                };
            } else {
                GameCPLogger.LIZIZ("HybridCardRecyclePool", "hookImageInterceptor: fail, memory switch is close.");
                if (abstractC2323601Fqd != null) {
                    iAnnieXLifeCycle = new AbstractC2323601Fqd() { // from class: X.11yP
                        @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                        public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str32) {
                            IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str32);
                            abstractC2323601Fqd.onLoadFailed(annieXLynxView, str32);
                        }

                        @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                        public final void onLoadUriSuccess(Uri uri3, AnnieXLynxView annieXLynxView) {
                            IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri3, annieXLynxView);
                            abstractC2323601Fqd.onLoadUriSuccess(uri3, annieXLynxView);
                            AnnieXManager.LIZLLL(annieXLynxView, function12);
                        }

                        @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                        public final void onLoadFail(Uri uri3, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri3, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onLoadFail(uri3, e);
                            abstractC2323601Fqd.onLoadFail(uri3, e);
                        }
                    };
                }
            }
        }
        if ((iAnnieXLifeCycle instanceof C2323611Fqe) && function1 != null) {
            function1.invoke(new Triple(Boolean.TRUE, "success", iAnnieXLifeCycle));
        }
        annieXLynxViewCreateLynxView.markOpenTime(annieXLynxModelBuild, Long.valueOf(jCurrentTimeMillis));
        annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, iAnnieXLifeCycle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createAnnieXLynxView duration:  ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1EWE.LIZIZ(4, "GameCpAnnieXManager", StringBuilderCache.release(sb));
        return annieXLynxViewCreateLynxView;
    }
}
