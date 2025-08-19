package X;

import X.C1I7O;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.1I7G, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1I7G<K, V, E extends C1I7O<K, V, E>> extends WeakReference<K> implements C1I7O<K, V, E> {
    public final int a;
    public final E b;

    @Override // X.C1I7O
    public final int getHash() {
        return this.a;
    }

    @Override // X.C1I7O
    public final E getNext() {
        return this.b;
    }

    @Override // X.C1I7O
    public final K getKey() {
        return get();
    }

    public C1I7G(ReferenceQueue<K> referenceQueue, K k, int i, E e) {
        super(k, referenceQueue);
        this.a = i;
        this.b = e;
    }
}
