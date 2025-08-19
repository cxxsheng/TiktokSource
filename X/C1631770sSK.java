package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;

/* renamed from: X.0sSK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631770sSK<T> extends AbstractObservableWithUpstream<T, C1631820sSP<T>> {
    public C1631770sSK(ObservableSource<T> observableSource) {
        super(observableSource);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super C1631820sSP<T>> observer) {
        this.source.subscribe(new C1631670sSA(observer));
    }
}
