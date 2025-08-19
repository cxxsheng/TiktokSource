package X;

import rx.internal.util.atomic.LinkedQueueNode;

/* renamed from: X.1HCD, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HCD<E> extends C1HCE<E> {
    @Override // java.util.Queue
    public final E peek() {
        LinkedQueueNode<E> linkedQueueNodeLvNext = this.c.lvNext();
        if (linkedQueueNodeLvNext != null) {
            return linkedQueueNodeLvNext.lpValue();
        }
        return null;
    }

    public C1HCD() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        this.a = linkedQueueNode;
        this.c = linkedQueueNode;
        linkedQueueNode.soNext(null);
    }

    @Override // java.util.Queue
    public final E poll() {
        LinkedQueueNode<E> linkedQueueNodeLvNext = this.c.lvNext();
        if (linkedQueueNodeLvNext != null) {
            E andNullValue = linkedQueueNodeLvNext.getAndNullValue();
            this.c = linkedQueueNodeLvNext;
            return andNullValue;
        }
        return null;
    }

    @Override // java.util.Queue
    public final boolean offer(E e) {
        if (e != null) {
            LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e);
            this.a.soNext(linkedQueueNode);
            this.a = linkedQueueNode;
            return true;
        }
        throw new NullPointerException("null elements not allowed");
    }
}
