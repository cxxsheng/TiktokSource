package com.bytedance.android.ec.core.utils;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ObservableCompat {
    public static final ObservableCompat INSTANCE = new ObservableCompat();

    static {
        new Observable<Object>() { // from class: X.0rne
            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super Object> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                observer.onSubscribe(EmptyDisposable.NEVER);
            }
        };
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<Long> interval(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        return interval(j, j, unit, schedulerComputation);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<Long> interval(long j, long j2, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        return interval(j, j2, unit, schedulerComputation);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<Long> interval(long j, long j2, TimeUnit unit, Scheduler scheduler) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        ObjectHelper.requireNonNull(unit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableInterval observableInterval = new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), unit, scheduler);
        RxJavaPlugins.onAssembly(observableInterval);
        return observableInterval;
    }
}
