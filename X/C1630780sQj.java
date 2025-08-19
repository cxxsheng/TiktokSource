package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

/* renamed from: X.0sQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630780sQj<T> implements Observer<T>, Disposable {
    public Observer<? super T> a;
    public Disposable b;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        Disposable disposable = this.b;
        this.b = EmptyComponent.INSTANCE;
        this.a = EmptyComponent.asObserver();
        disposable.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        Observer<? super T> observer = this.a;
        this.b = EmptyComponent.INSTANCE;
        this.a = EmptyComponent.asObserver();
        observer.onComplete();
    }

    public C1630780sQj(Observer<? super T> observer) {
        this.a = observer;
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        Observer<? super T> observer = this.a;
        this.b = EmptyComponent.INSTANCE;
        this.a = EmptyComponent.asObserver();
        observer.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }
}
