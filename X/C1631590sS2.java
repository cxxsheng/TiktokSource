package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableRetryPredicate;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sS2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631590sS2<T> {
    public final Observable<T> LIZ;

    public C1631590sS2(Observable<T> observable) {
        this.LIZ = observable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> LJI(long j) {
        C1632140sSv c1632140sSv = Functions.LJII;
        if (j >= 0) {
            ObjectHelper.requireNonNull(c1632140sSv, "predicate is null");
            ObservableRetryPredicate observableRetryPredicate = new ObservableRetryPredicate(this.LIZ, j, c1632140sSv);
            RxJavaPlugins.onAssembly(observableRetryPredicate);
            return observableRetryPredicate;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("times >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> LIZLLL(long j, TimeUnit timeUnit) {
        return LIZJ(j, j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<List<T>> LIZ(long j, TimeUnit timeUnit) {
        Scheduler schedulerComputation = Schedulers.computation();
        Callable callableAsCallable = ArrayListSupplier.asCallable();
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        ObjectHelper.requireNonNull(callableAsCallable, "bufferSupplier is null");
        ObjectHelper.LIZIZ(UserPublishActiveness.INVALID_VALUE, "count");
        C1632930sUC c1632930sUC = new C1632930sUC(this.LIZ, j, j, timeUnit, schedulerComputation, callableAsCallable, UserPublishActiveness.INVALID_VALUE, false);
        RxJavaPlugins.onAssembly(c1632930sUC);
        return c1632930sUC;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> LIZIZ(long j, long j2, TimeUnit timeUnit) {
        return LIZJ(j, j2, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable<Long> LIZJ(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableInterval observableInterval = new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, scheduler);
        RxJavaPlugins.onAssembly(observableInterval);
        return observableInterval;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> LJ(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return LJFF(j, j2, j3, j4, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable<Long> LJFF(long j, long j2, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler) {
        if (j2 >= 0) {
            if (j2 == 0) {
                return Observable.empty().delay(j3, timeUnit, scheduler);
            }
            long j5 = j + (j2 - 1);
            if (j > 0 && j5 < 0) {
                throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
            }
            ObjectHelper.requireNonNull(timeUnit, "unit is null");
            ObjectHelper.requireNonNull(scheduler, "scheduler is null");
            ObservableIntervalRange observableIntervalRange = new ObservableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, scheduler);
            RxJavaPlugins.onAssembly(observableIntervalRange);
            return observableIntervalRange;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(j2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
