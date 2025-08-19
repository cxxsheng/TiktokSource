package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.observables.ConnectableObservable;

/* renamed from: X.0sPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630180sPl<T> extends ConnectableObservable<T> {
    public final ConnectableObservable<T> a;
    public final Observable<T> b;

    @Override // io.reactivex.observables.ConnectableObservable
    public final void connect(Consumer<? super Disposable> consumer) {
        this.a.connect(consumer);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.b.subscribe(observer);
    }

    public C1630180sPl(ConnectableObservable<T> connectableObservable, Observable<T> observable) {
        this.a = connectableObservable;
        this.b = observable;
    }
}
