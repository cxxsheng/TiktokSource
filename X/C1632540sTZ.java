package X;

import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0sTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632540sTZ<T> extends AbstractC1630430sQA<C1631820sSP<T>> {
    public final BlockingQueue<C1631820sSP<T>> b = new ArrayBlockingQueue(1);
    public final AtomicInteger c = new AtomicInteger();

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        RxJavaPlugins.LIZJ(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(Object obj) {
        C1631820sSP c1631820sSP = (C1631820sSP) obj;
        if (this.c.getAndSet(0) == 1 || !c1631820sSP.LJ()) {
            while (!((ArrayBlockingQueue) this.b).offer(c1631820sSP)) {
                C1631820sSP c1631820sSP2 = (C1631820sSP) ((ArrayBlockingQueue) this.b).poll();
                if (c1631820sSP2 != null && !c1631820sSP2.LJ()) {
                    c1631820sSP = c1631820sSP2;
                }
            }
        }
    }
}
