package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.util.MapProxy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.1817, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1817<K, V> implements Map.Entry<K, V>, KMappedMarker {
    public final Map.Entry<K, A> a;
    public final /* synthetic */ MapProxy<A, K, V>.a.C0133a b;

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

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
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!Intrinsics.areEqual(getKey(), entry.getKey()) || !Intrinsics.areEqual(getValue(), entry.getValue())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass1817(MapProxy.a.C0133a c0133a, Map.Entry<? extends K, ? extends A> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.b = c0133a;
        this.a = entry;
    }
}
