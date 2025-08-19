package X;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;

/* renamed from: X.1ILQ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILQ<K, V> extends C1ILS<K, V> implements Iterator<V>, KMutableIterator {
    @Override // java.util.Iterator
    public final V next() {
        Map.Entry<? extends K, ? extends V> entry = this.e;
        if (entry != null) {
            LIZ();
            return entry.getValue();
        }
        throw new IllegalStateException();
    }

    public C1ILQ(C1ILX<K, V> c1ilx, Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(c1ilx, it);
    }
}
