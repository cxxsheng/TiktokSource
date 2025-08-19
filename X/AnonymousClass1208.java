package X;

import Y.AConsumerS126S0100000_39;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1208, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1208 {
    public static final <T> Observable<T> LIZIZ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableObserveOn = observable.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static final void LIZ(Disposable disposable, CompositeDisposable cd) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(cd, "cd");
        cd.add(disposable);
    }

    public static final <T> Disposable LIZJ(Observable<T> observable, Function1<? super T, Unit> onNext) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        return observable.subscribe(new AConsumerS126S0100000_39((Function1) onNext, 69), new AConsumerS126S0100000_39((Function1) AFLambdaS377S0000000_19.get$arr$(32), 69));
    }
}
