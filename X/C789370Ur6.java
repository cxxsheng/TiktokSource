package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ur6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789370Ur6 extends AbstractC789380Ur7 {
    public static long LIZLLL;
    public static final C789370Ur6 LIZJ = new C789370Ur6();
    public static final HashSet<String> LJ = new HashSet<>();

    @Override // X.AbstractC789380Ur7
    public final void LIZJ() {
        LIZLLL = SystemClock.uptimeMillis();
    }

    public static void LJ(Aweme aweme) {
        if (aweme != null && aweme.getAid() != null) {
            HashSet<String> hashSet = LJ;
            if (!CollectionsKt___CollectionsKt.contains(hashSet, aweme.getAid())) {
                String aid = aweme.getAid();
                Intrinsics.checkNotNull(aid);
                hashSet.add(aid);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_inflow_display", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.service.monitor.InnerFlowLoadRefreshMonitor", "com.ss.android.ugc.aweme.ml.video.channel.service.monitor.InnerFlowLoadRefreshMonitor", "markVideoConsumed", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
        }
    }

    @Override // X.AbstractC789380Ur7
    public final void LIZLLL(int i) {
        if (LIZLLL > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis() - LIZLLL;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jUptimeMillis);
            eventMapBuilderNewBuilder.appendParam("feed_type", 1);
            eventMapBuilderNewBuilder.appendParam("from", 0);
            eventMapBuilderNewBuilder.appendParam("status", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_loadmore_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.service.monitor.InnerFlowLoadRefreshMonitor", "com.ss.android.ugc.aweme.ml.video.channel.service.monitor.InnerFlowLoadRefreshMonitor", "sendLoadMoreEvent", "(I)V", "0");
            LIZLLL = 0L;
        }
    }
}
