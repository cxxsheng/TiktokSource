package Y;

import X.C0XNL;
import X.C1002040c4d;
import X.C1002310c54;
import X.C1008530cF6;
import X.C1008860cFd;
import X.C1009390cGU;
import X.C1010620cIT;
import X.C1012560cLb;
import X.C1012580cLd;
import X.C1012850cM4;
import X.C1012860cM5;
import X.C1013020cML;
import X.C1018130cUa;
import X.C1018560cVH;
import X.C1489110okE;
import X.C194946118r;
import X.C19818112Zc;
import X.C20741315zE;
import X.C207643167a;
import X.C2198708cg;
import X.C2250681CwJ;
import X.C965510b7i;
import X.C975750bOE;
import X.C980760bWJ;
import X.C980810bWO;
import X.C982080bYR;
import X.C988060bi5;
import X.C989900bl3;
import X.C992170boi;
import X.C993850brQ;
import X.C994330bsC;
import X.C996530bvk;
import X.C996840bwF;
import X.C997780bxl;
import X.InterfaceC997790bxm;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.ability.tabgroupbuy.GroupBuyTabTopLeftView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAdData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.view.present.video.GuessLikeVideoCoverAreaPresenter;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerAuthorFollowView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils;
import com.ss.android.ugc.aweme.bizmodule.common.pendant.NearbyPendantAction;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.familiar.snackbar.SocialCommonSnackBarManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.Product;
import com.ss.android.ugc.aweme.feed.model.poi.PoiEntryStruct;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightStateController;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.component.GuideBarStateComponent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependFollowCallback;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependFollowInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.PoiCardFeedPhotosPresenter;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.Action;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.NearbyFeedDualAnchorInfoStruct;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ACListenerS36S0200000_23 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$0(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$1(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$1(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$10(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$10(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$11(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$11(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$12(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$12(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$13(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$13(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$14(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$14(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$16(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$15(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$2(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$2(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$3(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$3(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$4(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$4(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$5(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$5(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$6(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$6(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$7(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$7(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$8(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$8(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$9(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS36S0200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0200000_23.class.getName());
            LIZ$9(aCListenerS36S0200000_23, view);
        }
    }

    public static final void onClick$15(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        C1012860cM5 c1012860cM5 = (C1012860cM5) aCListenerS36S0200000_23.l0;
        C1012850cM4 c1012850cM4 = (C1012850cM4) aCListenerS36S0200000_23.l1;
        c1012860cM5.getClass();
        String strLIZ = c1012850cM4.LIZ();
        String strLIZIZ = c1012850cM4.LIZIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_id", strLIZ);
        eventMapBuilderNewBuilder.appendParam("activity_name", strLIZIZ);
        C1002310c54.LIZJ("click_fresh_banner", eventMapBuilderNewBuilder.builder());
        if (!TextUtils.isEmpty(c1012850cM4.LIZJ())) {
            SmartRouter.buildRoute(c1012860cM5.LIZIZ, c1012850cM4.LIZJ()).open();
        }
    }

    public static void LIZ$1(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        C988060bi5 c988060bi5LIZ;
        String str;
        String str2;
        aCListenerS36S0200000_23.getClass();
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(((GroupBuyTabTopLeftView) aCListenerS36S0200000_23.l0).LIZ.getPageType());
        String simpleName = null;
        if (nearbyEnterStatusHelperLIZ != null) {
            c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
        } else {
            c988060bi5LIZ = null;
        }
        NearbyPageType pageType = ((GroupBuyTabTopLeftView) aCListenerS36S0200000_23.l0).LIZ.getPageType();
        if (c988060bi5LIZ != null) {
            str = c988060bi5LIZ.LIZIZ;
            str2 = c988060bi5LIZ.LIZ;
        } else {
            str = null;
            str2 = null;
        }
        C994330bsC.LJII(pageType, str, str2);
        NearbyPageType pageType2 = ((GroupBuyTabTopLeftView) aCListenerS36S0200000_23.l0).LIZ.getPageType();
        Intrinsics.checkNotNull(view);
        C994330bsC.LJI(pageType2, view);
        C1008530cF6.LIZ((Context) aCListenerS36S0200000_23.l1, ((GroupBuyTabTopLeftView) aCListenerS36S0200000_23.l0).LIZ.getPageType(), null, C1008860cFd.LIZLLL(((GroupBuyTabTopLeftView) aCListenerS36S0200000_23.l0).LIZJ, "c77925.d575588", null, null, false, false, 60));
        C982080bYR c982080bYR = ((GroupBuyTabTopLeftView) aCListenerS36S0200000_23.l0).LIZIZ;
        if (c982080bYR != null) {
            c982080bYR.LIZIZ("city_change");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.abi.tabgroupbuy.GroupBuyTabTopLeftView$1", "com_bytedance_locallife_aweme_groupon_container_impl_ability_tabgroupbuy_GroupBuyTabTopLeftView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        String simpleName;
        aCListenerS36S0200000_23.getClass();
        Aweme aweme = ((GuideBarStateComponent) aCListenerS36S0200000_23.l0).LIZIZ;
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(C1009390cGU.LIZ(aweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_trending_bottom_cap_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "mobGuideClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
        GuideBarStateComponent guideBarStateComponent = (GuideBarStateComponent) aCListenerS36S0200000_23.l0;
        Intrinsics.checkNotNull(view);
        guideBarStateComponent.LJ(view, (FrameLayout) aCListenerS36S0200000_23.l1).start();
        ISkyLightController iSkyLightControllerLJ = SkyLightStateController.LJ();
        if (iSkyLightControllerLJ != null) {
            iSkyLightControllerLJ.LIZJ(true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.xt.sky.com3.GuideBarStateComponent$listener$2$1$onRenderFirstFrame$1$guideBarView$1$1", "com_ss_android_ugc_aweme_hotspot_xtab_skylight_component_GuideBarStateComponent$listener$2$1$onRenderFirstFrame$1$guideBarView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        String id;
        ((C1018130cUa) aCListenerS36S0200000_23.l0).getClass();
        C1018130cUa.A2("anchor_entrance_click");
        ((C1018130cUa) aCListenerS36S0200000_23.l0).getClass();
        C1018130cUa.A2("enter_poi_detail");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C1018130cUa) aCListenerS36S0200000_23.l0).h, "//poi/detail");
        C1018130cUa c1018130cUa = (C1018130cUa) aCListenerS36S0200000_23.l0;
        Aweme aweme = (Aweme) aCListenerS36S0200000_23.l1;
        c1018130cUa.getClass();
        PoiStruct poiStruct = aweme.getPoiStruct();
        C207643167a c207643167a = new C207643167a();
        c207643167a.LJII = poiStruct.poiId;
        c207643167a.LJIILIIL = c1018130cUa.i;
        c207643167a.LJIIJ = poiStruct.poiName;
        c207643167a.LJIIJJI = poiStruct.typeCode;
        c207643167a.LJ(poiStruct);
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        String simpleName = null;
        if (anchorInfo != null) {
            id = anchorInfo.getId();
        } else {
            id = null;
        }
        c207643167a.LJJI = id;
        c207643167a.LJLJLLL = C1489110okE.LIZ(aweme);
        c207643167a.LIZ(aweme);
        c207643167a.LJJIJIIJIL = String.valueOf(poiStruct.getPoiSubTitleType());
        PoiBundle poiBundleLJI = c207643167a.LJI();
        Intrinsics.checkNotNullExpressionValue(poiBundleLJI, "setup(...)");
        smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.StaggeredGridTimelineV2ViewHolder$initTradingInfo$5", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_StaggeredGridTimelineV2ViewHolder$initTradingInfo$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        Aweme aweme;
        Aweme aweme2;
        String str;
        String eventType;
        String eventType2;
        Aweme aweme3;
        VideoItemParams videoItemParams = (VideoItemParams) aCListenerS36S0200000_23.l0;
        String simpleName = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (C1012560cLb.LIZJ(aweme)) {
            str = "click_location_detail";
        } else {
            VideoItemParams videoItemParams2 = (VideoItemParams) aCListenerS36S0200000_23.l0;
            if (videoItemParams2 != null) {
                aweme2 = videoItemParams2.getAweme();
            } else {
                aweme2 = null;
            }
            if (C1012560cLb.LIZIZ(aweme2)) {
                str = "click_groupbuy_detail";
            } else {
                str = "";
            }
        }
        PoiCardFeedPhotosPresenter poiCardFeedPhotosPresenter = (PoiCardFeedPhotosPresenter) aCListenerS36S0200000_23.l1;
        VideoItemParams videoItemParams3 = (VideoItemParams) aCListenerS36S0200000_23.l0;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        poiCardFeedPhotosPresenter.LJJIL(str, eventType);
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        if (iPoiDCardServiceLJIJ != null) {
            VideoItemParams videoItemParams4 = (VideoItemParams) aCListenerS36S0200000_23.l0;
            if (videoItemParams4 != null) {
                eventType2 = videoItemParams4.getEventType();
            } else {
                eventType2 = null;
            }
            VideoItemParams videoItemParams5 = (VideoItemParams) aCListenerS36S0200000_23.l0;
            if (videoItemParams5 != null) {
                aweme3 = videoItemParams5.getAweme();
            } else {
                aweme3 = null;
            }
            iPoiDCardServiceLJIJ.LJIIIZ(aweme3, Integer.valueOf(((PoiCardFeedPhotosPresenter) aCListenerS36S0200000_23.l1).q), eventType2, "detail_blank", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.PoiCardFeedPhotosPresenter$bind$1", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_PoiCardFeedPhotosPresenter$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        boolean z;
        String word;
        boolean zCheckIsExists;
        aCListenerS36S0200000_23.getClass();
        if (AwemeAdRankUtilsKt.isLocalTest()) {
            if (!TextUtils.isEmpty("search_transfer_family")) {
                zCheckIsExists = GeckoUtils.checkIsExists("search_transfer_family");
            } else {
                zCheckIsExists = false;
            }
            Application application = ApplicationUtil.INSTANCE.getApplication();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("生服中间页面Gecko包是否存在？");
            sb.append(zCheckIsExists);
            DmtToast.makeNeutralToast(application, StringBuilderCache.release(sb)).show();
        }
        String str = "";
        ((PoiSearchBar) aCListenerS36S0200000_23.l0).LJJI(0, "");
        String value = Action.INTER.getValue();
        PoiSearchBar poiSearchBar = (PoiSearchBar) aCListenerS36S0200000_23.l0;
        int i = poiSearchBar.j;
        String str2 = poiSearchBar.getConfig().LIZ;
        Word word2 = ((PoiSearchBar) aCListenerS36S0200000_23.l0).f12110m;
        if (word2 != null && (word = word2.getWord()) != null) {
            str = word;
        }
        Word word3 = ((PoiSearchBar) aCListenerS36S0200000_23.l0).f12110m;
        if (word3 != null && word3.isCachedWord()) {
            z = true;
        } else {
            z = false;
        }
        C1013020cML.LIZ(value, i, str2, str, z, Boolean.valueOf(Intrinsics.areEqual(((DmtTextView) ((PoiSearchBar) aCListenerS36S0200000_23.l0).LIZ(R.id.et_search_kw)).getText(), ((Context) aCListenerS36S0200000_23.l1).getString(R.string.__res_0x7f1161e8))), null, 64);
        String simpleName = null;
        ((PoiSearchBar) aCListenerS36S0200000_23.l0).LJIILIIL(null, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS36S0200000_23.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.PoiSearchBar$initView$1", "com_ss_android_ugc_aweme_search_entrance_poi_search_searchbar_PoiSearchBar$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        String word;
        boolean z;
        String simpleName;
        String keyword = ((PoiSearchBar) aCListenerS36S0200000_23.l0).getKeyword();
        ((PoiSearchBar) aCListenerS36S0200000_23.l0).LJJI(1, keyword);
        if (TextUtils.isEmpty(keyword)) {
            DuxToast.showText((Context) aCListenerS36S0200000_23.l1, R.string.__res_0x7f1161e4);
            ((Context) aCListenerS36S0200000_23.l1).getString(R.string.__res_0x7f1161e8);
        } else {
            PoiSearchBar poiSearchBar = (PoiSearchBar) aCListenerS36S0200000_23.l0;
            poiSearchBar.LJJIFFI(poiSearchBar.f12110m);
            String value = Action.SEARCH.getValue();
            PoiSearchBar poiSearchBar2 = (PoiSearchBar) aCListenerS36S0200000_23.l0;
            int i = poiSearchBar2.j;
            String str = poiSearchBar2.getConfig().LIZ;
            Word word2 = ((PoiSearchBar) aCListenerS36S0200000_23.l0).f12110m;
            if (word2 == null || (word = word2.getWord()) == null) {
                word = "";
            }
            Word word3 = ((PoiSearchBar) aCListenerS36S0200000_23.l0).f12110m;
            if (word3 != null && word3.isCachedWord()) {
                z = true;
            } else {
                z = false;
            }
            C1013020cML.LIZ(value, i, str, word, z, Boolean.valueOf(Intrinsics.areEqual(((DmtTextView) ((PoiSearchBar) aCListenerS36S0200000_23.l0).LIZ(R.id.et_search_kw)).getText(), ((Context) aCListenerS36S0200000_23.l1).getString(R.string.__res_0x7f1161e8))), null, 64);
            ((PoiSearchBar) aCListenerS36S0200000_23.l0).LJIILIIL(keyword, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.PoiSearchBar$initView$2", "com_ss_android_ugc_aweme_search_entrance_poi_search_searchbar_PoiSearchBar$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        String simpleName;
        C1012580cLd c1012580cLd = (C1012580cLd) aCListenerS36S0200000_23.l0;
        String str = ((NearbyDiamondCell) aCListenerS36S0200000_23.l1).schema;
        c1012580cLd.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(c1012580cLd)) {
            NearbyDiamondCell nearbyDiamondCell = c1012580cLd.a;
            if (nearbyDiamondCell != null) {
                HashMap map = new HashMap();
                String str2 = nearbyDiamondCell.eventName;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                map.put("click_name", str2);
                String str4 = nearbyDiamondCell.desc;
                if (str4 == null) {
                    str4 = "";
                }
                map.put("text", str4);
                Iterator it = C989900bl3.LIZIZ(NearbyPageType.TAB_GROUP_BUY).iterator();
                while (it.hasNext()) {
                    C993850brQ c993850brQ = (C993850brQ) it.next();
                    String str5 = c993850brQ.LIZ;
                    String str6 = c993850brQ.LIZIZ;
                    if (str6 == null) {
                        str6 = "";
                    }
                    map.put(str5, str6);
                }
                C1002310c54.LIZJ("fresh_transformer_click", map);
                if (nearbyDiamondCell.type == 3 && !TextUtils.isEmpty(nearbyDiamondCell.schema)) {
                    String str7 = nearbyDiamondCell.schema;
                    if (str7 != null) {
                        str3 = str7;
                    }
                    C20741315zE.LIZIZ(str3);
                }
            }
            if (!TextUtils.isEmpty(str)) {
                NearbyDiamondCell nearbyDiamondCell2 = c1012580cLd.a;
                if (nearbyDiamondCell2 != null && nearbyDiamondCell2.type == 5) {
                    SmartRouter.buildRoute(c1012580cLd.getContext(), str).open();
                } else {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1012580cLd.getContext(), str);
                    smartRouteBuildRoute.withParam("enter_from", "fresh_transformer");
                    smartRouteBuildRoute.withParam("enter_method", "fresh_transformer_click");
                    smartRouteBuildRoute.open();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.dia.ba.BaseDiamondCardView$initCell$1", "com_ss_android_ugc_aweme_notmaintenance_diamond_base_BaseDiamondCardView$initCell$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        Long lValueOf;
        String uid;
        User user = (User) aCListenerS36S0200000_23.l0;
        String simpleName = null;
        if (user != null && (uid = user.getUid()) != null) {
            lValueOf = Long.valueOf(Long.parseLong(uid));
        } else {
            lValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow, ");
        sb.append(lValueOf);
        ALog.i("AdXPlayerAuthorFollowView", StringBuilderCache.release(sb));
        if (lValueOf != null) {
            final User user2 = (User) aCListenerS36S0200000_23.l0;
            final AdXPlayerAuthorFollowView adXPlayerAuthorFollowView = (AdXPlayerAuthorFollowView) aCListenerS36S0200000_23.l1;
            XGroundPlayerDependImpl.LJ().tryFollowUser(new DependFollowInfo(46, -1, 100, lValueOf.longValue()), new DependFollowCallback() { // from class: X.0ccb
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.DependFollowCallback
                public final void onFollowResult(boolean z, int i, String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("follow, ");
                    sb2.append(ThreadMethodProxy.currentThread().getName());
                    sb2.append(", ");
                    sb2.append(z);
                    sb2.append(", ");
                    sb2.append(i);
                    sb2.append(", ");
                    sb2.append(message);
                    ALog.i("AdXPlayerAuthorFollowView", StringBuilderCache.release(sb2));
                    if (z) {
                        User user3 = user2;
                        if (user3 != null) {
                            user3.setFollowStatus(1);
                        }
                        adXPlayerAuthorFollowView.LIZ(user2);
                    }
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS36S0200000_23.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerAuthorFollowView$updateFollowUI$1", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerAuthorFollowView$updateFollowUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) throws JSONException {
        String reportParams;
        String widgetType;
        aCListenerS36S0200000_23.getClass();
        CrashlyticsWrapper.log("nearby pendant closed by button");
        ((C1002040c4d) aCListenerS36S0200000_23.l0).getPendantAction().postValue(NearbyPendantAction.CLOSE);
        JSONObject jSONObject = new JSONObject();
        C1002040c4d c1002040c4d = (C1002040c4d) aCListenerS36S0200000_23.l0;
        jSONObject.put("impression_type", "close");
        NearbyPendantStruct nearbyPendantStruct = c1002040c4d.q;
        String simpleName = null;
        if (nearbyPendantStruct != null) {
            reportParams = nearbyPendantStruct.getReportParams();
        } else {
            reportParams = null;
        }
        jSONObject.put("object_index", reportParams);
        NearbyPendantStruct nearbyPendantStruct2 = c1002040c4d.q;
        if (nearbyPendantStruct2 != null) {
            widgetType = nearbyPendantStruct2.getWidgetType();
        } else {
            widgetType = null;
        }
        jSONObject.put("object_type", widgetType);
        MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
        Context context = ((ImageView) aCListenerS36S0200000_23.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        MsgUploadManager.LIZ(msgUploadManager, context, 7, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null, 24);
        C1002040c4d c1002040c4d2 = (C1002040c4d) aCListenerS36S0200000_23.l0;
        C980810bWO c980810bWO = c1002040c4d2.r;
        NearbyPageType pageType = c1002040c4d2.getPageType();
        C1002040c4d c1002040c4d3 = (C1002040c4d) aCListenerS36S0200000_23.l0;
        c980810bWO.LIZIZ("fresh_widget_close", pageType, c1002040c4d3.q, c1002040c4d3.getFeedMode(), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.pen1.NearbyPendantView$closeButton$1$1", "com_ss_android_ugc_aweme_bizmodule_common_pendant_NearbyPendantView$closeButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        PoiEntryStruct mainPoiClickEntry;
        SimplePoiInfoStruct mainPoiInfo;
        aCListenerS36S0200000_23.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C1010620cIT.LJ(((PoiMallCardStyleNewCommonModulePresenter) aCListenerS36S0200000_23.l0).s, "life_offline_module_click", "click_more");
            Context context = ((PoiMallCardStyleNewCommonModulePresenter) aCListenerS36S0200000_23.l0).getQContext().context();
            PoiMallCardStruct poiMallCardStruct = (PoiMallCardStruct) aCListenerS36S0200000_23.l1;
            if (poiMallCardStruct != null) {
                mainPoiClickEntry = poiMallCardStruct.getMainPoiClickEntry();
            } else {
                mainPoiClickEntry = null;
            }
            PoiMallCardStruct poiMallCardStruct2 = (PoiMallCardStruct) aCListenerS36S0200000_23.l1;
            if (poiMallCardStruct2 != null) {
                mainPoiInfo = poiMallCardStruct2.getMainPoiInfo();
            } else {
                mainPoiInfo = null;
            }
            C1010620cIT.LIZLLL(context, mainPoiClickEntry, mainPoiInfo, "life_offline_click_more");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.PoiMallCardStyleNewCommonModulePresenter$bindView$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_module_PoiMallCardStyleNewCommonModulePresenter$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        String simpleName;
        C194946118r c194946118r;
        String strLIZ;
        aCListenerS36S0200000_23.getClass();
        C965510b7i c965510b7i = (C965510b7i) aCListenerS36S0200000_23.l0;
        if (c965510b7i != null && (strLIZ = c965510b7i.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            Map<String, String> mapLIZIZ = c965510b7i.LIZIZ();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            SocialCommonSnackBarManager.LIZIZ(mapLIZIZ, eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZ, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.snackbar.SocialCommonSnackBarManager", "com.ss.android.ugc.aweme.familiar.snackbar.SocialCommonSnackBarManager", "mobClick", "(Lcom/ss/android/ugc/aweme/familiar/snackbar/SnackBarBuriedInfo;)V", "0");
        }
        Function0<Unit> function0 = ((C2250681CwJ) aCListenerS36S0200000_23.l1).LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
        WeakReference<C194946118r> weakReference = SocialCommonSnackBarManager.LIZIZ;
        if (weakReference != null && (c194946118r = weakReference.get()) != null) {
            c194946118r.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.sna6.SocialCommonSnackBarManager$show$1$2", "com_ss_android_ugc_aweme_familiar_snackbar_SocialCommonSnackBarManager$show$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        String simpleName;
        PopupWindow popupWindow;
        PadPIPComponent padPIPComponent = (PadPIPComponent) aCListenerS36S0200000_23.l0;
        PopupWindow popupWindow2 = padPIPComponent.L0;
        if (popupWindow2 != null && popupWindow2.isShowing() && (popupWindow = padPIPComponent.L0) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LIZJ(((PadPIPComponent) aCListenerS36S0200000_23.l0).getCurrentAweme());
        builder.LJII("pad_pip_pop_guide");
        LongPressPanelLauncher.LIZIZ(((View) aCListenerS36S0200000_23.l1).getContext(), new LongPressDialogConfig(builder), LongPressPanelOccasion.STANDARD);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.PadPIPComponent$showGuideCloseBar$1$1$2$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_pip_component_PadPIPComponent$showGuideCloseBar$1$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        boolean z;
        String aid;
        GuessLikeBizData bizData;
        GuessLikeAdData adData;
        AwemeRawAd awemeRawAdLJJIIZI;
        String authorId;
        String aid2;
        String poiId;
        String authorId2;
        String aid3;
        GuessLikeBizData bizData2;
        String poiId2;
        GuessLikeBizData bizData3;
        GuessLikeBizData bizData4;
        GuessLikeBizData bizData5;
        GuessLikeBizData bizData6;
        GuessLikeBizData bizData7;
        GuessLikeBizData bizData8;
        VideoViewModel videoViewModel = (VideoViewModel) ((C992170boi) aCListenerS36S0200000_23.l0);
        View rootView = ((GuessLikeVideoCoverAreaPresenter) aCListenerS36S0200000_23.l1).getView();
        Context context = ((GuessLikeVideoCoverAreaPresenter) aCListenerS36S0200000_23.l1).getQContext().context();
        videoViewModel.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = (String) videoViewModel.LJJI.getValue();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String simpleName = null;
        if (z) {
            videoViewModel.LJJJJI(context, rootView, "anchor", false);
        } else {
            videoViewModel.LJJJJI(context, rootView, "anchor", true);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            GuessLikeCardData guessLikeCardDataLJJJJ = videoViewModel.LJJJJ();
            if (guessLikeCardDataLJJJJ != null && (bizData8 = guessLikeCardDataLJJJJ.getBizData()) != null) {
                aid = bizData8.getAid();
            } else {
                aid = null;
            }
            linkedHashMap.put("aweme_id", aid);
            videoViewModel.LIZ.LJ("nearby_feed_dual_anchor_click", linkedHashMap, videoViewModel);
            GuessLikeCardData guessLikeCardDataLJJJJ2 = videoViewModel.LJJJJ();
            if (guessLikeCardDataLJJJJ2 != null && (bizData = guessLikeCardDataLJJJJ2.getBizData()) != null && (adData = bizData.getAdData()) != null && adData.isAd() && (awemeRawAdLJJIIZI = videoViewModel.LJJIIZI()) != null) {
                C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("draw_ad", "poi_point_click", awemeRawAdLJJIIZI, "poi_point");
                GuessLikeCardData guessLikeCardDataLJJJJ3 = videoViewModel.LJJJJ();
                String str2 = "";
                if (guessLikeCardDataLJJJJ3 == null || (bizData7 = guessLikeCardDataLJJJJ3.getBizData()) == null || (authorId = bizData7.getAuthorId()) == null) {
                    authorId = "";
                }
                c19818112ZcOnAdEventWithRefer.LIZJ(authorId, "author_id");
                GuessLikeCardData guessLikeCardDataLJJJJ4 = videoViewModel.LJJJJ();
                if (guessLikeCardDataLJJJJ4 == null || (bizData6 = guessLikeCardDataLJJJJ4.getBizData()) == null || (aid2 = bizData6.getAid()) == null) {
                    aid2 = "";
                }
                c19818112ZcOnAdEventWithRefer.LIZJ(aid2, "group_id");
                GuessLikeCardData guessLikeCardDataLJJJJ5 = videoViewModel.LJJJJ();
                if (guessLikeCardDataLJJJJ5 == null || (bizData5 = guessLikeCardDataLJJJJ5.getBizData()) == null || (poiId = bizData5.getPoiId()) == null) {
                    poiId = "";
                }
                c19818112ZcOnAdEventWithRefer.LIZJ(poiId, "poi_id");
                c19818112ZcOnAdEventWithRefer.LJIIIZ();
                C19818112Zc c19818112ZcOnAdEventWithRefer2 = AdLogService.LJI().onAdEventWithRefer("draw_ad", "realtime_click", awemeRawAdLJJIIZI, "poi_point");
                GuessLikeCardData guessLikeCardDataLJJJJ6 = videoViewModel.LJJJJ();
                if (guessLikeCardDataLJJJJ6 == null || (bizData4 = guessLikeCardDataLJJJJ6.getBizData()) == null || (authorId2 = bizData4.getAuthorId()) == null) {
                    authorId2 = "";
                }
                c19818112ZcOnAdEventWithRefer2.LIZJ(authorId2, "author_id");
                GuessLikeCardData guessLikeCardDataLJJJJ7 = videoViewModel.LJJJJ();
                if (guessLikeCardDataLJJJJ7 == null || (bizData3 = guessLikeCardDataLJJJJ7.getBizData()) == null || (aid3 = bizData3.getAid()) == null) {
                    aid3 = "";
                }
                c19818112ZcOnAdEventWithRefer2.LIZJ(aid3, "group_id");
                GuessLikeCardData guessLikeCardDataLJJJJ8 = videoViewModel.LJJJJ();
                if (guessLikeCardDataLJJJJ8 != null && (bizData2 = guessLikeCardDataLJJJJ8.getBizData()) != null && (poiId2 = bizData2.getPoiId()) != null) {
                    str2 = poiId2;
                }
                c19818112ZcOnAdEventWithRefer2.LIZJ(str2, "poi_id");
                c19818112ZcOnAdEventWithRefer2.LJIIIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.pre6.vi.GuessLikeVideoCoverAreaPresenter$bind$2", "com_bytedance_locallife_aweme_groupon_guesslike_view_present_video_GuessLikeVideoCoverAreaPresenter$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        boolean z;
        String str;
        String str2;
        GrouponTransStruct grouponTransStruct;
        aCListenerS36S0200000_23.getClass();
        HashMap map = new HashMap();
        Aweme awemeLJIJJ = ((C996840bwF) aCListenerS36S0200000_23.l0).LJIJJ();
        int positionInModule$default = 0;
        if (awemeLJIJJ != null && awemeLJIJJ.nearbyIsRight) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_right", str);
        Aweme awemeLJIJJ2 = ((C996840bwF) aCListenerS36S0200000_23.l0).LJIJJ();
        String simpleName = null;
        if (awemeLJIJJ2 != null) {
            str2 = awemeLJIJJ2.nearbyOuterCardId;
        } else {
            str2 = null;
        }
        map.put("outer_card_id", str2);
        NearbyC2CardData nearbyC2CardData = ((C996840bwF) aCListenerS36S0200000_23.l0).f;
        if (nearbyC2CardData != null) {
            positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null);
        }
        map.put("outer_card_order", String.valueOf(positionInModule$default + 1));
        C980760bWJ c980760bWJ = ((C996840bwF) aCListenerS36S0200000_23.l0).j;
        if (c980760bWJ != null) {
            map.put("groupon_session_id", c980760bWJ.c);
            map.put("fresh_session_id", c980760bWJ.b);
        }
        Aweme awemeLJIJJ3 = ((C996840bwF) aCListenerS36S0200000_23.l0).LJIJJ();
        if (awemeLJIJJ3 != null && (grouponTransStruct = awemeLJIJJ3.getGrouponTransStruct()) != null) {
            map.put("recommend_info", grouponTransStruct.LIZJ());
            map.put("room_type_v2", grouponTransStruct.LIZLLL());
            map.put("brand_id", grouponTransStruct.LIZ());
        }
        map.put("tab_city", NearbyC2CardMobUtils.LJII(((C996840bwF) aCListenerS36S0200000_23.l0).c.getPageType()));
        SmartRouter.buildRoute(((C996840bwF) aCListenerS36S0200000_23.l0).d, C996530bvk.LIZIZ(((Product) aCListenerS36S0200000_23.l1).getJumpUrl(), map)).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2NormalFullLivePresenter$bind$2$1", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_presenter_NearbyC2NormalFullLivePresenter$bind$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS36S0200000_23 aCListenerS36S0200000_23, View view) {
        Object objCreateFailure;
        Aweme aweme;
        String poiId;
        String id;
        String poiId2;
        String id2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS36S0200000_23.l0)) {
            NearbyInnerPageUtils.LJ = true;
            InterfaceC997790bxm interfaceC997790bxm = ((C997780bxl) aCListenerS36S0200000_23.l1).n;
            if (interfaceC997790bxm != null) {
                interfaceC997790bxm.LIZ();
            }
            NearbyC2CardData nearbyC2CardData = ((C997780bxl) aCListenerS36S0200000_23.l1).f;
            if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && aweme.isAd()) {
                PoiStruct poiStruct = aweme.getPoiStruct();
                if (poiStruct == null || (poiId = poiStruct.poiId) == null || poiId.length() == 0) {
                    NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct = aweme.nearbyFeedDualAnchorInfo;
                    if (nearbyFeedDualAnchorInfoStruct != null) {
                        poiId = nearbyFeedDualAnchorInfoStruct.getPoiId();
                    } else {
                        poiId = null;
                    }
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("draw_ad", "poi_point_click", awemeRawAdLIZIZ, "poi_point");
                    AnchorInfo anchorInfo = aweme.getAnchorInfo();
                    String str = "";
                    if (anchorInfo == null || (id = anchorInfo.getId()) == null) {
                        id = "";
                    }
                    c19818112ZcOnAdEventWithRefer.LIZJ(id, "anchor_id");
                    c19818112ZcOnAdEventWithRefer.LIZJ(String.valueOf(aweme.authorUserId), "author_id");
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    c19818112ZcOnAdEventWithRefer.LIZJ(aid, "group_id");
                    if (poiId == null) {
                        poiId = "";
                    }
                    c19818112ZcOnAdEventWithRefer.LIZJ(poiId, "poi_id");
                    c19818112ZcOnAdEventWithRefer.LJIIIZ();
                    PoiStruct poiStruct2 = aweme.getPoiStruct();
                    if (poiStruct2 == null || (poiId2 = poiStruct2.poiId) == null || poiId2.length() == 0) {
                        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct2 = aweme.nearbyFeedDualAnchorInfo;
                        if (nearbyFeedDualAnchorInfoStruct2 != null) {
                            poiId2 = nearbyFeedDualAnchorInfoStruct2.getPoiId();
                        } else {
                            poiId2 = null;
                        }
                    }
                    C19818112Zc c19818112ZcOnAdEventWithRefer2 = AdLogService.LJI().onAdEventWithRefer("draw_ad", "realtime_click", awemeRawAdLIZIZ, "poi_point");
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    if (anchorInfo2 == null || (id2 = anchorInfo2.getId()) == null) {
                        id2 = "";
                    }
                    c19818112ZcOnAdEventWithRefer2.LIZJ(id2, "anchor_id");
                    c19818112ZcOnAdEventWithRefer2.LIZJ(String.valueOf(aweme.authorUserId), "author_id");
                    String aid2 = aweme.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    c19818112ZcOnAdEventWithRefer2.LIZJ(aid2, "group_id");
                    if (poiId2 != null) {
                        str = poiId2;
                    }
                    c19818112ZcOnAdEventWithRefer2.LIZJ(str, "poi_id");
                    c19818112ZcOnAdEventWithRefer2.LJIIIZ();
                }
            }
            try {
                objCreateFailure = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C997780bxl) aCListenerS36S0200000_23.l1).LJIIJ(), R.id.e5__res_0x7f0a257a).performClick());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2CoverAnchorPresenter$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_presenter_NearbyC2CoverAnchorPresenter$bind$$inlined$setDebounceClickListener$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                ((C997780bxl) aCListenerS36S0200000_23.l1).LJIIJ().performClick();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2CoverAnchorPresenter$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_presenter_NearbyC2CoverAnchorPresenter$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS36S0200000_23 r15, android.view.View r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS36S0200000_23.LIZ$0(Y.ACListenerS36S0200000_23, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS36S0200000_23(Object obj, C1018560cVH c1018560cVH, List<C2198708cg> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = c1018560cVH;
    }
}
