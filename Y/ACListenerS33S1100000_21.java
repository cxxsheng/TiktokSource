package Y;

import X.C0XNL;
import X.C0Z0A;
import X.C0Z8S;
import X.C0Z9Z;
import X.C1171180gTR;
import X.C1176270gbe;
import X.C1182040gkx;
import X.C895310Yxa;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes15.dex */
public class ACListenerS33S1100000_21 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS33S1100000_21 aCListenerS33S1100000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS33S1100000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S1100000_21.class.getName());
            LIZ$0(aCListenerS33S1100000_21, view);
        }
    }

    public static final void onClick$1(ACListenerS33S1100000_21 aCListenerS33S1100000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS33S1100000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S1100000_21.class.getName());
            LIZ$1(aCListenerS33S1100000_21, view);
        }
    }

    public static final void onClick$2(ACListenerS33S1100000_21 aCListenerS33S1100000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS33S1100000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S1100000_21.class.getName());
            LIZ$2(aCListenerS33S1100000_21, view);
        }
    }

    public static void LIZ$0(ACListenerS33S1100000_21 aCListenerS33S1100000_21, View view) {
        String strLJJJJZ;
        aCListenerS33S1100000_21.getClass();
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        String simpleName = null;
        if (ecommerceServiceLIZIZ != null) {
            strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(((SearchGridCommodityFragment) aCListenerS33S1100000_21.l1).getContext());
        } else {
            strLJJJJZ = null;
        }
        C0Z0A.LIZ(strLJJJJZ, C1176270gbe.LJIILL, ((SearchGridCommodityFragment) aCListenerS33S1100000_21.l1).zV());
        SmartRouter.buildRoute(((SearchGridCommodityFragment) aCListenerS33S1100000_21.l1).getContext(), aCListenerS33S1100000_21.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S1100000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.SearchGridCommodityFragment$bindCartContainer$1", "com_ss_android_ugc_aweme_discover_commodity_SearchGridCommodityFragment$bindCartContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS33S1100000_21 aCListenerS33S1100000_21, View view) {
        String strZk1;
        String strKl1;
        String strLl1;
        C1182040gkx c1182040gkx = ((C0Z8S) aCListenerS33S1100000_21.l1).a;
        String simpleName = null;
        if (c1182040gkx != null) {
            strZk1 = c1182040gkx.Zk1();
        } else {
            strZk1 = null;
        }
        C1182040gkx c1182040gkx2 = ((C0Z8S) aCListenerS33S1100000_21.l1).a;
        if (c1182040gkx2 != null) {
            strKl1 = c1182040gkx2.kl1();
        } else {
            strKl1 = null;
        }
        C1182040gkx c1182040gkx3 = ((C0Z8S) aCListenerS33S1100000_21.l1).a;
        if (c1182040gkx3 != null) {
            strLl1 = c1182040gkx3.ll1();
        } else {
            strLl1 = null;
        }
        C0Z0A.LIZIZ(strZk1, strKl1, strLl1, null);
        SmartRouter.buildRoute(((C0Z8S) aCListenerS33S1100000_21.l1).getFragment().getContext(), aCListenerS33S1100000_21.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S1100000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.rib.ECSearchResultFeedbackPresenter$showFeedbackIconView$1", "com_ss_android_ugc_aweme_search_common_result_ribbon_ECSearchResultFeedbackPresenter$showFeedbackIconView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS33S1100000_21 aCListenerS33S1100000_21, View view) {
        String enterFrom;
        String keyword;
        ECSearchParam eCSearchParam = ((C0Z9Z) aCListenerS33S1100000_21.l1).f;
        String simpleName = null;
        if (eCSearchParam != null) {
            enterFrom = eCSearchParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        String strLIZIZ = C1171180gTR.LIZIZ(0);
        ECSearchParam eCSearchParam2 = ((C0Z9Z) aCListenerS33S1100000_21.l1).f;
        if (eCSearchParam2 != null) {
            keyword = eCSearchParam2.getKeyword();
        } else {
            keyword = null;
        }
        C0Z0A.LIZ(enterFrom, strLIZIZ, keyword);
        SmartRouter.buildRoute(((C0Z9Z) aCListenerS33S1100000_21.l1).getFragment().getContext(), aCListenerS33S1100000_21.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S1100000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.rib.ECSearchShoppingCartPresenter$bindCartContainer$1", "com_ss_android_ugc_aweme_search_common_result_ribbon_ECSearchShoppingCartPresenter$bindCartContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS33S1100000_21(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
