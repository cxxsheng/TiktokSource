package Y;

import X.C09J1;
import X.C0BZY;
import X.C0XNL;
import X.C1002310c54;
import X.C1621630sBy;
import X.C1665280tKN;
import X.C1680500tiv;
import X.C19818112Zc;
import X.C21400218iD;
import X.C21618619cL;
import X.C2249061Cth;
import X.C274780Aj3;
import X.C915730ZpQ;
import X.C916540Zqj;
import X.C929470aBa;
import X.C939320aRT;
import X.C941350aUk;
import X.C941360aUl;
import X.C946470ad0;
import X.C953280anz;
import X.C955030aqo;
import X.InterfaceC927160a7r;
import X.InterfaceC942150aW2;
import X.InterfaceC954850aqW;
import X.InterfaceC955060aqr;
import X.ViewOnAttachStateChangeListenerC941310aUg;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.user.ActionConfig;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.DressVisitorInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.profile.ui.component.ProfileDynamicOperateComponent;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileVisitorCountComponent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.EmojiDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.cmtmanager.qpresenter.CmtRightPresenter;
import com.ss.android.ugc.aweme.cmtmanager.ui.MoreSelectView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.DoubleCheckDialog;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.SearchMediumActor;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ad.NearbyRawAdData;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.videoQa.QuestionAnswerStickerController;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS48S0210000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class ACListenerS23S0300000_22 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onClick$0(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$0(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$1(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$1(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$10(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$10(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$11(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$11(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$12(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$12(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$13(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$13(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$2(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$2(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$3(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$3(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$4(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$4(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$5(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$5(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$6(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$6(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$7(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$7(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$8(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$8(aCListenerS23S0300000_22, view);
        }
    }

    public static final void onClick$9(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS23S0300000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0300000_22.class.getName());
            LIZ$9(aCListenerS23S0300000_22, view);
        }
    }

    public static void LIZ$0(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String str = ((ActionConfig) aCListenerS23S0300000_22.l0).actionName;
        String simpleName = null;
        if (str != null) {
            ((ProfileDynamicOperateComponent) aCListenerS23S0300000_22.l1).LIZ.LIZIZ().jb1(str, null);
        }
        ProfileDynamicOperateComponent profileDynamicOperateComponent = (ProfileDynamicOperateComponent) aCListenerS23S0300000_22.l1;
        IImageModel iImageModel = (IImageModel) aCListenerS23S0300000_22.l2;
        ActionConfig actionConfig = (ActionConfig) aCListenerS23S0300000_22.l0;
        boolean z = actionConfig.enable;
        profileDynamicOperateComponent.LJIILL(actionConfig.actionType, iImageModel, actionConfig.tips, z);
        long j = ((ActionConfig) aCListenerS23S0300000_22.l0).actionType;
        if (j == ActionConfig.TYPE_INVITE_ADVENTURE) {
            ((ProfileDynamicOperateComponent) aCListenerS23S0300000_22.l1).LIZ.LIZ().y.LJII();
        } else if (j == ActionConfig.TYPE_CHECK_ADVENTURE) {
            ((ProfileDynamicOperateComponent) aCListenerS23S0300000_22.l1).LIZ.LIZ().y.LJFF();
        } else if (j == ActionConfig.TYPE_LINK) {
            ((ProfileDynamicOperateComponent) aCListenerS23S0300000_22.l1).LIZ.LIZ().y.LJIILLIIL("click");
        } else if (j == ActionConfig.TYPE_GUEST_LINK_INVITE) {
            ((ProfileDynamicOperateComponent) aCListenerS23S0300000_22.l1).LIZ.LIZ().y.getClass();
        } else if (j == ActionConfig.TYPE_SECRET_CHAT) {
            ((ProfileDynamicOperateComponent) aCListenerS23S0300000_22.l1).LJIILLIIL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileDynamicOperateComponent$bindActionConfig2View$1$2", "com_bytedance_android_live_profile_ui_component_ProfileDynamicOperateComponent$bindActionConfig2View$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) throws JSONException {
        C19818112Zc c19818112ZcLIZ;
        IMiniAppService service;
        String simpleName = null;
        if (BdpApiUtils.isAppBrandSchema(((NearbyRawAdData) aCListenerS23S0300000_22.l0).getMpUrl()) && (service = MiniAppServiceProxy.inst().getService()) != null) {
            service.openMiniApp(((C929470aBa) aCListenerS23S0300000_22.l1).h, ((NearbyRawAdData) aCListenerS23S0300000_22.l0).getMpUrl(), (ExtraParams) null);
        }
        IAdLogService iAdLogService = (IAdLogService) aCListenerS23S0300000_22.l2;
        if (iAdLogService != null && (c19818112ZcLIZ = iAdLogService.LIZ("feed_ad", "click", String.valueOf(((NearbyRawAdData) aCListenerS23S0300000_22.l0).getCreativeId()), ((NearbyRawAdData) aCListenerS23S0300000_22.l0).getLogExtra(), null, null)) != null) {
            c19818112ZcLIZ.LIZLLL("umeng", "category");
            c19818112ZcLIZ.LJIIIZ();
        }
        JSONObject jSONObject = new JSONObject();
        String gameName = ((NearbyRawAdData) aCListenerS23S0300000_22.l0).getGameName();
        if (gameName == null) {
            gameName = "";
        }
        JSONObject jSONObjectPut = jSONObject.put("game_name", gameName);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        C1002310c54.LIZLLL("click_fresh_game", jSONObjectPut);
        ISendTrackService iSendTrackServiceLJIIIIZZ = C21400218iD.LJIIIIZZ();
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(((NearbyRawAdData) aCListenerS23S0300000_22.l0).getClickTrackUrlList());
        ((SendTrackServiceImpl) iSendTrackServiceLJIIIIZZ).LJ(urlModel, ((NearbyRawAdData) aCListenerS23S0300000_22.l0).getLogExtra(), ((NearbyRawAdData) aCListenerS23S0300000_22.l0).getCreativeId());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.vh.AdNearbyCardViewHolder$bindAdNearbyView$1$2", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_vh_AdNearbyCardViewHolder$bindAdNearbyView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String str;
        C1665280tKN c1665280tKN;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS23S0300000_22.l0)) {
            C1680500tiv c1680500tiv = (C1680500tiv) aCListenerS23S0300000_22.l1;
            QuestionAnswerStickerController questionAnswerStickerController = c1680500tiv.d;
            if (questionAnswerStickerController != null) {
                Context context = c1680500tiv.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aCListenerS23S0300000_22.l2;
                C1680500tiv c1680500tiv2 = (C1680500tiv) aCListenerS23S0300000_22.l1;
                InteractStickerParams interactStickerParams = c1680500tiv2.c;
                if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN.LIZ;
                } else {
                    str = null;
                }
                questionAnswerStickerController.LIZ(context, interactStickerStruct, interactStickerParams, str, c1680500tiv2.a, c1680500tiv2.f);
            }
            ((C1680500tiv) aCListenerS23S0300000_22.l1).LIZ("button");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.com4.ConsumeQaCommentStickerView$bindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_sticker_reply_comment_ConsumeQaCommentStickerView$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String simpleName;
        C915730ZpQ c915730ZpQ = (C915730ZpQ) aCListenerS23S0300000_22.l0;
        Bundle bundle = new Bundle();
        bundle.putLong("pre_entry_fast_emoji_id", ((EmojiDetail) aCListenerS23S0300000_22.l2).getId());
        c915730ZpQ.LIZJ(bundle, UGCMonitor.EVENT_COMMENT);
        int i = BottomGuideWidget.B;
        C916540Zqj.LIZJ(((C915730ZpQ) aCListenerS23S0300000_22.l0).getMAweme(), ((C915730ZpQ) aCListenerS23S0300000_22.l0).getMVhPreviewContext(), 2, (HashMap) aCListenerS23S0300000_22.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bottomguide.v.EmojiBottomGuideView$prepareGuideViewData$1$2", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_EmojiBottomGuideView$prepareGuideViewData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String simpleName;
        Set<Comment> set;
        CmtModel cmtModel = ((CmtRightPresenter) aCListenerS23S0300000_22.l0).h;
        if (cmtModel != null && (set = cmtModel.n) != null && set.isEmpty() && !((MoreSelectView) aCListenerS23S0300000_22.l1).a) {
            DmtToast.makeNeutralToast(((CmtRightPresenter) aCListenerS23S0300000_22.l0).getQContext().context(), R.string.__res_0x7f110a01, 1).show();
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((DoubleCheckDialog) aCListenerS23S0300000_22.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cmt.qp.CmtRightPresenter$onBind$3$2", "com_ss_android_ugc_aweme_cmtmanager_qpresenter_CmtRightPresenter$onBind$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String str;
        String simpleName;
        if (((SearchMediumActor) aCListenerS23S0300000_22.l0).LJI()) {
            str = "click_related_tag";
        } else if (((SearchMediumActor) aCListenerS23S0300000_22.l0).LJII()) {
            str = "click_related_person";
        } else {
            str = "";
        }
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        Context context = ((C946470ad0) aCListenerS23S0300000_22.l1).itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c2249061Cth.LJI((Activity) context, ((SearchMediumActor) aCListenerS23S0300000_22.l0).LJ());
        ((InterfaceC942150aW2) aCListenerS23S0300000_22.l2).onClick(str, ((SearchMediumActor) aCListenerS23S0300000_22.l0).LIZIZ());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchMediumActorItemViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchMediumActorItemViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS23S0300000_22.l0) && ((User) aCListenerS23S0300000_22.l1).isLive()) {
            C21618619cL c21618619cL = (C21618619cL) aCListenerS23S0300000_22.l2;
            CoCreateActionPresenter coCreateActionPresenter = c21618619cL.a;
            User user = (User) aCListenerS23S0300000_22.l1;
            final ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(c21618619cL, 668);
            coCreateActionPresenter.getClass();
            Intrinsics.checkNotNullParameter(user, "user");
            FragmentActivity context = coCreateActionPresenter.LIZ;
            Aweme aweme = coCreateActionPresenter.LIZIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Aweme awemeM838clone = aweme.m838clone();
            Intrinsics.checkNotNullExpressionValue(awemeM838clone, "clone(...)");
            awemeM838clone.setAuthor(user);
            LiveOuterService.LLLLLLIL().LJJLJLI(context, new InterfaceC927160a7r() { // from class: X.0aAu
                public final /* synthetic */ String LIZ = "co_publish_panel";

                @Override // X.InterfaceC927160a7r
                public final JSONObject LJJIIZ() {
                    return null;
                }

                @Override // X.InterfaceC927160a7r
                public final void LJJIJ() {
                }

                @Override // X.InterfaceC927160a7r
                public final void LJJIJIIJI(Bundle bundle) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                }

                @Override // X.InterfaceC927160a7r
                public final String getTrackerData() {
                    return "";
                }

                @Override // X.InterfaceC927160a7r
                public final void LJJIIJ() {
                    aLambdaS853S0100000_22.invoke();
                }

                @Override // X.InterfaceC927160a7r
                public final C144W LJJIIZI() {
                    return new C144W();
                }

                @Override // X.InterfaceC927160a7r
                public final void LJJIIJZLJL(Bundle bundle) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("co_publish_enter_method", this.LIZ);
                    bundle.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
                }
            }, awemeM838clone, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_cocreate_panel_BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String simpleName;
        HotSearchItem hotSearchItem = ((C939320aRT) aCListenerS23S0300000_22.l0).b;
        if (hotSearchItem != null) {
            View view2 = (View) aCListenerS23S0300000_22.l1;
            final HotSpotMainViewModel hotSpotMainViewModel = (HotSpotMainViewModel) aCListenerS23S0300000_22.l2;
            CleanModeService.INSTANCE.toggleCleanMode(ObjectExtKt.tryAsFragmentActivity(view2.getContext()), "trending_page", new CleanModeCommand(false, "feed_player_mode"));
            String word = hotSearchItem.getWord();
            Intrinsics.checkNotNullExpressionValue(word, "getWord(...)");
            HotSpotMainViewModel.ml1(hotSpotMainViewModel, word, hotSearchItem, "", true, false, 16);
            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0aRS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    hotSpotMainViewModel.k.setValue(Boolean.TRUE);
                }
            }, 100L);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.channeldialog.v.HotSpotBottomRecommendWordViewHolder$1", "com_ss_android_ugc_aweme_hotspot_channeldialog_view_HotSpotBottomRecommendWordViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        EntItemStruct blockItem;
        int i;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS23S0300000_22.l0)) {
            ((AbsLVTLiveBannerViewHolder) aCListenerS23S0300000_22.l1).m2();
            C09J1 c09j1 = ((AbsLVTLiveBannerViewHolder) aCListenerS23S0300000_22.l1).p;
            if (c09j1 != null) {
                blockItem = c09j1.getBlockItem();
            } else {
                blockItem = null;
            }
            int currentPosition = ((AbsLVTLiveBannerViewHolder) aCListenerS23S0300000_22.l1).getCurrentPosition();
            int bannerItemSize = ((C09J1) ((BannerData) aCListenerS23S0300000_22.l2)).getBannerItemSize();
            if (bannerItemSize == 0) {
                i = 0;
            } else {
                i = (currentPosition + bannerItemSize) % bannerItemSize;
            }
            C941360aUl.LIZLLL(blockItem, i, ((AbsLVTLiveBannerViewHolder) aCListenerS23S0300000_22.l1).n);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.ban.AbsLVTLiveBannerViewHolder$onBind$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_lvtheater_banner_AbsLVTLiveBannerViewHolder$onBind$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        Long userId;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS23S0300000_22.l0)) {
            ViewOnAttachStateChangeListenerC941310aUg viewOnAttachStateChangeListenerC941310aUg = (ViewOnAttachStateChangeListenerC941310aUg) aCListenerS23S0300000_22.l1;
            C941360aUl.LIZLLL(viewOnAttachStateChangeListenerC941310aUg.f2738m, viewOnAttachStateChangeListenerC941310aUg.getAdapterPosition(), ((ViewOnAttachStateChangeListenerC941310aUg) aCListenerS23S0300000_22.l1).a);
            int iLIZ = C941350aUk.LIZ((EntItemStruct) aCListenerS23S0300000_22.l2);
            int i = iLIZ / 10;
            if (i == 1) {
                ((ViewOnAttachStateChangeListenerC941310aUg) aCListenerS23S0300000_22.l1).h2((EntItemStruct) aCListenerS23S0300000_22.l2);
            } else if (iLIZ == 31) {
                ((ViewOnAttachStateChangeListenerC941310aUg) aCListenerS23S0300000_22.l1).i2((EntItemStruct) aCListenerS23S0300000_22.l2);
            } else if (i == 5) {
                Context context = ((ViewOnAttachStateChangeListenerC941310aUg) aCListenerS23S0300000_22.l1).getContext();
                EntWebcastInfo webcastSpInfo = ((EntItemStruct) aCListenerS23S0300000_22.l2).getWebcastSpInfo();
                if (webcastSpInfo != null) {
                    userId = webcastSpInfo.getUserId();
                } else {
                    userId = null;
                }
                String userId2 = String.valueOf(userId);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(userId2, "userId");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
                smartRouteBuildRoute.withParam("enter_from", "");
                smartRouteBuildRoute.withParam("enter_method", "");
                smartRouteBuildRoute.withParam("uid", userId2);
                smartRouteBuildRoute.open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.liv229.LVTLiveZoneItemViewHolder$bindItemViewClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_lvtheater_livezone_LVTLiveZoneItemViewHolder$bindItemViewClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String str;
        String userSuitId;
        String str2;
        String userSuitId2;
        String simpleName = null;
        ((ProfileVisitorCountComponent) aCListenerS23S0300000_22.l0).LIZIZ.jb1("visitor_entrance", null);
        ProfileVisitorCountComponent profileVisitorCountComponent = (ProfileVisitorCountComponent) aCListenerS23S0300000_22.l0;
        if (profileVisitorCountComponent.LJIIIZ != null) {
            HashMap map = (HashMap) aCListenerS23S0300000_22.l1;
            NewProfileUser newProfileUser = (NewProfileUser) aCListenerS23S0300000_22.l2;
            profileVisitorCountComponent.LIZIZ.sendLog("livesdk_profile_card_visitor_entrance_click", map, new Object[0]);
            Context context = profileVisitorCountComponent.LJIIIZ;
            if (context != null) {
                DressVisitorInfo dressVisitorInfo = newProfileUser.dressVisitorInfo;
                String str3 = "";
                if (dressVisitorInfo == null || (str = dressVisitorInfo.jumpSchema) == null) {
                    str = "";
                }
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("url");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
                DressSuitInfo dressSuitInfo = newProfileUser.getDressSuitInfo();
                if (dressSuitInfo != null && (userSuitId2 = dressSuitInfo.getUserSuitId()) != null && userSuitId2.length() != 0) {
                    DressSuitInfo dressSuitInfo2 = newProfileUser.getDressSuitInfo();
                    if (dressSuitInfo2 != null) {
                        userSuitId = dressSuitInfo2.getUserSuitId();
                    } else {
                        userSuitId = null;
                    }
                    Intrinsics.checkNotNull(userSuitId);
                } else {
                    userSuitId = "none";
                }
                builderBuildUpon.appendQueryParameter("package_id", userSuitId);
                UserProfileEvent userProfileEventIc = profileVisitorCountComponent.LIZIZ.ic();
                if (userProfileEventIc != null && (str2 = userProfileEventIc.mClickUserPosition) != null) {
                    str3 = str2;
                }
                builderBuildUpon.appendQueryParameter("click_user_position", str3);
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = UriUtils.removeQueryParameter(uri, "url").buildUpon().appendQueryParameter("url", string).build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, string2);
            }
            if (!C953280anz.LIZ.getValue().booleanValue()) {
                profileVisitorCountComponent.LIZIZ.dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.ProfileVisitorCountComponent$bindUserData$3", "com_bytedance_android_live_profile_ui_component_descriptioncomponent_ProfileVisitorCountComponent$bindUserData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        Long userId;
        boolean zIsAppointment;
        boolean z;
        String str;
        Long userId2;
        Long appointmentId;
        String str2;
        long jLongValue;
        Disposable disposableSubscribe;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Long appointmentId2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS23S0300000_22.l0)) {
            ViewOnAttachStateChangeListenerC941310aUg viewOnAttachStateChangeListenerC941310aUg = (ViewOnAttachStateChangeListenerC941310aUg) aCListenerS23S0300000_22.l1;
            EntItemStruct entItemStruct = (EntItemStruct) aCListenerS23S0300000_22.l2;
            viewOnAttachStateChangeListenerC941310aUg.getClass();
            C941360aUl.LIZLLL(viewOnAttachStateChangeListenerC941310aUg.f2738m, viewOnAttachStateChangeListenerC941310aUg.getAdapterPosition(), viewOnAttachStateChangeListenerC941310aUg.a);
            int iLIZ = C941350aUk.LIZ(entItemStruct);
            int i = iLIZ / 10;
            if (i == 1) {
                viewOnAttachStateChangeListenerC941310aUg.h2(entItemStruct);
            } else if (iLIZ != 31 && iLIZ != 41) {
                if (i == 5) {
                    HashMap map = new HashMap();
                    map.put("enter_from_merge", "lvideo_page");
                    map.put("enter_method", "living_zone");
                    EntWebcastInfo webcastSpInfo = entItemStruct.getWebcastSpInfo();
                    if (webcastSpInfo != null) {
                        userId = webcastSpInfo.getUserId();
                    } else {
                        userId = null;
                    }
                    map.put("user_id", String.valueOf(userId));
                    EntWebcastInfo webcastSpInfo2 = entItemStruct.getWebcastSpInfo();
                    if (webcastSpInfo2 != null) {
                        zIsAppointment = webcastSpInfo2.isAppointment();
                    } else {
                        zIsAppointment = false;
                    }
                    EntWebcastInfo webcastSpInfo3 = entItemStruct.getWebcastSpInfo();
                    if (webcastSpInfo3 != null && webcastSpInfo3.isAppointment()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str3 = "booking";
                    if (z) {
                        str = "booking";
                    } else {
                        str = "not_booking";
                    }
                    if (zIsAppointment) {
                        str3 = "cancel";
                    }
                    HashMap map2 = new HashMap();
                    map2.put("enter_from_merge", "lvideo_page");
                    map2.put("enter_method", "living_zone");
                    EntWebcastInfo webcastSpInfo4 = entItemStruct.getWebcastSpInfo();
                    if (webcastSpInfo4 != null) {
                        userId2 = webcastSpInfo4.getUserId();
                    } else {
                        userId2 = null;
                    }
                    map2.put("anchor_id", String.valueOf(userId2));
                    map2.put("booking_status", str);
                    EntWebcastInfo webcastSpInfo5 = entItemStruct.getWebcastSpInfo();
                    if (webcastSpInfo5 != null) {
                        appointmentId = webcastSpInfo5.getAppointmentId();
                    } else {
                        appointmentId = null;
                    }
                    map2.put("appointment_id", String.valueOf(appointmentId));
                    EntWebcastInfo webcastSpInfo6 = entItemStruct.getWebcastSpInfo();
                    if (webcastSpInfo6 != null && webcastSpInfo6.isVs()) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    map2.put("is_vs", str2);
                    map2.put("click_type", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_click", map2, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobAnnounceCardClick", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    Context context = viewOnAttachStateChangeListenerC941310aUg.getContext();
                    EntWebcastInfo webcastSpInfo7 = entItemStruct.getWebcastSpInfo();
                    if (webcastSpInfo7 != null && (appointmentId2 = webcastSpInfo7.getAppointmentId()) != null) {
                        jLongValue = appointmentId2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Observable observableLJ = LiveDistributeCardActionHandler.LJ(jLongValue, context, map, zIsAppointment);
                    if (observableLJ != null && (observableSubscribeOn = observableLJ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                        disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS48S0210000_22(entItemStruct, zIsAppointment, viewOnAttachStateChangeListenerC941310aUg, 10), ReportExperiment.MASK_REPORT), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(viewOnAttachStateChangeListenerC941310aUg, entItemStruct, 116), ReportExperiment.MASK_REPORT));
                    } else {
                        disposableSubscribe = null;
                    }
                    viewOnAttachStateChangeListenerC941310aUg.k = disposableSubscribe;
                }
            } else {
                viewOnAttachStateChangeListenerC941310aUg.i2(entItemStruct);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.liv229.LVTLiveZoneItemViewHolder$updateActionView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_lvtheater_livezone_LVTLiveZoneItemViewHolder$updateActionView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        String userSuitId;
        String clickUserPosition;
        String str;
        String enterFromMerge;
        ProfileCustomSkin profileCustomSkin;
        String simpleName = null;
        ((C955030aqo) aCListenerS23S0300000_22.l0).LIZIZ.jb1("get_same_dress_button", null);
        String str2 = ((ProfileCustomSkin.SuitShopEnterButton) aCListenerS23S0300000_22.l1).schema;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(((View) aCListenerS23S0300000_22.l2).getContext(), str2);
            C955030aqo c955030aqo = (C955030aqo) aCListenerS23S0300000_22.l0;
            InterfaceC954850aqW interfaceC954850aqW = c955030aqo.LIZIZ;
            Pair[] pairArr = new Pair[5];
            DressSuitInfo dressSuitInfo = interfaceC954850aqW.I().getDressSuitInfo();
            String str3 = "";
            if (dressSuitInfo == null || (userSuitId = dressSuitInfo.getUserSuitId()) == null) {
                userSuitId = "";
            }
            pairArr[0] = TuplesKt.to("package_id", userSuitId);
            pairArr[1] = TuplesKt.to("show_from", "profile_card");
            UserProfileEvent userProfileEventIc = c955030aqo.LIZIZ.ic();
            if (userProfileEventIc == null || (clickUserPosition = userProfileEventIc.getClickUserPosition()) == null) {
                clickUserPosition = "";
            }
            pairArr[2] = TuplesKt.to("request_page", clickUserPosition);
            ProfileSkin profileSkin = c955030aqo.LIZIZ.I().mProfileSkin;
            if (profileSkin == null || (profileCustomSkin = profileSkin.skin) == null || (str = profileCustomSkin.dressId) == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("wear_id", str);
            InterfaceC955060aqr iLiveOntologyInfoManager = C0BZY.LIZJ().getILiveOntologyInfoManager();
            if (iLiveOntologyInfoManager != null && (enterFromMerge = iLiveOntologyInfoManager.getEnterFromMerge()) != null) {
                str3 = enterFromMerge;
            }
            pairArr[4] = TuplesKt.to("drawer_page", str3);
            interfaceC954850aqW.sendLog("livesdk_package_center_get_same_click", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, IRoom.class);
            if (!C953280anz.LIZ.getValue().booleanValue()) {
                ((C955030aqo) aCListenerS23S0300000_22.l0).LIZIZ.dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.ProfileDressPreviewDefaultComponent$bindUserData$3", "com_bytedance_android_live_profile_ui_component_descriptioncomponent_ProfileDressPreviewDefaultComponent$bindUserData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS23S0300000_22 aCListenerS23S0300000_22, View view) {
        boolean zAreEqual;
        String str;
        String anchorIdStr;
        String str2;
        Boolean bool;
        Map<Long, Appointment.LiveFragments> map;
        Map<Long, Appointment.LiveFragments> map2;
        Appointment appointment;
        Map<Long, Appointment.LiveFragments> map3;
        LiveEndRecommendWidget liveEndRecommendWidget;
        IAppointmentService iAppointmentService;
        Appointment appointment2 = (Appointment) aCListenerS23S0300000_22.l0;
        if (appointment2 != null) {
            zAreEqual = Intrinsics.areEqual(appointment2.isLiving, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String simpleName = null;
        if (zAreEqual) {
            IAppointmentService iAppointmentService2 = ((LiveEndRecommendWidget) aCListenerS23S0300000_22.l1).s;
            if (iAppointmentService2 != null) {
                simpleName = null;
                iAppointmentService2.openLive(Long.valueOf(((Appointment) aCListenerS23S0300000_22.l0).roomId), null, 1, null, (Appointment) aCListenerS23S0300000_22.l0, ((LiveEndRecommendWidget) aCListenerS23S0300000_22.l1).context, "live_end_page");
            }
        } else {
            Appointment appointment3 = (Appointment) aCListenerS23S0300000_22.l0;
            if (appointment3 != null && (map = appointment3.liveExtractsMap) != null && !map.isEmpty()) {
                Appointment appointment4 = (Appointment) aCListenerS23S0300000_22.l0;
                if (appointment4 != null && (map2 = appointment4.liveExtractsMap) != null && !map2.isEmpty() && (appointment = (Appointment) aCListenerS23S0300000_22.l0) != null && (map3 = appointment.liveExtractsMap) != null && (iAppointmentService = (liveEndRecommendWidget = (LiveEndRecommendWidget) aCListenerS23S0300000_22.l1).s) != null) {
                    iAppointmentService.openVideo(map3, liveEndRecommendWidget.context, null, "live_end_page", appointment);
                }
            } else if (view != null && view.getId() == R.id.u16) {
                LiveEndRecommendWidget liveEndRecommendWidget2 = (LiveEndRecommendWidget) aCListenerS23S0300000_22.l1;
                IAppointmentService iAppointmentService3 = liveEndRecommendWidget2.s;
                if (iAppointmentService3 != null) {
                    Appointment appointment5 = (Appointment) aCListenerS23S0300000_22.l0;
                    if (appointment5 != null) {
                        bool = appointment5.isReserved;
                    } else {
                        bool = null;
                    }
                    iAppointmentService3.reserve(bool, liveEndRecommendWidget2.context, 1, (TextView) aCListenerS23S0300000_22.l2, null, (Appointment) aCListenerS23S0300000_22.l0, "live_end_page", ((LiveEndRecommendWidget) aCListenerS23S0300000_22.l1).f6266t);
                }
            } else {
                Appointment appointment6 = (Appointment) aCListenerS23S0300000_22.l0;
                if (appointment6 != null) {
                    str = appointment6.programJumpUrl;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    Appointment appointment7 = (Appointment) aCListenerS23S0300000_22.l0;
                    if (appointment7 != null && (str2 = appointment7.programJumpUrl) != null) {
                        LiveEndRecommendWidget liveEndRecommendWidget3 = (LiveEndRecommendWidget) aCListenerS23S0300000_22.l1;
                        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
                        Context contextLJI = C1621630sBy.LJI();
                        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                        iBaseBrowserService.buildFullScreenWebPage(contextLJI, str2).jump();
                        IAppointmentService iAppointmentService4 = liveEndRecommendWidget3.s;
                        if (iAppointmentService4 != null) {
                            iAppointmentService4.logClickReserve("others", null, "live_end_page", Long.valueOf(appointment7.appointmentId), "H5");
                        }
                    }
                } else {
                    Appointment appointment8 = (Appointment) aCListenerS23S0300000_22.l0;
                    if (appointment8 != null && (anchorIdStr = appointment8.getAnchorIdStr()) != null) {
                        Appointment appointment9 = (Appointment) aCListenerS23S0300000_22.l0;
                        LiveEndRecommendWidget liveEndRecommendWidget4 = (LiveEndRecommendWidget) aCListenerS23S0300000_22.l1;
                        HashMap map4 = new HashMap(1);
                        String str3 = appointment9.secAnchorId;
                        if (str3 == null) {
                            str3 = "";
                        }
                        map4.put("sec_user_id", str3);
                        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).showUserProfileExt(liveEndRecommendWidget4.context, anchorIdStr, null, map4);
                        IAppointmentService iAppointmentService5 = liveEndRecommendWidget4.s;
                        if (iAppointmentService5 != null) {
                            iAppointmentService5.logClickReserve("others", null, "live_end_page", Long.valueOf(appointment9.appointmentId), "personal_page");
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0300000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LiveEndRecommendWidget$initClickListener$1", "com_bytedance_android_livesdk_chatroom_end_LiveEndRecommendWidget$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS23S0300000_22(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
