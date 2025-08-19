package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;

/* renamed from: X.0s7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618970s7g<T> extends Observable<T> {
    public final ObservableSource<T> a;

    public C1618970s7g(ObservableSource<T> observableSource) {
        this.a = observableSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.a.subscribe(observer);
    }
}
