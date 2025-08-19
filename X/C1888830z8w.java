package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.MemoryTrimType;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCacheParams;

/* renamed from: X.0z8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888830z8w {
    public static CountingMemoryCache<CacheKey, PooledByteBuffer> get(Supplier<MemoryCacheParams> supplier, InterfaceC1889020z9F interfaceC1889020z9F) {
        CountingMemoryCache<CacheKey, PooledByteBuffer> countingMemoryCache = new CountingMemoryCache<>(new InterfaceC1890710zBy<PooledByteBuffer>() { // from class: X.0z6J
            @Override // X.InterfaceC1890710zBy
            public int getSizeInBytes(PooledByteBuffer pooledByteBuffer) {
                return pooledByteBuffer.size();
            }
        }, new InterfaceC1890420zBV() { // from class: X.0zA0
            @Override // X.InterfaceC1890420zBV
            public double getTrimRatio(MemoryTrimType memoryTrimType) {
                int i = C1890920zCJ.LIZ[memoryTrimType.ordinal()];
                if (i == 1) {
                    return 0.0d;
                }
                if (i != 2 && i != 3 && i != 4 && i != 5) {
                    FLog.wtf("NativeMemoryCacheTrimStrategy", "unknown trim type: %s", memoryTrimType);
                    return 0.0d;
                }
                return 1.0d;
            }
        }, supplier);
        interfaceC1889020z9F.registerMemoryTrimmable(countingMemoryCache);
        return countingMemoryCache;
    }
}
