package X;

import Y.AOSubscribeS70S0400000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS510S0100000_31;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.android.live.revenue.platform.container.impl.RpcMethodImpl$invoke$2$2;
import com.bytedance.android.live.revenue.platform.container.impl.RpcMethodImpl$invoke$3$2;
import com.bytedance.android.live.revenue.platform.container.impl.RpcMethodImpl$invoke$3$3;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.17ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21123717ei extends AbstractC21123817ej implements C07VH {
    public final C17AI f;
    public final Map<Method, C21129317fc<?>> g;
    public final CompositeDisposable h;

    @Override // X.C07VH
    public final void onStop() {
        this.h.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind(this.f.qk(new InterfaceC1417900mtN() { // from class: X.0qhm
            @Override // X.InterfaceC1417910mtO
            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                return C1417660msz.LIZ(iJSBridgeManager);
            }

            @Override // X.InterfaceC1417910mtO
            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                return C1417660msz.LIZIZ(iJSBridgeManager);
            }

            @Override // X.InterfaceC1417900mtN
            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1417900mtN
            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                IHybridComponent.HybridType hybridType;
                Intrinsics.checkNotNullParameter(manager, "manager");
                IHybridComponent hybridComponent = manager.getHybridComponent();
                if (hybridComponent != null) {
                    hybridType = hybridComponent.hybridType();
                } else {
                    hybridType = null;
                }
                if (hybridType != IHybridComponent.HybridType.LYNX) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (hybridComponent instanceof BaseHybridComponent) {
                    Pair<Disposable, C21133517gI> pairLIZIZ = C21093217Zn.LIZIZ(new C21133917gM(new C1564460qhl(manager), new AObjectS510S0100000_31(hybridComponent, 2)), new C1546310qEU(hybridComponent), manager.getActivity(), new AObjectS510S0100000_31(hybridComponent, 3));
                    final Disposable first = pairLIZIZ.getFirst();
                    final C21133517gI second = pairLIZIZ.getSecond();
                    ((BaseHybridComponent) hybridComponent).registerLifecycleCallback(new C1538050q1A() { // from class: X.0qCe
                        @Override // X.C1538050q1A, X.InterfaceC1538090q1E
                        public final void onRelease() {
                            first.dispose();
                        }

                        {
                            super(null);
                        }
                    });
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("rpcChannelMessage", new BaseStatefulMethod.Provider() { // from class: X.17gZ
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            C21134817gV c21134817gV = second.g;
                            Intrinsics.checkNotNullParameter(c21134817gV, "<this>");
                            return new C21135317ga(c21134817gV);
                        }
                    }), TuplesKt.to("rpcChannelMessageV2", new BaseStatefulMethod.Provider() { // from class: X.17gc
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            C21134817gV c21134817gV = second.h;
                            Intrinsics.checkNotNullParameter(c21134817gV, "<this>");
                            return new C21135317ga(c21134817gV);
                        }
                    }));
                }
                return MapsKt__MapsKt.emptyMap();
            }
        }), this.h);
    }

    public C21123717ei(C17AI hybridService) {
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        this.f = hybridService;
        this.g = new LinkedHashMap();
        this.h = new CompositeDisposable();
    }

    @Override // X.InterfaceC21093617Zr
    public final <SERVICE> SERVICE LJIIJ(KClass<SERVICE> service, final CenterServiceType centerServiceType) {
        final String strServiceFullName;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(centerServiceType, "centerServiceType");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        SERVICE service2 = (SERVICE) linkedHashMap.get(service);
        if (service2 == null) {
            Class javaClass = JvmClassMappingKt.getJavaClass((KClass) service);
            BindsService bindsService = (BindsService) javaClass.getAnnotation(BindsService.class);
            if (bindsService != null) {
                strServiceFullName = bindsService.serviceFullName();
            } else {
                strServiceFullName = null;
            }
            Intrinsics.checkNotNull(strServiceFullName);
            service2 = (SERVICE) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(javaClass.getClassLoader(), new Class[]{javaClass}, new InvocationHandler() { // from class: X.17fe
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
                /* JADX WARN: Type inference failed for: r7v4, types: [java.util.ArrayList] */
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    Object next;
                    ?? args;
                    AioCallContext aioCallContext;
                    List listFilterNotNull;
                    C21123717ei c21123717ei = this.a;
                    String str = strServiceFullName;
                    CenterServiceType centerServiceType2 = centerServiceType;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    final Context context = null;
                    if (objArr != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(objArr)) != null) {
                        Iterator it = listFilterNotNull.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            if (next instanceof AioCallContext) {
                                break;
                            }
                        }
                        next = null;
                    } else {
                        next = null;
                    }
                    if ((next instanceof AioCallContext) && (aioCallContext = (AioCallContext) next) != null) {
                        context = (Context) aioCallContext.get(C21093317Zo.LIZ.LIZ());
                    }
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) c21123717ei.g;
                    Object c21129317fc = linkedHashMap2.get(method);
                    if (c21129317fc == null) {
                        Intrinsics.checkNotNull(method);
                        C21123917ek c21123917ek = c21123717ei.b;
                        Type genericReturnType = method.getGenericReturnType();
                        Intrinsics.checkNotNullExpressionValue(genericReturnType, "getGenericReturnType(...)");
                        Class<?> returnType = method.getReturnType();
                        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                        c21129317fc = new C21129317fc(str, method, c21123917ek, genericReturnType, returnType, c21123717ei, centerServiceType2);
                        linkedHashMap2.put(method, c21129317fc);
                    }
                    final C21129317fc c21129317fc2 = (C21129317fc) c21129317fc;
                    if (objArr != null) {
                        args = new ArrayList();
                        for (Object obj2 : objArr) {
                            if (!(obj2 instanceof AioCallContext)) {
                                args.add(obj2);
                            }
                        }
                    } else {
                        args = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(args, "args");
                    final C21129417fd c21129417fd = new C21129417fd(args, jCurrentTimeMillis);
                    final CompositeDisposable compositeDisposable = new CompositeDisposable();
                    GenericDeclaration genericDeclaration = c21129317fc2.LJ;
                    if (Intrinsics.areEqual(genericDeclaration, Observable.class)) {
                        Observable observableCreate = Observable.create(new AOSubscribeS70S0400000_43(compositeDisposable, c21129317fc2, c21129417fd, context, 0));
                        Intrinsics.checkNotNull(observableCreate, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.platform.container.impl.RpcMethodImpl");
                        return observableCreate;
                    }
                    if (Intrinsics.areEqual(genericDeclaration, Single.class)) {
                        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.17ff
                            @Override // io.reactivex.SingleOnSubscribe
                            public final void subscribe(SingleEmitter emitter) {
                                CompositeDisposable compositeDisposable2 = compositeDisposable;
                                C21129317fc c21129317fc3 = c21129317fc2;
                                C21129417fd c21129417fd2 = c21129417fd;
                                Context context2 = context;
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                emitter.setDisposable(compositeDisposable2);
                                c21129317fc3.LIZ(c21129417fd2, compositeDisposable2, new AObjectS332S0100000_43(emitter, 537), new RpcMethodImpl$invoke$2$2(emitter), new AObjectS46S0000000_43(367), context2);
                            }
                        });
                        Intrinsics.checkNotNull(singleCreate, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.platform.container.impl.RpcMethodImpl");
                        return singleCreate;
                    }
                    if (Intrinsics.areEqual(genericDeclaration, Maybe.class)) {
                        Maybe maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: X.17fg
                            @Override // io.reactivex.MaybeOnSubscribe
                            public final void subscribe(MaybeEmitter emitter) {
                                CompositeDisposable compositeDisposable2 = compositeDisposable;
                                C21129317fc c21129317fc3 = c21129317fc2;
                                C21129417fd c21129417fd2 = c21129417fd;
                                Context context2 = context;
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                emitter.setDisposable(compositeDisposable2);
                                c21129317fc3.LIZ(c21129417fd2, compositeDisposable2, new AObjectS332S0100000_43(emitter, 536), new RpcMethodImpl$invoke$3$2(emitter), new RpcMethodImpl$invoke$3$3(emitter), context2);
                            }
                        });
                        Intrinsics.checkNotNull(maybeCreate, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.platform.container.impl.RpcMethodImpl");
                        return maybeCreate;
                    }
                    if (!Intrinsics.areEqual(genericDeclaration, Void.TYPE) && !Intrinsics.areEqual(genericDeclaration, Unit.class)) {
                        throw new IllegalArgumentException("return type is not observable or single or maybe");
                    }
                    c21129317fc2.LIZ(c21129417fd, compositeDisposable, new AObjectS134S0000000_43(264), new AObjectS134S0000000_43(266), new AObjectS46S0000000_43(366), context);
                    return Unit.INSTANCE;
                }
            });
            Intrinsics.checkNotNull(service2, "null cannot be cast to non-null type SERVICE of com.bytedance.android.live.revenue.platform.container.impl.AioLinkRpcServiceImpl.createInstanceProxy");
            linkedHashMap.put(service, service2);
        }
        Intrinsics.checkNotNull(service2, "null cannot be cast to non-null type SERVICE of com.bytedance.android.live.revenue.platform.container.impl.AioLinkRpcServiceImpl.getRpcService");
        return service2;
    }
}
