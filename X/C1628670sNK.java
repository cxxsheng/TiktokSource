package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;

/* renamed from: X.0sNK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628670sNK<T> extends AbstractObservableWithUpstream<T, T> {
    public final long a;
    public final T b;
    public final boolean c;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.source.subscribe(new C1628660sNJ(observer, this.a, this.b, this.c));
    }

    public C1628670sNK(ObservableSource<T> observableSource, long j, T t2, boolean z) {
        super(observableSource);
        this.a = j;
        this.b = t2;
        this.c = z;
    }
}
