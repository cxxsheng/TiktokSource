package androidx.arch.core.internal;

import X.C1899770zQa;
import X.C1899780zQb;
import java.util.HashMap;

/* loaded from: classes32.dex */
public class FastSafeIterableMap<K, V> extends C1899780zQb<K, V> {
    public final HashMap<K, C1899770zQa<K, V>> e = new HashMap<>();

    public final boolean contains(K k) {
        return this.e.containsKey(k);
    }

    @Override // X.C1899780zQb
    public final V LIZLLL(K k) {
        V v = (V) super.LIZLLL(k);
        this.e.remove(k);
        return v;
    }

    @Override // X.C1899780zQb
    public final C1899770zQa<K, V> get(K k) {
        return this.e.get(k);
    }

    @Override // X.C1899780zQb
    public final V LIZ(K k, V v) {
        C1899770zQa<K, V> c1899770zQa = get(k);
        if (c1899770zQa != null) {
            return c1899770zQa.b;
        }
        HashMap<K, C1899770zQa<K, V>> map = this.e;
        C1899770zQa<K, V> c1899770zQa2 = new C1899770zQa<>(k, v);
        this.d++;
        C1899770zQa<K, V> c1899770zQa3 = this.b;
        if (c1899770zQa3 == null) {
            this.a = c1899770zQa2;
            this.b = c1899770zQa2;
        } else {
            c1899770zQa3.c = c1899770zQa2;
            c1899770zQa2.d = c1899770zQa3;
            this.b = c1899770zQa2;
        }
        map.put(k, c1899770zQa2);
        return null;
    }
}
