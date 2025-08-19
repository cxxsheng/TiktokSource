package X;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;

/* renamed from: X.1884, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1884<K, V> extends C701302hk<K, V> implements KMutableMap.Entry {
    public final AnonymousClass1885<K, V> c;
    public V d;

    @Override // X.C701302hk, java.util.Map.Entry
    public final V getValue() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C701302hk, java.util.Map.Entry
    public final V setValue(V v) {
        int iHashCode;
        V v2 = this.d;
        this.d = v;
        AnonymousClass1885<K, V> anonymousClass1885 = this.c;
        K k = this.a;
        AnonymousClass1882<K, V, Map.Entry<K, V>> anonymousClass1882 = anonymousClass1885.a;
        if (anonymousClass1882.d.containsKey(k)) {
            if (anonymousClass1882.c) {
                AnonymousClass1886 anonymousClass1886 = anonymousClass1882.a[anonymousClass1882.b];
                Object obj = anonymousClass1886.a[anonymousClass1886.c];
                anonymousClass1882.d.put(k, v);
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                anonymousClass1882.LJ(iHashCode, anonymousClass1882.d.c, obj, 0);
            } else {
                anonymousClass1882.d.put(k, v);
            }
            anonymousClass1882.g = anonymousClass1882.d.e;
        }
        return v2;
    }

    public AnonymousClass1884(AnonymousClass1885<K, V> anonymousClass1885, K k, V v) {
        super(k, v);
        this.c = anonymousClass1885;
        this.d = v;
    }
}
