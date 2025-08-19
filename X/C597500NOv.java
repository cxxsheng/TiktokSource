package X;

import Y.AConsumerS101S0100000_14;
import android.os.SystemClock;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597500NOv extends C0NL4 {
    public final Function0<WindowLayoutType> LIZ;
    public final Function0<Unit> LIZIZ;
    public Disposable LIZJ;
    public WindowLayoutType LIZLLL;
    public long LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C597500NOv(Function0<? extends WindowLayoutType> layoutTypeFetcher, Function0<Unit> changedNotifier) {
        Intrinsics.checkNotNullParameter(layoutTypeFetcher, "layoutTypeFetcher");
        Intrinsics.checkNotNullParameter(changedNotifier, "changedNotifier");
        this.LIZ = layoutTypeFetcher;
        this.LIZIZ = changedNotifier;
    }

    @Override // X.C0NL4
    public final void LIZ(C0NL6<? extends C0NPE> holder, C0NPE vo, int i) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(vo, "vo");
        if (this.LIZLLL != this.LIZ.invoke() || SystemClock.elapsedRealtime() - this.LJ > 1000) {
            this.LIZLLL = this.LIZ.invoke();
            this.LJ = SystemClock.elapsedRealtime();
            Disposable disposable2 = this.LIZJ;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZJ) != null) {
                disposable.dispose();
            }
            Observable<Long> observableTimer = Observable.timer(1000L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            this.LIZJ = SchedulerUtilKt.io2main(observableTimer).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 501), 107), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(ReportExperiment.MASK_REPORT), 107));
        }
    }
}
