package X;

import com.bytedance.android.livesdk.interactivity.api.entity.PSMessagePriority;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590270rNO implements Queue<AbstractC1587520rIx<?>> {
    public final PSMessagePriority a;
    public final Queue<AbstractC1587520rIx<?>> b;
    public final int c;
    public final /* synthetic */ C1590160rND d;

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends AbstractC1587520rIx<?>> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.b.addAll(elements);
    }

    @Override // java.util.Collection
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.b.containsAll(elements);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<AbstractC1587520rIx<?>> iterator() {
        return this.b.iterator();
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.b.removeAll(elements);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.b.retainAll(elements);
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

    @Override // java.util.Queue
    public final AbstractC1587520rIx<?> element() {
        return this.b.element();
    }

    @Override // java.util.Queue
    public final AbstractC1587520rIx<?> peek() {
        return this.b.peek();
    }

    @Override // java.util.Queue
    public final AbstractC1587520rIx<?> poll() {
        return this.b.poll();
    }

    @Override // java.util.Queue
    public final AbstractC1587520rIx<?> remove() {
        return this.b.remove();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.b.size();
    }

    @Override // java.util.Queue, java.util.Collection
    public final boolean add(Object obj) {
        return this.b.add(obj);
    }

    @Override // java.util.Queue
    public final boolean offer(AbstractC1587520rIx<?> abstractC1587520rIx) {
        return this.b.offer(abstractC1587520rIx);
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null && !(obj instanceof AbstractC1587520rIx)) {
            return false;
        }
        return this.b.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        if (obj != null && !(obj instanceof AbstractC1587520rIx)) {
            return false;
        }
        return this.b.remove(obj);
    }

    public C1590270rNO(C1590160rND c1590160rND, PSMessagePriority priority, Queue<AbstractC1587520rIx<?>> queue, C1590320rNT sizeLimitConfig) {
        int i;
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(sizeLimitConfig, "sizeLimitConfig");
        this.d = c1590160rND;
        this.a = priority;
        this.b = queue;
        sizeLimitConfig.getClass();
        int i2 = C1590230rNK.LIZ[priority.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = sizeLimitConfig.LIZIZ;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = sizeLimitConfig.LIZJ;
            }
        } else {
            i = sizeLimitConfig.LIZ;
        }
        this.c = i;
    }
}
