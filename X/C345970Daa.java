package X;

import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0Daa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C345970Daa<K, V> extends LruCache<K, V> {
    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    public final List<Pair<K, V>> getAllActual() {
        return super.getAllActual();
    }

    public C345970Daa(long j) {
        super(j);
    }

    public final void LIZ(K k) {
        super.putActual(k, null);
    }

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    public final V getActual(K k) {
        return (V) super.getActual(k);
    }

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    public final void putActual(K k, V v) {
        super.putActual(k, v);
    }
}
