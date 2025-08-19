package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976490bPQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(NearbyPageType pageType, boolean z) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C976500bPR c976500bPR = new C976500bPR("nearby_feed_dual_request_monitor");
        if (z) {
            c976500bPR.LIZIZ("area", "click_tab", NearbyMonitorParameterType.METRIC);
        } else {
            c976500bPR.LIZIZ("area", "drop_down", NearbyMonitorParameterType.METRIC);
        }
        c976500bPR.LIZIZ("is_manual", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("result", "0", NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("type", "2", NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("error_msg", "NetworkUtils net not available", NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("page_type", C979750bUg.LIZLLL(pageType), NearbyMonitorParameterType.METRIC);
        c976500bPR.LIZIZ("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType), NearbyMonitorParameterType.METRIC);
        c976500bPR.report();
    }

    public static void LIZ(C976500bPR event, Throwable th, long j, boolean z) {
        C993780brJ c993780brJLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (j > 0) {
            event.LIZIZ("total_request_time", String.valueOf(j), NearbyMonitorParameterType.METRIC);
        }
        if (th != null) {
            c993780brJLIZJ = C997770bxk.LIZJ(th);
        } else {
            c993780brJLIZJ = null;
        }
        event.LJ("", "0", c993780brJLIZJ, z, null);
    }

    public static void LIZJ(C976500bPR event, NearbyFeedItemList items, int i, long j, String str, boolean z) {
        String str2;
        String imprId;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(items, "items");
        if (j > 0) {
            event.LIZIZ("total_request_time", String.valueOf(j), NearbyMonitorParameterType.METRIC);
        }
        if (i > 0) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        LogPbBean logPb = items.getLogPb();
        if (logPb != null && logPb.getImprId() != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = "";
        }
        event.LJ(imprId, str2, null, z, str);
    }
}
