package X;

import Y.ARunnableS363S0100000_27;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheSyncToManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.preload.CacheHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0iHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240720iHb {
    public static void LIZ(FeedItemList feedItemList) {
        boolean z;
        Aweme aweme;
        String aid;
        boolean z2;
        if (feedItemList != null && feedItemList.getItems() != null && feedItemList.getItems().size() > 0) {
            C997103oM.LIZ.LIZLLL("feed_cache_update_logpb", false);
            if (!TextUtils.isEmpty(feedItemList.getRequestId())) {
                try {
                    C1972707hK.LIZ.LJII(feedItemList.getLogPb(), feedItemList.getRequestId());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.dat57", "ulpb", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("CacheDataProcessor", "putAwemeLogPbData error");
                }
            }
            C997103oM.LIZ.LJI("feed_cache_update_logpb", false);
            if (feedItemList.getItems() != null && !feedItemList.getItems().isEmpty() && C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "feed_cache_skip_video_play_check", "com/ss/android/ugc/aweme/feed/experiment/FeedCacheSkipVideoPlayCheckExperiment", "default") > 0) {
                for (Aweme aweme2 : feedItemList.getItems()) {
                    if (aweme2 != null) {
                        aweme2.putOtherParams("cache_feed_skip_video_play_check", Boolean.TRUE);
                    }
                }
            }
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("feed_cache_prepare_video", false);
            if (feedItemList.getItems() != null && feedItemList.getItems().size() > 0) {
                z = false;
            } else {
                z = true;
            }
            Video video = null;
            if (!z) {
                aweme = feedItemList.getItems().get(0);
            } else {
                aweme = null;
            }
            C1240730iHc c1240730iHc = new C1240730iHc();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1240730iHc.LIZ = aid;
            if (aweme != null) {
                video = aweme.getVideo();
            }
            c1240730iHc.LIZIZ = video;
            C1240740iHd.LIZ = c1240730iHc;
            if (aweme != null) {
                int intValue = ABManager.getInstance().getIntValue(true, "cold_boot_video_prerender_experiment", 31744, 0);
                if (intValue != 1 && intValue != 2 && intValue != 4) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 && C1256520ih5.LIZ) {
                    if (FeedCacheConfig.LJ.getValue().booleanValue()) {
                        ThreadPoolHelper.getIOExecutor().execute(new ARunnableS363S0100000_27(aweme, 38));
                    } else {
                        C1256520ih5.LIZJ(aweme);
                    }
                }
            }
            c1259950imc.LJI("feed_cache_prepare_video", false);
            if (feedItemList.getItems() != null && !feedItemList.getItems().isEmpty() && ((Boolean) FeedCacheSyncToManager.LIZ.getValue()).booleanValue()) {
                Iterator<Aweme> it = feedItemList.getItems().iterator();
                while (it.hasNext()) {
                    AwemeService.LJIJI().LLIIIZ(it.next());
                }
            }
            if (feedItemList.getItems() != null && !feedItemList.getItems().isEmpty()) {
                List<Aweme> items = feedItemList.getItems();
                boolean z3 = CacheHelper.LIZ;
                if (items != null) {
                    try {
                        if (!items.isEmpty()) {
                            CacheHelper.LIZJ.clear();
                            Iterator it2 = CollectionsKt___CollectionsKt.filterNotNull(items).iterator();
                            while (it2.hasNext()) {
                                CacheHelper.LIZJ.add((Aweme) it2.next());
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.vi.pre1.cac8", "ocarea2", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
