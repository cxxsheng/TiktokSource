package Y;

import X.AbstractC882860YdV;
import X.AbstractC883080Ydr;
import X.C0YII;
import X.C0YU2;
import X.C0YVO;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C868340XvB;
import X.C880680YZz;
import X.C882720YdH;
import X.C882840YdT;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import android.app.Activity;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ARunnableS357S0100000_21 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$13(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((C868340XvB) aRunnableS357S0100000_21.l0).G4();
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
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
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((C882720YdH) aRunnableS357S0100000_21.l0).Q = false;
    }

    public static final void run$15(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((ViewOnAttachStateChangeListenerC868360XvD) aRunnableS357S0100000_21.l0).v2();
    }

    public static final void run$2(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((AbstractC882860YdV) aRunnableS357S0100000_21.l0).E = false;
    }

    public static final void run$3(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((AbstractC883080Ydr) aRunnableS357S0100000_21.l0).E = false;
    }

    public static final void run$9(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((a0) aRunnableS357S0100000_21.l0).LJFF();
    }

    public static final void run$10(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((C0YVO) aRunnableS357S0100000_21.l0).B.LJIILL();
    }

    public static final void run$11(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        C1027220cjF.LIZIZ().logCommerceEvents("ec_seed_entrance_show", (C1027860ckH) aRunnableS357S0100000_21.l0);
    }

    public static final void run$16(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((ViewOnAttachStateChangeListenerC868360XvD) aRunnableS357S0100000_21.l0).H1.LJII();
    }

    public static final void run$4(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((C880680YZz) aRunnableS357S0100000_21.l0).e.LJIILL();
    }

    public static final void run$5(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        SearchScrollStateManager searchScrollStateManager = ((C882840YdT) aRunnableS357S0100000_21.l0).I;
        if (searchScrollStateManager != null) {
            searchScrollStateManager.LJIILL();
        }
    }

    public static final void run$12(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        C868340XvB c868340XvB = (C868340XvB) aRunnableS357S0100000_21.l0;
        c868340XvB.x4.sendAccessibilityEvent(128);
        c868340XvB.w4.sendAccessibilityEvent(128);
    }

    public static final void run$14(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) aRunnableS357S0100000_21.l0;
        viewOnAttachStateChangeListenerC868360XvD.getClass();
        FollowStatisticsServiceImpl.LJJI().LJI(viewOnAttachStateChangeListenerC868360XvD.b);
    }

    public static final void run$7(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((C0YU2) aRunnableS357S0100000_21.l0).LJI.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF4E33"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF6A6A"));
    }

    public static final void run$8(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        ((C0YU2) aRunnableS357S0100000_21.l0).LJI.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"));
    }

    public static final void run$0(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        C0YII c0yii = (C0YII) aRunnableS357S0100000_21.l0;
        if (c0yii.w2()) {
            FeedRawAdLogServiceImpl.LJLLI().LJJJJL(c0yii.getContext(), String.valueOf(c0yii.s.id), "card", c0yii.s.logExtra);
        }
    }

    public static final void run$6(ARunnableS357S0100000_21 aRunnableS357S0100000_21) {
        SearchScrollStateManager searchScrollStateManager;
        C882840YdT c882840YdT = (C882840YdT) aRunnableS357S0100000_21.l0;
        SearchIntermediateViewModel searchIntermediateViewModel = c882840YdT.M;
        if ((searchIntermediateViewModel != null && searchIntermediateViewModel.yl1() != null && c882840YdT.M.yl1().getValue().intValue() != 0) || (searchScrollStateManager = c882840YdT.I) == null) {
            return;
        }
        searchScrollStateManager.LJIJ();
    }

    public static final void run$17(ARunnableS357S0100000_21 aRunnableS357S0100000_21) throws JSONException {
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) aRunnableS357S0100000_21.l0;
        viewOnAttachStateChangeListenerC868360XvD.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", viewOnAttachStateChangeListenerC868360XvD.b.getRequestId());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.vh.bas70", "lam55poitagvie6", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        FollowFeedTagLayout2 followFeedTagLayout2 = viewOnAttachStateChangeListenerC868360XvD.f2486t;
        if (followFeedTagLayout2 != null) {
            followFeedTagLayout2.setVisibility(0);
            viewOnAttachStateChangeListenerC868360XvD.f2486t.setPageType(viewOnAttachStateChangeListenerC868360XvD.u1);
            viewOnAttachStateChangeListenerC868360XvD.f2486t.setFollowPageType(viewOnAttachStateChangeListenerC868360XvD.v1);
            viewOnAttachStateChangeListenerC868360XvD.f2486t.LJ(viewOnAttachStateChangeListenerC868360XvD.b, (Activity) viewOnAttachStateChangeListenerC868360XvD.getContext(), viewOnAttachStateChangeListenerC868360XvD.p1, jSONObject);
            if ("poi_page".equalsIgnoreCase(viewOnAttachStateChangeListenerC868360XvD.p1)) {
                viewOnAttachStateChangeListenerC868360XvD.f2486t.LJFF();
            }
            viewOnAttachStateChangeListenerC868360XvD.x3();
        }
    }

    public ARunnableS357S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
