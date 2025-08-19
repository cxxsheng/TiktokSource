package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1FdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315331FdI<K, V> {
    public final C2316701FfV<K, C212597181o<V>> LIZ = new C2316701FfV<>(false);

    public final Collection<V> LIZIZ() {
        Collection<C212597181o<V>> collectionValues = this.LIZ.values();
        ArrayList arrayList = new ArrayList();
        Iterator<C212597181o<V>> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next());
        }
        return arrayList;
    }

    public final void LIZ(K k, V v) {
        C212597181o<V> c212597181o = this.LIZ.get(k);
        if (c212597181o == null) {
            C212597181o<V> c212597181o2 = new C212597181o<>(false);
            c212597181o2.add(v);
            this.LIZ.put(k, c212597181o2);
            return;
        }
        c212597181o.add(v);
    }
}
