package X;

import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import com.bytedance.jedi.model.guava.cache.Cache;
import com.bytedance.jedi.model.guava.cache.CacheBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C345960DaZ<K, V> extends LruCache<K, V> {
    public final C345980Dab<K, V> LIZ;

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    public final void clearActual() {
        this.LIZ.LIZ.invalidateAll();
    }

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    public final List<Pair<K, V>> getAllActual() {
        C345980Dab<K, V> c345980Dab = this.LIZ;
        c345980Dab.getClass();
        ArrayList arrayList = new ArrayList();
        ConcurrentMap<K, V> concurrentMapAsMap = c345980Dab.LIZ.asMap();
        Intrinsics.checkNotNullExpressionValue(concurrentMapAsMap, "asMap(...)");
        for (Map.Entry<K, V> entry : concurrentMapAsMap.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    public V getActual(K k) {
        return this.LIZ.LIZ.getIfPresent(k);
    }

    public C345960DaZ(long j) {
        Cache cacheBuild;
        super(j);
        if (j > 0) {
            CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
            cacheBuilderNewBuilder.maximumSize(j);
            cacheBuild = cacheBuilderNewBuilder.build();
        } else {
            cacheBuild = CacheBuilder.newBuilder().build();
        }
        Intrinsics.checkNotNull(cacheBuild);
        this.LIZ = new C345980Dab<>(cacheBuild);
    }

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    public void putActual(K k, V v) {
        C345980Dab<K, V> c345980Dab = this.LIZ;
        if (v != null) {
            c345980Dab.LIZ.put(k, v);
        } else {
            c345980Dab.LIZ.invalidate(k);
        }
    }
}
