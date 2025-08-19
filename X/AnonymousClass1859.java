package X;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.1859, reason: invalid class name */
/* loaded from: classes39.dex */
public class AnonymousClass1859<K, V> extends AnonymousClass1858<K, Collection<V>> {
    public final /* synthetic */ AbstractMapBasedMultimap.c a;

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, Collection<V>>> iterator() {
        return new C185A(this.a);
    }

    public AnonymousClass1859(AbstractMapBasedMultimap.c cVar) {
        this.a = cVar;
    }

    @Override // X.AnonymousClass1858, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set<Map.Entry<K, Collection<V>>> setEntrySet = this.a.c.entrySet();
        Preconditions.checkNotNull(setEntrySet);
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        AbstractMapBasedMultimap.this.removeValuesForKey(((Map.Entry) obj).getKey());
        return true;
    }
}
