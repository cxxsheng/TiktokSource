package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractMutableCollection;
import kotlin.collections.AbstractMutableMap;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181Z, reason: invalid class name */
/* loaded from: classes39.dex */
public class C181Z<K, V> extends AbstractMutableMap<K, V> implements C181W<K, V> {
    public C181T<K, V> a;
    public C181L b = new C181L();
    public C212583181a<K, V> c;
    public V d;
    public int e;
    public int f;

    @Override // kotlin.collections.AbstractMutableMap
    public final int getSize() {
        return this.f;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set<Map.Entry<K, V>> getEntries() {
        return new C212586181d(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set<K> getKeys() {
        return new AbstractMutableSet<K>(this) { // from class: X.181b
            public final C181Z<K, V> a;

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final void clear() {
                this.a.clear();
            }

            @Override // kotlin.collections.AbstractMutableSet
            public final int getSize() {
                return this.a.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<K> iterator() {
                final C181Z<K, V> c181z = this.a;
                return new AnonymousClass1882<K, V, K>(c181z) { // from class: X.188B
                    {
                        AnonymousClass1886[] anonymousClass1886Arr = new AnonymousClass1886[8];
                        int i = 0;
                        do {
                            anonymousClass1886Arr[i] = new C188C();
                            i++;
                        } while (i < 8);
                    }
                };
            }

            {
                this.a = this;
            }

            @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean add(K k) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(Object obj) {
                return this.a.containsKey(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(Object obj) {
                if (this.a.containsKey(obj)) {
                    this.a.remove(obj);
                    return true;
                }
                return false;
            }
        };
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Collection<V> getValues() {
        return new AbstractMutableCollection<V>(this) { // from class: X.181c
            public final C181Z<K, V> a;

            @Override // java.util.AbstractCollection, java.util.Collection
            public final void clear() {
                this.a.clear();
            }

            @Override // kotlin.collections.AbstractMutableCollection
            public final int getSize() {
                return this.a.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public final Iterator<V> iterator() {
                final C181Z<K, V> c181z = this.a;
                return new AnonymousClass1882<K, V, V>(c181z) { // from class: X.188E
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

            @Override // kotlin.collections.AbstractMutableCollection, java.util.AbstractCollection, java.util.Collection
            public final boolean add(V v) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public final boolean contains(Object obj) {
                return this.a.containsValue(obj);
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        C212583181a<K, V> c212583181a = C212583181a.LJ;
        Intrinsics.checkNotNull(c212583181a, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.c = c212583181a;
        LIZLLL(0);
    }

    @Override // X.C181W
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public C181T<K, V> build() {
        C212583181a<K, V> c212583181a = this.c;
        C181T<K, V> c181t = this.a;
        if (c212583181a != c181t.a) {
            this.b = new C181L();
            c181t = new C181T<>(this.c, size());
        }
        this.a = c181t;
        return c181t;
    }

    public final void LIZLLL(int i) {
        this.f = i;
        this.e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(K k) {
        int iHashCode;
        C212583181a<K, V> c212583181a = this.c;
        if (k != null) {
            iHashCode = k.hashCode();
        } else {
            iHashCode = 0;
        }
        return c212583181a.LIZLLL(iHashCode, 0, k);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(K k) {
        int iHashCode;
        C212583181a<K, V> c212583181a = this.c;
        if (k != null) {
            iHashCode = k.hashCode();
        } else {
            iHashCode = 0;
        }
        return (V) c212583181a.LJI(iHashCode, 0, k);
    }

    public C181Z(C181T<K, V> c181t) {
        this.a = c181t;
        this.c = c181t.a;
        this.f = c181t.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(K k) {
        int iHashCode;
        this.d = null;
        C212583181a<K, V> c212583181a = this.c;
        if (k != null) {
            iHashCode = k.hashCode();
        } else {
            iHashCode = 0;
        }
        C212583181a<K, V> c212583181aLJIILIIL = c212583181a.LJIILIIL(iHashCode, k, 0, this);
        if (c212583181aLJIILIIL == null) {
            c212583181aLJIILIIL = C212583181a.LJ;
            Intrinsics.checkNotNull(c212583181aLJIILIIL, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.c = c212583181aLJIILIIL;
        return this.d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        C181Z c181z;
        C181T<K, V> c181tBuild;
        if (((map instanceof C181T) && (c181tBuild = (C181T) map) != null) || ((map instanceof C181Z) && (c181z = (C181Z) map) != null && (c181tBuild = c181z.build()) != null)) {
            C2059007vF c2059007vF = new C2059007vF(0);
            int size = size();
            C212583181a<K, V> c212583181a = this.c;
            C212583181a<K, V> c212583181a2 = c181tBuild.a;
            Intrinsics.checkNotNull(c212583181a2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
            this.c = c212583181a.LJIIL(c212583181a2, 0, c2059007vF, this);
            int size2 = (c181tBuild.size() + size) - c2059007vF.LIZ;
            if (size != size2) {
                LIZLLL(size2);
                return;
            }
            return;
        }
        super.putAll(map);
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        int iHashCode;
        this.d = null;
        C212583181a<K, V> c212583181a = this.c;
        if (k != null) {
            iHashCode = k.hashCode();
        } else {
            iHashCode = 0;
        }
        this.c = c212583181a.LJIIJJI(iHashCode, k, v, 0, this);
        return this.d;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iHashCode;
        int size = size();
        C212583181a<K, V> c212583181a = this.c;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        C212583181a<K, V> c212583181aLJIILJJIL = c212583181a.LJIILJJIL(iHashCode, obj, obj2, 0, this);
        if (c212583181aLJIILJJIL == null) {
            c212583181aLJIILJJIL = C212583181a.LJ;
            Intrinsics.checkNotNull(c212583181aLJIILJJIL, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.c = c212583181aLJIILJJIL;
        if (size == size()) {
            return false;
        }
        return true;
    }
}
