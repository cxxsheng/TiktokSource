package X;

import Y.AFunctionS471S0100000_39;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

/* renamed from: X.12iM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19872312iM implements Function<Observable<Throwable>, ObservableSource<?>> {
    public final int a;
    public final long b;
    public int c;
    public final C19872412iN d;

    @Override // io.reactivex.functions.Function
    public final ObservableSource<?> apply(Observable<Throwable> observable) {
        return observable.flatMap(new AFunctionS471S0100000_39(this, 19));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.12iN] */
    public C19872312iM(int i) {
        ?? r2 = new Object() { // from class: X.12iN
        };
        this.a = i <= 0 ? 1 : i;
        this.b = 1000L;
        this.d = r2;
    }
}
