package X;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.AbstractSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181Q, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181Q<K, V> extends AbstractSet<Map.Entry<? extends K, ? extends V>> implements C0FQN<Map.Entry<? extends K, ? extends V>> {
    public final C181T<K, V> a;

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.a.size();
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        final C212583181a<K, V> c212583181a = this.a.a;
        return new AnonymousClass1883<K, V, Map.Entry<? extends K, ? extends V>>(c212583181a) { // from class: X.1888
            {
                AnonymousClass1886[] anonymousClass1886Arr = new AnonymousClass1886[8];
                int i = 0;
                do {
                    anonymousClass1886Arr[i] = new AnonymousClass1886<K, V, Map.Entry<? extends K, ? extends V>>() { // from class: X.1889
                        @Override // java.util.Iterator
                        public final Object next() {
                            int i2 = this.c + 2;
                            this.c = i2;
                            Object[] objArr = this.a;
                            return new C701302hk(objArr[i2 - 2], objArr[i2 - 1]);
                        }
                    };
                    i++;
                } while (i < 8);
            }
        };
    }

    public C181Q(C181T<K, V> c181t) {
        this.a = c181t;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!(entry instanceof Map.Entry)) {
            return false;
        }
        V v = this.a.get(entry.getKey());
        if (v != null) {
            return Intrinsics.areEqual(v, entry.getValue());
        }
        if (entry.getValue() != null || !this.a.containsKey(entry.getKey())) {
            return false;
        }
        return true;
    }
}
