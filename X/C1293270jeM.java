package X;

import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0jeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293270jeM {
    public final C1293290jeO LIZ = new AbstractC1293400jeZ() { // from class: X.0jeO
        @Override // X.AbstractC1293400jeZ
        public final SharePrefCacheItem<Long> LIZIZ() {
            return SharePrefCache.inst().getLastFeedTime();
        }
    };
    public final SharePrefCacheItem<Long> LIZIZ;
    public volatile long LIZJ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0jeO] */
    public C1293270jeM() {
        SharePrefCacheItem<Long> lastFeedCount = SharePrefCache.inst().getLastFeedCount();
        this.LIZIZ = lastFeedCount;
        this.LIZJ = lastFeedCount.getCache().longValue();
        EventBusWrapper.register(this);
    }

    @Subscribe(sticky = true)
    public void onQueryUserFinishedEvent(C811230VlG c811230VlG) {
        AwemeService.LJIJI().LIZLLL();
        this.LIZJ = -1L;
        this.LIZIZ.LIZLLL(Long.valueOf(this.LIZJ), false);
    }
}
