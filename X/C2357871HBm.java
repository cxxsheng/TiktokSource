package X;

import X.C1HBW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1HBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357871HBm<E extends C1HBW<?>> extends BlockingQueueC2357861HBl<E> {
    public final LinkedTransferQueue<E> h = new LinkedTransferQueue<>();
    public final AtomicInteger i = new AtomicInteger(0);

    @Override // X.BlockingQueueC2357861HBl, java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super E> collection) {
        return 0;
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super E> collection, int i) {
        return 0;
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return null;
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.concurrent.BlockingQueue
    public final int remainingCapacity() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return new Object[0];
    }

    @Override // X.BlockingQueueC2357861HBl
    public final C1HBW LJII() {
        return poll();
    }

    @Override // X.BlockingQueueC2357861HBl
    /* renamed from: LJIIJ */
    public final E take() {
        return poll();
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.Queue
    public final /* bridge */ /* synthetic */ Object peek() {
        return peek();
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.i.get();
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.concurrent.BlockingQueue
    public final Object take() {
        return poll();
    }

    @Override // X.BlockingQueueC2357861HBl
    /* renamed from: LJ */
    public final E peek() {
        E ePeek = this.h.peek();
        if (ePeek != null) {
            return ePeek;
        }
        return (E) super.peek();
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.h.clear();
        super.clear();
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.Queue
    public final /* bridge */ /* synthetic */ Object poll() {
        return poll();
    }

    @Override // X.BlockingQueueC2357861HBl
    /* renamed from: LJI */
    public final E poll() {
        E ePoll = this.h.poll();
        if (ePoll != null) {
            this.i.decrementAndGet();
            return ePoll;
        }
        E e = (E) super.poll();
        if (e != null) {
            this.i.decrementAndGet();
        }
        return e;
    }

    @Override // X.BlockingQueueC2357861HBl
    public final E LJIIIIZZ() {
        E ePoll = this.h.poll();
        if (ePoll != null) {
            this.i.decrementAndGet();
            return ePoll;
        }
        E e = (E) super.LJIIIIZZ();
        if (e != null) {
            this.i.decrementAndGet();
        }
        return e;
    }

    @Override // X.BlockingQueueC2357861HBl
    /* renamed from: LJIIIZ */
    public final void put(E e) {
        offer(e);
    }

    @Override // X.BlockingQueueC2357861HBl
    public final boolean LIZLLL(C1HBW c1hbw) {
        return offer(c1hbw);
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.Queue, java.util.concurrent.BlockingQueue
    public final /* bridge */ /* synthetic */ boolean offer(Object obj) {
        return offer((C1HBW) obj);
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.concurrent.BlockingQueue
    public final void put(Object obj) {
        offer((C1HBW) obj);
    }

    @Override // X.BlockingQueueC2357861HBl
    /* renamed from: LIZ */
    public final boolean offer(E e) {
        boolean zOffer;
        if (e == null) {
            return false;
        }
        if (e.a.mainUrgent) {
            zOffer = this.h.offer(e);
        } else {
            zOffer = super.offer(e);
        }
        if (zOffer) {
            this.i.incrementAndGet();
        }
        return zOffer;
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final boolean contains(Object obj) {
        if (!(obj instanceof C1HBW)) {
            return false;
        }
        if (((C1HBW) obj).a.mainUrgent) {
            return this.h.contains(obj);
        }
        return super.contains(obj);
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final boolean remove(Object obj) {
        boolean zRemove;
        if (!(obj instanceof C1HBW)) {
            return false;
        }
        if (((C1HBW) obj).a.mainUrgent) {
            zRemove = this.h.remove(obj);
        } else {
            zRemove = super.remove(obj);
        }
        if (zRemove) {
            this.i.decrementAndGet();
        }
        return zRemove;
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.concurrent.BlockingQueue
    public final Object poll(long j, TimeUnit timeUnit) {
        return poll();
    }

    @Override // X.BlockingQueueC2357861HBl, java.util.concurrent.BlockingQueue
    public final boolean offer(Object obj, long j, TimeUnit timeUnit) {
        return offer((C1HBW) obj);
    }
}
