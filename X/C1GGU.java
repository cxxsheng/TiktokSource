package X;

import com.google.common.cache.LocalCache;
import java.util.AbstractQueue;
import java.util.Iterator;

/* renamed from: X.1GGU, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GGU<K, V> extends AbstractQueue<C1GGV<K, V>> {
    public final C1GGP a = new C1GGP();

    @Override // java.util.Queue
    public final Object peek() {
        C1GGP c1ggp = this.a;
        C1GGV<K, V> c1ggv = c1ggp.a;
        if (c1ggv == c1ggp) {
            return null;
        }
        return c1ggv;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        C1GGP c1ggp = this.a;
        if (c1ggp.a == c1ggp) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<C1GGV<K, V>> iterator() {
        C1GGP c1ggp = this.a;
        final C1GGV<K, V> c1ggv = c1ggp.a;
        if (c1ggv == c1ggp) {
            c1ggv = null;
        }
        return new C186U<C1GGV<K, V>>(c1ggv) { // from class: X.1GGT
            @Override // X.C186U
            public final C1GGV LIZ(Object obj) {
                C1GGV<K, V> nextInWriteQueue = ((C1GGV) obj).getNextInWriteQueue();
                if (nextInWriteQueue == this.b.a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        };
    }

    @Override // java.util.Queue
    public final Object poll() {
        C1GGP c1ggp = this.a;
        C1GGV<K, V> c1ggv = c1ggp.a;
        if (c1ggv == c1ggp) {
            return null;
        }
        remove(c1ggv);
        return c1ggv;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        C1GGV<K, V> c1ggv = this.a.a;
        while (true) {
            C1GGP c1ggp = this.a;
            if (c1ggv != c1ggp) {
                C1GGV<K, V> nextInWriteQueue = c1ggv.getNextInWriteQueue();
                LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                c1ggv.setNextInWriteQueue(nullEntry);
                c1ggv.setPreviousInWriteQueue(nullEntry);
                c1ggv = nextInWriteQueue;
            } else {
                c1ggp.a = c1ggp;
                c1ggp.b = c1ggp;
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = 0;
        for (C1GGV<K, V> nextInWriteQueue = this.a.a; nextInWriteQueue != this.a; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
            i++;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (((C1GGV) obj).getNextInWriteQueue() != LocalCache.NullEntry.INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        C1GGV c1ggv = (C1GGV) obj;
        C1GGV<K, V> previousInWriteQueue = c1ggv.getPreviousInWriteQueue();
        C1GGV<K, V> nextInWriteQueue = c1ggv.getNextInWriteQueue();
        previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
        nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
        c1ggv.setNextInWriteQueue(nullEntry);
        c1ggv.setPreviousInWriteQueue(nullEntry);
        if (nextInWriteQueue != nullEntry) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        C1GGV<K, V> c1ggv = (C1GGV) obj;
        C1GGV<K, V> previousInWriteQueue = c1ggv.getPreviousInWriteQueue();
        C1GGV<K, V> nextInWriteQueue = c1ggv.getNextInWriteQueue();
        previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
        nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
        C1GGV<K, V> c1ggv2 = this.a.b;
        c1ggv2.setNextInWriteQueue(c1ggv);
        c1ggv.setPreviousInWriteQueue(c1ggv2);
        C1GGP c1ggp = this.a;
        c1ggv.setNextInWriteQueue(c1ggp);
        c1ggp.b = c1ggv;
        return true;
    }
}
