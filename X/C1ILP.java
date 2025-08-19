package X;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;

/* renamed from: X.1ILP, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILP<K, V> extends C1ILS<K, V> implements Iterator<K>, KMutableIterator {
    @Override // java.util.Iterator
    public final K next() {
        Map.Entry<? extends K, ? extends V> entry = this.e;
        if (entry != null) {
            LIZ();
            return entry.getKey();
        }
        throw new IllegalStateException();
    }

    public C1ILP(C1ILX<K, V> c1ilx, Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(c1ilx, it);
    }
}
