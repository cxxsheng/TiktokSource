package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.util.MutableMapProxy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.1818, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1818<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {
    public final Map.Entry<K, A> a;
    public final /* synthetic */ MutableMapProxy<A, K, V>.a.C0134a b;

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        V v = (V) this.b.b.c.get(getKey());
        if (v == null) {
            return this.b.b.c.mapElement.invoke(this.a.getValue());
        }
        return v;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!TypeIntrinsics.isMutableMapEntry(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!Intrinsics.areEqual(getKey(), entry.getKey()) || !Intrinsics.areEqual(getValue(), entry.getValue())) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (this.b.b.c.get(this.a.getKey()) == this.a.getValue()) {
            V vPut = this.b.b.c.put(this.a.getKey(), newValue);
            Intrinsics.checkNotNull(vPut);
            return vPut;
        }
        return this.b.b.c.mapElement.invoke(this.a.setValue(this.b.b.c.unmapElement.invoke(newValue)));
    }

    public AnonymousClass1818(MutableMapProxy.a.C0134a c0134a, Map.Entry<K, A> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.b = c0134a;
        this.a = entry;
    }
}
