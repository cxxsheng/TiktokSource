package com.bytedance.android.live.core.utils.rxutils;

import X.C21080117Um;
import X.C624702Pa;
import Y.AFunctionS464S0100000_32;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.plugins.RxJavaPlugins;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RxCompatKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(20));

    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T> Observable<T> LIZ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable observableLIZLLL = RxUtilKt.LIZLLL(observable);
        final RxCompatKt$distinctUntilChangedCompat$1 rxCompatKt$distinctUntilChangedCompat$1 = (RxCompatKt$distinctUntilChangedCompat$1) new Function1<Pair<? extends T, ? extends T>, Boolean>() { // from class: com.bytedance.android.live.core.utils.rxutils.RxCompatKt$distinctUntilChangedCompat$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
                boolean z;
                Pair pair = (Pair) obj;
                Intrinsics.checkNotNullParameter(pair, "<destruct>");
                Object first = pair.getFirst();
                Object second = pair.getSecond();
                if (first != null && Intrinsics.areEqual(second, first)) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        Observable<T> observable2 = (Observable<T>) observableLIZLLL.filter(new Predicate(rxCompatKt$distinctUntilChangedCompat$1) { // from class: X.0sWP
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(rxCompatKt$distinctUntilChangedCompat$1, "function");
                this.a = rxCompatKt$distinctUntilChangedCompat$1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS464S0100000_32((Function1) AFLambdaS356S0000000_4.get$arr$(48), 3));
        Intrinsics.checkNotNullExpressionValue(observable2, "map(...)");
        return observable2;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T> ConnectableObservableCompat<T> LIZIZ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Object[] objArr = {observable};
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C624702Pa.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("io.reactivex.internal.operators.observable.ObservablePublish"), "create", C624702Pa.LJI(objArr)), null, C624702Pa.LJII(objArr));
        Intrinsics.checkNotNullExpressionValue(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "callStaticMethodOrThrow(...)");
        return new ConnectableObservableCompat<>((Observable) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T> Observable<T> LIZLLL(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        if (LiveFlavorUtils.isDouyin && ((Boolean) LIZ.getValue()).booleanValue()) {
            Observable<T> observableShare = observable.share();
            Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
            return observableShare;
        }
        Object objLIZIZ = C624702Pa.LIZIZ(LIZIZ(observable).a, "refCount", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(objLIZIZ, "callMethodOrThrow(...)");
        return (Observable) objLIZIZ;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static final Observable LIZJ(Observable observable, C21080117Um handler) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ObjectHelper.requireNonNull(handler, "handler is null");
        ObservableRetryWhen observableRetryWhen = new ObservableRetryWhen(observable, handler);
        RxJavaPlugins.onAssembly(observableRetryWhen);
        return observableRetryWhen;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T, R> Observable<R> concatMapCompat(Observable<T> observable, Function1<? super T, ? extends ObservableSource<R>> mapper) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Observable<R> observableConcatMap = observable.concatMap(new AFunctionS464S0100000_32((Function1) mapper, 3), 2);
        Intrinsics.checkNotNullExpressionValue(observableConcatMap, "concatMap(...)");
        return observableConcatMap;
    }
}
