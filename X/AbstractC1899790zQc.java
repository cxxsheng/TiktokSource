package X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0zQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1899790zQc<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC1899820zQf<K, V> {
    public C1899770zQa<K, V> a;
    public C1899770zQa<K, V> b;

    public abstract C1899770zQa<K, V> LIZIZ(C1899770zQa<K, V> c1899770zQa);

    public abstract C1899770zQa<K, V> LIZJ(C1899770zQa<K, V> c1899770zQa);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1899770zQa<K, V> c1899770zQaLIZJ;
        C1899770zQa<K, V> c1899770zQa = this.b;
        C1899770zQa<K, V> c1899770zQa2 = this.a;
        if (c1899770zQa != c1899770zQa2 && c1899770zQa2 != null) {
            c1899770zQaLIZJ = LIZJ(c1899770zQa);
        } else {
            c1899770zQaLIZJ = null;
        }
        this.b = c1899770zQaLIZJ;
        return c1899770zQa;
    }

    @Override // X.InterfaceC1899820zQf
    public final void LIZ(C1899770zQa<K, V> c1899770zQa) {
        C1899770zQa<K, V> c1899770zQaLIZJ = null;
        if (this.a == c1899770zQa && c1899770zQa == this.b) {
            this.b = null;
            this.a = null;
        }
        C1899770zQa<K, V> c1899770zQa2 = this.a;
        if (c1899770zQa2 == c1899770zQa) {
            this.a = LIZIZ(c1899770zQa2);
        }
        C1899770zQa<K, V> c1899770zQa3 = this.b;
        if (c1899770zQa3 == c1899770zQa) {
            C1899770zQa<K, V> c1899770zQa4 = this.a;
            if (c1899770zQa3 != c1899770zQa4 && c1899770zQa4 != null) {
                c1899770zQaLIZJ = LIZJ(c1899770zQa3);
            }
            this.b = c1899770zQaLIZJ;
        }
    }

    public AbstractC1899790zQc(C1899770zQa<K, V> c1899770zQa, C1899770zQa<K, V> c1899770zQa2) {
        this.a = c1899770zQa2;
        this.b = c1899770zQa;
    }
}
