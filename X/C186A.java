package X;

import com.google.common.collect.CompactHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.186A, reason: invalid class name */
/* loaded from: classes39.dex */
public class C186A<K, V> {
    public final Map<K, Collection<V>> LIZ = CompactHashMap.create();

    public Collection<V> LIZ() {
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LIZJ(Map.Entry entry) {
        LIZIZ(entry.getKey(), entry.getValue());
    }

    public C186A<K, V> LIZIZ(K k, V v) {
        C185E.LIZ(k, v);
        Collection<V> collectionLIZ = this.LIZ.get(k);
        if (collectionLIZ == null) {
            Map<K, Collection<V>> map = this.LIZ;
            collectionLIZ = LIZ();
            map.put(k, collectionLIZ);
        }
        collectionLIZ.add(v);
        return this;
    }
}
