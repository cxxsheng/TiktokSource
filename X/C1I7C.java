package X;

import com.google.common.collect.MapMakerInternalMap;
import java.lang.ref.ReferenceQueue;

/* renamed from: X.1I7C, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I7C<K, V> extends C1I7G<K, V, C1I7C<K, V>> implements C1I7P<K, V, C1I7C<K, V>> {
    public volatile C1I7M<K, V, C1I7C<K, V>> c;

    @Override // X.C1I7P
    public final C1I7M<K, V, C1I7C<K, V>> getValueReference() {
        return this.c;
    }

    @Override // X.C1I7O
    public final V getValue() {
        return this.c.get();
    }

    public C1I7C(ReferenceQueue<K> referenceQueue, K k, int i, C1I7C<K, V> c1i7c) {
        super(referenceQueue, k, i, c1i7c);
        this.c = MapMakerInternalMap.unsetWeakValueReference();
    }
}
