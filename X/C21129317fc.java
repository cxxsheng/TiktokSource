package X;

import Y.AActionS602S0100000_43;
import Y.ACallableS430S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS473S0100000_41;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS104S1100000_43;
import Y.AObjectS132S0000000_41;
import Y.AObjectS179S0300000_43;
import Y.AObjectS23S1000000_12;
import Y.AObjectS2S0600000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21129317fc<T> {
    public final String LIZ;
    public final Method LIZIZ;
    public final C21123917ek LIZJ;
    public final Type LIZLLL;
    public final Class<T> LJ;
    public final InterfaceC21122117eS LJFF;
    public final CenterServiceType LJI;
    public final String LJII;
    public final List<C21129917fi> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public String LJIIJ;

    public static C21130017fj LIZJ(C21129417fd c21129417fd, List list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) c21129417fd.LIZ);
            if (objFirstOrNull == null) {
                objFirstOrNull = new JsonObject();
            }
            return new C21130017fj(objFirstOrNull, c21129417fd.LIZIZ);
        }
        JsonObject jsonObject = new JsonObject();
        if (c21129417fd.LIZ != null) {
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C21129917fi c21129917fi = (C21129917fi) next;
                jsonObject.add(c21129917fi.LIZ, GsonProtectorUtils.toJsonTree(GsonHelper.get(), c21129417fd.LIZ.get(i), c21129917fi.LIZIZ));
                i = i2;
            }
        }
        return new C21130017fj(jsonObject, c21129417fd.LIZIZ);
    }

    public final Observable<JsonObject> LIZIZ(C21129417fd c21129417fd, boolean z) {
        InterfaceC21122117eS interfaceC21122117eS = this.LJFF;
        C21122217eT c21122217eT = InterfaceC21122117eS.LJJLJ;
        CenterServiceType centerServiceType = this.LJI;
        c21122217eT.getClass();
        Observable<JsonObject> observableLJJIIJ = interfaceC21122117eS.LJJIIJ(C21122217eT.LIZ(centerServiceType), this.LIZ, this.LJII, LIZJ(c21129417fd, this.LJIIIIZZ), z);
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        if (((Boolean) C0Q6A.LIZIZ.getValue(null, C0Q6A.LIZ[0])).booleanValue()) {
            Observable<JsonObject> observableSubscribeOn = observableLJJIIJ.subscribeOn(schedulerComputation);
            Intrinsics.checkNotNull(observableSubscribeOn);
            return observableSubscribeOn;
        }
        return observableLJJIIJ;
    }

    public final void LIZ(C21129417fd c21129417fd, CompositeDisposable compositeDisposable, final Function1<Object, Unit> function1, Function1<? super Throwable, Unit> function12, Function0<Unit> function0, Context context) {
        Observable observableOnErrorResumeNext;
        Function1 function13 = new Function1() { // from class: X.12eQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function1 function14 = function1;
                C21129317fc c21129317fc = this;
                JsonElement it = (JsonElement) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                Type type = c21129317fc.LIZLLL;
                Gson gson = GsonHelper.get();
                Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                Type type2 = actualTypeArguments[0];
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                    Intrinsics.checkNotNull(type2);
                }
                function14.invoke(GsonProtectorUtils.fromJson(gson, it, type2));
                return Unit.INSTANCE;
            }
        };
        if (AbstractC21123817ej.e.contains(this.LIZ)) {
            C21123917ek c21123917ek = this.LIZJ;
            String interfaceId = this.LIZ;
            c21123917ek.getClass();
            Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
            PublishSubject<Pair<String, InterfaceC21124217en>> publishSubject = c21123917ek.LIZJ;
            Observable observableDefer = Observable.defer(new ACallableS430S0100000_43(new AObjectS104S1100000_43(c21123917ek, interfaceId, 1), 0));
            Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(supplier)");
            Observable observableMerge = Observable.merge(publishSubject, observableDefer);
            Intrinsics.checkNotNullExpressionValue(observableMerge, "merge(sources1, sources2)");
            final AObjectS23S1000000_12 aObjectS23S1000000_12 = new AObjectS23S1000000_12(interfaceId, 0);
            Single<R> map = observableMerge.filter(new Predicate() { // from class: X.17fh
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object p0) {
                    Function1 function14 = aObjectS23S1000000_12;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return ((Boolean) function14.invoke(p0)).booleanValue();
                }
            }).firstOrError().map(new AFunctionS473S0100000_41((Object) new AObjectS132S0000000_41(1), 0));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            RxUtilKt.LIZIZ(map.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0600000_43(this, c21129417fd, function13, function12, function0, compositeDisposable, 1), 907)), compositeDisposable);
            return;
        }
        if (this.LJIIIZ.getValue() != null) {
            if (context == null) {
                observableOnErrorResumeNext = Observable.error(C21129117fa.LIZIZ("please provide context when call routerService", null));
                Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "error(...)");
            } else {
                observableOnErrorResumeNext = LIZIZ(c21129417fd, true).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 539), 120)).onErrorResumeNext(new AFunctionS475S0100000_43((Object) new AObjectS179S0300000_43(context, c21129417fd, (C21129317fc) this, 16), 122));
                Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "onErrorResumeNext(...)");
            }
            RxUtilKt.LIZIZ(observableOnErrorResumeNext.subscribe(new AConsumerS130S0100000_43((Function1) function1, 897), new AConsumerS130S0100000_43((Function1) function12, 899), new AActionS602S0100000_43(function0, 51)), compositeDisposable);
            return;
        }
        RxUtilKt.LIZIZ(LIZIZ(c21129417fd, false).subscribe(new AConsumerS130S0100000_43((Object) function13, 898), new AConsumerS130S0100000_43((Function1) function12, 900), new AActionS602S0100000_43(function0, 52)), compositeDisposable);
    }

    public C21129317fc(String interfaceId, Method method, C21123917ek serviceHub, Type returnType, Class returnRawType, C21123717ei centerService, CenterServiceType serviceType) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(serviceHub, "serviceHub");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(returnRawType, "returnRawType");
        Intrinsics.checkNotNullParameter(centerService, "centerService");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        this.LIZ = interfaceId;
        this.LIZIZ = method;
        this.LIZJ = serviceHub;
        this.LIZLLL = returnType;
        this.LJ = returnRawType;
        this.LJFF = centerService;
        this.LJI = serviceType;
        Annotation annotation = method.getAnnotation(BindsRpc.class);
        Intrinsics.checkNotNull(annotation);
        this.LJII = ((BindsRpc) annotation).rpcName();
        ArrayList arrayList = new ArrayList();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
        int length = parameterAnnotations.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Annotation[] annotationArr = parameterAnnotations[i];
            int i3 = i2 + 1;
            Type type = this.LIZIZ.getGenericParameterTypes()[i2];
            if (annotationArr != null) {
                int length2 = annotationArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length2) {
                        Annotation annotation2 = annotationArr[i4];
                        if (annotation2 instanceof RpcParam) {
                            if (annotation2 != null) {
                                Intrinsics.checkNotNull(annotation2, "null cannot be cast to non-null type com.bytedance.tools.kcp.aio.runtime.RpcParam");
                                String strParamName = ((RpcParam) annotation2).paramName();
                                Intrinsics.checkNotNull(type);
                                arrayList.add(new C21129917fi(strParamName, type));
                            }
                        } else {
                            i4++;
                        }
                    }
                }
            }
            i++;
            i2 = i3;
        }
        this.LJIIIIZZ = arrayList;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 239));
    }
}
