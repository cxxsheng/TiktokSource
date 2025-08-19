package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0jLY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class BlockingQueueC1281610jLY<E extends Delayed> extends AbstractQueue<E> implements BlockingQueue<E> {
    public final transient ReentrantLock a;
    public final PriorityQueue<E> b;
    public Thread c;
    public final Condition d;

    @Override // java.util.concurrent.BlockingQueue
    public final int remainingCapacity() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new C1281620jLZ(this, toArray());
    }

    public BlockingQueueC1281610jLY() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.a = reentrantLock;
        this.b = new PriorityQueue<>();
        this.d = reentrantLock.newCondition();
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            this.b.clear();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Queue
    public final Object peek() {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            return this.b.peek();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            return this.b.size();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Queue
    public final Object poll() {
        E ePoll;
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            E ePeek = this.b.peek();
            if (ePeek != null && ePeek.getDelay(TimeUnit.NANOSECONDS) <= 0) {
                ePoll = this.b.poll();
            } else {
                ePoll = null;
            }
            return ePoll;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            return this.b.toArray();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final E take() throws InterruptedException {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                E ePeek = this.b.peek();
                if (ePeek == null) {
                    this.d.await();
                } else {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long delay = ePeek.getDelay(timeUnit);
                    if (delay <= 0) {
                        break;
                    }
                    if (this.c != null) {
                        this.d.await();
                    } else {
                        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                        this.c = threadCurrentThread;
                        try {
                            long jConvert = timeUnit.convert(200L, TimeUnit.MILLISECONDS);
                            if (delay > jConvert) {
                                this.d.awaitNanos(jConvert);
                            } else {
                                this.d.awaitNanos(delay);
                            }
                            if (this.c == threadCurrentThread) {
                                this.c = null;
                            }
                        } catch (Throwable th) {
                            if (this.c == threadCurrentThread) {
                                this.c = null;
                            }
                            throw th;
                        }
                    }
                }
            } finally {
                if (this.c == null && this.b.peek() != null) {
                    this.d.signal();
                }
                reentrantLock.unlock();
            }
        }
        return this.b.poll();
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue, java.util.concurrent.BlockingQueue
    public final boolean add(Object obj) {
        LIZ((Delayed) obj);
        return true;
    }

    @Override // java.util.concurrent.BlockingQueue
    public final void put(Object obj) {
        LIZ((Delayed) obj);
    }

    @Override // java.util.Queue, java.util.concurrent.BlockingQueue
    public final /* bridge */ /* synthetic */ boolean offer(Object obj) {
        LIZ((Delayed) obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final boolean remove(Object obj) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            return this.b.remove(obj);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            return (T[]) this.b.toArray(tArr);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void LIZ(Delayed delayed) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            this.b.offer(delayed);
            if (this.b.peek() == delayed) {
                this.c = null;
                this.d.signal();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super E> collection) {
        collection.getClass();
        if (collection != this) {
            ReentrantLock reentrantLock = this.a;
            reentrantLock.lock();
            int i = 0;
            while (true) {
                try {
                    E ePeek = this.b.peek();
                    if (ePeek == null || ePeek.getDelay(TimeUnit.NANOSECONDS) > 0) {
                        break;
                    }
                    collection.add(ePeek);
                    this.b.poll();
                    i++;
                } finally {
                    reentrantLock.unlock();
                }
            }
            return i;
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super E> collection, int i) {
        collection.getClass();
        if (collection != this) {
            int i2 = 0;
            if (i <= 0) {
                return 0;
            }
            ReentrantLock reentrantLock = this.a;
            reentrantLock.lock();
            do {
                try {
                    E ePeek = this.b.peek();
                    if (ePeek == null || ePeek.getDelay(TimeUnit.NANOSECONDS) > 0) {
                        break;
                    }
                    collection.add(ePeek);
                    this.b.poll();
                    i2++;
                } finally {
                    reentrantLock.unlock();
                }
            } while (i2 < i);
            return i2;
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public final Object poll(long j, TimeUnit timeUnit) throws InterruptedException {
        E ePoll;
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                E ePeek = this.b.peek();
                ePoll = null;
                if (ePeek != null) {
                    long delay = ePeek.getDelay(TimeUnit.NANOSECONDS);
                    if (delay <= 0) {
                        ePoll = this.b.poll();
                        if (this.c == null && this.b.peek() != null) {
                        }
                    } else if (nanos <= 0) {
                        if (this.c == null && this.b.peek() != null) {
                        }
                    } else if (nanos >= delay && this.c == null) {
                        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                        this.c = threadCurrentThread;
                        try {
                            nanos -= delay - this.d.awaitNanos(delay);
                            if (this.c == threadCurrentThread) {
                                this.c = null;
                            }
                        } catch (Throwable th) {
                            if (this.c == threadCurrentThread) {
                                this.c = null;
                            }
                            throw th;
                        }
                    } else {
                        nanos = this.d.awaitNanos(nanos);
                    }
                } else if (nanos > 0) {
                    nanos = this.d.awaitNanos(nanos);
                }
            } finally {
                if (this.c == null && this.b.peek() != null) {
                    this.d.signal();
                }
                reentrantLock.unlock();
            }
        }
        return ePoll;
    }

    @Override // java.util.concurrent.BlockingQueue
    public final boolean offer(Object obj, long j, TimeUnit timeUnit) {
        LIZ((Delayed) obj);
        return true;
    }
}
