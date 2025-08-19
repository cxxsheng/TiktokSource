package X;

import Y.AFunctionS455S0100000_22;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Znl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914700Znl implements Function<Observable<Throwable>, ObservableSource<?>> {
    public int a;

    @Override // io.reactivex.functions.Function
    public final ObservableSource<?> apply(Observable<Throwable> observable) {
        Observable<Throwable> t2 = observable;
        Intrinsics.checkNotNullParameter(t2, "t");
        return t2.flatMap(new AFunctionS455S0100000_22(new ALambdaS906S0100000_22(this, 663), 19));
    }
}
