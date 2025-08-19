package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;

/* renamed from: X.0z9Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889210z9Y {
    public static InstrumentedMemoryCache<CacheKey, CloseableImage> get(CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache, final InterfaceC1889190z9W interfaceC1889190z9W) {
        interfaceC1889190z9W.registerBitmapMemoryCache(countingMemoryCache);
        return new InstrumentedMemoryCache<>(countingMemoryCache, new InterfaceC1889420z9t<CacheKey>() { // from class: X.0z9c
            @Override // X.InterfaceC1889420z9t
            public void onCacheMiss() {
                interfaceC1889190z9W.onBitmapCacheMiss();
            }

            @Override // X.InterfaceC1889420z9t
            public void onCachePut() {
                interfaceC1889190z9W.onBitmapCachePut();
            }

            @Override // X.InterfaceC1889420z9t
            public void onCacheHit(CacheKey cacheKey) {
                interfaceC1889190z9W.onBitmapCacheHit(cacheKey);
            }
        });
    }
}
