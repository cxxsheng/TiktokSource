package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899850zQi<K, V> {
    public final List<K> LIZ = new ArrayList();
    public final HashMap<K, V> LIZIZ = new HashMap<>();

    public final void LIZJ(K k) {
        if (k != null && ((ArrayList) this.LIZ).contains(k)) {
            ((ArrayList) this.LIZ).remove(k);
            this.LIZIZ.remove(k);
        }
    }

    public final Object LIZIZ(InterfaceC2266061Dg1 interfaceC2266061Dg1) {
        int iIndexOf;
        if (interfaceC2266061Dg1 == null) {
            return null;
        }
        Set<Map.Entry<K, V>> setEntrySet = this.LIZIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator it = new CopyOnWriteArraySet(CollectionsKt___CollectionsKt.toMutableSet(setEntrySet)).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        Object key = null;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            if (value != null && value.equals(interfaceC2266061Dg1)) {
                key = entry.getKey();
            }
        }
        if (key == null || !((ArrayList) this.LIZ).contains(key) || (iIndexOf = ((ArrayList) this.LIZ).indexOf(key)) <= 0) {
            return null;
        }
        return this.LIZIZ.get(((ArrayList) this.LIZ).get(iIndexOf - 1));
    }

    public final void LIZ(K k, V v) {
        if (((ArrayList) this.LIZ).contains(k)) {
            ((ArrayList) this.LIZ).remove(k);
            ((ArrayList) this.LIZ).add(k);
            this.LIZIZ.put(k, v);
        } else {
            ((ArrayList) this.LIZ).add(k);
            this.LIZIZ.put(k, v);
        }
    }
}
