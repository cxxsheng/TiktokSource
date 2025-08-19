package X;

import com.bytedance.jedi.model.guava.cache.LocalCache;
import java.util.AbstractQueue;
import java.util.Iterator;

/* renamed from: X.1GH8, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GH8<K, V> extends AbstractQueue<C1GH7<K, V>> {
    public final C1GHL a = new C1GHL();

    @Override // java.util.Queue
    public final Object peek() {
        C1GHL c1ghl = this.a;
        C1GH7<K, V> c1gh7 = c1ghl.a;
        if (c1gh7 == c1ghl) {
            return null;
        }
        return c1gh7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        C1GHL c1ghl = this.a;
        if (c1ghl.a == c1ghl) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<C1GH7<K, V>> iterator() {
        C1GHL c1ghl = this.a;
        final C1GH7<K, V> c1gh7 = c1ghl.a;
        if (c1gh7 == c1ghl) {
            c1gh7 = null;
        }
        return new AbstractC1880940ywD<C1GH7<K, V>>(c1gh7) { // from class: X.1GHR
            @Override // X.AbstractC1880940ywD
            public final C1GH7 LIZ(Object obj) {
                C1GH7<K, V> nextInWriteQueue = ((C1GH7) obj).getNextInWriteQueue();
                if (nextInWriteQueue == this.b.a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        };
    }

    @Override // java.util.Queue
    public final Object poll() {
        C1GHL c1ghl = this.a;
        C1GH7<K, V> c1gh7 = c1ghl.a;
        if (c1gh7 == c1ghl) {
            return null;
        }
        remove(c1gh7);
        return c1gh7;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        C1GH7<K, V> c1gh7 = this.a.a;
        while (true) {
            C1GHL c1ghl = this.a;
            if (c1gh7 != c1ghl) {
                C1GH7<K, V> nextInWriteQueue = c1gh7.getNextInWriteQueue();
                LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                c1gh7.setNextInWriteQueue(nullEntry);
                c1gh7.setPreviousInWriteQueue(nullEntry);
                c1gh7 = nextInWriteQueue;
            } else {
                c1ghl.a = c1ghl;
                c1ghl.b = c1ghl;
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = 0;
        for (C1GH7<K, V> nextInWriteQueue = this.a.a; nextInWriteQueue != this.a; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
            i++;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (((C1GH7) obj).getNextInWriteQueue() != LocalCache.NullEntry.INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        C1GH7 c1gh7 = (C1GH7) obj;
        C1GH7<K, V> previousInWriteQueue = c1gh7.getPreviousInWriteQueue();
        C1GH7<K, V> nextInWriteQueue = c1gh7.getNextInWriteQueue();
        previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
        nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
        c1gh7.setNextInWriteQueue(nullEntry);
        c1gh7.setPreviousInWriteQueue(nullEntry);
        if (nextInWriteQueue != nullEntry) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        C1GH7<K, V> c1gh7 = (C1GH7) obj;
        C1GH7<K, V> previousInWriteQueue = c1gh7.getPreviousInWriteQueue();
        C1GH7<K, V> nextInWriteQueue = c1gh7.getNextInWriteQueue();
        previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
        nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
        C1GH7<K, V> c1gh72 = this.a.b;
        c1gh72.setNextInWriteQueue(c1gh7);
        c1gh7.setPreviousInWriteQueue(c1gh72);
        C1GHL c1ghl = this.a;
        c1gh7.setNextInWriteQueue(c1ghl);
        c1ghl.b = c1gh7;
        return true;
    }
}
