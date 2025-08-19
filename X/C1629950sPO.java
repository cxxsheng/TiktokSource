package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Collection;

/* renamed from: X.0sPO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629950sPO<T, U extends Collection<? super T>> implements Observer<T>, Disposable {
    public final Observer<? super U> a;
    public Disposable b;
    public U c;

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
        U u = this.c;
        this.c = null;
        this.a.onNext(u);
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.c.add(t2);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.c = null;
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }

    public C1629950sPO(Observer<? super U> observer, U u) {
        this.a = observer;
        this.c = u;
    }
}
