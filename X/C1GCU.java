package X;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1GCU, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCU<T> {
    public final AtomicReference<InterfaceC1508420pFN<T>> LIZ = new AtomicReference<>();
    public final ConcurrentLinkedQueue<T> LIZIZ = new ConcurrentLinkedQueue<>();
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public volatile boolean LIZLLL = false;

    public final void LIZIZ() {
        if (this.LIZ.get() != null && this.LIZJ.compareAndSet(false, true)) {
            while (!this.LIZIZ.isEmpty()) {
                T tPoll = this.LIZIZ.poll();
                if (tPoll != null) {
                    this.LIZ.get().accept(tPoll);
                }
            }
            this.LIZJ.set(false);
        }
    }

    public final void LIZ(T t2) {
        if (this.LIZLLL) {
            return;
        }
        this.LIZIZ.offer(t2);
        LIZIZ();
    }

    public final void LIZJ(InterfaceC1508420pFN<T> interfaceC1508420pFN) {
        if (this.LIZLLL) {
            return;
        }
        AtomicReference<InterfaceC1508420pFN<T>> atomicReference = this.LIZ;
        while (!atomicReference.compareAndSet(null, interfaceC1508420pFN) && atomicReference.get() == null) {
        }
        LIZIZ();
    }
}
