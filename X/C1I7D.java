package X;

import com.google.common.collect.MapMakerInternalMap;

/* renamed from: X.1I7D, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I7D<K, V> extends C1I7N<K, V, C1I7D<K, V>> implements C1I7P<K, V, C1I7D<K, V>> {
    public volatile C1I7M<K, V, C1I7D<K, V>> d;

    @Override // X.C1I7P
    public final C1I7M<K, V, C1I7D<K, V>> getValueReference() {
        return this.d;
    }

    @Override // X.C1I7O
    public final V getValue() {
        return this.d.get();
    }

    public C1I7D(K k, int i, C1I7D<K, V> c1i7d) {
        super(k, i, c1i7d);
        this.d = MapMakerInternalMap.unsetWeakValueReference();
    }
}
