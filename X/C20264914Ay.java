package X;

import com.ss.android.ugc.aweme.player.queue.CacheReason;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import com.ss.android.ugc.aweme.player.queue.PreloadType;
import com.ss.ttvideoengine.DataLoaderHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20264914Ay {
    public static C14B1 LIZIZ(String cacheKey, MediaQuality selectQuality) {
        MediaQuality quality = MediaQuality.AUDIO_DEFAULT;
        CacheReason reason = CacheReason.CACHE_LEGACY;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(selectQuality, "selectQuality");
        Intrinsics.checkNotNullParameter(quality, "quality");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new C14B1(cacheKey, selectQuality, quality, 0L, 0L, PreloadType.FRAGMENT_PRELOADED, reason, 0.0d, "");
    }

    public static final C14B1 LIZ(String cacheKey, DataLoaderHelper.DataLoaderCacheInfo cacheInfo, MediaQuality selectQuality, MediaQuality quality, CacheReason reason, double d) {
        boolean z;
        PreloadType preloadType;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
        Intrinsics.checkNotNullParameter(selectQuality, "selectQuality");
        Intrinsics.checkNotNullParameter(quality, "quality");
        Intrinsics.checkNotNullParameter(reason, "reason");
        long j = cacheInfo.mMediaSize;
        if (j > 0 && cacheInfo.mCacheSizeFromZero >= j) {
            z = true;
        } else {
            z = false;
        }
        long j2 = cacheInfo.mCacheSizeFromZero;
        if (z) {
            preloadType = PreloadType.FULL_PRELOADED;
        } else {
            preloadType = PreloadType.FRAGMENT_PRELOADED;
        }
        String mLocalFilePath = cacheInfo.mLocalFilePath;
        Intrinsics.checkNotNullExpressionValue(mLocalFilePath, "mLocalFilePath");
        return new C14B1(cacheKey, selectQuality, quality, j2, j, preloadType, reason, d, mLocalFilePath);
    }
}
