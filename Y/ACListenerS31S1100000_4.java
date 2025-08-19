package Y;

import X.AnonymousClass0528;
import X.C08HT;
import X.C08TH;
import X.C091V;
import X.C09AS;
import X.C0XNL;
import X.C1010780cIj;
import X.C1303660jv7;
import X.C1317060kGj;
import X.C1327690kXs;
import X.C1327710kXu;
import X.C1373505Ja;
import X.C16H1;
import X.C2159908Rm;
import X.C2160008Rn;
import X.C2274291DtI;
import X.C2340401Gcd;
import X.C2340411Gce;
import X.C23462091d;
import X.C348550Dek;
import X.InterfaceC2154508Pk;
import X.InterfaceC2262408mx;
import X.InterfaceC349280Dfv;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.MainPoiInfoView;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.ManageTimePageLauncher;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendUI;
import com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ACListenerS31S1100000_4 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$0(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$1(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$10(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$10(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$11(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$11(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$12(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$12(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$2(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$3(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$4(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$4(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$5(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$5(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$6(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$6(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$7(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$7(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$8(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$8(aCListenerS31S1100000_4, view);
        }
    }

    public static final void onClick$9(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS31S1100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S1100000_4.class.getName());
            LIZ$9(aCListenerS31S1100000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) throws JSONException {
        String simpleName;
        InterfaceC349280Dfv interfaceC349280Dfv = ((C09AS) aCListenerS31S1100000_4.l1).d;
        if (interfaceC349280Dfv != null) {
            interfaceC349280Dfv.LIZIZ();
        }
        Context context = ((C09AS) aCListenerS31S1100000_4.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECLiveHybridUtil.LIZLLL(context, aCListenerS31S1100000_4.s0, null, false, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.GroupTitleLayout$setChartClickListener$1", "com_bytedance_android_ec_common_impl_sku_view_GroupTitleLayout$setChartClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) throws JSONException {
        String simpleName;
        InterfaceC2262408mx interfaceC2262408mx = ((C348550Dek) aCListenerS31S1100000_4.l1).j;
        if (interfaceC2262408mx != null) {
            interfaceC2262408mx.LIZIZ();
        }
        Context context = ((C348550Dek) aCListenerS31S1100000_4.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECLiveHybridUtil.LIZLLL(context, aCListenerS31S1100000_4.s0, null, false, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.GroupTitleOptimizeLayout$setChartClickListener$1", "com_bytedance_android_ec_common_impl_sku_view_GroupTitleOptimizeLayout$setChartClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        String simpleName;
        aCListenerS31S1100000_4.getClass();
        C091V.LIZJ(aCListenerS31S1100000_4.s0);
        C2274291DtI.LJ((LoraMultiPortraitSwitchPanelComponent) aCListenerS31S1100000_4.l1).finish();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1$1$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        String simpleName;
        FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS31S1100000_4.l1;
        if (fragmentActivity != null) {
            String bottomTabName = aCListenerS31S1100000_4.s0;
            C1303660jv7 c1303660jv7LIZ = C23462091d.LIZ(fragmentActivity);
            c1303660jv7LIZ.getClass();
            Intrinsics.checkNotNullParameter(bottomTabName, "bottomTabName");
            c1303660jv7LIZ.i.setValue(bottomTabName);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.ui.MainBottomTabViewFallback$setTabs$1", "com_ss_android_ugc_aweme_teen_fallback_ui_MainBottomTabViewFallback$setTabs$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        String simpleName;
        C16H1 c16h1;
        aCListenerS31S1100000_4.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (c16h1 = ((PoiAlbumFragment) aCListenerS31S1100000_4.l1).d) != null) {
            c16h1.Yk1(1, aCListenerS31S1100000_4.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.fra.PoiAlbumFragment$initStatusView$emptyStatus$1", "com_ss_android_ugc_aweme_poi_photopage_fragment_PoiAlbumFragment$initStatusView$emptyStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        String simpleName;
        C16H1 c16h1;
        aCListenerS31S1100000_4.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (c16h1 = ((PoiAlbumFragment) aCListenerS31S1100000_4.l1).d) != null) {
            c16h1.Yk1(1, aCListenerS31S1100000_4.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.fra.PoiAlbumFragment$initStatusView$errorStatus$1", "com_ss_android_ugc_aweme_poi_photopage_fragment_PoiAlbumFragment$initStatusView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        String simpleName;
        C08TH c08th;
        if (!TextUtils.equals(aCListenerS31S1100000_4.s0, ((C1327690kXs) aCListenerS31S1100000_4.l1).b.getString(R.string.__res_0x7f11695d)) && (c08th = ((C1327690kXs) aCListenerS31S1100000_4.l1).c.x) != null) {
            ((C1327710kXu) c08th).LIZ(aCListenerS31S1100000_4.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.SchoolSearchAdapter$NearestSchoolViewHolder$2", "com_ss_android_ugc_aweme_profile_ui_SchoolSearchAdapter$NearestSchoolViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        aCListenerS31S1100000_4.getClass();
        String simpleName = null;
        if (!AnonymousClass0528.LIZ(view)) {
            C2160008Rn c2160008Rn = (C2160008Rn) aCListenerS31S1100000_4.l1;
            String str = aCListenerS31S1100000_4.s0;
            c2160008Rn.getClass();
            if (str == null || str.length() == 0) {
                str = "sslocal://webview?url=https://ffh.jinritemai.com/falcon/e_commerce/rn/order_collector_new/&hide_nav_bar=1&loading_bgcolor=ffffff&status_bar_color=ffffff";
            }
            HostServiceUtilsKt.LJJJJI().openSchema(c2160008Rn.getContext(), str);
            C2340411Gce.LIZ("live_life_order_entrance_click", null, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.top2.v.LiveLocalLifeMultiStoreShelfTopBar$bindOrder$1", "com_bytedance_locallife_live_goodsshelves_topbar_view_LiveLocalLifeMultiStoreShelfTopBar$bindOrder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        SimplePoiInfoStruct poiInfoStruct;
        aCListenerS31S1100000_4.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            FeedShopCardStruct feedShopCardStruct = ((MainPoiInfoView) aCListenerS31S1100000_4.l1).o;
            if (feedShopCardStruct != null && (poiInfoStruct = feedShopCardStruct.getPoiInfoStruct()) != null) {
                MainPoiInfoView mainPoiInfoView = (MainPoiInfoView) aCListenerS31S1100000_4.l1;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(mainPoiInfoView.getContext(), "//poi/detail");
                C1010780cIj c1010780cIj = C1010780cIj.LIZ;
                boolean zLIZIZ = FeedShopCardStructKt.LIZIZ(mainPoiInfoView.o);
                c1010780cIj.getClass();
                smartRouteBuildRoute.withParam("poi_bundle", C1010780cIj.LIZIZ(poiInfoStruct, "click_title", zLIZIZ));
                smartRouteBuildRoute.open();
            }
            InterfaceC2154508Pk interfaceC2154508Pk = ((MainPoiInfoView) aCListenerS31S1100000_4.l1).n;
            if (interfaceC2154508Pk != null) {
                interfaceC2154508Pk.LJJJJI(aCListenerS31S1100000_4.s0, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.MainPoiInfoView$configListener$2", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_MainPoiInfoView$configListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        String simpleName;
        aCListenerS31S1100000_4.getClass();
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            ManageTimePageLauncher.Companion.LIZ(topActivity, aCListenerS31S1100000_4.s0);
            C08HT.LIZ("anti_addiction_notice_click", MapsKt__MapsKt.mapOf(TuplesKt.to("action", "manage_alert"), TuplesKt.to("notice_type", C1317060kGj.LIZ((RemindEvent) aCListenerS31S1100000_4.l1))));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.v2.ut.DefaultButtonStyle$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_v2_utils_DefaultButtonStyle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$6(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        String simpleName;
        aCListenerS31S1100000_4.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            ((InputFaqRecommendLogic) ((InputFaqRecommendUI) aCListenerS31S1100000_4.l1).getLogic()).sendFaqMessage(aCListenerS31S1100000_4.s0);
            ((PriorityOptionalLogic) ((InputFaqRecommendUI) aCListenerS31S1100000_4.l1).getLogic()).performClose("ItemClick");
            ((InputFaqRecommendLogic) ((InputFaqRecommendUI) aCListenerS31S1100000_4.l1).getLogic()).mobItemClick(aCListenerS31S1100000_4.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.guessUAsk.InputFaqRecommendUI$bindItem$1", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_guessUAsk_InputFaqRecommendUI$bindItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS31S1100000_4 aCListenerS31S1100000_4, View view) {
        aCListenerS31S1100000_4.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C2159908Rm c2159908Rm = (C2159908Rm) aCListenerS31S1100000_4.l1;
            String str = aCListenerS31S1100000_4.s0;
            c2159908Rm.getClass();
            if (str == null || str.length() == 0) {
                str = "sslocal://webview?url=https://ffh.jinritemai.com/falcon/e_commerce/rn/order_collector_new/&hide_nav_bar=1&loading_bgcolor=ffffff&status_bar_color=ffffff";
            }
            SmartRouter.buildRoute(c2159908Rm.getContext(), str).open();
            C2340401Gcd.LIZ("live_life_order_entrance_click", null, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S1100000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.top2.v.LiveLocalLifeMultiStoreShelfTopBar$bindOrder$1", "com_ss_android_ugc_aweme_live_goodsshelves_topbar_view_LiveLocalLifeMultiStoreShelfTopBar$bindOrder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$4(Y.ACListenerS31S1100000_4 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS31S1100000_4.LIZ$4(Y.ACListenerS31S1100000_4, android.view.View):void");
    }

    public ACListenerS31S1100000_4(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
