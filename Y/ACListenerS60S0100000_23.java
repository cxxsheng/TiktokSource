package Y;

import X.AbstractC1012880cM7;
import X.C0X27;
import X.C0XNL;
import X.C1000540c2D;
import X.C1000550c2E;
import X.C1001050c32;
import X.C1001060c33;
import X.C1002310c54;
import X.C1006060cB7;
import X.C1007470cDO;
import X.C1008510cF4;
import X.C1008540cF7;
import X.C1009170cG8;
import X.C1009330cGO;
import X.C1009390cGU;
import X.C1009400cGV;
import X.C1023760cdf;
import X.C1024530ceu;
import X.C2254131D4m;
import X.C788130Up6;
import X.C963560b4Z;
import X.C973600bKl;
import X.C979490bUG;
import X.C979750bUg;
import X.C984700bcf;
import X.C987290bgq;
import X.C995490bu4;
import X.C997300bwz;
import X.C997480bxH;
import X.C997500bxJ;
import X.C998620bz7;
import X.C998630bz8;
import X.C998750bzK;
import X.InterfaceC1146810fq8;
import X.InterfaceC980900bWX;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectCityMob;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectNearbyActivity;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbySkyLightEnterManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2;
import com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightStateController;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACListenerS60S0100000_23 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, InstantiationException {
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
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
        }
    }

    public ACListenerS60S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$12(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ((AbstractC1012880cM7) aCListenerS60S0100000_23.l0).nf(false);
    }

    public static final void onClick$13(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ((AbstractC1012880cM7) aCListenerS60S0100000_23.l0).nf(false);
    }

    public static final void onClick$0(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS60S0100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0100000_23.class.getName());
            LIZ$0(aCListenerS60S0100000_23, view);
        }
    }

    public static final void onClick$1(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) throws IllegalAccessException, InstantiationException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS60S0100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0100000_23.class.getName());
            LIZ$1(aCListenerS60S0100000_23, view);
        }
    }

    public static final void onClick$10(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        SelectNearbyActivity selectNearbyActivity = (SelectNearbyActivity) aCListenerS60S0100000_23.l0;
        selectNearbyActivity.c.showLoading();
        selectNearbyActivity.f8683m.sendRequest(new Object[0]);
    }

    public static final void onClick$14(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS60S0100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0100000_23.class.getName());
            LIZ$7(aCListenerS60S0100000_23, view);
        }
    }

    public static final void onClick$2(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS60S0100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0100000_23.class.getName());
            LIZ$2(aCListenerS60S0100000_23, view);
        }
    }

    public static final void onClick$3(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS60S0100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0100000_23.class.getName());
            LIZ$3(aCListenerS60S0100000_23, view);
        }
    }

    public static final void onClick$4(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS60S0100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0100000_23.class.getName());
            LIZ$4(aCListenerS60S0100000_23, view);
        }
    }

    public static final void onClick$5(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS60S0100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0100000_23.class.getName());
            LIZ$5(aCListenerS60S0100000_23, view);
        }
    }

    public static final void onClick$6(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS60S0100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS60S0100000_23.class.getName());
            LIZ$6(aCListenerS60S0100000_23, view);
        }
    }

    public static final void onClick$9(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        SelectNearbyActivity selectNearbyActivity = (SelectNearbyActivity) aCListenerS60S0100000_23.l0;
        SelectCityMob selectCityMob = selectNearbyActivity.E;
        if (selectCityMob != null) {
            selectCityMob.LIZ(SelectCityMob.ClickPosition.PAGE_CLOSE);
        }
        selectNearbyActivity.finish();
        if (C1006060cB7.LIZ()) {
            C1006060cB7.LIZIZ();
        }
    }

    public static final void onClick$7(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        C1008540cF7 c1008540cF7 = (C1008540cF7) aCListenerS60S0100000_23.l0;
        if (c1008540cF7.b != null && c1008540cF7.a.getTag() != null && (c1008540cF7.a.getTag() instanceof NearbyCities.CityBean)) {
            ((SelectNearbyActivity) c1008540cF7.b).d4((NearbyCities.CityBean) c1008540cF7.a.getTag(), false, SelectCityMob.ClickPosition.CITY_LIST);
        }
    }

    public static void LIZ$7(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        String simpleName;
        aCListenerS60S0100000_23.getClass();
        C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.RETRY, null, null, null, null, false, null, 0, 508), ((C998750bzK) aCListenerS60S0100000_23.l0).f.getPageType());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS60S0100000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.car.NearbyC2ErrorCard$onCreateCard$1$1", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_card_NearbyC2ErrorCard$onCreateCard$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$11(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        Object context = ((C1000540c2D) aCListenerS60S0100000_23.l0).getContext();
        if (context instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            C788130Up6.LIZ.getClass();
            InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, lifecycleOwner);
            Bundle bundle = new Bundle();
            bundle.putString("tabid", "homepage_hot");
            bundle.putString("route_cid", "NearbyEmptyView_click_mTvEnterHomepageHot");
            if (interfaceC1146810fq8 != null) {
                interfaceC1146810fq8.z81(bundle, lifecycleOwner);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1000550c2E.LIZ(eventMapBuilderNewBuilder);
                C1001060c33 c1001060c33LIZIZ = new C1001050c32(null).LIZIZ();
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1001060c33LIZIZ.LIZ("fresh_enter_feed_click", mapBuilder);
            }
        }
    }

    public static final void onClick$8(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        TextView textView;
        C1008510cF4 c1008510cF4 = (C1008510cF4) aCListenerS60S0100000_23.l0;
        if (c1008510cF4.h != null) {
            if (C0X27.LIZ) {
                textView = c1008510cF4.f;
            } else {
                textView = c1008510cF4.e;
            }
            if (textView.getTag() != null && (textView.getTag() instanceof NearbyCities.CityBean)) {
                NearbyCities.CityBean cityBean = (NearbyCities.CityBean) textView.getTag();
                if (c1008510cF4.o) {
                    if (TextUtils.isEmpty(cityBean.getCityName())) {
                        return;
                    }
                } else if (TextUtils.isEmpty(cityBean.getName())) {
                    return;
                }
                ((SelectNearbyActivity) c1008510cF4.h).d4(cityBean, true, SelectCityMob.ClickPosition.LOCATION_CITY);
            }
        }
    }

    public static void LIZ$0(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        String simpleName;
        C997500bxJ c997500bxJ = ((C997480bxH) aCListenerS60S0100000_23.l0).LJIIIIZZ;
        c997500bxJ.getClass();
        C1007470cDO c1007470cDO = new C1007470cDO();
        c1007470cDO.LJFF("enter_from", C979750bUg.LJIIJ(c997500bxJ.LIZ));
        c1007470cDO.LJFF("life_homepage_fresh_type", C997300bwz.LIZIZ(c997500bxJ.LIZ));
        NearbyPageType nearbyPageType = c997500bxJ.LIZ;
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            c1007470cDO.LIZLLL("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
        }
        Map<String, String> map = c1007470cDO.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C1002310c54.LIZJ("fresh_back_to_top_click", map);
        C997480bxH c997480bxH = (C997480bxH) aCListenerS60S0100000_23.l0;
        c997480bxH.getClass();
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(c997480bxH.LIZ);
        if (interfaceC980900bWXLIZ != null) {
            interfaceC980900bWXLIZ.j5(true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS60S0100000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.backtop.NearbyC2BackTop$init$3", "com_bytedance_locallife_aweme_groupon_bizmodule_common_backtop_NearbyC2BackTop$init$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) throws IllegalAccessException, InstantiationException {
        aCListenerS60S0100000_23.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((NearbySkyLightEnterManager) aCListenerS60S0100000_23.l0).getClass();
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01h8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1002310c54.LIZJ("click_fresh_screening_reset", MapsKt__MapsKt.emptyMap());
                }
            });
            C995490bu4.LIZLLL("resetSelectedTags", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "all")));
            ((NearbySkyLightEnterManager) aCListenerS60S0100000_23.l0).LIZIZ.y1.setValue(new C998630bz8("", false));
            ((NearbySkyLightEnterManager) aCListenerS60S0100000_23.l0).LIZIZ.C1.setValue(new C998620bz7(null, true));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS60S0100000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.NearbySkyLightEnterManager$initView$3", "com_ss_android_ugc_aweme_bizmodule_fullfeed_skylight_NearbySkyLightEnterManager$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        String simpleName;
        ((C1009170cG8) aCListenerS60S0100000_23.l0).LIZ.f.setValue(new C963560b4Z(1, 1));
        ((C1009170cG8) aCListenerS60S0100000_23.l0).LIZ.i.setValue(3);
        ((C1009170cG8) aCListenerS60S0100000_23.l0).LIZ.r.setValue(Boolean.TRUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((C1009170cG8) aCListenerS60S0100000_23.l0).LJ, 0);
        ((C1009170cG8) aCListenerS60S0100000_23.l0).LIZIZ.LJIJ().jT();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS60S0100000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.com.fu.tem.sky15.SkyLightEnterManager$initView$1", "com_ss_android_ugc_aweme_feed_plato_common_fullfeed_template_sky_SkyLightEnterManager$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        int pageType = ((PlayletTabFullFeedFragmentV2) aCListenerS60S0100000_23.l0).VV().LJIJI().getPageType();
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJI(pageType, "start", ((PlayletTabFullFeedFragmentV2) aCListenerS60S0100000_23.l0).f10004J, "click_refresh", null);
        String simpleName = null;
        if (!((PlayletTabFullFeedFragmentV2) aCListenerS60S0100000_23.l0).nf(false)) {
            FrameTabReporter.LJI(pageType, "failed", null, null, "feed_data_net_error");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS60S0100000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla21.PlayletTabFullFeedFragmentV2$createDmtStatusView$clickListener$1", "com_ss_android_ugc_aweme_feed_playlettab_PlayletTabFullFeedFragmentV2$createDmtStatusView$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        int pageType = ((SkyLightFullFeedFragment) aCListenerS60S0100000_23.l0).SV().LJIJI().getPageType();
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        ((SkyLightFullFeedFragment) aCListenerS60S0100000_23.l0).getClass();
        FrameTabReporter.LJI(pageType, "start", null, "click_refresh", null);
        String simpleName = null;
        if (!((SkyLightFullFeedFragment) aCListenerS60S0100000_23.l0).nf(false)) {
            FrameTabReporter.LJI(pageType, "failed", null, null, "feed_data_net_error");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS60S0100000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.xt.com.SkyLightFullFeedFragment$createDmtStatusView$clickListener$1", "com_ss_android_ugc_aweme_hotspot_xtab_common_SkyLightFullFeedFragment$createDmtStatusView$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        C1009330cGO c1009330cGO;
        Aweme aweme;
        aCListenerS60S0100000_23.getClass();
        ISkyLightController iSkyLightControllerLJ = SkyLightStateController.LJ();
        if (iSkyLightControllerLJ != null) {
            iSkyLightControllerLJ.LIZLLL(true, true);
        }
        WeakReference<C1009330cGO> weakReference = ((C1009400cGV) aCListenerS60S0100000_23.l0).LIZ;
        String simpleName = null;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
            c1009330cGO.getFeedContext();
            IFeedViewHolder currentViewHolderP = c1009330cGO.getCurrentViewHolderP();
            if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(C1009390cGU.LIZ(aweme));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_trending_top_cap_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "mobSkyLightEnterClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS60S0100000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.xt.sky.com3.SkyLightEntranceStateComponent$onSkyLightInit$2", "com_ss_android_ugc_aweme_hotspot_xtab_skylight_component_SkyLightEntranceStateComponent$onSkyLightInit$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS60S0100000_23 aCListenerS60S0100000_23, View view) {
        String requestId;
        String aid;
        String uid;
        int awemeType;
        String aid2;
        Aweme aweme;
        User author;
        aCListenerS60S0100000_23.getClass();
        String source = ((C1024530ceu) aCListenerS60S0100000_23.l0).Y();
        Aweme aweme2 = ((C1024530ceu) aCListenerS60S0100000_23.l0).j;
        Intrinsics.checkNotNullParameter(source, "source");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
        eventMapBuilderNewBuilder.appendParam("source", source);
        String simpleName = null;
        if (aweme2 != null) {
            requestId = aweme2.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        C2254131D4m.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("familiar_video_index", String.valueOf(C2254131D4m.LIZLLL()));
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (aweme2 != null) {
            awemeType = aweme2.getAwemeType();
        } else {
            awemeType = 0;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_return_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.ReturnGuideStatistics", "com.ss.android.ugc.aweme.feed.statistics.ReturnGuideStatistics", "mobClickReturnGuide", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        ((C1024530ceu) aCListenerS60S0100000_23.l0).V(true);
        int iA0 = ((C1024530ceu) aCListenerS60S0100000_23.l0).a0();
        VideoItemParams videoItemParams = ((C1024530ceu) aCListenerS60S0100000_23.l0).d;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aid2 = aweme.getAid()) == null) {
            aid2 = "";
        }
        EventBusWrapper.post(new C1023760cdf(2, iA0, aid2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS60S0100000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.BackHomePresenter$initView$1", "com_ss_android_ugc_aweme_feed_quick_presenter_BackHomePresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
