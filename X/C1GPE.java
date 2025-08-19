package X;

import Y.AActionS609S0100000_51;
import Y.AConsumerS138S0100000_51;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPE, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPE {
    public final Function1<Long, Unit> LIZ;
    public final long LIZIZ;
    public final TimeUnit LIZJ;
    public boolean LIZLLL;
    public final CompositeDisposable LJ;

    public final void LIZ() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        long j = this.LIZIZ;
        TimeUnit timeUnit = this.LIZJ;
        observableCompat.getClass();
        Observable observableLIZ = ObservableCompat.LIZ(0L, j, timeUnit);
        final ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(this, 25);
        RxUtilKt.LIZIZ(observableLIZ.filter(new Predicate(aLambdaS935S0100000_51) { // from class: X.1GPF
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS935S0100000_51, "function");
                this.a = aLambdaS935S0100000_51;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).doOnDispose(new AActionS609S0100000_51(this, 6)).doOnComplete(new AActionS609S0100000_51(this, 7)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 26), 13), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 27), 13)), this.LJ);
    }

    public C1GPE(Function1 task, long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.LIZ = task;
        this.LIZIZ = j;
        this.LIZJ = timeUnit;
        this.LJ = new CompositeDisposable();
    }
}
