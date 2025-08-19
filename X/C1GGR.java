package X;

import com.google.common.cache.LocalCache;
import java.util.AbstractQueue;
import java.util.Iterator;

/* renamed from: X.1GGR, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GGR<K, V> extends AbstractQueue<C1GGV<K, V>> {
    public final C1GGQ a = new C1GGQ();

    @Override // java.util.Queue
    public final Object peek() {
        C1GGQ c1ggq = this.a;
        C1GGV<K, V> c1ggv = c1ggq.a;
        if (c1ggv == c1ggq) {
            return null;
        }
        return c1ggv;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        C1GGQ c1ggq = this.a;
        if (c1ggq.a == c1ggq) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<C1GGV<K, V>> iterator() {
        C1GGQ c1ggq = this.a;
        final C1GGV<K, V> c1ggv = c1ggq.a;
        if (c1ggv == c1ggq) {
            c1ggv = null;
        }
        return new C186U<C1GGV<K, V>>(c1ggv) { // from class: X.1GGS
            @Override // X.C186U
            public final C1GGV LIZ(Object obj) {
                C1GGV<K, V> nextInAccessQueue = ((C1GGV) obj).getNextInAccessQueue();
                if (nextInAccessQueue == this.b.a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        };
    }

    @Override // java.util.Queue
    public final Object poll() {
        C1GGQ c1ggq = this.a;
        C1GGV<K, V> c1ggv = c1ggq.a;
        if (c1ggv == c1ggq) {
            return null;
        }
        remove(c1ggv);
        return c1ggv;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        C1GGV<K, V> c1ggv = this.a.a;
        while (true) {
            C1GGQ c1ggq = this.a;
            if (c1ggv != c1ggq) {
                C1GGV<K, V> nextInAccessQueue = c1ggv.getNextInAccessQueue();
                LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                c1ggv.setNextInAccessQueue(nullEntry);
                c1ggv.setPreviousInAccessQueue(nullEntry);
                c1ggv = nextInAccessQueue;
            } else {
                c1ggq.a = c1ggq;
                c1ggq.b = c1ggq;
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = 0;
        for (C1GGV<K, V> nextInAccessQueue = this.a.a; nextInAccessQueue != this.a; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
            i++;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (((C1GGV) obj).getNextInAccessQueue() != LocalCache.NullEntry.INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        C1GGV c1ggv = (C1GGV) obj;
        C1GGV<K, V> previousInAccessQueue = c1ggv.getPreviousInAccessQueue();
        C1GGV<K, V> nextInAccessQueue = c1ggv.getNextInAccessQueue();
        previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
        nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
        c1ggv.setNextInAccessQueue(nullEntry);
        c1ggv.setPreviousInAccessQueue(nullEntry);
        if (nextInAccessQueue != nullEntry) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        C1GGV<K, V> c1ggv = (C1GGV) obj;
        C1GGV<K, V> previousInAccessQueue = c1ggv.getPreviousInAccessQueue();
        C1GGV<K, V> nextInAccessQueue = c1ggv.getNextInAccessQueue();
        previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
        nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
        C1GGV<K, V> c1ggv2 = this.a.b;
        c1ggv2.setNextInAccessQueue(c1ggv);
        c1ggv.setPreviousInAccessQueue(c1ggv2);
        C1GGQ c1ggq = this.a;
        c1ggv.setNextInAccessQueue(c1ggq);
        c1ggq.b = c1ggv;
        return true;
    }
}
