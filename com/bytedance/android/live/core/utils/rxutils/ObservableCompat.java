package com.bytedance.android.live.core.utils.rxutils;

import X.C1606530rnc;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ObservableCompat {
    public static final ObservableCompat LIZ = new ObservableCompat();
    public static final C1606530rnc LIZIZ = new Observable<Object>() { // from class: X.0rnc
        @Override // io.reactivex.Observable
        public final void subscribeActual(Observer<? super Object> observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            observer.onSubscribe(EmptyDisposable.NEVER);
        }
    };

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Observable<T> never() {
        C1606530rnc c1606530rnc = LIZIZ;
        Intrinsics.checkNotNull(c1606530rnc, "null cannot be cast to non-null type io.reactivex.Observable<T of com.bytedance.android.live.core.utils.rxutils.ObservableCompat.never>");
        RxJavaPlugins.onAssembly(c1606530rnc);
        Intrinsics.checkNotNullExpressionValue(c1606530rnc, "onAssembly(...)");
        return c1606530rnc;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable LIZJ(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        return LIZIZ(j, j, unit, schedulerComputation);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable LIZ(long j, long j2, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        return LIZIZ(j, j2, unit, schedulerComputation);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable LIZIZ(long j, long j2, TimeUnit unit, Scheduler scheduler) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        ObjectHelper.requireNonNull(unit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableInterval observableInterval = new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), unit, scheduler);
        RxJavaPlugins.onAssembly(observableInterval);
        return observableInterval;
    }
}
