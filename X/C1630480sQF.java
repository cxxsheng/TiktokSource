package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;

/* renamed from: X.0sQF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630480sQF<T> implements Observer<T> {
    public final Observer<? super T> a;
    public final ObservableSource<? extends T> b;
    public boolean d = true;
    public final SequentialDisposable c = new SequentialDisposable();

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.d) {
            this.d = false;
            this.b.subscribe(this);
        } else {
            this.a.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.c.update(disposable);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.d) {
            this.d = false;
        }
        this.a.onNext(t2);
    }

    public C1630480sQF(Observer<? super T> observer, ObservableSource<? extends T> observableSource) {
        this.a = observer;
        this.b = observableSource;
    }
}
