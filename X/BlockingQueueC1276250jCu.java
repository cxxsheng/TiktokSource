package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class BlockingQueueC1276250jCu<T> implements BlockingQueue<T> {
    public final BlockingQueue<T> a;
    public final AtomicLong b;
    public final AtomicLong c;

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue, java.util.Collection
    public final boolean add(T t2) {
        return this.a.add(t2);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends T> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.addAll(elements);
    }

    @Override // java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.containsAll(elements);
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super T> collection) {
        return this.a.drainTo(collection);
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super T> collection, int i) {
        return this.a.drainTo(collection, i);
    }

    @Override // java.util.Queue
    public final T element() {
        return this.a.element();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return this.a.iterator();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue
    public final boolean offer(T t2) {
        return this.a.offer(t2);
    }

    @Override // java.util.concurrent.BlockingQueue
    public final boolean offer(T t2, long j, TimeUnit timeUnit) {
        return this.a.offer(t2, j, timeUnit);
    }

    @Override // java.util.Queue
    public final T peek() {
        return this.a.peek();
    }

    @Override // java.util.concurrent.BlockingQueue
    public final T poll(long j, TimeUnit timeUnit) {
        return this.a.poll(j, timeUnit);
    }

    @Override // java.util.concurrent.BlockingQueue
    public final void put(T t2) throws InterruptedException {
        this.a.put(t2);
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int remainingCapacity() {
        return this.a.remainingCapacity();
    }

    @Override // java.util.Queue
    public final T remove() {
        return this.a.remove();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public final boolean remove(Object obj) {
        return this.a.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.removeAll(elements);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.retainAll(elements);
    }

    @Override // java.util.concurrent.BlockingQueue
    public final T take() {
        return this.a.take();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Queue
    public final T poll() {
        T tPoll = this.a.poll();
        if (tPoll != null) {
            this.c.incrementAndGet();
            return tPoll;
        }
        return null;
    }

    public BlockingQueueC1276250jCu(BlockingQueue<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
        this.b = new AtomicLong();
        this.c = new AtomicLong();
    }
}
