package X;

import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927060a7h {
    public static final <T> Observable<T> LIZ(Observable<T> observable) {
        Scheduler schedulerMainThread;
        Intrinsics.checkNotNullParameter(observable, "<this>");
        if (WidgetFrameworkOptHelper.LIZJ()) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            schedulerMainThread = C945060aaj.a;
        } else {
            schedulerMainThread = AndroidSchedulers.mainThread();
        }
        Observable<T> observableObserveOn = observable.observeOn(schedulerMainThread);
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
