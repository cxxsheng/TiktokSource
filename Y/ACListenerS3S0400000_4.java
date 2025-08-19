package Y;

import X.AbstractC2228708hW;
import X.AbstractC2309008uT;
import X.C05UZ;
import X.C086A;
import X.C08MK;
import X.C095Q;
import X.C09BI;
import X.C09CE;
import X.C09HE;
import X.C09HG;
import X.C09HI;
import X.C09J1;
import X.C09J2;
import X.C09J7;
import X.C0X8P;
import X.C0XAI;
import X.C0XNL;
import X.C1230190i0c;
import X.C1316760kGF;
import X.C1690980tzp;
import X.C1693090u3E;
import X.C1697090u9g;
import X.C16EO;
import X.C1972707hK;
import X.C1985107jK;
import X.C21629419e5;
import X.C2250208kz;
import X.C2301708tI;
import X.C2308808uR;
import X.C2308908uS;
import X.C2338608zF;
import X.C23669099c;
import X.C23672099f;
import X.C2379609Dz;
import X.InterfaceC2232808iB;
import X.InterfaceC2238708j8;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchNewGridPhotosPresenter;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.SearchPhotoAlbumOptHelper;
import com.ss.android.ugc.aweme.exp.SearchLVContainerExp;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXVerticalViewPresenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalViewPresenter;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuPostGuideHelper;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantSuggestMsgLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantSuggestMsgUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.TheaterScene;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ACListenerS3S0400000_4 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
        }
    }

    public static final void onClick$0(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$0(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$1(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$10(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$10(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$11(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$11(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$12(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$12(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$13(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$13(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$14(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$14(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$15(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$15(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$2(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$3(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$4(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$4(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$5(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$5(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$6(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$6(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$7(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$7(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$8(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$8(aCListenerS3S0400000_4, view);
        }
    }

    public static final void onClick$9(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS3S0400000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0400000_4.class.getName());
            LIZ$9(aCListenerS3S0400000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) throws JSONException {
        String simpleName;
        SearchNewGridPhotosPresenter searchNewGridPhotosPresenter = (SearchNewGridPhotosPresenter) aCListenerS3S0400000_4.l0;
        SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = searchNewGridPhotosPresenter.j;
        View view2 = searchNewGridPhotosPresenter.getView();
        View view3 = ((SearchNewGridPhotosPresenter) aCListenerS3S0400000_4.l0).getView();
        Aweme aweme = (Aweme) aCListenerS3S0400000_4.l1;
        Context context = ((View) aCListenerS3S0400000_4.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SearchPhotoAlbumOptHelper.LIZJ(searchPhotoAlbumOptHelper, view2, view3, aweme, context, ((SearchCardParams) aCListenerS3S0400000_4.l3).LIZJ(), 0, null, null, null, null, 1984);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pho27.SearchNewGridPhotosPresenter$bindView$1$1", "com_ss_android_ugc_aweme_base_module_photoalbum_SearchNewGridPhotosPresenter$bindView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            Context context = ((DuxTextView) aCListenerS3S0400000_4.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1316760kGF c1316760kGF = (C1316760kGF) aCListenerS3S0400000_4.l2;
            C1985107jK.LIZ(context, c1316760kGF.LJII.LIZIZ, new ALambdaS279S0300000_4(c1316760kGF, (DuxTextView) aCListenerS3S0400000_4.l1, (BaseUserMaskLayout) aCListenerS3S0400000_4.l3, 3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.mas.us.BaseUserMaskLayout$initOperateView$lambda$5$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_mask_user_BaseUserMaskLayout$initOperateView$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        ((C09BI) aCListenerS3S0400000_4.l0).LIZJ(!((C23669099c) aCListenerS3S0400000_4.l1).b, true, true);
        ((C23669099c) aCListenerS3S0400000_4.l1).b = ((C09BI) aCListenerS3S0400000_4.l0).LIZ();
        ((AbstractC2228708hW) aCListenerS3S0400000_4.l2).LIZ(((C23669099c) aCListenerS3S0400000_4.l1).b);
        LandscapeFeedItem landscapeFeedItem = ((C23669099c) aCListenerS3S0400000_4.l1).a;
        String simpleName = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        C09CE.LJJII(landscapeFeedItem.getAweme(), ((LandscapeActivityVM) aCListenerS3S0400000_4.l3).g1, ((C09BI) aCListenerS3S0400000_4.l0).LIZIZ(), ((C23669099c) aCListenerS3S0400000_4.l1).b);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.LandscapeAutoRotatePresenter$onBind$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_LandscapeAutoRotatePresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String eventType;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            C086A c086a = (C086A) aCListenerS3S0400000_4.l1;
            Intrinsics.checkNotNull((Aweme) aCListenerS3S0400000_4.l2);
            Aweme aweme = (Aweme) aCListenerS3S0400000_4.l2;
            VideoItemParams videoItemParams = (VideoItemParams) aCListenerS3S0400000_4.l3;
            c086a.getClass();
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            String eventType2 = videoItemParams.getEventType();
            if (eventType2 == null) {
                eventType2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            String authorUid = aweme.getAuthorUid();
            if (authorUid != null) {
                str = authorUid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2379609Dz.LJFF(aweme));
            C1697090u9g.LJIILJJIL(eventType, "click_landscape_mode_entrance", eventMapBuilderNewBuilder.builder(), aweme, null);
            ALog.i("lv_feed_share_tag", "enter landscape.");
            InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = ((VideoItemParams) aCListenerS3S0400000_4.l3).mOnInternalEventListener;
            if (interfaceC2238708j8 != null) {
                interfaceC2238708j8.onInternalEvent(new C08MK());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.pre.LongVideoFeedLandscapePresenter$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideo_presenter_LongVideoFeedLandscapePresenter$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0) && !((FeedBottomDescPresenter) aCListenerS3S0400000_4.l1).V(((VideoItemParams) aCListenerS3S0400000_4.l2).getAweme(), "click_btn", true)) {
            View view2 = ((FeedBottomDescPresenter) aCListenerS3S0400000_4.l1).b;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ScrollMentionTextView scrollMentionTextView = (ScrollMentionTextView) aCListenerS3S0400000_4.l3;
            if (scrollMentionTextView != null) {
                scrollMentionTextView.setSingleLine(false);
            }
            FeedBottomDescPresenter feedBottomDescPresenter = (FeedBottomDescPresenter) aCListenerS3S0400000_4.l1;
            VideoItemParams videoItemParams = (VideoItemParams) aCListenerS3S0400000_4.l2;
            feedBottomDescPresenter.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(C1690980tzp.LIZ(QPresenterKt.getActivity(feedBottomDescPresenter), videoItemParams.getAweme(), videoItemParams.getEventType()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "mobOpenButtonClick", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", "0");
            Iterator<C2250208kz> it = ((FeedBottomDescPresenter) aCListenerS3S0400000_4.l1).d.iterator();
            while (it.hasNext()) {
                C2250208kz next = it.next();
                if (!next.LIZJ) {
                    int i = next.LIZIZ;
                    FeedBottomDescPresenter feedBottomDescPresenter2 = (FeedBottomDescPresenter) aCListenerS3S0400000_4.l1;
                    if (i < feedBottomDescPresenter2.c) {
                        feedBottomDescPresenter2.T(feedBottomDescPresenter2.videoItemParams.getAweme(), next.LIZ);
                        next.LIZJ = true;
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
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.f.mod1.pre.FeedBottomDescPresenter$onBindSafe$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideoplus_feed_modules_presenter_FeedBottomDescPresenter$onBindSafe$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            CommentJumpUtils.LIZ("hotspot_discussion", CommentListScene.HOT_SPOT, (Comment) aCListenerS3S0400000_4.l1, "", false, (Aweme) aCListenerS3S0400000_4.l2, "", "", null, (HashMap) aCListenerS3S0400000_4.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.TimeIpComponent$render$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_TimeIpComponent$render$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            CommentJumpUtils.LIZ("hotspot_discussion", CommentListScene.HOT_SPOT, (Comment) aCListenerS3S0400000_4.l1, "", false, (Aweme) aCListenerS3S0400000_4.l2, "", "", null, (HashMap) aCListenerS3S0400000_4.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.TimeIpComponent$render$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_TimeIpComponent$render$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            CommentJumpUtils.LIZ("hotspot_discussion", CommentListScene.HOT_SPOT, (Comment) aCListenerS3S0400000_4.l1, "", false, (Aweme) aCListenerS3S0400000_4.l2, "", "", null, (HashMap) aCListenerS3S0400000_4.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.TimeIpComponent$render$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_TimeIpComponent$render$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        User author;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS3S0400000_4.l0, 800L)) {
            C1230190i0c c1230190i0c = (C1230190i0c) aCListenerS3S0400000_4.l1;
            Context context = (Context) aCListenerS3S0400000_4.l2;
            C2Scene scene = C2Scene.NONE;
            Aweme aweme = (Aweme) aCListenerS3S0400000_4.l3;
            c1230190i0c.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                C2308908uS c2308908uSLIZ = C2308808uR.LIZ(context, author.getUid());
                String secUid = author.getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                c2308908uSLIZ.LIZLLL(secUid);
                c2308908uSLIZ.LIZIZ(scene.getValue(), "enter_from");
                c2308908uSLIZ.LIZIZ(aweme.getRequestId(), "enter_from_request_id");
                c2308908uSLIZ.LIZIZ(aweme.getAid(), "id");
                c2308908uSLIZ.LIZIZ(Integer.valueOf(aweme.getAwemeType()), "extra_aweme_type");
                AbstractC2309008uT.LIZ(c2308908uSLIZ, null, 3);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.pre.UserInfoClickPresenter$onBindData$$inlined$setDebounceClickListener$default$1", "com_ss_android_ugc_aweme_hubble_feed_presenter_UserInfoClickPresenter$onBindData$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$8(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            ((SmartAssistantSuggestMsgLogic) ((SmartAssistantSuggestMsgUI) aCListenerS3S0400000_4.l1).getLogic()).onClickSuggestMsg((SuggestMsg) aCListenerS3S0400000_4.l2, (Long) aCListenerS3S0400000_4.l3);
            ((SmartAssistantSuggestMsgLogic) ((SmartAssistantSuggestMsgUI) aCListenerS3S0400000_4.l1).getLogic()).reportItemClick((SuggestMsg) aCListenerS3S0400000_4.l2, (Long) aCListenerS3S0400000_4.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.sma24.SmartAssistantSuggestMsgUI$bindItem$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_smartassistant_SmartAssistantSuggestMsgUI$bindItem$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$9(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            ((SmartAssistantSuggestMsgLogic) ((SmartAssistantSuggestMsgUI) aCListenerS3S0400000_4.l1).getLogic()).onClickSuggestMsg((SuggestMsg) aCListenerS3S0400000_4.l2, (Long) aCListenerS3S0400000_4.l3);
            ((SmartAssistantSuggestMsgLogic) ((SmartAssistantSuggestMsgUI) aCListenerS3S0400000_4.l1).getLogic()).reportItemClick((SuggestMsg) aCListenerS3S0400000_4.l2, (Long) aCListenerS3S0400000_4.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.sma24.SmartAssistantSuggestMsgUI$bindItem$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_smartassistant_SmartAssistantSuggestMsgUI$bindItem$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        int i;
        Aweme aweme;
        String str;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            boolean z = !((IKeepBgPlayService) aCListenerS3S0400000_4.l1).LIZJ();
            ((IKeepBgPlayService) aCListenerS3S0400000_4.l1).LIZ(z);
            Context context = ((C23672099f) aCListenerS3S0400000_4.l2).getQContext().context();
            if (BgAudioPlayOptConfig.LIZIZ()) {
                if (z) {
                    i = R.string.__res_0x7f11553d;
                } else {
                    i = R.string.__res_0x7f11553c;
                }
            } else if (z) {
                i = R.string.__res_0x7f11553f;
            } else {
                i = R.string.__res_0x7f11553e;
            }
            DuxToast.showText(context, i);
            C23672099f c23672099f = (C23672099f) aCListenerS3S0400000_4.l2;
            c23672099f.getClass();
            LandscapeFeedItem landscapeFeedItem = c23672099f.b;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            EventMapBuilder eventMapBuilderLIZ = C2301708tI.LIZ(aweme, 1, ((LandscapeActivityVM) c23672099f.getQContext().vmOfActivity(LandscapeActivityVM.class)).g1, "more_set", "landscape");
            if (z) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderLIZ.appendParam("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_entrance_click", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.BackgroundPlayPresenter", "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.BackgroundPlayPresenter", "mobKeepBGPlaySwitchChange", "(Z)V", "0");
            C23672099f c23672099f2 = (C23672099f) aCListenerS3S0400000_4.l2;
            AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) aCListenerS3S0400000_4.l3;
            c23672099f2.getClass();
            abstractC2228708hW.LIZ(z);
            if (!BgAudioPlayOptConfig.LIZIZ()) {
                try {
                    ((C05UZ) ViewModelProviders.of(((C23672099f) aCListenerS3S0400000_4.l2).a).get(C05UZ.class)).d.setValue(Boolean.TRUE);
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.BackgroundPlayPresenter$onBind$$inlined$debounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_BackgroundPlayPresenter$onBind$$inlined$debounceClickListener$1__onClick$___twin___", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    ALog.e("BackgroundPlayPresenter", "close panel error");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.BackgroundPlayPresenter$onBind$$inlined$debounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_BackgroundPlayPresenter$onBind$$inlined$debounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$14(Y.ACListenerS3S0400000_4 r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS3S0400000_4.LIZ$14(Y.ACListenerS3S0400000_4, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.ss.android.ugc.aweme.lvideo.EntItemStruct] */
    public static void LIZ$15(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        String schema;
        String strLIZLLL;
        String aid;
        String strLIZIZ;
        String str;
        String strLJ;
        int i;
        AlbumInfoStruct albumInfoStruct;
        boolean zBooleanValue;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str2;
        AlbumInfoStruct albumInfoStruct2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0)) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS3S0400000_4.l1;
            Intrinsics.checkNotNull((BannerData) aCListenerS3S0400000_4.l2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.lvideo.theater.api.model.ILVTBannerDataV2");
            objectRef.element = ((C09J1) ((BannerData) aCListenerS3S0400000_4.l2)).getBlockItem();
            EntItemBaseInfo baseInfo = ((EntItemStruct) ((Ref.ObjectRef) aCListenerS3S0400000_4.l1).element).getBaseInfo();
            if (baseInfo != null && (schema = baseInfo.getSchema()) != null && (strLIZLLL = C09HG.LIZLLL(schema, "banner_click")) != null) {
                Aweme aweme = ((EntItemStruct) ((Ref.ObjectRef) aCListenerS3S0400000_4.l1).element).getAweme();
                String str3 = "";
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                String strLIZ = C09HG.LIZ(strLIZLLL, aid);
                if (strLIZ != null && (strLIZIZ = C09HG.LIZIZ(strLIZ, ((C09J2) aCListenerS3S0400000_4.l3).j.q.getValue())) != null) {
                    LVideoBriefStruct lVideoBriefStruct = ((EntItemStruct) ((Ref.ObjectRef) aCListenerS3S0400000_4.l1).element).getLVideoBriefStruct();
                    if (lVideoBriefStruct == null || (albumInfoStruct2 = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct2.albumId) == null) {
                        str = "";
                    }
                    String strLIZJ = C09HG.LIZJ(strLIZIZ, str);
                    if (strLIZJ != null) {
                        LVideoBriefStruct lVideoBriefStruct2 = ((EntItemStruct) ((Ref.ObjectRef) aCListenerS3S0400000_4.l1).element).getLVideoBriefStruct();
                        if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null && (str2 = episodeInfoStructNew.episodeId) != null) {
                            str3 = str2;
                        }
                        String strLJFF = C09HG.LJFF(strLIZJ, str3);
                        if (strLJFF != null && (strLJ = C09HG.LJ(TheaterScene.TheaterBanner.getValue(), strLJFF)) != null) {
                            if (!SearchLVContainerExp.LIZ()) {
                                strLJ = C09HG.LJI(strLJ);
                            }
                            int i2 = C09J2.f1322m;
                            String strLIZ2 = C09J7.LIZ(strLJ, (EntItemStruct) ((Ref.ObjectRef) aCListenerS3S0400000_4.l1).element);
                            C09HI c09hi = ((C09J2) aCListenerS3S0400000_4.l3).i;
                            TrackUtils.Module module = TrackUtils.Module.Banner;
                            c09hi.el1(module);
                            ((C09J2) aCListenerS3S0400000_4.l3).j.k.setValue(Boolean.TRUE);
                            ((C09J2) aCListenerS3S0400000_4.l3).k2((C09J1) ((BannerData) aCListenerS3S0400000_4.l2));
                            C09J2 c09j2 = (C09J2) aCListenerS3S0400000_4.l3;
                            D d = c09j2.l;
                            if (d != 0) {
                                EntItemStruct blockItem = d.getBlockItem();
                                int currentPosition = c09j2.getCurrentPosition();
                                int bannerItemSize = d.getBannerItemSize();
                                if (bannerItemSize == 0) {
                                    i = 0;
                                } else {
                                    i = (currentPosition + bannerItemSize) % bannerItemSize;
                                }
                                LVideoBriefStruct lVideoBriefStruct3 = blockItem.getLVideoBriefStruct();
                                if (lVideoBriefStruct3 != null) {
                                    albumInfoStruct = lVideoBriefStruct3.albumInfo;
                                } else {
                                    albumInfoStruct = null;
                                }
                                blockItem.getLVideoBriefStruct();
                                if (albumInfoStruct != null) {
                                    String logPbString = d.getLogPbString();
                                    C09HI c09hi2 = c09j2.i;
                                    String str4 = c09hi2.g;
                                    String str5 = c09hi2.h;
                                    Boolean boolIsAutoPlay = blockItem.isAutoPlay();
                                    if (boolIsAutoPlay != null) {
                                        zBooleanValue = boolIsAutoPlay.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    boolean z = c09j2.j.h;
                                    TrackUtils.LJIIIZ(module, null, str4, str5, "play", null, "banner", Boolean.valueOf(z), zBooleanValue, albumInfoStruct.awemeId, Integer.valueOf(albumInfoStruct.groupSource), null, albumInfoStruct.albumId, null, Integer.valueOf(albumInfoStruct.label), logPbString, Integer.valueOf(i + 1), null, albumInfoStruct.payInfo, null, 655362);
                                }
                                c09j2.j2("screenroom_content_card_click", MapsKt__MapsKt.emptyMap());
                            }
                            FragmentActivity activity = ((C09J2) aCListenerS3S0400000_4.l3).h.getActivity();
                            C09HI c09hi3 = ((C09J2) aCListenerS3S0400000_4.l3).i;
                            c09hi3.getClass();
                            C09HG.LJIIIIZZ(activity, strLIZ2, new C09HE(c09hi3));
                            ((C09J2) aCListenerS3S0400000_4.l3).j.k.setValue(Boolean.FALSE);
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0400000_4.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.fac.blo.ban.LVTBaseBVHV2$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_lvideo_theater_newui_factory_block_banner_LVTBaseBVHV2$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        String str;
        ISimPlayer.IVideoInfoProvider videoInfoProvider2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0) && !((Aweme) aCListenerS3S0400000_4.l1).isDelete()) {
            VideoControl videoControl = ((Aweme) aCListenerS3S0400000_4.l1).getVideoControl();
            if (videoControl != null && videoControl.timerStatus == 0) {
                DmtToast.makeNeutralToast(((DanVerticalViewPresenter) aCListenerS3S0400000_4.l2).getQContext().context(), R.string.__res_0x7f11b733).show();
            } else if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(((DanVerticalViewPresenter) aCListenerS3S0400000_4.l2).getQContext().context(), ((C0XAI) aCListenerS3S0400000_4.l3).getEventType(), "click");
            } else {
                DanVerticalViewPresenter danVerticalViewPresenter = (DanVerticalViewPresenter) aCListenerS3S0400000_4.l2;
                ((C0XAI) aCListenerS3S0400000_4.l3).isPlaying();
                danVerticalViewPresenter.getClass();
                C095Q c095q = ((DanVerticalViewPresenter) aCListenerS3S0400000_4.l2).b;
                if (c095q == null || !Intrinsics.areEqual(c095q.LIZ, ((Aweme) aCListenerS3S0400000_4.l1).getAid())) {
                    String aid = ((Aweme) aCListenerS3S0400000_4.l1).getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    c095q = new C095Q(aid);
                    ((DanVerticalViewPresenter) aCListenerS3S0400000_4.l2).b = c095q;
                }
                IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                Aweme aweme = (Aweme) aCListenerS3S0400000_4.l1;
                InterfaceC2232808iB interfaceC2232808iBN = iDanmakuServiceLIZ.N(C0X8P.LIZ(aweme, new ALambdaS243S0300000_20((C0XAI) aCListenerS3S0400000_4.l3, aweme, c095q, 10)));
                IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                iDanmakuServiceLIZ2.Z(interfaceC2232808iBN, ((C0XAI) aCListenerS3S0400000_4.l3).LJJLIL());
                ISimPlayer iSimPlayerLLIIJLIL = ((C0XAI) aCListenerS3S0400000_4.l3).LLIIJLIL();
                if (iSimPlayerLLIIJLIL != null && (videoInfoProvider2 = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                    currentPosition = videoInfoProvider2.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                ISimPlayer iSimPlayerLLIIJLIL2 = ((C0XAI) aCListenerS3S0400000_4.l3).LLIIJLIL();
                if (iSimPlayerLLIIJLIL2 != null && (videoInfoProvider = iSimPlayerLLIIJLIL2.getVideoInfoProvider()) != null) {
                    Long lValueOf = Long.valueOf(videoInfoProvider.getDuration());
                    if (lValueOf.longValue() >= currentPosition) {
                        long jLongValue = lValueOf.longValue();
                        if (DanmakuPostGuideHelper.LJFF) {
                            DanmakuPostGuideHelper.LIZIZ = true;
                            DanmakuPostGuideHelper.LIZ().storeBoolean("guide_clicked", true);
                        }
                        int i = (int) ((currentPosition / jLongValue) * 100);
                        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(((C0XAI) aCListenerS3S0400000_4.l3).getPageType(), (Aweme) aCListenerS3S0400000_4.l1));
                        Aweme aweme2 = (Aweme) aCListenerS3S0400000_4.l1;
                        String eventType = ((C0XAI) aCListenerS3S0400000_4.l3).getEventType();
                        String aid2 = ((Aweme) aCListenerS3S0400000_4.l1).getAid();
                        String strHa1 = ((C0XAI) aCListenerS3S0400000_4.l3).ha1();
                        String authorUid = ((Aweme) aCListenerS3S0400000_4.l1).getAuthorUid();
                        int i2 = (int) currentPosition;
                        Pair[] pairArr = new Pair[1];
                        if (DanmakuPostGuideHelper.LJFF) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        pairArr[0] = TuplesKt.to("user_guide_showing", str);
                        C2338608zF.LIZ(aweme2, eventType, "video_widget", aid2, strHa1, authorUid, strLIZIZ, i2, i, true, null, MapsKt__MapsKt.mutableMapOf(pairArr), 1024);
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
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.pre.DanVerticalViewPresenter$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_presenter_DanVerticalViewPresenter$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS3S0400000_4 aCListenerS3S0400000_4, View view) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ISimPlayer.IVideoInfoProvider videoInfoProvider2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0400000_4.l0) && !((Aweme) aCListenerS3S0400000_4.l1).isDelete()) {
            VideoControl videoControl = ((Aweme) aCListenerS3S0400000_4.l1).getVideoControl();
            if (videoControl != null && videoControl.timerStatus == 0) {
                DmtToast.makeNeutralToast(((DanJXVerticalViewPresenter) aCListenerS3S0400000_4.l2).getQContext().context(), R.string.__res_0x7f11b733).show();
            } else if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(((DanJXVerticalViewPresenter) aCListenerS3S0400000_4.l2).getQContext().context(), ((C0XAI) aCListenerS3S0400000_4.l3).getEventType(), "click");
            } else {
                IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                ((C0XAI) aCListenerS3S0400000_4.l3).getEventType();
                if (!iDanmakuServiceLIZ.v0((Aweme) aCListenerS3S0400000_4.l1)) {
                    if (C1693090u3E.LJII((Aweme) aCListenerS3S0400000_4.l1)) {
                        DuxToast.showText(QPresenterKt.getContext((DanJXVerticalViewPresenter) aCListenerS3S0400000_4.l2), "当前不支持弹幕功能");
                    } else {
                        DuxToast.showText(QPresenterKt.getContext((DanJXVerticalViewPresenter) aCListenerS3S0400000_4.l2), "该视频不支持弹幕");
                    }
                } else {
                    DanmakuControlStruct danmakuControlStruct = ((Aweme) aCListenerS3S0400000_4.l1).danmakuControl;
                    if (danmakuControlStruct != null && danmakuControlStruct.isPostDenied) {
                        String str = danmakuControlStruct.postDeniedReason;
                        if (str == null) {
                            str = "当前视频禁止发送弹幕";
                        }
                        DuxToast.showText(QPresenterKt.getContext((DanJXVerticalViewPresenter) aCListenerS3S0400000_4.l2), str);
                    } else {
                        DanJXVerticalViewPresenter danJXVerticalViewPresenter = (DanJXVerticalViewPresenter) aCListenerS3S0400000_4.l2;
                        ((C0XAI) aCListenerS3S0400000_4.l3).isPlaying();
                        danJXVerticalViewPresenter.getClass();
                        C095Q c095q = ((DanJXVerticalViewPresenter) aCListenerS3S0400000_4.l2).c;
                        if (c095q == null || !Intrinsics.areEqual(c095q.LIZ, ((Aweme) aCListenerS3S0400000_4.l1).getAid())) {
                            String aid = ((Aweme) aCListenerS3S0400000_4.l1).getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            c095q = new C095Q(aid);
                            ((DanJXVerticalViewPresenter) aCListenerS3S0400000_4.l2).c = c095q;
                        }
                        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                        Aweme aweme = (Aweme) aCListenerS3S0400000_4.l1;
                        InterfaceC2232808iB interfaceC2232808iBN = iDanmakuServiceLIZ2.N(C0X8P.LIZ(aweme, new ALambdaS243S0300000_20((C0XAI) aCListenerS3S0400000_4.l3, aweme, c095q, 9)));
                        IDanmakuService iDanmakuServiceLIZ3 = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ3, "getService(...)");
                        iDanmakuServiceLIZ3.Z(interfaceC2232808iBN, ((C0XAI) aCListenerS3S0400000_4.l3).LJJLIL());
                        ISimPlayer iSimPlayerLLIIJLIL = ((C0XAI) aCListenerS3S0400000_4.l3).LLIIJLIL();
                        if (iSimPlayerLLIIJLIL != null && (videoInfoProvider2 = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                            currentPosition = videoInfoProvider2.getCurrentPosition();
                        } else {
                            currentPosition = 0;
                        }
                        ISimPlayer iSimPlayerLLIIJLIL2 = ((C0XAI) aCListenerS3S0400000_4.l3).LLIIJLIL();
                        if (iSimPlayerLLIIJLIL2 != null && (videoInfoProvider = iSimPlayerLLIIJLIL2.getVideoInfoProvider()) != null) {
                            if (Long.valueOf(videoInfoProvider.getDuration()).longValue() >= currentPosition) {
                                C2338608zF.LIZ((Aweme) aCListenerS3S0400000_4.l1, ((C0XAI) aCListenerS3S0400000_4.l3).getEventType(), null, ((Aweme) aCListenerS3S0400000_4.l1).getAid(), ((C0XAI) aCListenerS3S0400000_4.l3).ha1(), ((Aweme) aCListenerS3S0400000_4.l1).getAuthorUid(), C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(((C0XAI) aCListenerS3S0400000_4.l3).getPageType(), (Aweme) aCListenerS3S0400000_4.l1)), (int) currentPosition, (int) ((currentPosition / r6.longValue()) * 100), true, null, null, 3072);
                            }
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
                sb.append(aCListenerS3S0400000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.pre.DanJXVerticalViewPresenter$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_presenter_DanJXVerticalViewPresenter$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S0400000_4(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
