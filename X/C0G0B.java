package X;

import Y.AConsumerS97S0100000_9;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0B, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0B {
    public static final <T> Observable<T> LIZ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableObserveOn = observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static final void LIZIZ(C0G80 c0g80, Observable observable) {
        Intrinsics.checkNotNullParameter(c0g80, "<this>");
        Intrinsics.checkNotNullParameter(observable, "observable");
        Intrinsics.checkNotNullExpressionValue(LIZ(observable).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(c0g80, (C0G80<Object>) 1023), 98), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(c0g80, (C0G80<Object>) 1024), 98)), "subscribe(...)");
    }
}
