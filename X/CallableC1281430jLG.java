package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0jLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class CallableC1281430jLG implements Callable<Void>, Disposable {
    public static final FutureTask<Void> f = new FutureTask<>(Functions.LIZIZ, null);
    public final Runnable a;
    public final ExecutorService d;
    public Thread e;
    public final AtomicReference<Future<?>> c = new AtomicReference<>();
    public final AtomicReference<Future<?>> b = new AtomicReference<>();

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.c.get() == f) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        boolean z;
        AtomicReference<Future<?>> atomicReference = this.c;
        FutureTask<Void> futureTask = f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        boolean z2 = true;
        if (andSet != null && andSet != futureTask) {
            if (this.e != ThreadMethodProxy.currentThread()) {
                z = true;
            } else {
                z = false;
            }
            andSet.cancel(z);
        }
        Future<?> andSet2 = this.b.getAndSet(futureTask);
        if (andSet2 != null && andSet2 != futureTask) {
            if (this.e == ThreadMethodProxy.currentThread()) {
                z2 = false;
            }
            andSet2.cancel(z2);
        }
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        this.e = ThreadMethodProxy.currentThread();
        try {
            this.a.run();
            Future<?> futureSubmit = this.d.submit(this);
            loop0: while (true) {
                Future<?> future = this.b.get();
                boolean z = false;
                if (future == f) {
                    if (this.e != ThreadMethodProxy.currentThread()) {
                        z = true;
                    }
                    futureSubmit.cancel(z);
                } else {
                    AtomicReference<Future<?>> atomicReference = this.b;
                    while (!atomicReference.compareAndSet(future, futureSubmit)) {
                        if (atomicReference.get() != future) {
                            break;
                        }
                    }
                    break loop0;
                }
            }
            this.e = null;
            return null;
        } catch (Throwable th) {
            this.e = null;
            RxJavaPlugins.LIZJ(th);
            return null;
        }
    }

    public final void LIZ(Future<?> future) {
        while (true) {
            Future<?> future2 = this.c.get();
            boolean z = false;
            if (future2 == f) {
                if (this.e != ThreadMethodProxy.currentThread()) {
                    z = true;
                }
                future.cancel(z);
                return;
            } else {
                AtomicReference<Future<?>> atomicReference = this.c;
                while (!atomicReference.compareAndSet(future2, future)) {
                    if (atomicReference.get() != future2) {
                        break;
                    }
                }
                return;
            }
        }
    }

    public CallableC1281430jLG(Runnable runnable, ExecutorService executorService) {
        this.a = runnable;
        this.d = executorService;
    }
}
