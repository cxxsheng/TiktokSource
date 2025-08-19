package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelPrefetchCacheAB;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0j0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268650j0e {
    public static FeedItemList LIZ;
    public static boolean LIZIZ;
    public static final Object LIZJ = new Object();

    public static void LIZ(FeedItemList feedItemList) {
        Aweme aweme;
        List<Aweme> items;
        Object obj = LIZJ;
        synchronized (obj) {
            LIZIZ = false;
            LIZ = feedItemList;
            if (((Number) HotSpotChannelPrefetchCacheAB.LIZ.getValue()).intValue() == 2) {
                IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
                if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                    aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items);
                } else {
                    aweme = null;
                }
                ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).LLFFF(aweme);
            }
            try {
                obj.notifyAll();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.dat.HotSpotChannelCacheManager", "secali", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("HotSpotChannelPreload", "setCacheList error", th);
            }
        }
    }
}
