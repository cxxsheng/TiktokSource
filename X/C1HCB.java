package X;

import rx.internal.util.atomic.LinkedQueueNode;

/* renamed from: X.1HCB, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HCB<E> extends C1HC9<E> {
    public C1HCB() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        this.a.lazySet(linkedQueueNode);
        this.b.lazySet(linkedQueueNode);
        linkedQueueNode.soNext(null);
    }

    @Override // java.util.Queue
    public final E peek() {
        LinkedQueueNode<E> linkedQueueNodeLvNext = this.b.get().lvNext();
        if (linkedQueueNodeLvNext != null) {
            return linkedQueueNodeLvNext.lpValue();
        }
        return null;
    }

    @Override // java.util.Queue
    public final E poll() {
        LinkedQueueNode<E> linkedQueueNodeLvNext = this.b.get().lvNext();
        if (linkedQueueNodeLvNext != null) {
            E andNullValue = linkedQueueNodeLvNext.getAndNullValue();
            this.b.lazySet(linkedQueueNodeLvNext);
            return andNullValue;
        }
        return null;
    }

    @Override // java.util.Queue
    public final boolean offer(E e) {
        if (e != null) {
            LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e);
            this.a.get().soNext(linkedQueueNode);
            this.a.lazySet(linkedQueueNode);
            return true;
        }
        throw new NullPointerException("null elements not allowed");
    }
}
