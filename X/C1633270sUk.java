package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633270sUk<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final long b;
    public final TimeUnit c;
    public final AbstractC1633840sVf d;
    public final boolean e;
    public Disposable f;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.f.dispose();
        this.d.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.d.LIZJ(new Runnable() { // from class: X.0sUm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.a.a.onComplete();
                } finally {
                    this.a.d.dispose();
                }
            }
        }, this.b, this.c);
    }

    @Override // io.reactivex.Observer
    public final void onNext(final T t2) {
        this.d.LIZJ(new Runnable(t2) { // from class: X.0sUn
            public CallbackRunnable _d_p;
            public final T a;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                this.b.a.onNext(this.a);
            }

            {
                this.a = t2;
            }
        }, this.b, this.c);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.f, disposable)) {
            this.f = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(final Throwable th) {
        long j;
        AbstractC1633840sVf abstractC1633840sVf = this.d;
        Runnable runnable = new Runnable(th) { // from class: X.0sUl
            public CallbackRunnable _d_p;
            public final Throwable a;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.b.a.onError(this.a);
                } finally {
                    this.b.d.dispose();
                }
            }

            {
                this.a = th;
            }
        };
        if (this.e) {
            j = this.b;
        } else {
            j = 0;
        }
        abstractC1633840sVf.LIZJ(runnable, j, this.c);
    }

    public C1633270sUk(Observer<? super T> observer, long j, TimeUnit timeUnit, AbstractC1633840sVf abstractC1633840sVf, boolean z) {
        this.a = observer;
        this.b = j;
        this.c = timeUnit;
        this.d = abstractC1633840sVf;
        this.e = z;
    }
}
