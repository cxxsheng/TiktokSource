package X;

import com.GlobalProxyLancet;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.common.CacheEventListener;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.cache.disk.FileCache;
import java.util.concurrent.Executor;

/* renamed from: X.0zC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890810zC8 implements InterfaceC1888980z9B {
    public final InterfaceC1890430zBW LIZ;

    public C1890810zC8(InterfaceC1890430zBW interfaceC1890430zBW) {
        this.LIZ = interfaceC1890430zBW;
    }

    @Override // X.InterfaceC1888980z9B
    public FileCache get(DiskCacheConfig diskCacheConfig) {
        return buildDiskStorageCache(diskCacheConfig, ((C1890820zC9) this.LIZ).get(diskCacheConfig));
    }

    public static C1894010zHI buildDiskStorageCache(DiskCacheConfig diskCacheConfig, InterfaceC1894030zHK interfaceC1894030zHK) {
        return buildDiskStorageCache(diskCacheConfig, interfaceC1894030zHK, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor());
    }

    public static C1894010zHI buildDiskStorageCache(DiskCacheConfig diskCacheConfig, InterfaceC1894030zHK interfaceC1894030zHK, Executor executor) {
        C1890840zCB c1890840zCB = new C1890840zCB(diskCacheConfig.getMinimumSizeLimit(), diskCacheConfig.getLowDiskSpaceSizeLimit(), diskCacheConfig.getDefaultSizeLimit());
        InterfaceC1890890zCG entryEvictionComparatorSupplier = diskCacheConfig.getEntryEvictionComparatorSupplier();
        CacheEventListener cacheEventListener = diskCacheConfig.getCacheEventListener();
        CacheErrorLogger cacheErrorLogger = diskCacheConfig.getCacheErrorLogger();
        diskCacheConfig.getDiskTrimmableRegistry();
        diskCacheConfig.getContext();
        return new C1894010zHI(interfaceC1894030zHK, entryEvictionComparatorSupplier, c1890840zCB, cacheEventListener, cacheErrorLogger, executor, diskCacheConfig.getIndexPopulateAtStartupEnabled(), diskCacheConfig.getEvictRatio());
    }
}
