package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.settings.NoticeCacheExpiredTimeSettings;

/* renamed from: X.12p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19914312p8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva kevaLIZ = C434801fr.LIZ("notice_list_cache_expired", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice_list_store_time_");
        sb.append(i);
        long j = kevaLIZ.getLong(StringBuilderCache.release(sb), -1L);
        if (j != -1 && jCurrentTimeMillis - j > ((Number) NoticeCacheExpiredTimeSettings.LIZ.getValue()).intValue() * 24 * 60 * 60 * 1000) {
            return true;
        }
        return false;
    }
}
