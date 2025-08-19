package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.MemoryCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0z9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889260z9d<K, V> implements MemoryCache<K, V> {
    public final Map<K, CloseableReference<V>> a = new ConcurrentHashMap();

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public CloseableReference<V> get(K k) {
        Preconditions.checkNotNull(k);
        return (CloseableReference) ((ConcurrentHashMap) this.a).get(k);
    }

    public void clearForCacheKey(final CacheKey cacheKey) {
        if (cacheKey != null && !cacheKey.getUriString().isEmpty()) {
            removeAll(new InterfaceC1885200z35<K>() { // from class: X.0z9j
                @Override // X.InterfaceC1885200z35
                public boolean apply(K k) {
                    return k.toString().contains(cacheKey.getUriString());
                }
            });
        }
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public synchronized boolean contains(InterfaceC1885200z35<K> interfaceC1885200z35) {
        ArrayList arrayList;
        arrayList = new ArrayList(((ConcurrentHashMap) this.a).entrySet().size());
        for (Map.Entry<K, V> entry : ((ConcurrentHashMap) this.a).entrySet()) {
            if (interfaceC1885200z35 == null || interfaceC1885200z35.apply(entry.getKey())) {
                arrayList.add(entry);
            }
        }
        return !arrayList.isEmpty();
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public int removeAll(InterfaceC1885200z35<K> interfaceC1885200z35) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<K, V>> it = ((ConcurrentHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (interfaceC1885200z35 == null || interfaceC1885200z35.apply(next.getKey())) {
                arrayList.add(next.getValue());
                ((CloseableReference) next.getValue()).close();
                it.remove();
            }
        }
        return arrayList.size();
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public CloseableReference<V> cache(K k, CloseableReference<V> closeableReference) {
        return (CloseableReference) ((ConcurrentHashMap) this.a).put(k, closeableReference);
    }
}
