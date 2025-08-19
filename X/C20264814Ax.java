package X;

import Y.AComparatorS72S0000000_19;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.player.queue.CacheReason;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20264814Ax {
    public static final /* synthetic */ int LIZ = 0;

    public static MediaQuality LIZ(int i) {
        MediaQuality mediaQuality = MediaQuality.AUDIO_HIGHEST;
        if (i != mediaQuality.getLevel()) {
            MediaQuality mediaQuality2 = MediaQuality.AUDIO_HIGHER;
            if (i != mediaQuality2.getLevel()) {
                MediaQuality mediaQuality3 = MediaQuality.AUDIO_LOW;
                if (i != mediaQuality3.getLevel()) {
                    MediaQuality mediaQuality4 = MediaQuality.AUDIO_MEDIUM;
                    if (i != mediaQuality4.getLevel()) {
                        return MediaQuality.AUDIO_DEFAULT;
                    }
                    return mediaQuality4;
                }
                return mediaQuality3;
            }
            return mediaQuality2;
        }
        return mediaQuality;
    }

    public static C14B1 LIZIZ(C2194581Ao1 data, MediaQuality selectQuality, List list) {
        String strLIZ;
        String fileHash;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(selectQuality, "selectQuality");
        double speed = C20049013Px.LJ().getSpeed();
        int intValue = ABManager.getInstance().getIntValue(true, "music_preload_cachekey_gen", 31744, 0);
        if (list != null && !list.isEmpty()) {
            CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS72S0000000_19(33));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BitRate bitRate = (BitRate) it.next();
                Intrinsics.checkNotNullParameter(bitRate, "bitRate");
                StringBuilder sb = StringBuilderCache.get();
                UrlModel playAddr = bitRate.getPlayAddr();
                if (playAddr != null) {
                    fileHash = playAddr.getFileHash();
                } else {
                    fileHash = null;
                }
                sb.append(fileHash);
                sb.append('_');
                sb.append(bitRate.getQualityType());
                String strRelease = StringBuilderCache.release(sb);
                DataLoaderHelper.DataLoaderCacheInfo cacheInfo = TTVideoEngine.getCacheInfo(strRelease);
                if (cacheInfo != null) {
                    return C20264914Ay.LIZ(strRelease, cacheInfo, selectQuality, LIZ(bitRate.getQualityType()), CacheReason.CACHE_LEGACY, speed);
                }
            }
            return C20264914Ay.LIZIZ(C14B2.LIZ(data), selectQuality);
        }
        if (intValue == 1 && (data instanceof C2194651Ao8)) {
            strLIZ = C14B2.LIZIZ(data);
        } else {
            strLIZ = C14B2.LIZ(data);
        }
        DataLoaderHelper.DataLoaderCacheInfo cacheInfo2 = TTVideoEngine.getCacheInfo(strLIZ);
        if (cacheInfo2 == null) {
            return C20264914Ay.LIZIZ(strLIZ, selectQuality);
        }
        return C20264914Ay.LIZ(strLIZ, cacheInfo2, selectQuality, MediaQuality.AUDIO_DEFAULT, CacheReason.CACHE_LEGACY, 0.0d);
    }
}
