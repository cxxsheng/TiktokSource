package X;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.util.atomic.LinkedQueueNode;

/* renamed from: X.1HC9, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HC9<E> extends AbstractQueue<E> {
    public final AtomicReference<LinkedQueueNode<E>> a = new AtomicReference<>();
    public final AtomicReference<LinkedQueueNode<E>> b = new AtomicReference<>();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (this.b.get() == this.a.get()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNode = this.b.get();
        LinkedQueueNode<E> linkedQueueNode2 = this.a.get();
        int i = 0;
        while (linkedQueueNode != linkedQueueNode2 && i < Integer.MAX_VALUE) {
            do {
                linkedQueueNodeLvNext = linkedQueueNode.lvNext();
            } while (linkedQueueNodeLvNext == null);
            i++;
            linkedQueueNode = linkedQueueNodeLvNext;
        }
        return i;
    }
}
