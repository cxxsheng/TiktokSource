package X;

import X.C1HBW;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.AbstractQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1HBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class BlockingQueueC2357841HBj<E extends C1HBW<?>> extends AbstractQueue<E> implements BlockingQueue<E> {
    public final AbstractC2357911HBq a;
    public int c;
    public int d;
    public int e;
    public final AtomicInteger f = new AtomicInteger(0);
    public final AtomicInteger g = new AtomicInteger(0);
    public final AtomicInteger h = new AtomicInteger(0);
    public final List<BlockingQueueC2357861HBl<E>> b = new ArrayList(3);

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super E> collection) {
        return 0;
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super E> collection, int i) {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return null;
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int remainingCapacity() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return new Object[0];
    }

    @Override // java.util.concurrent.BlockingQueue
    public final Object take() {
        return poll();
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((BlockingQueueC2357861HBl) it.next()).clear();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        Iterator it = ((ArrayList) this.b).iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((BlockingQueueC2357861HBl) it.next()).size();
        }
        return size;
    }

    @Override // java.util.Queue
    public final Object peek() {
        Iterator it = ((ArrayList) this.b).iterator();
        C1HBW c1hbw = null;
        while (it.hasNext()) {
            C1HBW c1hbwPeek = ((BlockingQueueC2357861HBl) it.next()).peek();
            if (c1hbwPeek != null && (c1hbw == null || c1hbwPeek.compareTo(c1hbw) < 0)) {
                c1hbw = c1hbwPeek;
            }
        }
        return c1hbw;
    }

    @Override // java.util.Queue
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final E poll() {
        int i = -1;
        C1HBW c1hbw = null;
        for (int i2 = 0; i2 < ((ArrayList) this.b).size(); i2++) {
            C1HBW c1hbwPeek = ((BlockingQueueC2357861HBl) ((ArrayList) this.b).get(i2)).peek();
            if (c1hbwPeek != null) {
                BdpTask.TaskType taskType = c1hbwPeek.a.taskType;
                if (LIZ(taskType).get() < this.a.LIZ(taskType) && (c1hbw == null || c1hbwPeek.compareTo(c1hbw) < 0)) {
                    i = i2;
                    c1hbw = c1hbwPeek;
                }
            }
        }
        if (i < 0) {
            return null;
        }
        return (E) ((BlockingQueueC2357861HBl) ((ArrayList) this.b).get(i)).poll();
    }

    @Override // java.util.concurrent.BlockingQueue
    public final void put(Object obj) {
        offer((C1HBW) obj);
    }

    public final AtomicInteger LIZ(BdpTask.TaskType taskType) {
        if (taskType == BdpTask.TaskType.IO) {
            return this.f;
        }
        if (taskType == BdpTask.TaskType.CPU) {
            return this.g;
        }
        if (taskType == BdpTask.TaskType.OWN) {
            return this.h;
        }
        return this.f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final boolean contains(Object obj) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            if (((BlockingQueueC2357861HBl) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final boolean remove(Object obj) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            if (((BlockingQueueC2357861HBl) it.next()).remove(obj)) {
                return true;
            }
        }
        return false;
    }

    public BlockingQueueC2357841HBj(C1HBU c1hbu) {
        int i = 0;
        this.a = c1hbu;
        do {
            ((ArrayList) this.b).add(new BlockingQueueC2357861HBl());
            i++;
        } while (i < 3);
    }

    @Override // java.util.Queue, java.util.concurrent.BlockingQueue
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final boolean offer(E e) {
        if (e == null) {
            return false;
        }
        int iLIZJ = this.a.LIZJ(e.a.taskType);
        if (iLIZJ >= 0) {
            this.a.LIZIZ();
            if (iLIZJ < 3) {
                ((BlockingQueueC2357861HBl) ((ArrayList) this.b).get(iLIZJ)).offer(e);
                return true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index ");
        sb.append(iLIZJ);
        sb.append(" out of 0..");
        this.a.LIZIZ();
        sb.append(2);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // java.util.concurrent.BlockingQueue
    public final Object poll(long j, TimeUnit timeUnit) {
        return poll();
    }

    @Override // java.util.concurrent.BlockingQueue
    public final boolean offer(Object obj, long j, TimeUnit timeUnit) {
        return offer((C1HBW) obj);
    }
}
