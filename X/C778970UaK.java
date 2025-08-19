package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778970UaK {
    public static String LIZ(C778980UaL videoPlayCacheKey) {
        Intrinsics.checkNotNullParameter(videoPlayCacheKey, "videoPlayCacheKey");
        if (ABManager.getInstance().getBooleanValue(true, "im_video_player_cache_key", 31744, false)) {
            return String.valueOf(System.currentTimeMillis());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(videoPlayCacheKey.LIZ);
        sb.append('_');
        sb.append(videoPlayCacheKey.LIZIZ.hashCode());
        sb.append('_');
        sb.append(videoPlayCacheKey.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
