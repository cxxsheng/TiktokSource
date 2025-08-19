package X;

import X.C1I7O;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.1I7F, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I7F<K, V, E extends C1I7O<K, V, E>> extends WeakReference<V> implements C1I7M<K, V, E> {
    public final E a;

    @Override // X.C1I7M
    public final E LIZ() {
        return this.a;
    }

    @Override // X.C1I7M
    public final C1I7M LIZIZ(ReferenceQueue referenceQueue, C1I7P c1i7p) {
        return new C1I7F(referenceQueue, get(), c1i7p);
    }

    public C1I7F(ReferenceQueue<V> referenceQueue, V v, E e) {
        super(v, referenceQueue);
        this.a = e;
    }
}
