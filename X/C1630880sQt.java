package X;

import com.bytedance.android.livesdk.livecommerce.utils.ObservableInterval;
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

/* renamed from: X.0sQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630880sQt {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new Observable<Object>() { // from class: X.0rnf
            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super Object> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                observer.onSubscribe(EmptyDisposable.NEVER);
            }
        };
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable LIZ(long j, long j2, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        ObjectHelper.requireNonNull(unit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        ObservableInterval observableInterval = new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), unit, schedulerComputation);
        RxJavaPlugins.onAssembly(observableInterval);
        return observableInterval;
    }
}
