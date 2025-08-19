package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LegoInflateLockAB;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.14Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20290814Kx extends AbstractC20290914Ky<Void> {
    public final ConcurrentHashMap<Object, ConcurrentLinkedQueue<AbstractC20290914Ky<?>>> LJFF = new ConcurrentHashMap<>();
    public final ConcurrentLinkedQueue<AbstractC20290914Ky<?>> LJI = new ConcurrentLinkedQueue<>();

    public C20290814Kx() {
        this.LJ = 10;
    }

    @Override // X.AbstractC20290914Ky
    public final Void LIZJ() {
        while (!this.LJI.isEmpty()) {
            AbstractC20290914Ky<?> abstractC20290914KyPoll = this.LJI.poll();
            if (abstractC20290914KyPoll != null) {
                abstractC20290914KyPoll.doWork();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Object obj, final C0WE8 c0we8) {
        if (!(c0we8 instanceof C20290814Kx)) {
            InterfaceC845070Wyk interfaceC845070Wyk = new AbstractC20290914Ky<R>(c0we8) { // from class: X.14Kz
                public final InterfaceC845070Wyk<R> LJFF;

                @Override // X.AbstractC20290914Ky
                public final R LIZJ() {
                    return this.LJFF.doWork();
                }

                @Override // X.AbstractC20290914Ky
                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(super.toString());
                    sb.append("task=");
                    sb.append(this.LJFF);
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LJFF = c0we8;
                }
            };
            ConcurrentLinkedQueue concurrentLinkedQueue = this.LJFF.get(obj);
            if (concurrentLinkedQueue == null) {
                ConcurrentLinkedQueue concurrentLinkedQueue2 = new ConcurrentLinkedQueue();
                concurrentLinkedQueue2.add(interfaceC845070Wyk);
                ConcurrentLinkedQueue concurrentLinkedQueue3 = (ConcurrentLinkedQueue) this.LJFF.putIfAbsent(obj, concurrentLinkedQueue2);
                if (concurrentLinkedQueue3 != null) {
                    concurrentLinkedQueue3.add(interfaceC845070Wyk);
                }
            } else if ((LegoInflateLockAB.LIZ() & 4) != 0) {
                concurrentLinkedQueue.add(interfaceC845070Wyk);
            }
            this.LJI.add(interfaceC845070Wyk);
            return;
        }
        throw new IllegalArgumentException("Cannot add a task group to another task group!");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.Object r8, boolean r9) {
        /*
            r7 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.Object, java.util.concurrent.ConcurrentLinkedQueue<X.14Ky<?>>> r0 = r7.LJFF
            java.lang.Object r3 = r0.get(r8)
            java.util.concurrent.ConcurrentLinkedQueue r3 = (java.util.concurrent.ConcurrentLinkedQueue) r3
            r6 = 0
            if (r3 != 0) goto Lc
            return r6
        Lc:
            java.util.Iterator r2 = r3.iterator()
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r2.next()
            X.14Ky r1 = (X.AbstractC20290914Ky) r1
            if (r1 == 0) goto L10
            boolean r0 = r1.LIZ()
            if (r0 == 0) goto L10
            boolean r0 = r3.remove(r1)
            if (r0 == 0) goto L10
            R r0 = r1.LIZLLL
            return r0
        L2d:
            java.util.Iterator r1 = r3.iterator()
        L31:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r4 = r1.next()
            X.14Ky r4 = (X.AbstractC20290914Ky) r4
            if (r4 == 0) goto L31
            r5 = 0
            r3 = 1
            if (r9 != 0) goto L56
            java.util.concurrent.atomic.AtomicInteger r0 = r4.LIZ
            int r0 = r0.get()
            if (r0 > 0) goto L4c
            r3 = 0
        L4c:
            if (r3 == 0) goto L31
            r4.LIZIZ()
            java.lang.Object r0 = r7.LJ(r8, r5)
            return r0
        L56:
            java.util.concurrent.atomic.AtomicInteger r0 = r4.LIZ
            int r2 = r0.get()
            int r0 = r4.LJ
            if (r2 < r0) goto L65
            r0 = 0
        L61:
            if (r0 == 0) goto L7f
            monitor-enter(r4)
            goto L71
        L65:
            java.util.concurrent.atomic.AtomicInteger r1 = r4.LIZ
            int r0 = r2 + 1
            boolean r0 = r1.compareAndSet(r2, r0)
            if (r0 == 0) goto L56
            r0 = 1
            goto L61
        L71:
            java.util.concurrent.atomic.AtomicInteger r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L7b
            r0.incrementAndGet()     // Catch: java.lang.Throwable -> L7b
            r4.notifyAll()     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7b
            goto L7e
        L7b:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7b
            throw r0
        L7e:
            r5 = 1
        L7f:
            if (r5 != 0) goto L89
            r4.LIZIZ()
            java.lang.Object r0 = r7.LJ(r8, r3)
            return r0
        L89:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20290814Kx.LJ(java.lang.Object, boolean):java.lang.Object");
    }
}
