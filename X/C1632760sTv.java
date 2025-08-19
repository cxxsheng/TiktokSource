package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632760sTv<T> implements Observer<T>, Disposable {
    public static final ObservablePublish.InnerDisposable[] e = new ObservablePublish.InnerDisposable[0];
    public static final ObservablePublish.InnerDisposable[] f = new ObservablePublish.InnerDisposable[0];
    public final AtomicReference<C1632760sTv<T>> a;
    public final AtomicReference<Disposable> d = new AtomicReference<>();
    public final AtomicReference<ObservablePublish.InnerDisposable<T>[]> b = new AtomicReference<>(e);
    public final AtomicBoolean c = new AtomicBoolean();

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.b.get() == f) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        AtomicReference<ObservablePublish.InnerDisposable<T>[]> atomicReference = this.b;
        ObservablePublish.InnerDisposable<T>[] innerDisposableArr = f;
        if (atomicReference.getAndSet(innerDisposableArr) != innerDisposableArr) {
            AtomicReference<C1632760sTv<T>> atomicReference2 = this.a;
            while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
            }
            DisposableHelper.dispose(this.d);
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        AtomicReference<C1632760sTv<T>> atomicReference = this.a;
        while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
        }
        for (ObservablePublish.InnerDisposable<T> innerDisposable : this.b.getAndSet(f)) {
            innerDisposable.child.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.setOnce(this.d, disposable);
    }

    public C1632760sTv(AtomicReference<C1632760sTv<T>> atomicReference) {
        this.a = atomicReference;
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        for (ObservablePublish.InnerDisposable<T> innerDisposable : this.b.get()) {
            innerDisposable.child.onNext(t2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        AtomicReference<C1632760sTv<T>> atomicReference = this.a;
        while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
        }
        ObservablePublish.InnerDisposable<T>[] andSet = this.b.getAndSet(f);
        if (andSet.length != 0) {
            for (ObservablePublish.InnerDisposable<T> innerDisposable : andSet) {
                innerDisposable.child.onError(th);
            }
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }

    public final void LIZ(ObservablePublish.InnerDisposable<T> innerDisposable) {
        ObservablePublish.InnerDisposable<T>[] innerDisposableArr;
        while (true) {
            ObservablePublish.InnerDisposable<T>[] innerDisposableArr2 = this.b.get();
            int length = innerDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (!innerDisposableArr2[i].equals(innerDisposable)) {
                i++;
                if (i >= length) {
                    return;
                }
            }
            if (i >= 0) {
                if (length == 1) {
                    innerDisposableArr = e;
                } else {
                    innerDisposableArr = new ObservablePublish.InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr2, 0, innerDisposableArr, 0, i);
                    System.arraycopy(innerDisposableArr2, i + 1, innerDisposableArr, i, (length - i) - 1);
                }
                AtomicReference<ObservablePublish.InnerDisposable<T>[]> atomicReference = this.b;
                while (!atomicReference.compareAndSet(innerDisposableArr2, innerDisposableArr)) {
                    if (atomicReference.get() != innerDisposableArr2) {
                        break;
                    }
                }
                return;
            }
            return;
        }
    }
}
