package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0sNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628960sNn<T> extends Single<T> {
    public final SingleSource<? extends T>[] a;
    public final Iterable<? extends SingleSource<? extends T>> b;

    @Override // io.reactivex.Single
    public final void subscribeActual(final SingleObserver<? super T> singleObserver) throws Throwable {
        int length;
        SingleSource<? extends T>[] singleSourceArr = this.a;
        if (singleSourceArr == null) {
            singleSourceArr = new SingleSource[8];
            try {
                length = 0;
                for (SingleSource<? extends T> singleSource : this.b) {
                    if (singleSource == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), singleObserver);
                        return;
                    }
                    if (length == singleSourceArr.length) {
                        SingleSource<? extends T>[] singleSourceArr2 = new SingleSource[(length >> 2) + length];
                        System.arraycopy(singleSourceArr, 0, singleSourceArr2, 0, length);
                        singleSourceArr = singleSourceArr2;
                    }
                    singleSourceArr[length] = singleSource;
                    length++;
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                EmptyDisposable.error(th, singleObserver);
                return;
            }
        } else {
            length = singleSourceArr.length;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        singleObserver.onSubscribe(compositeDisposable);
        for (int i = 0; i < length; i++) {
            SingleSource<? extends T> singleSource2 = singleSourceArr[i];
            if (compositeDisposable.isDisposed()) {
                return;
            }
            if (singleSource2 == null) {
                compositeDisposable.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    singleObserver.onError(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.LIZJ(nullPointerException);
                    return;
                }
            }
            singleSource2.subscribe(new SingleObserver<T>(singleObserver, compositeDisposable, atomicBoolean) { // from class: X.0sNm
                public final CompositeDisposable a;
                public final SingleObserver<? super T> b;
                public final AtomicBoolean c;
                public Disposable d;

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                    this.d = disposable;
                    this.a.add(disposable);
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th2) {
                    if (this.c.compareAndSet(false, true)) {
                        this.a.delete(this.d);
                        this.a.dispose();
                        this.b.onError(th2);
                        return;
                    }
                    RxJavaPlugins.LIZJ(th2);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(T t2) {
                    if (this.c.compareAndSet(false, true)) {
                        this.a.delete(this.d);
                        this.a.dispose();
                        this.b.onSuccess(t2);
                    }
                }

                {
                    this.b = singleObserver;
                    this.a = compositeDisposable;
                    this.c = atomicBoolean;
                }
            });
        }
    }

    public C1628960sNn(SingleSource<? extends T>[] singleSourceArr, Iterable<? extends SingleSource<? extends T>> iterable) {
        this.a = singleSourceArr;
        this.b = iterable;
    }
}
