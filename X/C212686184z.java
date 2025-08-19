package X;

import com.google.common.base.Preconditions;
import java.util.Map;

/* renamed from: X.184z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212686184z<K, V> extends AnonymousClass1850<K> {
    public final Map<K, V> a;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.containsKey(obj);
    }

    public C212686184z(Map<K, V> map) {
        Preconditions.checkNotNull(map);
        this.a = map;
    }
}
