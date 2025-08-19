package X;

import android.graphics.Bitmap;
import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;

/* renamed from: X.0z9Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889220z9Z {
    public static InstrumentedMemoryCache<CacheKey, Bitmap> get(C1889260z9d<CacheKey, Bitmap> c1889260z9d, final InterfaceC1889190z9W interfaceC1889190z9W) {
        interfaceC1889190z9W.registerHashMapMemoryCache(c1889260z9d);
        return new InstrumentedMemoryCache<>(c1889260z9d, new InterfaceC1889420z9t<CacheKey>() { // from class: X.0z9i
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
