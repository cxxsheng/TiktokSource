package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sQC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630450sQC<T> implements Observer<T> {
    public final Observer<? super T> a;
    public final Function<? super Throwable, ? extends ObservableSource<? extends T>> b;
    public final boolean c;
    public final SequentialDisposable d = new SequentialDisposable();
    public boolean e;
    public boolean f;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.e = true;
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.d.replace(disposable);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.f) {
            return;
        }
        this.a.onNext(t2);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) throws Throwable {
        if (this.e) {
            if (this.f) {
                RxJavaPlugins.LIZJ(th);
                return;
            } else {
                this.a.onError(th);
                return;
            }
        }
        this.e = true;
        if (this.c && !(th instanceof Exception)) {
            this.a.onError(th);
            return;
        }
        try {
            ObservableSource<? extends T> observableSourceApply = this.b.apply(th);
            if (observableSourceApply == null) {
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                this.a.onError(nullPointerException);
                return;
            }
            observableSourceApply.subscribe(this);
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            this.a.onError(new CompositeException(th, th2));
        }
    }

    public C1630450sQC(Observer<? super T> observer, Function<? super Throwable, ? extends ObservableSource<? extends T>> function, boolean z) {
        this.a = observer;
        this.b = function;
        this.c = z;
    }
}
