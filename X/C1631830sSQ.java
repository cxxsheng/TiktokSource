package X;

import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631830sSQ<T> extends AbstractC1630430sQA<C1631820sSP<T>> implements Iterator<T> {
    public C1631820sSP<T> b;
    public final Semaphore c = new Semaphore(0);
    public final AtomicReference<C1631820sSP<T>> d = new AtomicReference<>();

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Read-only iterator.");
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            T tLIZJ = this.b.LIZJ();
            this.b = null;
            return tLIZJ;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws InterruptedException {
        C1631820sSP<T> c1631820sSP = this.b;
        if (c1631820sSP != null && c1631820sSP.LIZLLL()) {
            throw ExceptionHelper.wrapOrThrow(this.b.LIZIZ());
        }
        if (this.b == null) {
            try {
                BlockingHelper.verifyNonBlocking();
                this.c.acquire();
                C1631820sSP<T> andSet = this.d.getAndSet(null);
                this.b = andSet;
                if (andSet.LIZLLL()) {
                    throw ExceptionHelper.wrapOrThrow(andSet.LIZIZ());
                }
            } catch (InterruptedException e) {
                dispose();
                this.b = C1631820sSP.LIZ(e);
                throw ExceptionHelper.wrapOrThrow(e);
            }
        }
        return this.b.LJ();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        RxJavaPlugins.LIZJ(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(Object obj) {
        if (this.d.getAndSet(obj) == null) {
            this.c.release();
        }
    }
}
