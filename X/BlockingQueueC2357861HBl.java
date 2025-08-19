package X;

import X.C1HBW;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1HBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class BlockingQueueC2357861HBl<E extends C1HBW<?>> extends AbstractQueue<E> implements BlockingQueue<E> {
    public final ConcurrentLinkedDeque<E> a = new ConcurrentLinkedDeque<>();
    public final LinkedTransferQueue<E> b = new LinkedTransferQueue<>();
    public final LinkedTransferQueue<E> c = new LinkedTransferQueue<>();
    public final LinkedTransferQueue<E> d = new LinkedTransferQueue<>();
    public final LinkedTransferQueue<E> e = new LinkedTransferQueue<>();
    public final LinkedTransferQueue<E> f = new LinkedTransferQueue<>();
    public final AtomicInteger g = new AtomicInteger(0);

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection) {
        return 0;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i) {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return null;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return new Object[0];
    }

    public C1HBW LJII() {
        return poll();
    }

    @Override // java.util.concurrent.BlockingQueue
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public E take() {
        return (E) poll();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.g.get();
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
    }

    @Override // java.util.Queue
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public E peek() {
        E ePeekFirst = this.a.peekFirst();
        if (ePeekFirst != null) {
            return ePeekFirst;
        }
        E ePeek = this.b.peek();
        if (ePeek != null) {
            return ePeek;
        }
        E ePeek2 = this.c.peek();
        if (ePeek2 != null) {
            return ePeek2;
        }
        E ePeek3 = this.d.peek();
        if (ePeek3 != null) {
            return ePeek3;
        }
        E ePeek4 = this.e.peek();
        if (ePeek4 != null) {
            return ePeek4;
        }
        return this.f.peek();
    }

    public E LJIIIIZZ() {
        E ePoll = this.b.poll();
        if (ePoll != null) {
            this.g.decrementAndGet();
            return ePoll;
        }
        E ePoll2 = this.c.poll();
        if (ePoll2 != null) {
            this.g.decrementAndGet();
        }
        return ePoll2;
    }

    @Override // java.util.Queue
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public E poll() {
        E ePollFirst = this.a.pollFirst();
        if (ePollFirst != null) {
            this.g.decrementAndGet();
            return ePollFirst;
        }
        E ePoll = this.b.poll();
        if (ePoll != null) {
            this.g.decrementAndGet();
            return ePoll;
        }
        E ePoll2 = this.c.poll();
        if (ePoll2 != null) {
            this.g.decrementAndGet();
            return ePoll2;
        }
        E ePoll3 = this.d.poll();
        if (ePoll3 != null) {
            this.g.decrementAndGet();
            return ePoll3;
        }
        E ePoll4 = this.e.poll();
        if (ePoll4 != null) {
            this.g.decrementAndGet();
            return ePoll4;
        }
        E ePoll5 = this.f.poll();
        if (ePoll5 != null) {
            this.g.decrementAndGet();
        }
        return ePoll5;
    }

    @Override // java.util.concurrent.BlockingQueue
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public void put(E e) {
        offer(e);
    }

    public boolean LIZLLL(C1HBW c1hbw) {
        return offer(c1hbw);
    }

    @Override // java.util.Queue, java.util.concurrent.BlockingQueue
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public boolean offer(E e) {
        boolean zOffer = false;
        if (e == null) {
            return false;
        }
        BdpTask bdpTask = e.a;
        if (bdpTask.queueHead) {
            zOffer = this.a.offerFirst(e);
        } else {
            int i = C1HBZ.LIZ[bdpTask.priorityLevel.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                zOffer = this.f.offer(e);
                            }
                            return zOffer;
                        }
                        zOffer = this.b.offer(e);
                    } else {
                        zOffer = this.e.offer(e);
                    }
                } else {
                    zOffer = this.c.offer(e);
                }
            } else {
                zOffer = this.d.offer(e);
            }
        }
        if (zOffer) {
            this.g.incrementAndGet();
        }
        return zOffer;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean contains(Object obj) {
        if (!(obj instanceof C1HBW)) {
            return false;
        }
        BdpTask bdpTask = ((C1HBW) obj).a;
        if (bdpTask.queueHead) {
            return this.a.contains(obj);
        }
        int i = C1HBZ.LIZ[bdpTask.priorityLevel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return false;
                        }
                        return this.f.contains(obj);
                    }
                    return this.b.contains(obj);
                }
                return this.e.contains(obj);
            }
            return this.c.contains(obj);
        }
        return this.d.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean remove(Object obj) {
        boolean zRemove = false;
        if (!(obj instanceof C1HBW)) {
            return false;
        }
        BdpTask bdpTask = ((C1HBW) obj).a;
        if (bdpTask.queueHead) {
            zRemove = this.a.remove(obj);
        } else {
            int i = C1HBZ.LIZ[bdpTask.priorityLevel.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                zRemove = this.f.remove(obj);
                            }
                            return zRemove;
                        }
                        zRemove = this.b.remove(obj);
                    } else {
                        zRemove = this.e.remove(obj);
                    }
                } else {
                    zRemove = this.c.remove(obj);
                }
            } else {
                zRemove = this.d.remove(obj);
            }
        }
        if (zRemove) {
            this.g.decrementAndGet();
        }
        return zRemove;
    }

    @Override // java.util.concurrent.BlockingQueue
    public /* bridge */ /* synthetic */ Object poll(long j, TimeUnit timeUnit) {
        return LJII();
    }

    @Override // java.util.concurrent.BlockingQueue
    public /* bridge */ /* synthetic */ boolean offer(Object obj, long j, TimeUnit timeUnit) {
        return LIZLLL((C1HBW) obj);
    }
}
