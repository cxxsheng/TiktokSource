package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.image.CloseableImage;
import java.util.HashMap;

/* renamed from: X.0z7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888040z7f implements InterfaceC1888050z7g {
    public C1888020z7d createProducerFactory(Context context, InterfaceC1889000z9D interfaceC1889000z9D, InterfaceC1886110z4Y interfaceC1886110z4Y, InterfaceC1887790z7G interfaceC1887790z7G, boolean z, boolean z2, boolean z3, ExecutorSupplier executorSupplier, InterfaceC1888230z7y interfaceC1888230z7y, MemoryCache<CacheKey, CloseableImage> memoryCache, MemoryCache<CacheKey, Bitmap> memoryCache2, MemoryCache<CacheKey, PooledByteBuffer> memoryCache3, BufferedDiskCache bufferedDiskCache, BufferedDiskCache bufferedDiskCache2, HashMap<String, BufferedDiskCache> map, CacheKeyFactory cacheKeyFactory, PlatformBitmapFactory platformBitmapFactory, int i, int i2, boolean z4, int i3, boolean z5) {
        return new C1888020z7d(context, interfaceC1889000z9D, interfaceC1886110z4Y, interfaceC1887790z7G, z, z2, z3, executorSupplier, interfaceC1888230z7y, memoryCache, memoryCache2, memoryCache3, bufferedDiskCache, bufferedDiskCache2, map, cacheKeyFactory, platformBitmapFactory, i, i2, z4, i3, z5);
    }
}
