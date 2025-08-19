package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sS4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class FutureC1631610sS4<T> extends CountDownLatch implements SingleObserver<T>, Future<T>, Disposable {
    public T a;
    public Throwable b;
    public final AtomicReference<Disposable> c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return isDone();
    }

    public FutureC1631610sS4() {
        super(1);
        this.c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return DisposableHelper.isDisposed(this.c.get());
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (getCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            await();
        }
        if (!isCancelled()) {
            Throwable th = this.b;
            if (th == null) {
                return this.a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.setOnce(this.c, disposable);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t2) {
        Disposable disposable = this.c.get();
        if (disposable == DisposableHelper.DISPOSED) {
            return;
        }
        this.a = t2;
        AtomicReference<Disposable> atomicReference = this.c;
        while (!atomicReference.compareAndSet(disposable, this) && atomicReference.get() == disposable) {
        }
        countDown();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        return false;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean cancel(boolean r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.Disposable> r0 = r5.c
            java.lang.Object r4 = r0.get()
            io.reactivex.disposables.Disposable r4 = (io.reactivex.disposables.Disposable) r4
            r0 = 0
            if (r4 == r5) goto L28
            io.reactivex.internal.disposables.DisposableHelper r3 = io.reactivex.internal.disposables.DisposableHelper.DISPOSED
            if (r4 == r3) goto L28
            java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.Disposable> r2 = r5.c
        L11:
            boolean r1 = r2.compareAndSet(r4, r3)
            r0 = 1
            if (r1 == 0) goto L21
            if (r4 == 0) goto L1d
            r4.dispose()
        L1d:
            r5.countDown()
            return r0
        L21:
            java.lang.Object r0 = r2.get()
            if (r0 == r4) goto L11
            goto L0
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.FutureC1631610sS4.cancel(boolean):boolean");
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        while (true) {
            Disposable disposable = this.c.get();
            if (disposable == DisposableHelper.DISPOSED) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            this.b = th;
            AtomicReference<Disposable> atomicReference = this.c;
            while (!atomicReference.compareAndSet(disposable, this)) {
                if (atomicReference.get() != disposable) {
                    break;
                }
            }
            countDown();
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final T get(long j, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            if (!await(j, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.timeoutMessage(j, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th = this.b;
            if (th == null) {
                return this.a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
