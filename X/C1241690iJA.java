package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;

/* renamed from: X.0iJA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1241690iJA implements C0M5B {
    public final String LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
        long longValue = ABManager.getInstance().getLongValue(true, "feed_cache_load_timeout", 31744, 500L);
        feedCacheLoader.getClass();
        FeedCacheLoader.LIZJ(longValue);
        String strLJFF = FeedCacheLoader.LJFF();
        C997103oM.LIZ.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "feed_wait_feed_cache");
        return strLJFF;
    }
}
