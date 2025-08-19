package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;

/* renamed from: X.0z9X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889200z9X {
    public static InstrumentedMemoryCache<CacheKey, PooledByteBuffer> get(CountingMemoryCache<CacheKey, PooledByteBuffer> countingMemoryCache, final InterfaceC1889190z9W interfaceC1889190z9W) {
        interfaceC1889190z9W.registerEncodedMemoryCache(countingMemoryCache);
        return new InstrumentedMemoryCache<>(countingMemoryCache, new InterfaceC1889420z9t<CacheKey>() { // from class: X.0z9h
            @Override // X.InterfaceC1889420z9t
            public void onCacheMiss() {
                interfaceC1889190z9W.onMemoryCacheMiss();
            }

            @Override // X.InterfaceC1889420z9t
            public void onCachePut() {
                interfaceC1889190z9W.onMemoryCachePut();
            }

            @Override // X.InterfaceC1889420z9t
            public void onCacheHit(CacheKey cacheKey) {
                interfaceC1889190z9W.onMemoryCacheHit(cacheKey);
            }
        });
    }
}
