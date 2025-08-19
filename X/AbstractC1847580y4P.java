package X;

import Y.ACallableS65S0300000_36;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1847580y4P<T> extends MonitorPipeLine<T, T> {
    public abstract void LJ(T t2, C1847130y3g c1847130y3g);

    public abstract Scheduler LJFF();

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final Observable<T> LIZLLL(T t2, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable<T> observableSubscribeOn = Observable.fromCallable(new ACallableS65S0300000_36(shareContext, this, t2, 5)).subscribeOn(LJFF());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
