package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C701302hk<K, V> implements Map.Entry<K, V>, KMappedMarker {
    public final K a;
    public final V b;

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iHashCode;
        K k = this.a;
        int iHashCode2 = 0;
        if (k != null) {
            iHashCode = k.hashCode();
        } else {
            iHashCode = 0;
        }
        V value = getValue();
        if (value != null) {
            iHashCode2 = value.hashCode();
        }
        return iHashCode ^ iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append('=');
        sb.append(getValue());
        return StringBuilderCache.release(sb);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        if (obj instanceof Map.Entry) {
            entry = (Map.Entry) obj;
        } else {
            entry = null;
        }
        if (entry == null || !Intrinsics.areEqual(entry.getKey(), this.a) || !Intrinsics.areEqual(entry.getValue(), getValue())) {
            return false;
        }
        return true;
    }

    public C701302hk(K k, V v) {
        this.a = k;
        this.b = v;
    }
}
