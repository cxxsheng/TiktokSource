package X;

import com.bytedance.jedi.model.guava.cache.LocalCache;
import java.util.AbstractQueue;
import java.util.Iterator;

/* renamed from: X.1GH9, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GH9<K, V> extends AbstractQueue<C1GH7<K, V>> {
    public final C1GHM a = new C1GHM();

    @Override // java.util.Queue
    public final Object peek() {
        C1GHM c1ghm = this.a;
        C1GH7<K, V> c1gh7 = c1ghm.a;
        if (c1gh7 == c1ghm) {
            return null;
        }
        return c1gh7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        C1GHM c1ghm = this.a;
        if (c1ghm.a == c1ghm) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<C1GH7<K, V>> iterator() {
        C1GHM c1ghm = this.a;
        final C1GH7<K, V> c1gh7 = c1ghm.a;
        if (c1gh7 == c1ghm) {
            c1gh7 = null;
        }
        return new AbstractC1880940ywD<C1GH7<K, V>>(c1gh7) { // from class: X.1GHS
            @Override // X.AbstractC1880940ywD
            public final C1GH7 LIZ(Object obj) {
                C1GH7<K, V> nextInAccessQueue = ((C1GH7) obj).getNextInAccessQueue();
                if (nextInAccessQueue == this.b.a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        };
    }

    @Override // java.util.Queue
    public final Object poll() {
        C1GHM c1ghm = this.a;
        C1GH7<K, V> c1gh7 = c1ghm.a;
        if (c1gh7 == c1ghm) {
            return null;
        }
        remove(c1gh7);
        return c1gh7;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        C1GH7<K, V> c1gh7 = this.a.a;
        while (true) {
            C1GHM c1ghm = this.a;
            if (c1gh7 != c1ghm) {
                C1GH7<K, V> nextInAccessQueue = c1gh7.getNextInAccessQueue();
                LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                c1gh7.setNextInAccessQueue(nullEntry);
                c1gh7.setPreviousInAccessQueue(nullEntry);
                c1gh7 = nextInAccessQueue;
            } else {
                c1ghm.a = c1ghm;
                c1ghm.b = c1ghm;
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = 0;
        for (C1GH7<K, V> nextInAccessQueue = this.a.a; nextInAccessQueue != this.a; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
            i++;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (((C1GH7) obj).getNextInAccessQueue() != LocalCache.NullEntry.INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        C1GH7 c1gh7 = (C1GH7) obj;
        C1GH7<K, V> previousInAccessQueue = c1gh7.getPreviousInAccessQueue();
        C1GH7<K, V> nextInAccessQueue = c1gh7.getNextInAccessQueue();
        previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
        nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
        c1gh7.setNextInAccessQueue(nullEntry);
        c1gh7.setPreviousInAccessQueue(nullEntry);
        if (nextInAccessQueue != nullEntry) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        C1GH7<K, V> c1gh7 = (C1GH7) obj;
        C1GH7<K, V> previousInAccessQueue = c1gh7.getPreviousInAccessQueue();
        C1GH7<K, V> nextInAccessQueue = c1gh7.getNextInAccessQueue();
        previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
        nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
        C1GH7<K, V> c1gh72 = this.a.b;
        c1gh72.setNextInAccessQueue(c1gh7);
        c1gh7.setPreviousInAccessQueue(c1gh72);
        C1GHM c1ghm = this.a;
        c1gh7.setNextInAccessQueue(c1ghm);
        c1ghm.b = c1gh7;
        return true;
    }
}
