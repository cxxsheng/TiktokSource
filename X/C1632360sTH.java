package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0sTH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632360sTH<T> implements SingleObserver<T> {
    public final SequentialDisposable a;
    public final SingleObserver<? super T> b;
    public final /* synthetic */ C1632350sTG c;

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        this.a.replace(disposable);
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(final Throwable th) {
        long j;
        SequentialDisposable sequentialDisposable = this.a;
        C1632350sTG c1632350sTG = this.c;
        Scheduler scheduler = c1632350sTG.d;
        Runnable runnable = new Runnable(th) { // from class: X.0sTJ
            public CallbackRunnable _d_p;
            public final Throwable a;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.b.onError(this.a);
            }

            {
                this.a = th;
            }
        };
        if (c1632350sTG.e) {
            j = c1632350sTG.b;
        } else {
            j = 0;
        }
        sequentialDisposable.replace(scheduler.scheduleDirect(runnable, j, c1632350sTG.c));
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(final T t2) {
        SequentialDisposable sequentialDisposable = this.a;
        C1632350sTG c1632350sTG = this.c;
        sequentialDisposable.replace(c1632350sTG.d.scheduleDirect(new Runnable(t2) { // from class: X.0sTI
            public CallbackRunnable _d_p;
            public final T a;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                this.b.b.onSuccess(this.a);
            }

            {
                this.a = t2;
            }
        }, c1632350sTG.b, c1632350sTG.c));
    }

    public C1632360sTH(C1632350sTG c1632350sTG, SequentialDisposable sequentialDisposable, SingleObserver<? super T> singleObserver) {
        this.c = c1632350sTG;
        this.a = sequentialDisposable;
        this.b = singleObserver;
    }
}
