package X;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.0sWT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1634340sWT<E> extends AbstractQueue<E> {
    public final AtomicReferenceArray<E> a;
    public final int b;

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public AbstractC1634340sWT(int i) {
        int iLIZ = C1634280sWN.LIZ(i);
        this.b = iLIZ - 1;
        this.a = new AtomicReferenceArray<>(iLIZ);
    }
}
