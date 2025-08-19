package Y;

import X.C1231970i3U;
import X.C1972707hK;
import X.C1992407kV;
import X.C918510Ztu;
import X.C938320aPr;
import X.InterfaceC1992507kW;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.xelement.live.LynxLiveView;
import com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.ui.AdCouponView;
import com.ss.android.ugc.aweme.feed.ui.TreasureBoxView;
import com.ss.android.ugc.aweme.feedoverscroll.OverScrollLayout;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class ARunnableS358S0100000_22 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$0(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        ((LivePerformanceManager) aRunnableS358S0100000_22.l0).lambda$notifyBaseDataReady$1();
    }

    public static final void run$1(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        ((LivePerformanceManager) aRunnableS358S0100000_22.l0).lambda$notifyFpsDataReady$2();
    }

    public static final void run$11(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        ((OverScrollLayout) aRunnableS358S0100000_22.l0).lambda$new$0();
    }

    public static final void run$2(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        ((LivePerformanceManager) aRunnableS358S0100000_22.l0).lambda$notifyCpuCaptureFinish$0();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$10(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        ((C918510Ztu) aRunnableS358S0100000_22.l0).LJJIJIL();
    }

    public static final void run$7(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        ((AdCouponView) aRunnableS358S0100000_22.l0).LJI();
    }

    public static final void run$8(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        ((TreasureBoxView) aRunnableS358S0100000_22.l0).LJI();
    }

    public static final void run$12(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        Function0 commonCallback = (Function0) aRunnableS358S0100000_22.l0;
        Intrinsics.checkNotNullParameter(commonCallback, "$commonCallback");
        commonCallback.invoke();
    }

    public static final void run$3(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        LynxLiveView this$0 = (LynxLiveView) aRunnableS358S0100000_22.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZIZ(false);
    }

    public static final void run$4(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        Function0 task = (Function0) aRunnableS358S0100000_22.l0;
        Intrinsics.checkNotNullParameter(task, "$task");
        task.invoke();
    }

    public static final void run$5(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        BaseListFragmentPanel baseListFragmentPanel = (BaseListFragmentPanel) aRunnableS358S0100000_22.l0;
        if (baseListFragmentPanel instanceof C1231970i3U) {
            C1231970i3U c1231970i3U = (C1231970i3U) baseListFragmentPanel;
            c1231970i3U.P0 = true;
            DmtStatusView statusViewSafely = c1231970i3U.getStatusViewSafely(true);
            if (statusViewSafely != null) {
                statusViewSafely.setVisibility(8);
                statusViewSafely.reset();
            }
        }
    }

    public static final void run$9(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        ShowVideoMetricsEvent showVideoMetricsEvent = (ShowVideoMetricsEvent) aRunnableS358S0100000_22.l0;
        String str = showVideoMetricsEvent.LJJIIJZLJL;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        showVideoMetricsEvent.LJ("impr_id", str, c1992407kV);
        showVideoMetricsEvent.LJ("log_pb", C1972707hK.LIZ.LIZIZ(showVideoMetricsEvent.LJJIIJZLJL), c1992407kV);
    }

    public static final void run$6(ARunnableS358S0100000_22 aRunnableS358S0100000_22) {
        List<Aweme> items;
        FeedItemList feedItemList = (FeedItemList) aRunnableS358S0100000_22.l0;
        C938320aPr.LIZIZ.LIZIZ(feedItemList, 4);
        if (feedItemList != null) {
            items = feedItemList.getItems();
        } else {
            items = null;
        }
        BusinessComponentServiceUtils.getLiveAllService().getClass();
        TopLiveFilterServiceImp filterService = LiveOuterService.LLLLLLIL().getFilterService();
        if (filterService != null) {
            filterService.LIZ(items);
        }
    }

    public ARunnableS358S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
