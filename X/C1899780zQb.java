package X;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.0zQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1899780zQb<K, V> implements Iterable<Map.Entry<K, V>> {
    public C1899770zQa<K, V> a;
    public C1899770zQa<K, V> b;
    public final WeakHashMap<InterfaceC1899820zQf<K, V>, Boolean> c = new WeakHashMap<>();
    public int d = 0;

    public Map.Entry<K, V> eldest() {
        return this.a;
    }

    public Map.Entry<K, V> newest() {
        return this.b;
    }

    public int size() {
        return this.d;
    }

    public C1899780zQb<K, V>.d iteratorWithAdditions() {
        C1899780zQb<K, V>.d dVar = new d();
        this.c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    /* renamed from: X.0zQb$d */
    public class d implements Iterator<Map.Entry<K, V>>, InterfaceC1899820zQf<K, V> {
        public C1899770zQa<K, V> a;
        public boolean b = true;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b) {
                if (C1899780zQb.this.a != null) {
                    return true;
                }
                return false;
            }
            C1899770zQa<K, V> c1899770zQa = this.a;
            if (c1899770zQa != null && c1899770zQa.c != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            C1899770zQa<K, V> c1899770zQa;
            if (this.b) {
                this.b = false;
                this.a = C1899780zQb.this.a;
            } else {
                C1899770zQa<K, V> c1899770zQa2 = this.a;
                if (c1899770zQa2 != null) {
                    c1899770zQa = c1899770zQa2.c;
                } else {
                    c1899770zQa = null;
                }
                this.a = c1899770zQa;
            }
            return this.a;
        }

        public d() {
        }

        @Override // X.InterfaceC1899820zQf
        public final void LIZ(C1899770zQa<K, V> c1899770zQa) {
            boolean z;
            C1899770zQa<K, V> c1899770zQa2 = this.a;
            if (c1899770zQa == c1899770zQa2) {
                C1899770zQa<K, V> c1899770zQa3 = c1899770zQa2.d;
                this.a = c1899770zQa3;
                if (c1899770zQa3 == null) {
                    z = true;
                } else {
                    z = false;
                }
                this.b = z;
            }
        }
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        final C1899770zQa<K, V> c1899770zQa = this.b;
        final C1899770zQa<K, V> c1899770zQa2 = this.a;
        AbstractC1899790zQc<K, V> abstractC1899790zQc = new AbstractC1899790zQc<K, V>(c1899770zQa, c1899770zQa2) { // from class: X.0zQe
            @Override // X.AbstractC1899790zQc
            public final C1899770zQa<K, V> LIZIZ(C1899770zQa<K, V> c1899770zQa3) {
                return c1899770zQa3.c;
            }

            @Override // X.AbstractC1899790zQc
            public final C1899770zQa<K, V> LIZJ(C1899770zQa<K, V> c1899770zQa3) {
                return c1899770zQa3.d;
            }
        };
        this.c.put(abstractC1899790zQc, Boolean.FALSE);
        return abstractC1899790zQc;
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        final C1899770zQa<K, V> c1899770zQa = this.a;
        final C1899770zQa<K, V> c1899770zQa2 = this.b;
        AbstractC1899790zQc<K, V> abstractC1899790zQc = new AbstractC1899790zQc<K, V>(c1899770zQa, c1899770zQa2) { // from class: X.0zQd
            @Override // X.AbstractC1899790zQc
            public final C1899770zQa<K, V> LIZIZ(C1899770zQa<K, V> c1899770zQa3) {
                return c1899770zQa3.d;
            }

            @Override // X.AbstractC1899790zQc
            public final C1899770zQa<K, V> LIZJ(C1899770zQa<K, V> c1899770zQa3) {
                return c1899770zQa3.c;
            }
        };
        this.c.put(abstractC1899790zQc, Boolean.FALSE);
        return abstractC1899790zQc;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public C1899770zQa<K, V> get(K k) {
        C1899770zQa<K, V> c1899770zQa = this.a;
        while (c1899770zQa != null && !c1899770zQa.a.equals(k)) {
            c1899770zQa = c1899770zQa.c;
        }
        return c1899770zQa;
    }

    public V LIZLLL(K k) {
        C1899770zQa<K, V> c1899770zQa = get(k);
        if (c1899770zQa == null) {
            return null;
        }
        this.d--;
        if (!this.c.isEmpty()) {
            Iterator<InterfaceC1899820zQf<K, V>> it = this.c.keySet().iterator();
            while (it.hasNext()) {
                it.next().LIZ(c1899770zQa);
            }
        }
        C1899770zQa<K, V> c1899770zQa2 = c1899770zQa.d;
        if (c1899770zQa2 != null) {
            c1899770zQa2.c = c1899770zQa.c;
        } else {
            this.a = c1899770zQa.c;
        }
        C1899770zQa<K, V> c1899770zQa3 = c1899770zQa.c;
        if (c1899770zQa3 != null) {
            c1899770zQa3.d = c1899770zQa2;
        } else {
            this.b = c1899770zQa2;
        }
        c1899770zQa.c = null;
        c1899770zQa.d = null;
        return c1899770zQa.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1899780zQb)) {
            return false;
        }
        C1899780zQb c1899780zQb = (C1899780zQb) obj;
        if (size() != c1899780zQb.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c1899780zQb.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if (next == null) {
                if (next2 != null) {
                    return false;
                }
            } else if (!next.equals(next2)) {
                return false;
            }
        }
        if (!it.hasNext() && !it2.hasNext()) {
            return true;
        }
        return false;
    }

    public V LIZ(K k, V v) {
        C1899770zQa<K, V> c1899770zQa = get(k);
        if (c1899770zQa != null) {
            return c1899770zQa.b;
        }
        C1899770zQa<K, V> c1899770zQa2 = new C1899770zQa<>(k, v);
        this.d++;
        C1899770zQa<K, V> c1899770zQa3 = this.b;
        if (c1899770zQa3 == null) {
            this.a = c1899770zQa2;
            this.b = c1899770zQa2;
            return null;
        }
        c1899770zQa3.c = c1899770zQa2;
        c1899770zQa2.d = c1899770zQa3;
        this.b = c1899770zQa2;
        return null;
    }
}
