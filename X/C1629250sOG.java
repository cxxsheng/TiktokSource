package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0sOG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629250sOG<T> implements Observer<T>, Disposable {
    public final InterfaceC1629260sOH a;
    public Disposable b;

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.a.onComplete();
    }

    public C1629250sOG(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a = interfaceC1629260sOH;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.b = disposable;
        this.a.onSubscribe(this);
    }
}
