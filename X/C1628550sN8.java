package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;

/* renamed from: X.0sN8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628550sN8<T> extends AbstractObservableWithUpstream<T, T> {
    public C1628550sN8(ObservableSource<T> observableSource) {
        super(observableSource);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.source.subscribe(new C1628540sN7(observer));
    }
}
