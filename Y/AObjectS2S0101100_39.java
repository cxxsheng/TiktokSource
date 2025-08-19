package Y;

import X.C19872712iQ;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes35.dex */
public class AObjectS2S0101100_39 implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS2S0101100_39 aObjectS2S0101100_39, Object obj) {
        int i = aObjectS2S0101100_39.i1;
        C19872712iQ c19872712iQ = (C19872712iQ) aObjectS2S0101100_39.l0;
        long j = aObjectS2S0101100_39.j2;
        Observable it = (Observable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.concatMap(new AFunctionS471S0100000_39((Object) new AObjectS2S0101100_39(i, c19872712iQ, j, 1), 21));
    }

    public static final Object invoke$1(AObjectS2S0101100_39 aObjectS2S0101100_39, Object obj) {
        final int i = aObjectS2S0101100_39.i1;
        final C19872712iQ c19872712iQ = (C19872712iQ) aObjectS2S0101100_39.l0;
        final long j = aObjectS2S0101100_39.j2;
        final Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Observable observableFromIterable = Observable.fromIterable(new IntRange(0, i));
        Intrinsics.checkNotNullExpressionValue(observableFromIterable, "fromIterable(iterable)");
        return observableFromIterable.concatMap(new AFunctionS471S0100000_39((Object) new Function1() { // from class: X.12iP
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int statusCode;
                int i2 = i;
                C19872712iQ c19872712iQ2 = c19872712iQ;
                Throwable t2 = throwable;
                long j2 = j;
                Integer retryCount = (Integer) obj2;
                Intrinsics.checkNotNullParameter(retryCount, "retryCount");
                if (retryCount.intValue() < i2 && c19872712iQ2 != null) {
                    Intrinsics.checkNotNull(t2);
                    int iIntValue = retryCount.intValue();
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exception=");
                    sb.append(t2.getMessage());
                    sb.append(" retryCount=");
                    sb.append(iIntValue);
                    C21223317um.LJ("ObservableRetryFunction", StringBuilderCache.release(sb), null);
                    if (!(t2 instanceof NetworkErrorException) || 500 > (statusCode = ((NetworkErrorException) t2).getStatusCode()) || statusCode >= 600) {
                        Scheduler schedulerComputation = Schedulers.computation();
                        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                        Observable<Long> observableTimer = Observable.timer(j2, TimeUnit.MILLISECONDS, schedulerComputation);
                        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                        return observableTimer;
                    }
                }
                Intrinsics.checkNotNull(t2);
                Observable observableError = Observable.error(t2);
                Intrinsics.checkNotNullExpressionValue(observableError, "error(throwable)");
                return observableError;
            }
        }, 22));
    }

    public AObjectS2S0101100_39(int i, C19872712iQ c19872712iQ, long j, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = c19872712iQ;
        this.j2 = j;
    }
}
