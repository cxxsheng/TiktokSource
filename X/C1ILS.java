package X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1ILS, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1ILS<K, V> {
    public final C1ILX<K, V> a;
    public final Iterator<Map.Entry<K, V>> b;
    public int c;
    public Map.Entry<? extends K, ? extends V> d;
    public Map.Entry<? extends K, ? extends V> e;

    public final boolean hasNext() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        Map.Entry<K, V> next;
        this.d = this.e;
        if (this.b.hasNext()) {
            next = this.b.next();
        } else {
            next = null;
        }
        this.e = next;
    }

    public final void remove() {
        if (this.a.LIZ().LIZLLL == this.c) {
            Map.Entry<? extends K, ? extends V> entry = this.d;
            if (entry != null) {
                this.a.remove(entry.getKey());
                this.d = null;
                this.c = this.a.LIZ().LIZLLL;
                return;
            }
            throw new IllegalStateException();
        }
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1ILS(C1ILX<K, V> c1ilx, Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        this.a = c1ilx;
        this.b = it;
        this.c = c1ilx.LIZ().LIZLLL;
        LIZ();
    }
}
