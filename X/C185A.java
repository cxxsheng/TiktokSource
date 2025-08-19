package X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.185A, reason: invalid class name */
/* loaded from: classes39.dex */
public class C185A<K, V> implements Iterator<Map.Entry<K, Collection<V>>> {
    public final Iterator<Map.Entry<K, Collection<V>>> a;
    public Collection<V> b;
    public final /* synthetic */ AbstractMapBasedMultimap.c c;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry<K, Collection<V>> next = this.a.next();
        this.b = next.getValue();
        return this.c.LIZ(next);
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z;
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        C185E.LIZJ(z);
        this.a.remove();
        AbstractMapBasedMultimap.this.totalSize -= this.b.size();
        this.b.clear();
        this.b = null;
    }

    public C185A(AbstractMapBasedMultimap.c cVar) {
        this.c = cVar;
        this.a = cVar.c.entrySet().iterator();
    }
}
