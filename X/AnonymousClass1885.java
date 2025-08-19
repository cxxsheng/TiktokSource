package X;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;

/* renamed from: X.1885, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1885<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
    public final AnonymousClass1882<K, V, Map.Entry<K, V>> a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }

    public AnonymousClass1885(C181Z<K, V> c181z) {
        AnonymousClass1886[] anonymousClass1886Arr = new AnonymousClass1886[8];
        int i = 0;
        do {
            anonymousClass1886Arr[i] = new AnonymousClass1886<K, V, Map.Entry<K, V>>(this) { // from class: X.1887
                public final AnonymousClass1885<K, V> d;

                @Override // java.util.Iterator
                public final Object next() {
                    int i2 = this.c + 2;
                    this.c = i2;
                    AnonymousClass1885<K, V> anonymousClass1885 = this.d;
                    Object[] objArr = this.a;
                    return new AnonymousClass1884(anonymousClass1885, objArr[i2 - 2], objArr[i2 - 1]);
                }

                {
                    this.d = this;
                }
            };
            i++;
        } while (i < 8);
        this.a = new AnonymousClass1882<>(c181z, anonymousClass1886Arr);
    }
}
