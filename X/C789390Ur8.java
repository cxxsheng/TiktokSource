package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;

/* renamed from: X.0Ur8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789390Ur8 extends AbstractC789380Ur7 {
    public static final C789390Ur8 LIZJ = new C789390Ur8();
    public static long LIZLLL;

    public final void LJ() {
        LJI(1, 0);
    }

    public final void LJFF() {
        C2203401B5j.LJIILIIL(1);
    }

    @Override // X.AbstractC789380Ur7
    public final void LIZJ() {
        LIZLLL = SystemClock.uptimeMillis();
        if (!ItemImgDisplayManager.LJIIIIZZ) {
            ItemImgDisplayManager.LJIIIIZZ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyLoadMoreAnimState isShow=");
            sb.append(true);
            StringBuilderCache.release(sb);
        }
    }

    @Override // X.AbstractC789380Ur7
    public final void LIZLLL(int i) {
        if (ItemImgDisplayManager.LJIIIIZZ) {
            ItemImgDisplayManager.LJIIIIZZ = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyLoadMoreAnimState isShow=");
            sb.append(false);
            StringBuilderCache.release(sb);
        }
        LJI(0, i);
    }

    public static void LJI(int i, int i2) {
        if (LIZLLL > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis() - LIZLLL;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jUptimeMillis);
            eventMapBuilderNewBuilder.appendParam("feed_type", 0);
            eventMapBuilderNewBuilder.appendParam("from", i);
            eventMapBuilderNewBuilder.appendParam("status", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_loadmore_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.service.monitor.OutFlowLoadRefreshMonitor", "com.ss.android.ugc.aweme.ml.video.channel.service.monitor.OutFlowLoadRefreshMonitor", "sendLoadMoreEvent", "(II)V", "0");
            LIZLLL = 0L;
        }
    }
}
