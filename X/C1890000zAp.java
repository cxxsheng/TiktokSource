package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.cache.CountingMemoryCache;

/* renamed from: X.0zAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890000zAp implements InterfaceC1889190z9W {
    public static C1890000zAp LIZ;

    @Override // X.InterfaceC1889190z9W
    public void onBitmapCacheHit(CacheKey cacheKey) {
    }

    @Override // X.InterfaceC1889190z9W
    public void onBitmapCacheMiss() {
    }

    @Override // X.InterfaceC1889190z9W
    public void onBitmapCachePut() {
    }

    @Override // X.InterfaceC1889190z9W
    public void onDiskCacheGetFail() {
    }

    @Override // X.InterfaceC1889190z9W
    public void onDiskCacheHit(CacheKey cacheKey) {
    }

    @Override // X.InterfaceC1889190z9W
    public void onDiskCacheMiss() {
    }

    @Override // X.InterfaceC1889190z9W
    public void onMemoryCacheHit(CacheKey cacheKey) {
    }

    @Override // X.InterfaceC1889190z9W
    public void onMemoryCacheMiss() {
    }

    @Override // X.InterfaceC1889190z9W
    public void onMemoryCachePut() {
    }

    @Override // X.InterfaceC1889190z9W
    public void onStagingAreaHit(CacheKey cacheKey) {
    }

    @Override // X.InterfaceC1889190z9W
    public void onStagingAreaMiss() {
    }

    @Override // X.InterfaceC1889190z9W
    public void registerBitmapMemoryCache(CountingMemoryCache<?, ?> countingMemoryCache) {
    }

    @Override // X.InterfaceC1889190z9W
    public void registerEncodedMemoryCache(CountingMemoryCache<?, ?> countingMemoryCache) {
    }

    @Override // X.InterfaceC1889190z9W
    public void registerHashMapMemoryCache(C1889260z9d<?, ?> c1889260z9d) {
    }

    public static synchronized C1890000zAp getInstance() {
        if (LIZ == null) {
            LIZ = new C1890000zAp();
        }
        return LIZ;
    }
}
