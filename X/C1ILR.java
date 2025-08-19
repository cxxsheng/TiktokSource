package X;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;

/* renamed from: X.1ILR, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILR<K, V> extends C1ILS<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
    @Override // java.util.Iterator
    public final Object next() {
        LIZ();
        if (this.d != null) {
            return new C1ILT(this);
        }
        throw new IllegalStateException();
    }

    public C1ILR(C1ILX<K, V> c1ilx, Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(c1ilx, it);
    }
}
