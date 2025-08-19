package X;

import android.util.LruCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;

/* renamed from: X.0v9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735640v9r {
    public static long LIZIZ() {
        return TimeUtils.getServerTimeSecond();
    }

    public static LruCache LIZ() {
        return AutoEmojiCacheManager.LJI.getValue();
    }
}
