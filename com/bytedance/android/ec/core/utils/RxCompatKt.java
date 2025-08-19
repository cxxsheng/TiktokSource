package com.bytedance.android.ec.core.utils;

import Y.AFunctionS447S0100000_14;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RxCompatKt {
    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T> Observable<T> retryCompat(Observable<T> observable, long j) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        ObservableRetryPredicate observableRetryPredicate = new ObservableRetryPredicate(observable, j);
        RxJavaPlugins.onAssembly(observableRetryPredicate);
        return observableRetryPredicate;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T, R> Observable<R> concatMapCompat(Observable<T> observable, Function1<? super T, ? extends ObservableSource<R>> mapper) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Observable<R> observableConcatMap = observable.concatMap(new AFunctionS447S0100000_14(mapper, 0), 2);
        Intrinsics.checkNotNullExpressionValue(observableConcatMap, "concatMap(...)");
        return observableConcatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T> Completable concatMapCompletableCompat(Observable<T> observable, Function1<? super T, ? extends CompletableSource> mapper) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Completable completableConcatMapCompletable = observable.concatMapCompletable(new AFunctionS447S0100000_14(mapper, 0), 2);
        Intrinsics.checkNotNullExpressionValue(completableConcatMapCompletable, "concatMapCompletable(...)");
        return completableConcatMapCompletable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T> Observable<T> retryWhenCompat(Observable<T> observable, Function<? super Observable<Throwable>, ? extends ObservableSource<?>> handler) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ObjectHelper.requireNonNull(handler, "handler is null");
        ObservableRetryWhenCompat observableRetryWhenCompat = new ObservableRetryWhenCompat(observable, handler);
        RxJavaPlugins.onAssembly(observableRetryWhenCompat);
        return observableRetryWhenCompat;
    }
}
