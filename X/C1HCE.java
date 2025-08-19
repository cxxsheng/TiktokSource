package X;

import java.util.Iterator;
import rx.internal.util.atomic.LinkedQueueNode;

/* renamed from: X.1HCE, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HCE<E> extends C1HCF<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (LIZLLL() == LIZ()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeLIZLLL = LIZLLL();
        LinkedQueueNode<E> linkedQueueNodeLIZ = LIZ();
        int i = 0;
        while (linkedQueueNodeLIZLLL != linkedQueueNodeLIZ && i < Integer.MAX_VALUE) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeLIZLLL.lvNext();
            } while (linkedQueueNodeLvNext == null);
            i++;
            linkedQueueNodeLIZLLL = linkedQueueNodeLvNext;
        }
        return i;
    }
}
