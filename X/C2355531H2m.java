package X;

import Y.AFunctionS482S0100000_51;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1H2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355531H2m implements Function<Observable<? extends Throwable>, Observable<?>> {
    public final int a;
    public final List<Integer> b;
    public int c;
    public final TimeUnit d;

    @Override // io.reactivex.functions.Function
    public final Observable<?> apply(Observable<? extends Throwable> observable) {
        return observable.flatMap(new AFunctionS482S0100000_51(this, 21));
    }

    public C2355531H2m(int i, List<Integer> list, TimeUnit timeUnit) {
        this.a = i;
        this.b = list;
        this.d = timeUnit;
    }
}
