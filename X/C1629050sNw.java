package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* renamed from: X.0sNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629050sNw<T, R> implements Observer<T>, Disposable {
    public final Observer<? super ObservableSource<? extends R>> a;
    public final Function<? super T, ? extends ObservableSource<? extends R>> b;
    public final Function<? super Throwable, ? extends ObservableSource<? extends R>> c;
    public final Callable<? extends ObservableSource<? extends R>> d;
    public Disposable e;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() throws Throwable {
        try {
            ObservableSource<? extends R> observableSourceCall = this.d.call();
            ObjectHelper.requireNonNull(observableSourceCall, "The onComplete ObservableSource returned is null");
            this.a.onNext(observableSourceCall);
            this.a.onComplete();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.e, disposable)) {
            this.e = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        try {
            ObservableSource<? extends R> observableSourceApply = this.b.apply(t2);
            ObjectHelper.requireNonNull(observableSourceApply, "The onNext ObservableSource returned is null");
            this.a.onNext(observableSourceApply);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) throws Throwable {
        try {
            ObservableSource<? extends R> observableSourceApply = this.c.apply(th);
            ObjectHelper.requireNonNull(observableSourceApply, "The onError ObservableSource returned is null");
            this.a.onNext(observableSourceApply);
            this.a.onComplete();
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            this.a.onError(new CompositeException(th, th2));
        }
    }

    public C1629050sNw(Observer<? super ObservableSource<? extends R>> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, Function<? super Throwable, ? extends ObservableSource<? extends R>> function2, Callable<? extends ObservableSource<? extends R>> callable) {
        this.a = observer;
        this.b = function;
        this.c = function2;
        this.d = callable;
    }
}
