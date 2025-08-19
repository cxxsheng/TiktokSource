package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.cache.CountingMemoryCache;

/* renamed from: X.0zBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890520zBf implements InterfaceC1889190z9W {
    public static volatile C1890520zBf LJIIIIZZ;
    public CountingMemoryCache<?, ?> LIZ;
    public CountingMemoryCache<?, ?> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    @Override // X.InterfaceC1889190z9W
    public final void onBitmapCachePut() {
    }

    @Override // X.InterfaceC1889190z9W
    public final void onDiskCacheGetFail() {
    }

    @Override // X.InterfaceC1889190z9W
    public final void onMemoryCachePut() {
    }

    @Override // X.InterfaceC1889190z9W
    public final void onStagingAreaHit(CacheKey cacheKey) {
    }

    @Override // X.InterfaceC1889190z9W
    public final void onStagingAreaMiss() {
    }

    @Override // X.InterfaceC1889190z9W
    public final void registerHashMapMemoryCache(C1889260z9d<?, ?> c1889260z9d) {
    }

    @Override // X.InterfaceC1889190z9W
    public final void onBitmapCacheMiss() {
        this.LIZLLL++;
    }

    @Override // X.InterfaceC1889190z9W
    public final void onDiskCacheMiss() {
        this.LJII++;
    }

    @Override // X.InterfaceC1889190z9W
    public final void onMemoryCacheMiss() {
        this.LJFF++;
    }

    public static C1890520zBf LIZ() {
        if (LJIIIIZZ == null) {
            synchronized (C1890520zBf.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C1890520zBf();
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // X.InterfaceC1889190z9W
    public final void registerBitmapMemoryCache(CountingMemoryCache<?, ?> countingMemoryCache) {
        this.LIZ = countingMemoryCache;
    }

    @Override // X.InterfaceC1889190z9W
    public final void registerEncodedMemoryCache(CountingMemoryCache<?, ?> countingMemoryCache) {
        this.LIZIZ = countingMemoryCache;
    }

    @Override // X.InterfaceC1889190z9W
    public final void onBitmapCacheHit(CacheKey cacheKey) {
        this.LIZJ++;
    }

    @Override // X.InterfaceC1889190z9W
    public final void onDiskCacheHit(CacheKey cacheKey) {
        this.LJI++;
    }

    @Override // X.InterfaceC1889190z9W
    public final void onMemoryCacheHit(CacheKey cacheKey) {
        this.LJ++;
    }
}
