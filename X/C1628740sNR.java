package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;

/* renamed from: X.0sNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628740sNR<T> extends AbstractObservableWithUpstream<T, T> {
    public final long a;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.source.subscribe(new C1628730sNQ(observer, this.a));
    }

    public C1628740sNR(ObservableSource<T> observableSource, long j) {
        super(observableSource);
        this.a = j;
    }
}
