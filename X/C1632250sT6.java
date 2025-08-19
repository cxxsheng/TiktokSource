package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: Add missing generic type declarations: [U] */
/* renamed from: X.0sT6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632250sT6<U> implements Observer<U> {
    public final SequentialDisposable a;
    public final Observer<? super T> b;
    public boolean c;
    public final /* synthetic */ C1632240sT5 d;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.d.a.subscribe(new Observer<T>() { // from class: X.0sT7
            @Override // io.reactivex.Observer
            public final void onComplete() {
                this.a.b.onComplete();
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                this.a.b.onError(th);
            }

            @Override // io.reactivex.Observer
            public final void onNext(T t2) {
                this.a.b.onNext(t2);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                this.a.a.update(disposable);
            }
        });
    }

    @Override // io.reactivex.Observer
    public final void onNext(U u) {
        onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.a.update(disposable);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.c) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.c = true;
            this.b.onError(th);
        }
    }

    public C1632250sT6(C1632240sT5 c1632240sT5, SequentialDisposable sequentialDisposable, Observer<? super T> observer) {
        this.d = c1632240sT5;
        this.a = sequentialDisposable;
        this.b = observer;
    }
}
