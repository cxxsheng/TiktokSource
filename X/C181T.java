package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractCollection;
import kotlin.collections.AbstractMap;

/* renamed from: X.181T, reason: invalid class name */
/* loaded from: classes39.dex */
public class C181T<K, V> extends AbstractMap<K, V> implements InterfaceC212591181i<K, V> {
    public static final C181T c = new C181T(C212583181a.LJ, 0);
    public final C212583181a<K, V> a;
    public final int b;

    @Override // kotlin.collections.AbstractMap
    public final int getSize() {
        return this.b;
    }

    @Override // X.InterfaceC212591181i
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public C181Z<K, V> builder() {
        return new C181Z<>(this);
    }

    @Override // kotlin.collections.AbstractMap
    public final Set<Map.Entry<K, V>> getEntries() {
        return new C181Q(this);
    }

    @Override // kotlin.collections.AbstractMap
    public final Set getKeys() {
        return new C181R(this);
    }

    @Override // kotlin.collections.AbstractMap
    public final Collection getValues() {
        return new AbstractCollection<V>(this) { // from class: X.181S
            public final C181T<K, V> a;

            @Override // kotlin.collections.AbstractCollection
            public final int getSize() {
                return this.a.size();
            }

            @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<V> iterator() {
                final C212583181a<K, V> c212583181a = this.a.a;
                return new AnonymousClass1883<K, V, V>(c212583181a) { // from class: X.188D
                    {
                        AnonymousClass1886[] anonymousClass1886Arr = new AnonymousClass1886[8];
                        int i = 0;
                        do {
                            anonymousClass1886Arr[i] = new C188F();
                            i++;
                        } while (i < 8);
                    }
                };
            }

            {
                this.a = this;
            }

            @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
            public final boolean contains(Object obj) {
                return this.a.containsValue(obj);
            }
        };
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public boolean containsKey(K k) {
        int iHashCode;
        C212583181a<K, V> c212583181a = this.a;
        if (k != null) {
            iHashCode = k.hashCode();
        } else {
            iHashCode = 0;
        }
        return c212583181a.LIZLLL(iHashCode, 0, k);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public V get(K k) {
        int iHashCode;
        C212583181a<K, V> c212583181a = this.a;
        if (k != null) {
            iHashCode = k.hashCode();
        } else {
            iHashCode = 0;
        }
        return (V) c212583181a.LJI(iHashCode, 0, k);
    }

    public C181T(C212583181a<K, V> c212583181a, int i) {
        this.a = c212583181a;
        this.b = i;
    }

    public final C181T LJ(Object obj, C181O c181o) {
        int iHashCode;
        C212583181a<K, V> c212583181a = this.a;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        C181U c181uLJIJJ = c212583181a.LJIJJ(iHashCode, obj, 0, c181o);
        if (c181uLJIJJ == null) {
            return this;
        }
        return new C181T(c181uLJIJJ.LIZ, size() + c181uLJIJJ.LIZIZ);
    }
}
