package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Supplier;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.image.CloseableImage;

/* renamed from: X.0z8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888840z8x {
    public static CountingMemoryCache<CacheKey, CloseableImage> get(Supplier<MemoryCacheParams> supplier, InterfaceC1889020z9F interfaceC1889020z9F, InterfaceC1890420zBV interfaceC1890420zBV) {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = new CountingMemoryCache<>(new InterfaceC1890710zBy<CloseableImage>() { // from class: X.0z6H
            @Override // X.InterfaceC1890710zBy
            public int getSizeInBytes(CloseableImage closeableImage) {
                if (closeableImage == null) {
                    return 0;
                }
                return closeableImage.getSizeInBytes();
            }
        }, interfaceC1890420zBV, supplier);
        interfaceC1889020z9F.registerMemoryTrimmable(countingMemoryCache);
        return countingMemoryCache;
    }
}
