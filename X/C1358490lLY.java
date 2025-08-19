package X;

import Y.AFunctionS462S0100000_29;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

/* renamed from: X.0lLY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358490lLY implements Function<Observable<Throwable>, ObservableSource<?>> {
    public int a = 1;

    @Override // io.reactivex.functions.Function
    public final ObservableSource<?> apply(Observable<Throwable> observable) {
        return observable.flatMap(new AFunctionS462S0100000_29(this, 39));
    }
}
