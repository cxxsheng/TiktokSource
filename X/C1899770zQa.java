package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0zQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1899770zQa<K, V> implements Map.Entry<K, V> {
    public final K a;
    public final V b;
    public C1899770zQa<K, V> c;
    public C1899770zQa<K, V> d;

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append("=");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1899770zQa)) {
            return false;
        }
        C1899770zQa c1899770zQa = (C1899770zQa) obj;
        if (this.a.equals(c1899770zQa.a) && this.b.equals(c1899770zQa.b)) {
            return true;
        }
        return false;
    }

    public C1899770zQa(K k, V v) {
        this.a = k;
        this.b = v;
    }
}
