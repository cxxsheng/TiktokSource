package X;

import com.bytedance.jedi.model.ext.cache.guava.LruCache;

/* renamed from: X.0ldY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1369650ldY<K, V> extends LruCache<K, V> {
    public C1369650ldY(int i) {
        super(-1L);
    }

    public V getDirect(K k) {
        return getActual(k);
    }
}
