package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629160sO7<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final Consumer<? super T> b;
    public final Consumer<? super Throwable> c;
    public final Action d;
    public final Action e;
    public Disposable f;
    public boolean g;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.f.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.f.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() throws Throwable {
        if (this.g) {
            return;
        }
        try {
            this.d.run();
            this.g = true;
            this.a.onComplete();
            try {
                this.e.run();
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                RxJavaPlugins.LIZJ(th);
            }
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            onError(th2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.f, disposable)) {
            this.f = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.g) {
            return;
        }
        try {
            this.b.accept(t2);
            this.a.onNext(t2);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.f.dispose();
            onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) throws Throwable {
        if (this.g) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.g = true;
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            th = new CompositeException(th, th2);
        }
        this.a.onError(th);
        try {
            this.e.run();
        } catch (Throwable th3) {
            C19882812k3.LIZ(th3);
            RxJavaPlugins.LIZJ(th3);
        }
    }

    public C1629160sO7(Observer<? super T> observer, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
        this.a = observer;
        this.b = consumer;
        this.c = consumer2;
        this.d = action;
        this.e = action2;
    }
}
