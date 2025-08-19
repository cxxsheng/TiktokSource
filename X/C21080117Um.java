package X;

import Y.AFunctionS475S0100000_43;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

/* renamed from: X.17Um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21080117Um implements Function<Observable<Throwable>, ObservableSource<?>> {
    public final int a;
    public final long b;
    public int c;
    public final C19872512iO d;

    @Override // io.reactivex.functions.Function
    public final ObservableSource<?> apply(Observable<Throwable> observable) {
        return observable.flatMap(new AFunctionS475S0100000_43(this, 15));
    }

    public C21080117Um(int i, long j) {
        this(i, j, new C19872512iO());
    }

    public C21080117Um(int i, long j, C19872512iO c19872512iO) {
        this.a = i <= 0 ? 1 : i;
        this.b = j <= 0 ? 500L : j;
        this.d = c19872512iO;
    }
}
