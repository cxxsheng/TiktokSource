package Y;

import X.AbstractC1859580yNl;
import X.AbstractC286140B3h;
import X.AbstractC615260Nxx;
import X.AbstractC615340Ny5;
import X.AbstractC616210NzU;
import X.AbstractC751550TTi;
import X.C0B2H;
import X.C0B3N;
import X.C0B3X;
import X.C0B45;
import X.C0B5Z;
import X.C0B7U;
import X.C0B89;
import X.C0B94;
import X.C0BAD;
import X.C0BG5;
import X.C0BG6;
import X.C0BGA;
import X.C0BGH;
import X.C0BJD;
import X.C0BJE;
import X.C0BJN;
import X.C0BJO;
import X.C0BM5;
import X.C0BM6;
import X.C0BM7;
import X.C0BO6;
import X.C0BSQ;
import X.C0C4H;
import X.C0FT2;
import X.C0G80;
import X.C0O21;
import X.C0W6N;
import X.C0XNL;
import X.C1034140cuP;
import X.C1137170faa;
import X.C1157360g79;
import X.C1161304Zk;
import X.C11F8;
import X.C1295704vQ;
import X.C1444470naE;
import X.C1463550o50;
import X.C1467750oBm;
import X.C1604450rkG;
import X.C1621630sBy;
import X.C1691090u00;
import X.C1691610u0q;
import X.C1691770u16;
import X.C1691780u17;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C19512111Fk;
import X.C2244551CmQ;
import X.C2284211EMe;
import X.C2359291HGy;
import X.C2397761Imx;
import X.C268700AYf;
import X.C271530Ado;
import X.C272780Afp;
import X.C284290AyO;
import X.C288240BBj;
import X.C289800BHj;
import X.C289810BHk;
import X.C290260BJd;
import X.C290420BJt;
import X.C291010BMa;
import X.C294510BZm;
import X.C295180Bar;
import X.C295190Bas;
import X.C295580BbV;
import X.C295630Bba;
import X.C296880Bdb;
import X.C307660Buz;
import X.C309360Bxj;
import X.C309570By4;
import X.C605970Niy;
import X.C605980Niz;
import X.C615370Ny8;
import X.C615380Ny9;
import X.C617040O1z;
import X.C733480Sj9;
import X.C733600SjL;
import X.C736260Snd;
import X.C736280Snf;
import X.C829310WYk;
import X.C829330WYm;
import X.C842180Wu5;
import X.C921700Zz3;
import X.C950980akH;
import X.InterfaceC1162204Zt;
import X.InterfaceC1444510naI;
import X.InterfaceC1445080nbD;
import X.InterfaceC19396310nm;
import X.InterfaceC2258711DMc;
import X.InterfaceC288020BAn;
import X.InterfaceC559030LpS;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.repository.vo.ClickAction;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagListDTO;
import com.bytedance.android.ec.window.base.view.ECWindowTagListView;
import com.bytedance.android.format.search.FormatAvatarListCardData;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.CarouselItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.MyLiveCarouselItem;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.PreviewBlockInfoWidget;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.MultiLinkIntegrationPlayMethodFragment;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileMyLiveTopRightEntranceComponent;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.view.SimpleIndicatorTextSwitcher2;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting.KtvChallengeCustomTargetDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting.KtvChallengeSettingViewBinder;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting.KtvChallengeSettingViewBinder$KtvChallengeSettingHolder$handleClickEvent$1;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvChallengeSettingViewModel;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.message.model.KtvChallengeTypeConfig;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.course.video.speed.FullScreenSpeedPanelPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicSugView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.diversion.model.ComplianceInfo;
import com.ss.android.ugc.aweme.diversion.model.VideoCutComplianceInfoResponse;
import com.ss.android.ugc.aweme.dsp.anchor.AnchorTipsUtils;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionExtraViewCallbackType;
import com.ss.android.ugc.aweme.filter.view.internal.filterbox.FilterBoxListView;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherImgInfo;
import com.ss.android.ugc.aweme.im.sdk.module.session.InteractiveNoticeViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.DownloadPicOrVideoUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.IMShootTogetherLongPressDialog;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.notification.adapter.general.GeneralNoticeTypeAdapter;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegateStatus;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.model.RecommendMeToFamiliarGuideScene;
import com.ss.android.ugc.aweme.school.ChooseSchoolDialog;
import com.ss.android.ugc.aweme.school.model.SchoolUserInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarToastSettings;
import com.ss.android.ugc.aweme.xigua.DownloadXiGuaHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.fusion.StrongShowStruct;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ACListenerS7S0300000_6 implements View.OnClickListener {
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
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
        }
    }

    public static final void onClick$18(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        C271530Ado.LIZ((C1161304Zk) aCListenerS7S0300000_6.l0, (C272780Afp) aCListenerS7S0300000_6.l1, (FrameLayout) aCListenerS7S0300000_6.l2);
    }

    public static final void onClick$0(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$0(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$1(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$10(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$10(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$11(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$11(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$13(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$12(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$14(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$13(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$15(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$14(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$16(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$15(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$17(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$16(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$19(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$17(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$2(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$20(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$18(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$21(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$19(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$22(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$20(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$23(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$21(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$24(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$22(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$25(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$23(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$26(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$24(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$27(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$25(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$28(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$26(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$29(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$27(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$3(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$3(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$30(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$28(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$31(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$29(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$32(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$30(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$33(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$31(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$34(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$32(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$35(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$33(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$36(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$34(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$37(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$35(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$38(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$36(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$39(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$37(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$4(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$4(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$40(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$38(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$41(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$39(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$42(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$40(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$43(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$41(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$44(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$42(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$45(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$43(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$46(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$44(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$47(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$45(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$48(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$46(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$49(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$47(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$5(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$5(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$50(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$48(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$51(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$49(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$52(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$50(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$53(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$51(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$54(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$52(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$55(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$53(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$56(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$54(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$57(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$55(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$58(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$56(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$59(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$57(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$6(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$6(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$60(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$58(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$61(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$59(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$62(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$60(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$63(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$61(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$66(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$62(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$7(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$7(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$8(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$8(aCListenerS7S0300000_6, view);
        }
    }

    public static final void onClick$9(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS7S0300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0300000_6.class.getName());
            LIZ$9(aCListenerS7S0300000_6, view);
        }
    }

    public static void LIZ$14(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        LiveMgMountContextService liveMgMountContextService = (LiveMgMountContextService) aCListenerS7S0300000_6.l0;
        LiveMgMountContextService.LJIIJJI(liveMgMountContextService, liveMgMountContextService.getOpenPlatformContext().b, (C1467750oBm) aCListenerS7S0300000_6.l1, null, (LiveDialog) aCListenerS7S0300000_6.l2, 16);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min61.mou.LiveMgMountContextService$showTaskChangeDialog$2", "com_bytedance_android_live_openplatform_impl_minigameanchor_mount_LiveMgMountContextService$showTaskChangeDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        ProfileMyLiveTopRightEntranceComponent profileMyLiveTopRightEntranceComponent = (ProfileMyLiveTopRightEntranceComponent) aCListenerS7S0300000_6.l0;
        profileMyLiveTopRightEntranceComponent.LJIIJJI(profileMyLiveTopRightEntranceComponent.LJ, (NewProfileUser) aCListenerS7S0300000_6.l1, (CarouselItem) aCListenerS7S0300000_6.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.ProfileMyLiveTopRightEntranceComponent$bindUserData$3$1$1", "com_bytedance_android_live_profile_ui_component_descriptioncomponent_ProfileMyLiveTopRightEntranceComponent$bindUserData$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$20(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        aCListenerS7S0300000_6.getClass();
        C0BSQ.LIZ("cancel_publish", (AbstractC751550TTi) aCListenerS7S0300000_6.l0);
        ((CheckPointServiceImpl) aCListenerS7S0300000_6.l1).commitAbandonCheckPoint();
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS7S0300000_6.l2).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.che2.CheckPointServiceImpl$showRestoreWorkPopView$view$1$2", "com_ss_android_ugc_aweme_checkpoint_CheckPointServiceImpl$showRestoreWorkPopView$view$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            Context context = ((C0BGH) aCListenerS7S0300000_6.l1).LIZ;
            String privilegeListURL = ((ComplianceInfo) aCListenerS7S0300000_6.l2).getPrivilegeListURL();
            if (privilegeListURL == null) {
                privilegeListURL = "";
            }
            C296880Bdb.LIZ(context, privilegeListURL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.div.v.DefaultDownloadDialog$show$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_diversion_view_DefaultDownloadDialog$show$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            Context context = ((C0BGH) aCListenerS7S0300000_6.l1).LIZ;
            String privacyPolicyURL = ((ComplianceInfo) aCListenerS7S0300000_6.l2).getPrivacyPolicyURL();
            if (privacyPolicyURL == null) {
                privacyPolicyURL = "";
            }
            C296880Bdb.LIZ(context, privacyPolicyURL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.div.v.DefaultDownloadDialog$show$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_diversion_view_DefaultDownloadDialog$show$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            Context context = ((C0BGH) aCListenerS7S0300000_6.l1).LIZ;
            String featureDescURL = ((ComplianceInfo) aCListenerS7S0300000_6.l2).getFeatureDescURL();
            if (featureDescURL == null) {
                featureDescURL = "";
            }
            C296880Bdb.LIZ(context, featureDescURL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.div.v.DefaultDownloadDialog$show$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_diversion_view_DefaultDownloadDialog$show$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        FollowFeedCommentLayout.a aVar = (FollowFeedCommentLayout.a) aCListenerS7S0300000_6.l0;
        if (aVar != null) {
            aVar.LJJIIJ(((FollowFeedCommentLayout) aCListenerS7S0300000_6.l2).d, (Aweme) aCListenerS7S0300000_6.l1, false, "click_more_comment", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ui.FollowFeedCommentLayout$2", "com_ss_android_ugc_aweme_flowfeed_ui_FollowFeedCommentLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((SeriesVipBottomActionDelegate) aCListenerS7S0300000_6.l1).LJIJJLI((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, false, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.SeriesVipBottomActionDelegate$onInitSingleButton$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_SeriesVipBottomActionDelegate$onInitSingleButton$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((SeriesVipBottomActionDelegate) aCListenerS7S0300000_6.l1).LJIJJLI((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, true, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.SeriesVipBottomActionDelegate$onInitSingleButton$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_SeriesVipBottomActionDelegate$onInitSingleButton$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((SeriesVipWithIaaBottomActionDelegate) aCListenerS7S0300000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, false, BtnUnitType.LEFT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.SeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$5$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_SeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((SeriesVipWithIaaBottomActionDelegate) aCListenerS7S0300000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, true, BtnUnitType.RIGHT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.SeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$7$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_SeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$7$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((SeriesVipWithIaaBottomActionDelegate) aCListenerS7S0300000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, false, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.SeriesVipWithIaaBottomActionDelegate$onInitSingleButton$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_SeriesVipWithIaaBottomActionDelegate$onInitSingleButton$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((SeriesVipWithIaaBottomActionDelegate) aCListenerS7S0300000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, true, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.SeriesVipWithIaaBottomActionDelegate$onInitSingleButton$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_SeriesVipWithIaaBottomActionDelegate$onInitSingleButton$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691770u16) aCListenerS7S0300000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, false, BtnUnitType.LEFT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$13$lambda$12$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$13$lambda$12$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691770u16) aCListenerS7S0300000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, true, BtnUnitType.RIGHT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$16$lambda$15$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$16$lambda$15$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691090u00) aCListenerS7S0300000_6.l1).LJIL((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, BtnUnitType.RIGHT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.LVideoVipBottomActionDelegate$onInitDoubleButton$lambda$11$lambda$10$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_LVideoVipBottomActionDelegate$onInitDoubleButton$lambda$11$lambda$10$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691090u00) aCListenerS7S0300000_6.l1).LJIL((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.LVideoVipBottomActionDelegate$onInitSingleButton$lambda$3$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_LVideoVipBottomActionDelegate$onInitSingleButton$lambda$3$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691090u00) aCListenerS7S0300000_6.l1).LJIL((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.LVideoVipBottomActionDelegate$onInitSingleButton$lambda$6$lambda$5$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_LVideoVipBottomActionDelegate$onInitSingleButton$lambda$6$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691780u17) aCListenerS7S0300000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, false, BtnUnitType.LEFT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$13$lambda$12$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$13$lambda$12$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691780u17) aCListenerS7S0300000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, true, BtnUnitType.RIGHT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$16$lambda$15$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitDoubleButton$lambda$16$lambda$15$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        boolean z;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            C1691780u17 c1691780u17 = (C1691780u17) aCListenerS7S0300000_6.l1;
            EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) aCListenerS7S0300000_6.l2;
            if (c1691780u17.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT) {
                z = true;
            } else {
                z = false;
            }
            c1691780u17.LJJ(entertainmentButtonInfo, z, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitSingleButton$lambda$10$lambda$9$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitSingleButton$lambda$10$lambda$9$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691610u0q) aCListenerS7S0300000_6.l1).LJJII((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, false, BtnUnitType.LEFT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewFeedNewIAAClickFree2BtnBottomActionDelegate$onInitDoubleButton$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_NewFeedNewIAAClickFree2BtnBottomActionDelegate$onInitDoubleButton$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691610u0q) aCListenerS7S0300000_6.l1).LJJII((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, true, BtnUnitType.RIGHT_OF_DOUBLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewFeedNewIAAClickFree2BtnBottomActionDelegate$onInitDoubleButton$lambda$6$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_NewFeedNewIAAClickFree2BtnBottomActionDelegate$onInitDoubleButton$lambda$6$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((C1691610u0q) aCListenerS7S0300000_6.l1).LJJII((EntertainmentButtonInfo) aCListenerS7S0300000_6.l2, true, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewFeedNewIAAClickFree2BtnBottomActionDelegate$onInitSingleButton$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_NewFeedNewIAAClickFree2BtnBottomActionDelegate$onInitSingleButton$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        String featureDescURL;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            DownloadXiGuaHelper downloadXiGuaHelper = (DownloadXiGuaHelper) aCListenerS7S0300000_6.l1;
            ComplianceInfo complianceInfo = ((VideoCutComplianceInfoResponse) aCListenerS7S0300000_6.l2).getComplianceInfo();
            if (complianceInfo == null || (featureDescURL = complianceInfo.getFeatureDescURL()) == null) {
                featureDescURL = "";
            }
            downloadXiGuaHelper.LJ(featureDescURL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xi.DownloadXiGuaHelper$openXiGuaDownloadDialogWithSixElements$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_xigua_DownloadXiGuaHelper$openXiGuaDownloadDialogWithSixElements$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        AnnounceChooseViewModel announceChooseViewModel = ((C289800BHj) aCListenerS7S0300000_6.l0).w;
        if (announceChooseViewModel != null) {
            announceChooseViewModel.el1(new C0BG5((C289810BHk) aCListenerS7S0300000_6.l1, (List) aCListenerS7S0300000_6.l2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.AnnounceAdapter$ViewHolder$updateUi$10", "com_bytedance_android_live_broadcast_view_AnnounceAdapter$ViewHolder$updateUi$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        AnnounceChooseViewModel announceChooseViewModel = ((C289800BHj) aCListenerS7S0300000_6.l0).w;
        if (announceChooseViewModel != null) {
            announceChooseViewModel.el1(new C0BG5((C289810BHk) aCListenerS7S0300000_6.l1, (List) aCListenerS7S0300000_6.l2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.AnnounceAdapter$ViewHolder$updateUi$8", "com_bytedance_android_live_broadcast_view_AnnounceAdapter$ViewHolder$updateUi$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        AnnounceChooseViewModel announceChooseViewModel = ((C289800BHj) aCListenerS7S0300000_6.l0).w;
        if (announceChooseViewModel != null) {
            announceChooseViewModel.el1(new C0BG5((C289810BHk) aCListenerS7S0300000_6.l1, (List) aCListenerS7S0300000_6.l2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.AnnounceAdapter$ViewHolder$updateUi$9", "com_bytedance_android_live_broadcast_view_AnnounceAdapter$ViewHolder$updateUi$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$12(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        C309570By4 c309570By4 = (C309570By4) aCListenerS7S0300000_6.l0;
        C294510BZm c294510BZm = (C294510BZm) aCListenerS7S0300000_6.l1;
        IBaseUser iBaseUser = (IBaseUser) aCListenerS7S0300000_6.l2;
        ((ArrayList) c309570By4.g).remove(c294510BZm);
        c294510BZm.getClass();
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        duration.addUpdateListener(new AUListenerS189S0100000_1((Object) c294510BZm, 31));
        duration.setInterpolator(new C1604450rkG(0.25f, 0.1f, 0.25f, 0.1f));
        duration.start();
        C295190Bas.LJFF(iBaseUser.getIdString(), "click");
    }

    public static final void onClick$65(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) throws JSONException {
        AbstractC286140B3h abstractC286140B3h = (AbstractC286140B3h) aCListenerS7S0300000_6.l0;
        FeedItem feedItem = (FeedItem) aCListenerS7S0300000_6.l1;
        Room room = (Room) aCListenerS7S0300000_6.l2;
        abstractC286140B3h.s2(feedItem);
        C288240BBj c288240BBjLJIIZILJ = C288240BBj.LJIIZILJ();
        c288240BBjLJIIZILJ.getClass();
        if (room != null && view != null) {
            JSONObject jSONObject = new JSONObject();
            User owner = room.getOwner();
            if (owner != null) {
                String strTitle = room.title();
                String nickName = owner.getNickName();
                String city = owner.getCity();
                try {
                    jSONObject.put(MiPushMessage.KEY_TITLE, strTitle);
                    jSONObject.put("nickName", nickName);
                    jSONObject.put("city", city);
                    jSONObject.put("action", "View#onClick()");
                    jSONObject.put("className", view.getClass().getName());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.f.log.fee117", "mofeitcl", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                c288240BBjLJIIZILJ.LJIIL("ttlive_page", jSONObject);
            }
        }
    }

    public static void LIZ$0(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        Iterator<C0BJD> it = ((ECTagListView) aCListenerS7S0300000_6.l0).c.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        ECToast eCToast = ECToast.INSTANCE;
        Context context = ((ECTagListView) aCListenerS7S0300000_6.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCToast.showToast(context, ((ClickAction) aCListenerS7S0300000_6.l1).getToastText(), null);
        Iterator<C0BJD> it2 = ((ECTagListView) aCListenerS7S0300000_6.l0).c.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ();
        }
        ((ECTagListView) aCListenerS7S0300000_6.l0).LJI((ECTagListDTO) aCListenerS7S0300000_6.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECTagListView$dealClickAction$1$2", "com_bytedance_android_ec_store_view_ECTagListView$dealClickAction$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String str;
        Function0 function0 = (Function0) aCListenerS7S0300000_6.l0;
        if (function0 != null) {
            str = (String) function0.invoke();
        } else {
            str = null;
        }
        ECRouterService.INSTANCE.openSchema(view.getContext(), C605970Niy.LIZIZ(((ClickAction) aCListenerS7S0300000_6.l1).getJumpUrl(), str));
        ((C0O21) aCListenerS7S0300000_6.l2).LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS7S0300000_6.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECTagView$dealClickAction$1$1", "com_bytedance_android_ec_store_view_ECTagView$dealClickAction$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        C1463550o50 c1463550o50LIZ;
        String str;
        C1463550o50 c1463550o50LIZ2;
        C0BAD c0bad = (C0BAD) aCListenerS7S0300000_6.l0;
        RoomCreateInfo roomCreateInfo = (RoomCreateInfo) aCListenerS7S0300000_6.l1;
        LiveMode liveMode = (LiveMode) aCListenerS7S0300000_6.l2;
        c0bad.getClass();
        RoomCreateInfo.ActivityBanner activityBanner = roomCreateInfo.H;
        String simpleName = null;
        if (activityBanner != null && (c1463550o50LIZ = activityBanner.LIZ(liveMode)) != null && c1463550o50LIZ.b != null) {
            RoomCreateInfo.ActivityBanner activityBanner2 = roomCreateInfo.H;
            if (activityBanner2 != null && (c1463550o50LIZ2 = activityBanner2.LIZ(liveMode)) != null) {
                str = c1463550o50LIZ2.b;
            } else {
                str = null;
            }
            Uri uri = Uri.parse(new UrlBuilder(str).build());
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(c0bad.context, uri);
            }
            C0BAD.zh("live_banner_click", roomCreateInfo, liveMode);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewActivityBannerWidget$showBanner$1", "com_bytedance_android_live_broadcast_widget_PreviewActivityBannerWidget$showBanner$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        Long lLIZIZ;
        C0C4H c0c4h = (C0C4H) aCListenerS7S0300000_6.l0;
        String simpleName = null;
        if (c0c4h != null) {
            lLIZIZ = c0c4h.LIZIZ();
        } else {
            lLIZIZ = null;
        }
        if (Intrinsics.areEqual(lLIZIZ, ((C0C4H) aCListenerS7S0300000_6.l1).LIZIZ())) {
            C0B5Z c0b5z = ((C0B89) aCListenerS7S0300000_6.l2).b;
            if (c0b5z != null) {
                c0b5z.ju(null);
            }
        } else {
            C0B5Z c0b5z2 = ((C0B89) aCListenerS7S0300000_6.l2).b;
            if (c0b5z2 != null) {
                c0b5z2.ju((C0C4H) aCListenerS7S0300000_6.l1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.awemeplay.v.LiveVideoCommentSelectPanelVideoViewHolder$bindAwemeVideo$1", "com_bytedance_android_live_liveinteract_awemeplay_view_LiveVideoCommentSelectPanelVideoViewHolder$bindAwemeVideo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        C0B3X linkPanelTransitService;
        C0B3X linkPanelTransitService2;
        ILinkmicInteractItem iLinkmicInteractItem = ((MultiLinkIntegrationPlayMethodFragment.VideoTalkPlayMethodItemViewHolder) aCListenerS7S0300000_6.l0).f;
        String simpleName = null;
        if (iLinkmicInteractItem != null) {
            iLinkmicInteractItem.getType();
            MultiLinkIntegrationPlayMethodFragment multiLinkIntegrationPlayMethodFragment = (MultiLinkIntegrationPlayMethodFragment) aCListenerS7S0300000_6.l1;
            ILinkmicInteractItem iLinkmicInteractItem2 = (ILinkmicInteractItem) aCListenerS7S0300000_6.l2;
            int i = multiLinkIntegrationPlayMethodFragment.f5892m;
            String str = "link_interact_panel_tab";
            if (i != 1) {
                if (i == 2) {
                    String str2 = multiLinkIntegrationPlayMethodFragment.l;
                    if (str2 != null) {
                        str = str2;
                    }
                    Context context = multiLinkIntegrationPlayMethodFragment.getContext();
                    if (context != null && (linkPanelTransitService2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService()) != null) {
                        DataCenter dataCenter = multiLinkIntegrationPlayMethodFragment.j;
                        if (dataCenter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                            dataCenter = null;
                        }
                        ((LinkPanelTransitService) linkPanelTransitService2).LIZIZ(context, dataCenter, str, iLinkmicInteractItem2);
                    }
                }
            } else {
                String str3 = multiLinkIntegrationPlayMethodFragment.l;
                if (str3 != null) {
                    str = str3;
                }
                Context context2 = multiLinkIntegrationPlayMethodFragment.getContext();
                if (context2 != null && (linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService()) != null) {
                    DataCenter dataCenter2 = multiLinkIntegrationPlayMethodFragment.j;
                    if (dataCenter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter2 = null;
                    }
                    ((LinkPanelTransitService) linkPanelTransitService).LJIIJ(context2, dataCenter2, str, iLinkmicInteractItem2, true);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.MultiLinkIntegrationPlayMethodFragment$VideoTalkPlayMethodItemViewHolder$bind$2", "com_bytedance_android_live_liveinteract_linkpanel_fragment_MultiLinkIntegrationPlayMethodFragment$VideoTalkPlayMethodItemViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        CarouselItem carouselItem;
        int currentIndex;
        ProfileMyLiveTopRightEntranceComponent profileMyLiveTopRightEntranceComponent = (ProfileMyLiveTopRightEntranceComponent) aCListenerS7S0300000_6.l0;
        Context context = profileMyLiveTopRightEntranceComponent.LJ;
        NewProfileUser newProfileUser = (NewProfileUser) aCListenerS7S0300000_6.l1;
        List<CarouselItem> list = ((MyLiveCarouselItem) aCListenerS7S0300000_6.l2).items;
        String simpleName = null;
        if (list != null) {
            SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher2 = profileMyLiveTopRightEntranceComponent.LIZLLL;
            if (simpleIndicatorTextSwitcher2 != null) {
                currentIndex = simpleIndicatorTextSwitcher2.getCurrentIndex();
            } else {
                currentIndex = 0;
            }
            carouselItem = (CarouselItem) C950980akH.LJI(currentIndex, list);
        } else {
            carouselItem = null;
        }
        profileMyLiveTopRightEntranceComponent.LJIIJJI(context, newProfileUser, carouselItem);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.ProfileMyLiveTopRightEntranceComponent$bindUserData$2", "com_bytedance_android_live_profile_ui_component_descriptioncomponent_ProfileMyLiveTopRightEntranceComponent$bindUserData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        AbstractC615260Nxx abstractC615260Nxx = (AbstractC615260Nxx) aCListenerS7S0300000_6.l0;
        Context context = (Context) aCListenerS7S0300000_6.l1;
        Runnable runnable = (Runnable) aCListenerS7S0300000_6.l2;
        for (AbstractC615340Ny5 abstractC615340Ny5 : abstractC615260Nxx.a) {
            if (abstractC615340Ny5 instanceof C615370Ny8) {
                ECRouterService.INSTANCE.openSchema(context, ((C615370Ny8) abstractC615340Ny5).LIZJ);
            } else if (abstractC615340Ny5 instanceof C615380Ny9) {
                runnable.run();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.po.WindowPopupContentElement$prepare$1$1", "com_bytedance_android_window_shop_widget_popup_WindowPopupContentElement$prepare$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        float currentSpeed;
        InterfaceC842820Wv7 videoStateInquirer;
        if (!C0FT2.LIZ((View) aCListenerS7S0300000_6.l0)) {
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ((FullScreenSpeedPanelPresenter) aCListenerS7S0300000_6.l1);
            if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null) {
                currentSpeed = videoStateInquirer.getCurrentSpeed();
            } else {
                currentSpeed = 1.0f;
            }
            if (currentSpeed != ((Float) aCListenerS7S0300000_6.l2).floatValue()) {
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ((FullScreenSpeedPanelPresenter) aCListenerS7S0300000_6.l1);
                if (interfaceC843780WwfLIZIZ2 != null) {
                    Intrinsics.checkNotNull((Float) aCListenerS7S0300000_6.l2);
                    interfaceC843780WwfLIZIZ2.setSpeed(((Float) aCListenerS7S0300000_6.l2).floatValue());
                }
                ((FullScreenSpeedPanelPresenter) aCListenerS7S0300000_6.l1).x0().ll1(false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.spe13.FullScreenSpeedPanelPresenter$setOnClickListener$lambda$6$lambda$5$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_classroom_course_video_speed_FullScreenSpeedPanelPresenter$setOnClickListener$lambda$6$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        AbstractC616210NzU abstractC616210NzU = (AbstractC616210NzU) aCListenerS7S0300000_6.l0;
        Context context = (Context) aCListenerS7S0300000_6.l1;
        Iterator<T> it = abstractC616210NzU.a.iterator();
        while (true) {
            simpleName = null;
            if (it.hasNext()) {
                C0BGA c0bga = (C0BGA) it.next();
                if (c0bga instanceof C0BG6) {
                    ECRouterService eCRouterService = ECRouterService.INSTANCE;
                    c0bga.getClass();
                    eCRouterService.openSchema(context, null);
                }
            } else {
                try {
                    break;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.sto.wi.po.PopupContentElement$prepare$1$1", "com_bytedance_android_ec_store_window_popup_PopupContentElement$prepare$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
        }
        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
            String strLIZ = v2.LIZ();
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            sb.append(",2,");
            sb.append(aCListenerS7S0300000_6.toString());
            sb.append(',');
            if (view != null) {
                simpleName = view.getClass().getSimpleName();
            }
            sb.append(simpleName);
            sb.append(',');
            sb.append(strLIZ);
            C0XNL.LIZJ.LIZ(sb.toString());
        }
    }

    public static void LIZ$21(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        ((EditText) aCListenerS7S0300000_6.l0).setText("");
        SearchMusicSugView searchMusicSugView = ((SearchMusicIntermediateWrapper) aCListenerS7S0300000_6.l1).j;
        if (searchMusicSugView != null) {
            searchMusicSugView.D1();
        }
        ((SearchMusicIntermediateWrapper) aCListenerS7S0300000_6.l1).LJII("");
        InterfaceC2258711DMc interfaceC2258711DMc = (InterfaceC2258711DMc) aCListenerS7S0300000_6.l2;
        if (interfaceC2258711DMc != null) {
            interfaceC2258711DMc.onClear();
        }
        ((SearchMusicIntermediateWrapper) aCListenerS7S0300000_6.l1).setVisibility(0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.v.SearchMusicIntermediateWrapper$initView$4", "com_ss_android_ugc_aweme_choosemusic_view_SearchMusicIntermediateWrapper$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        Context context;
        String str;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0) && (context = ((DuxTextView) aCListenerS7S0300000_6.l1).getContext()) != null) {
            AnchorTipsUtils.LIZIZ(context);
            PageContext pageContext = ((FeedCreateMusicPlaylistFragment) aCListenerS7S0300000_6.l2).e;
            if (pageContext == null || (str = pageContext.a) == null) {
                str = "";
            }
            AnchorTipsUtils.LIZ(str, "create_playlist");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistFragment$initView$lambda$11$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistFragment$initView$lambda$11$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        Context context;
        String str;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0) && (context = ((DuxTextView) aCListenerS7S0300000_6.l1).getContext()) != null) {
            AnchorTipsUtils.LIZIZ(context);
            PageContext pageContext = ((MusicPlaylistDetailPreviewFragment) aCListenerS7S0300000_6.l2).e;
            if (pageContext == null || (str = pageContext.a) == null) {
                str = "";
            }
            AnchorTipsUtils.LIZ(str, "playlist_preview");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.de.pre2.MusicPlaylistDetailPreviewFragment$initView$lambda$10$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dsp_playlist_detail_preview_MusicPlaylistDetailPreviewFragment$initView$lambda$10$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            View view2 = (View) aCListenerS7S0300000_6.l0;
            View.OnClickListener second = ((AntiAddictionMask) aCListenerS7S0300000_6.l1).getPrimaryButton().getSecond();
            if (second != null) {
                second.onClick(view2);
            }
            C0B94 c0b94 = (C0B94) aCListenerS7S0300000_6.l2;
            if (c0b94 != null) {
                c0b94.LIZ(AntiAddictionExtraViewCallbackType.MANAGER);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.ant.ui.AntiAddictionExtraViewsKt$inflateRemindStyle1View$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_antiaddiction_ui_AntiAddictionExtraViewsKt$inflateRemindStyle1View$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            View view2 = (View) aCListenerS7S0300000_6.l0;
            View.OnClickListener second = ((AntiAddictionMask) aCListenerS7S0300000_6.l1).getSecondaryButton().getSecond();
            if (second != null) {
                second.onClick(view2);
            }
            C0B94 c0b94 = (C0B94) aCListenerS7S0300000_6.l2;
            if (c0b94 != null) {
                c0b94.LIZ(AntiAddictionExtraViewCallbackType.IGNORE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.ant.ui.AntiAddictionExtraViewsKt$inflateRemindStyle1View$lambda$6$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_antiaddiction_ui_AntiAddictionExtraViewsKt$inflateRemindStyle1View$lambda$6$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        ECWindowTagListView eCWindowTagListView = (ECWindowTagListView) aCListenerS7S0300000_6.l0;
        com.bytedance.android.ec.window.base.repository.vo.ClickAction clickAction = (com.bytedance.android.ec.window.base.repository.vo.ClickAction) aCListenerS7S0300000_6.l1;
        Iterator<C0BJE> it = eCWindowTagListView.d.iterator();
        while (it.hasNext()) {
            it.next().LLJJ(clickAction);
        }
        ECToast eCToast = ECToast.INSTANCE;
        Context context = ((ECWindowTagListView) aCListenerS7S0300000_6.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCToast.showToast(context, ((com.bytedance.android.ec.window.base.repository.vo.ClickAction) aCListenerS7S0300000_6.l1).getToastText(), null);
        ECWindowTagListView eCWindowTagListView2 = (ECWindowTagListView) aCListenerS7S0300000_6.l0;
        com.bytedance.android.ec.window.base.repository.vo.ClickAction clickAction2 = (com.bytedance.android.ec.window.base.repository.vo.ClickAction) aCListenerS7S0300000_6.l1;
        Iterator<C0BJE> it2 = eCWindowTagListView2.d.iterator();
        while (it2.hasNext()) {
            it2.next().LLIIIZ(clickAction2);
        }
        ((ECWindowTagListView) aCListenerS7S0300000_6.l0).LJII((ECWindowTagListDTO) aCListenerS7S0300000_6.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowTagListView$dealClickAction$1$2", "com_bytedance_android_ec_window_base_view_ECWindowTagListView$dealClickAction$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        if (((C0BJN) aCListenerS7S0300000_6.l0).getAdapterPosition() >= 0) {
            EffectCategoryModel item = ((C0BJO) aCListenerS7S0300000_6.l1).getItem(((C0BJN) aCListenerS7S0300000_6.l0).getAdapterPosition());
            FilterBoxListView filterBoxListView = (FilterBoxListView) aCListenerS7S0300000_6.l2;
            Intrinsics.checkNotNull(item);
            filterBoxListView.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            filterBoxListView.LJFF(item);
            ((C0BJO) aCListenerS7S0300000_6.l1).b = item.getName();
            ((C0BJO) aCListenerS7S0300000_6.l1).notifyDataSetChanged();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.v.in.filterbox.FilterBoxListView$MasterAdapter$ViewHolder$1", "com_ss_android_ugc_aweme_filter_view_internal_filterbox_FilterBoxListView$MasterAdapter$ViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View v) {
        InterfaceC559030LpS interfaceC559030LpSH2;
        aCListenerS7S0300000_6.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        AbstractC1859580yNl abstractC1859580yNl = ((InteractiveNoticeViewHolder) aCListenerS7S0300000_6.l0).j;
        if (abstractC1859580yNl != null && abstractC1859580yNl.LJJJJZ() != -1 && (interfaceC559030LpSH2 = InteractiveNoticeViewHolder.h2(abstractC1859580yNl)) != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSH2;
            c1849320y7D.LJJIFFI("action_type", "click");
            C1866710yZG.LJFF("notification_notice", c1849320y7D.builder());
            PlatformAbility.LIZIZ.getAwemeNotice().LJIJ(abstractC1859580yNl);
        }
        InteractiveNoticeViewHolder interactiveNoticeViewHolder = (InteractiveNoticeViewHolder) aCListenerS7S0300000_6.l0;
        AbstractC1859580yNl abstractC1859580yNl2 = interactiveNoticeViewHolder.j;
        if (abstractC1859580yNl2 != null) {
            AtomicBoolean atomicBoolean = (AtomicBoolean) aCListenerS7S0300000_6.l1;
            C0B7U c0b7u = (C0B7U) aCListenerS7S0300000_6.l2;
            if (atomicBoolean.get()) {
                if (c0b7u != null) {
                    Context context = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c0b7u.LLILII(interactiveNoticeViewHolder.k, 2, context, abstractC1859580yNl2);
                }
            } else if (c0b7u != null) {
                Context context2 = v.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c0b7u.LLILII(interactiveNoticeViewHolder.k, 1, context2, abstractC1859580yNl2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS7S0300000_6.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.InteractiveNoticeViewHolder$2", "com_ss_android_ugc_aweme_im_sdk_module_session_InteractiveNoticeViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        List<ShootTogetherImgInfo> mixedImages;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            ((IMShootTogetherLongPressDialog) aCListenerS7S0300000_6.l1).dismissAllowingStateLoss();
            ShootTogetherContent shootTogetherContent = ((IMShootTogetherLongPressDialog) aCListenerS7S0300000_6.l1).msgContent;
            if (shootTogetherContent != null && (mixedImages = shootTogetherContent.getMixedImages()) != null && ((IMShootTogetherLongPressDialog) aCListenerS7S0300000_6.l1).curPage < mixedImages.size()) {
                DownloadPicOrVideoUtil downloadPicOrVideoUtil = new DownloadPicOrVideoUtil();
                Context context = ((ViewGroup) aCListenerS7S0300000_6.l2).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                IMShootTogetherLongPressDialog iMShootTogetherLongPressDialog = (IMShootTogetherLongPressDialog) aCListenerS7S0300000_6.l1;
                downloadPicOrVideoUtil.LIZIZ(context, iMShootTogetherLongPressDialog.createUrlModel(mixedImages.get(iMShootTogetherLongPressDialog.curPage).getUrl()), null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.IMShootTogetherLongPressDialog$initView$lambda$6$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_sdk_widget_IMShootTogetherLongPressDialog$initView$lambda$6$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        C290420BJt c290420BJt = (C290420BJt) aCListenerS7S0300000_6.l0;
        if (c290420BJt.d == c290420BJt.c) {
            c290420BJt.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((View) aCListenerS7S0300000_6.l1).getContext(), R.color.__res_0x7f060198));
            C290420BJt c290420BJt2 = (C290420BJt) aCListenerS7S0300000_6.l0;
            c290420BJt2.d = -1;
            c290420BJt2.h2(false);
            ((Function2) aCListenerS7S0300000_6.l2).invoke(-1, ((C290420BJt) aCListenerS7S0300000_6.l0).b);
        } else {
            c290420BJt.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((View) aCListenerS7S0300000_6.l1).getContext(), R.color.__res_0x7f06028b));
            C290420BJt c290420BJt3 = (C290420BJt) aCListenerS7S0300000_6.l0;
            c290420BJt3.d = c290420BJt3.c;
            c290420BJt3.h2(true);
            ((Function2) aCListenerS7S0300000_6.l2).invoke(Integer.valueOf(((C290420BJt) aCListenerS7S0300000_6.l0).c), ((C290420BJt) aCListenerS7S0300000_6.l0).b);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.de.mission.v.StatusAdapter$StatusViewHolder$1", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_mission_view_StatusAdapter$StatusViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        boolean z;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            C1034140cuP c1034140cuP = ((GeneralNoticeTypeAdapter) aCListenerS7S0300000_6.l1).d;
            C1034140cuP c1034140cuP2 = ((GeneralNoticeTypeAdapter.ViewHolder) aCListenerS7S0300000_6.l2).d;
            if (c1034140cuP2 != null) {
                if (c1034140cuP2.LIZLLL() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1034140cuP2.LJ();
                GeneralNoticeTypeAdapter generalNoticeTypeAdapter = (GeneralNoticeTypeAdapter) aCListenerS7S0300000_6.l1;
                generalNoticeTypeAdapter.d = c1034140cuP2;
                generalNoticeTypeAdapter.b.invoke(c1034140cuP, c1034140cuP2, Boolean.valueOf(z));
            }
            ((GeneralNoticeTypeAdapter) aCListenerS7S0300000_6.l1).notifyDataSetChanged();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ada.gen.GeneralNoticeTypeAdapter$ViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_notification_adapter_general_GeneralNoticeTypeAdapter$ViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String str;
        Function0 function0 = (Function0) aCListenerS7S0300000_6.l0;
        if (function0 != null) {
            str = (String) function0.invoke();
        } else {
            str = null;
        }
        ECRouterService.INSTANCE.openSchema(view.getContext(), C605980Niz.LIZ(((com.bytedance.android.ec.window.base.repository.vo.ClickAction) aCListenerS7S0300000_6.l1).getJumpUrl(), str));
        ((C617040O1z) aCListenerS7S0300000_6.l2).LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS7S0300000_6.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowTagView$dealClickAction$1$1", "com_bytedance_android_ec_window_base_view_ECWindowTagView$dealClickAction$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        aCListenerS7S0300000_6.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ChooseSchoolDialog.Companion.getClass();
        eventMapBuilderNewBuilder.appendParam("enter_from", ChooseSchoolDialog.enterFrom);
        eventMapBuilderNewBuilder.appendParam("event_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("school_daily_window", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.ChooseSchoolDialog", "com.ss.android.ugc.aweme.school.ChooseSchoolDialog$initView$3", "com_ss_android_ugc_aweme_school_ChooseSchoolDialog$initView$3__onClick$___twin___", "(Landroid/view/View;)V", "0");
        if (!NoDoubleClickUtils.LIZ(view, 500L)) {
            if (((ChooseSchoolDialog) aCListenerS7S0300000_6.l0).checkShouldUseNewStyle()) {
                SmartRouter.buildRoute(((ChooseSchoolDialog) aCListenerS7S0300000_6.l0).getActivity(), "//schoolselect").open();
                ((ChooseSchoolDialog) aCListenerS7S0300000_6.l0).safeDismiss();
            } else {
                C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                Activity activity = ((ChooseSchoolDialog) aCListenerS7S0300000_6.l0).getActivity();
                final ChooseSchoolDialog chooseSchoolDialog = (ChooseSchoolDialog) aCListenerS7S0300000_6.l0;
                final TextView textView = (TextView) aCListenerS7S0300000_6.l1;
                final TextView textView2 = (TextView) aCListenerS7S0300000_6.l2;
                c19512111Fk.showSearchSchoolDialog(activity, new InterfaceC19396310nm() { // from class: X.0Bca
                    @Override // X.InterfaceC19396310nm
                    public final void onDialogDismiss() {
                    }

                    @Override // X.InterfaceC19396310nm
                    public final void LIZ(String str) {
                        String str2;
                        TextView tvwConfirm = chooseSchoolDialog.getTvwConfirm();
                        if (tvwConfirm != null) {
                            tvwConfirm.setEnabled(true);
                        }
                        ChooseSchoolDialog chooseSchoolDialog2 = chooseSchoolDialog;
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        chooseSchoolDialog2.setSchoolName(str2);
                        SchoolUserInfo schoolUserInfo = chooseSchoolDialog.getSchoolUserInfo();
                        if (schoolUserInfo != null) {
                            schoolUserInfo.LJJLIIJ(str);
                        }
                        SchoolUserInfo schoolUserInfo2 = chooseSchoolDialog.getSchoolUserInfo();
                        if (schoolUserInfo2 != null) {
                            schoolUserInfo2.setDesc("");
                        }
                        TextView textView3 = textView;
                        if (textView3 != null) {
                            textView3.setText(chooseSchoolDialog.getSchoolName());
                        }
                        TextView textView4 = textView2;
                        if (textView4 != null) {
                            textView4.setVisibility(4);
                        }
                    }
                }, "school_daily");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.ChooseSchoolDialog$initView$3", "com_ss_android_ugc_aweme_school_ChooseSchoolDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$54(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        aCListenerS7S0300000_6.getClass();
        final RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene = (RecommendMeToFamiliarGuideScene) aCListenerS7S0300000_6.l0;
        final FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS7S0300000_6.l1;
        C2244551CmQ<C0G80<BaseResponse>, C0W6N> c2244551CmQProvideShieldPresenter = C2397761Imx.LIZIZ.provideShieldPresenter();
        c2244551CmQProvideShieldPresenter.LJJ(new C0W6N() { // from class: X.0Bcf
            @Override // X.C0W6N
            public final void fj1() {
                DuxToast.showText(fragmentActivity, C817760Vvn.LJFF(R.string.__res_0x7f116c02));
            }

            @Override // X.C0W6N
            public final void kB0() {
                if (recommendMeToFamiliarGuideScene != RecommendMeToFamiliarGuideScene.PUBLISH_SUCCESS || Build.VERSION.SDK_INT != 27 || ((Boolean) RecommendMeToFamiliarToastSettings.LIZ.getValue()).booleanValue()) {
                    DuxToast.showText(fragmentActivity, C817760Vvn.LJFF(R.string.__res_0x7f116c32));
                }
                com.ss.android.ugc.aweme.profile.model.User curUser = AccountProxyService.userService().getCurUser();
                Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
                curUser.setHideSearch(false);
                AccountProxyService.userService().updateCurUser(curUser, "RecommendMeToFamiliarManager_clickConfirmButton");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "shield_popup");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("shield_on", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarManager", "com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarManager$clickConfirmButton$1", "onShieldSuccess", "()V", "0");
            }
        });
        c2244551CmQProvideShieldPresenter.sendRequest(0);
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS7S0300000_6.l2).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        C11F8.LIZLLL(C11F8.LIZ((RecommendMeToFamiliarGuideScene) aCListenerS7S0300000_6.l0), "open");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.RecommendMeToFamiliarManager$showDialog$1$1$confirmListener$1", "com_ss_android_ugc_aweme_utils_RecommendMeToFamiliarManager$showDialog$1$1$confirmListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        InterfaceC288020BAn interfaceC288020BAn;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0) && !((C736280Snf) aCListenerS7S0300000_6.l1).a.isSelected() && (interfaceC288020BAn = ((C736280Snf) aCListenerS7S0300000_6.l1).b) != null) {
            interfaceC288020BAn.LIZIZ((C733480Sj9) aCListenerS7S0300000_6.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.updated.InfoStickerViewHolder$bindSticker$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_editor_v2_sticker_timeedit_updated_InfoStickerViewHolder$bindSticker$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        InterfaceC288020BAn interfaceC288020BAn;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0) && !((C736260Snd) aCListenerS7S0300000_6.l1).a.isSelected() && (interfaceC288020BAn = ((C736260Snd) aCListenerS7S0300000_6.l1).b) != null) {
            interfaceC288020BAn.LIZIZ((TextStickerV2) aCListenerS7S0300000_6.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.updated.TextStickerViewHolder$bindSticker$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_editor_v2_sticker_timeedit_updated_TextStickerViewHolder$bindSticker$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        InterfaceC288020BAn interfaceC288020BAn;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0) && !((C0BO6) aCListenerS7S0300000_6.l1).a.isSelected() && (interfaceC288020BAn = ((C0BO6) aCListenerS7S0300000_6.l1).b) != null) {
            interfaceC288020BAn.LIZIZ((C733600SjL) aCListenerS7S0300000_6.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.updated.TextTemplateStickerViewHolder$bindSticker$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_editor_v2_sticker_timeedit_updated_TextTemplateStickerViewHolder$bindSticker$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        aCListenerS7S0300000_6.getClass();
        C1137170faa.LIZ(4, "FlameTaskOpenStrongView", "clickBtn");
        String clickSchema = ((StrongShowStruct) aCListenerS7S0300000_6.l0).getClickSchema();
        if (clickSchema != null) {
            C290260BJd c290260BJd = (C290260BJd) aCListenerS7S0300000_6.l1;
            View view2 = (View) aCListenerS7S0300000_6.l2;
            c290260BJd.LIZIZ();
            C1157360g79.LIZ().openSchema(view2.getContext(), clickSchema);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.PendantRelatedViewHolder$showStrongShowDialog$1", "com_ss_android_ugc_luckybird_pendant_core_view_PendantRelatedViewHolder$showStrongShowDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0300000_6.l0)) {
            if (!AccountProxyService.userService().isLogin()) {
                Context context = ((C829310WYk) aCListenerS7S0300000_6.l1).d.LIZ.getContext();
                final C829310WYk c829310WYk = (C829310WYk) aCListenerS7S0300000_6.l1;
                final C829330WYm c829330WYm = (C829330WYm) aCListenerS7S0300000_6.l2;
                AccountProxyService.showLogin(context, "pad_navigation", "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.0Bgl
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle) {
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        c829310WYk.I1(c829330WYm);
                    }
                });
            } else {
                ((C829310WYk) aCListenerS7S0300000_6.l1).I1((C829330WYm) aCListenerS7S0300000_6.l2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.v.gam.PadGameCellView$updateData$lambda$11$lambda$10$lambda$9$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_pad_impl_sidebar_view_game_PadGameCellView$updateData$lambda$11$lambda$10$lambda$9$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        InterfaceC1445080nbD interfaceC1445080nbD;
        InterfaceC1444510naI interfaceC1444510naI;
        if (((PreviewWidgetContext) aCListenerS7S0300000_6.l0).gl1().getValue() != ((LiveMode) aCListenerS7S0300000_6.l1) && (interfaceC1445080nbD = ((C1444470naE) aCListenerS7S0300000_6.l2).f) != null && (interfaceC1444510naI = (InterfaceC1444510naI) interfaceC1445080nbD.getAbility(InterfaceC1444510naI.class)) != null) {
            interfaceC1444510naI.GP((LiveMode) aCListenerS7S0300000_6.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.SelectLiveTypeWidget$createView$2$1", "com_bytedance_android_live_broadcast_widget_SelectLiveTypeWidget$createView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$13(Y.ACListenerS7S0300000_6 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS7S0300000_6.LIZ$13(Y.ACListenerS7S0300000_6, android.view.View):void");
    }

    public static void LIZ$17(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        Pair<Long, Long> pair;
        List<KtvChallengeTypeConfig> challengeTypeConfigList;
        long jLongValue;
        long jLongValue2;
        KtvChallengeSettingViewBinder.KtvChallengeSettingHolder ktvChallengeSettingHolder = (KtvChallengeSettingViewBinder.KtvChallengeSettingHolder) aCListenerS7S0300000_6.l0;
        C268700AYf c268700AYf = (C268700AYf) aCListenerS7S0300000_6.l1;
        Intrinsics.checkNotNullExpressionValue(((KtvChallengeSettingViewBinder) aCListenerS7S0300000_6.l2).a, "access$getAdapter(...)");
        int adapterPosition = ((KtvChallengeSettingViewBinder.KtvChallengeSettingHolder) aCListenerS7S0300000_6.l0).getAdapterPosition();
        ktvChallengeSettingHolder.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleClickEvent, position: ");
        sb.append(adapterPosition);
        ALogger.i("KtvChallenge", StringBuilderCache.release(sb));
        int i = c268700AYf.LIZJ;
        String simpleName = null;
        if (i != 1) {
            if (i == 2) {
                if (c268700AYf.LIZLLL) {
                    C291010BMa c291010BMa = KtvChallengeCustomTargetDialog.Companion;
                    int i2 = c268700AYf.LIZ;
                    KtvChallengeSettingViewModel ktvChallengeSettingViewModel = ktvChallengeSettingHolder.b.b;
                    if (ktvChallengeSettingViewModel != null) {
                        int iYk1 = ktvChallengeSettingViewModel.Yk1();
                        pair = TuplesKt.to(1L, 100L);
                        KtvSingingChallengeOptionParamsResponse ktvSingingChallengeOptionParamsResponse = ktvChallengeSettingViewModel.d;
                        if (ktvSingingChallengeOptionParamsResponse != null && (challengeTypeConfigList = ktvSingingChallengeOptionParamsResponse.getChallengeTypeConfigList()) != null) {
                            for (KtvChallengeTypeConfig ktvChallengeTypeConfig : challengeTypeConfigList) {
                                Integer ktvChallengeType = ktvChallengeTypeConfig.getKtvChallengeType();
                                if (ktvChallengeType != null && ktvChallengeType.intValue() == iYk1) {
                                    Long lowerScoreLimit = ktvChallengeTypeConfig.getLowerScoreLimit();
                                    if (lowerScoreLimit != null) {
                                        jLongValue = lowerScoreLimit.longValue();
                                    } else {
                                        jLongValue = 1;
                                    }
                                    Long lValueOf = Long.valueOf(jLongValue);
                                    Long upperScoreLimit = ktvChallengeTypeConfig.getUpperScoreLimit();
                                    if (upperScoreLimit != null) {
                                        jLongValue2 = upperScoreLimit.longValue();
                                    } else {
                                        jLongValue2 = 100;
                                    }
                                    pair = TuplesKt.to(lValueOf, Long.valueOf(jLongValue2));
                                }
                            }
                        }
                    } else {
                        pair = null;
                    }
                    KtvChallengeSettingViewBinder$KtvChallengeSettingHolder$handleClickEvent$1 ktvChallengeSettingViewBinder$KtvChallengeSettingHolder$handleClickEvent$1 = new KtvChallengeSettingViewBinder$KtvChallengeSettingHolder$handleClickEvent$1(ktvChallengeSettingHolder);
                    c291010BMa.getClass();
                    KtvChallengeCustomTargetDialog ktvChallengeCustomTargetDialog = new KtvChallengeCustomTargetDialog();
                    ktvChallengeCustomTargetDialog.mChallengeType = i2;
                    if (pair == null) {
                        pair = new Pair<>(1L, 100L);
                    }
                    ktvChallengeCustomTargetDialog.mTargetRange = pair;
                    ktvChallengeCustomTargetDialog.mConfirmCallback = ktvChallengeSettingViewBinder$KtvChallengeSettingHolder$handleClickEvent$1;
                    ktvChallengeCustomTargetDialog.show(C1295704vQ.LIZIZ(ktvChallengeSettingHolder.itemView.getContext()));
                } else {
                    KtvChallengeSettingViewModel ktvChallengeSettingViewModel2 = ktvChallengeSettingHolder.b.b;
                    if (ktvChallengeSettingViewModel2 != null) {
                        ktvChallengeSettingViewModel2.al1(adapterPosition, 2);
                    }
                }
            }
        } else {
            KtvChallengeSettingViewModel ktvChallengeSettingViewModel3 = ktvChallengeSettingHolder.b.b;
            if (ktvChallengeSettingViewModel3 != null) {
                ktvChallengeSettingViewModel3.al1(adapterPosition, 1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.cha2.set.KtvChallengeSettingViewBinder$KtvChallengeSettingHolder$bind$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingViewBinder$KtvChallengeSettingHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        boolean z;
        Context context;
        if (((RoomCreateInfo.BlockDetail) aCListenerS7S0300000_6.l0).n.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
            InterfaceC1445080nbD interfaceC1445080nbD = ((PreviewBlockInfoWidget) aCListenerS7S0300000_6.l1).f;
            if (interfaceC1445080nbD != null) {
                context = interfaceC1445080nbD.getContext();
            } else {
                context = null;
            }
            iLiveActionHandlerActionHandler.handle(context, ((RoomCreateInfo.BlockDetail) aCListenerS7S0300000_6.l0).h);
        } else {
            UrlBuilder urlBuilder = new UrlBuilder(((RoomCreateInfo.BlockDetail) aCListenerS7S0300000_6.l0).h);
            urlBuilder.addParam("mega_object", ((RoomCreateInfo.BlockDetail) aCListenerS7S0300000_6.l0).n);
            ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).ecOpenSchema(((PreviewBlockInfoWidget) aCListenerS7S0300000_6.l1).getContext(), urlBuilder.toString(), new Bundle());
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        RoomCreateInfo.BlockDetail blockDetail = (RoomCreateInfo.BlockDetail) aCListenerS7S0300000_6.l0;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS7S0300000_6.l2;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        map.put("anchor_id", currentUserIdStr);
        map.put("intercept_type", String.valueOf(blockDetail.b));
        map.put("type", objectRef.element);
        Map<String, String> map2 = blockDetail.l;
        if (map2 != null) {
            map.putAll(map2);
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_live_intercept_notify_click", map, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.v2.com3.comp.afterview.PreviewBlockInfoWidget$bindClickAndEvent$1", "com_bytedance_android_live_broadcast_preview_v2_component_comp_afterview_PreviewBlockInfoWidget$bindClickAndEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        boolean zIsLiveTypeAudio;
        IRoom value;
        String buttonText;
        String simpleName = null;
        String str = "anchor";
        if (((C295630Bba) aCListenerS7S0300000_6.l0).LIZ.getSearchType() == 1) {
            IWaitingListUser waitingInfo = ((C295630Bba) aCListenerS7S0300000_6.l0).LIZ.getWaitingInfo();
            if (waitingInfo != null) {
                waitingInfo.setHasApplied(true);
            }
            C295580BbV c295580BbV = (C295580BbV) aCListenerS7S0300000_6.l1;
            c295580BbV.a.Mj(((C295630Bba) aCListenerS7S0300000_6.l0).LIZ, c295580BbV.getAdapterPosition());
            IWaitingListUser waitingInfo2 = ((C295630Bba) aCListenerS7S0300000_6.l0).LIZ.getWaitingInfo();
            if (waitingInfo2 != null) {
                buttonText = waitingInfo2.getButtonText();
            } else {
                buttonText = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(buttonText, C1621630sBy.LJJIII(R.string.__res_0x7f11a1b5));
            String idString = ((IBaseUser) aCListenerS7S0300000_6.l2).getIdString();
            if (!C307660Buz.LIZLLL()) {
                str = "administrator";
            }
            C295180Bar.LJJIFFI(idString, str, null, "invite_search", false, "", "", "null", "", false, null, zAreEqual, MapsKt__MapsKt.emptyMap());
        } else {
            ILinkPlayerInfoBridge inviteInfo = ((C295630Bba) aCListenerS7S0300000_6.l0).LIZ.getInviteInfo();
            if (inviteInfo != null) {
                inviteInfo.setHasInvited(true);
            }
            C295580BbV c295580BbV2 = (C295580BbV) aCListenerS7S0300000_6.l1;
            c295580BbV2.a.Ep(((C295630Bba) aCListenerS7S0300000_6.l0).LIZ, c295580BbV2.getAdapterPosition());
            ILinkPlayerInfoBridge inviteInfo2 = ((C295630Bba) aCListenerS7S0300000_6.l0).LIZ.getInviteInfo();
            boolean zIsActive = false;
            if (inviteInfo2 != null && inviteInfo2.getInviteeType() == 2) {
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    zIsLiveTypeAudio = value.isLiveTypeAudio();
                } else {
                    zIsLiveTypeAudio = false;
                }
                String idString2 = ((IBaseUser) aCListenerS7S0300000_6.l2).getIdString();
                ILinkPlayerInfoBridge inviteInfo3 = ((C295630Bba) aCListenerS7S0300000_6.l0).LIZ.getInviteInfo();
                if (inviteInfo3 != null) {
                    zIsActive = inviteInfo3.isActive();
                }
                C295180Bar.LJIIL(zIsLiveTypeAudio, idString2, zIsActive, "invite_search", false, null, 96);
            } else {
                if (!C307660Buz.LIZLLL()) {
                    str = "administrator";
                }
                C295180Bar.LJII(-1, str, ((IBaseUser) aCListenerS7S0300000_6.l2).getIdString(), "invite_search");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.vie20.TalkRoomSearchResultViewBinder$ResultViewHolder$onBindViewHolder$1", "com_bytedance_android_live_liveinteract_linkpanel_viewbinder_TalkRoomSearchResultViewBinder$ResultViewHolder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        Object objCreateFailure;
        Object objCreateFailure2;
        String simpleName = null;
        if (!DoubleClickUtil.isDoubleClick(((C284290AyO) aCListenerS7S0300000_6.l0).getId(), 2000L) && System.currentTimeMillis() - C0B45.LIZ > 2000) {
            C0B45.LIZ = System.currentTimeMillis();
            C284290AyO c284290AyO = (C284290AyO) aCListenerS7S0300000_6.l0;
            c284290AyO.getClass();
            HashMap map = new HashMap();
            map.putAll(c284290AyO.f);
            map.put("is_aladdin", ProfileManager.VERSION);
            map.put("button_type", "click_detail");
            C2359291HGy.LIZLLL().sendLogNoPrefix("search_result_click", map, new Object[0]);
            String formatSchema = ((C284290AyO) aCListenerS7S0300000_6.l0).e.getFormatSchema();
            if (formatSchema != null) {
                FormatAvatarListCardData formatAvatarListCardData = (FormatAvatarListCardData) aCListenerS7S0300000_6.l1;
                C284290AyO c284290AyO2 = (C284290AyO) aCListenerS7S0300000_6.l0;
                ArrayList arrayList = (ArrayList) aCListenerS7S0300000_6.l2;
                if (!formatAvatarListCardData.getFirstClick()) {
                    c284290AyO2.getClass();
                    try {
                        Uri uri = Uri.parse(formatSchema);
                        Intrinsics.checkNotNull(uri);
                        objCreateFailure2 = SchemaUtilsKt.removeQueryParameterSafely(uri, "sayhi_data").buildUpon().build().toString();
                        Intrinsics.checkNotNullExpressionValue(objCreateFailure2, "toString(...)");
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.for.sea.for10", "remsayhidfsc", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    String str = (String) objCreateFailure2;
                    if (str != null) {
                        formatSchema = str;
                    }
                } else {
                    String formatId = formatAvatarListCardData.getFormatId();
                    if (formatId != null && formatId.length() > 0) {
                        arrayList.add(formatId);
                    }
                }
                formatAvatarListCardData.setFirstClick(false);
                c284290AyO2.getClass();
                try {
                    Uri uri2 = Uri.parse(formatSchema);
                    JSONObject jSONObject = new JSONObject(URLDecoder.decode(uri2.getQueryParameter("log_extra")));
                    jSONObject.put("search_id", c284290AyO2.g.get("search_id"));
                    jSONObject.put("search_keyword", c284290AyO2.g.get("search_keyword"));
                    Intrinsics.checkNotNull(uri2);
                    objCreateFailure = SchemaUtilsKt.removeQueryParameterSafely(uri2, "log_extra").buildUpon().appendQueryParameter("log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
                    Intrinsics.checkNotNullExpressionValue(objCreateFailure, "toString(...)");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.for.sea.for10", "aplex", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str2 = (String) objCreateFailure;
                if (str2 != null) {
                    formatSchema = str2;
                }
                IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
                if (iHostAction != null) {
                    iHostAction.handleSchema(c284290AyO2.getContext(), formatSchema, new Bundle());
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.sea.FormatSearchAvatarListItem$bindData$3", "com_bytedance_android_format_search_FormatSearchAvatarListItem$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$64(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String idStr;
        Object obj;
        C2284211EMe c2284211EMe;
        C0B2H c0b2h = (C0B2H) aCListenerS7S0300000_6.l0;
        Room room = (Room) aCListenerS7S0300000_6.l1;
        PopupWindow popupWindow = (PopupWindow) aCListenerS7S0300000_6.l2;
        String str = c0b2h.e.b;
        c0b2h.i2(c0b2h.c.LIZ.dislikeRoom(room.getId(), room.getOwnerUserIdString(), room.getRequestId(), str, str, room.getLog_pb()).map(new AFunctionS231S0000000_6(0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS272S0200000_6(c0b2h, room, 15), new AConsumerS94S0100000_6(c0b2h, 422)));
        String strLJ = c0b2h.e.b;
        if (strLJ.contains("live") && (c2284211EMe = c0b2h.j) != null) {
            strLJ = c2284211EMe.LJ();
        }
        HashMap map = new HashMap();
        map.put("enter_from_merge", "live_merge");
        if (room.getOwner() == null) {
            idStr = room.getOwnerUserIdString();
        } else {
            idStr = room.getOwner().getIdStr();
        }
        map.put("enter_method", "live_cover");
        if (!room.isReplay) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_live_recall", obj);
        map.put("log_pb", room.getLog_pb());
        map.put("anchor_id", String.valueOf(idStr));
        map.put("request_id", room.getRequestId());
        map.put("room_id", String.valueOf(room.getId()));
        map.put("event_belong", "live_interact");
        map.put("event_page", "live_cover");
        map.put("event_type", "core");
        map.put("event_module", strLJ);
        map.put("action_type", "click");
        map.put("to_user_id", String.valueOf(idStr));
        map.put("request_page", "long_press");
        map.put("vr_type", String.valueOf(room.getVRType()));
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = room.sceneTypeInfo;
        if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isLife()) {
            map.put("is_life", ProfileManager.VERSION);
        } else {
            map.put("is_life", "0");
        }
        RoomCart roomCart = room.roomCart;
        if (roomCart != null && roomCart.getShowCartExt() == 1) {
            map.put("is_ecom_live", ProfileManager.VERSION);
        } else {
            map.put("is_ecom_live", "0");
        }
        map.put("pk_id", String.valueOf(((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal().d0().LJ));
        map.put("connection_type", ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal().d0().LIZLLL);
        C921700Zz3.LJFF(map);
        C0B3N.LIZLLL("livesdk_dislike", map);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
    }

    public static void LIZ$27(ACListenerS7S0300000_6 aCListenerS7S0300000_6, View view) {
        String simpleName;
        List<Integer> list;
        final C0BM7 c0bm7 = (C0BM7) aCListenerS7S0300000_6.l0;
        if (!c0bm7.j) {
            C0BM5 c0bm5 = (C0BM5) aCListenerS7S0300000_6.l1;
            final int adapterPosition = c0bm5.getAdapterPosition();
            MediaModel mediaModel = (MediaModel) aCListenerS7S0300000_6.l2;
            if (adapterPosition >= 0 && c0bm7.g != null && (list = c0bm7.f) != null && adapterPosition < ((ArrayList) list).size()) {
                List<Integer> list2 = c0bm7.g;
                Intrinsics.checkNotNull(list2);
                int iIndexOf = ((ArrayList) list2).indexOf(Integer.valueOf(adapterPosition));
                if (iIndexOf >= 0) {
                    List<Integer> list3 = c0bm7.f;
                    Intrinsics.checkNotNull(list3);
                    ((ArrayList) list3).set(adapterPosition, -1);
                    TextView textView = c0bm5.b;
                    if (textView != null) {
                        textView.setText("");
                    }
                    TextView textView2 = c0bm5.b;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f0841e9);
                    }
                    final View view2 = c0bm5.d;
                    if (view2 != null) {
                        view2.animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0B87
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                view2.setVisibility(4);
                                view2.setAlpha(1.0f);
                                c0bm7.notifyItemChanged(adapterPosition);
                            }
                        }).start();
                    }
                    RemoteImageView remoteImageView = c0bm5.a;
                    if (remoteImageView != null) {
                        remoteImageView.animate().scaleY(1.0f).scaleX(1.0f).setDuration(300L).start();
                    }
                    List<String> list4 = c0bm7.h;
                    if (list4 != null) {
                        ((ArrayList) list4).remove(iIndexOf);
                    }
                    List<Integer> list5 = c0bm7.g;
                    if (list5 != null) {
                        ((ArrayList) list5).remove(Integer.valueOf(adapterPosition));
                    }
                    List<Integer> list6 = c0bm7.g;
                    Intrinsics.checkNotNull(list6);
                    int size = ((ArrayList) list6).size();
                    while (iIndexOf < size) {
                        List<Integer> list7 = c0bm7.g;
                        Intrinsics.checkNotNull(list7);
                        int iIntValue = ((Number) ((ArrayList) list7).get(iIndexOf)).intValue();
                        if (iIntValue >= 0) {
                            List<Integer> list8 = c0bm7.f;
                            Intrinsics.checkNotNull(list8);
                            if (iIntValue < ((ArrayList) list8).size()) {
                                List<Integer> list9 = c0bm7.f;
                                Intrinsics.checkNotNull(list9);
                                ((ArrayList) list9).set(iIntValue, Integer.valueOf(iIndexOf));
                            }
                        }
                        if (size != c0bm7.b - 1) {
                            c0bm7.notifyItemChanged(iIntValue);
                        }
                        iIndexOf++;
                    }
                    if (size == c0bm7.b - 1) {
                        if (c0bm7.d) {
                            c0bm7.notifyItemRangeChanged(0, c0bm7.e.size(), C0BM6.LIZ);
                        } else {
                            c0bm7.notifyDataSetChanged();
                        }
                    }
                    Function1<? super List<String>, Unit> function1 = c0bm7.l;
                    if (function1 != null) {
                        function1.invoke(c0bm7.h);
                    }
                } else {
                    List<Integer> list10 = c0bm7.g;
                    Intrinsics.checkNotNull(list10);
                    int size2 = ((ArrayList) list10).size();
                    int i = c0bm7.b;
                    if (size2 >= i) {
                        Context context = c0bm7.a;
                        DmtToast.makeNegativeToast(context, context.getString(R.string.__res_0x7f1113a1, Integer.valueOf(i))).show();
                    } else {
                        if (c0bm7.h == null) {
                            c0bm7.h = new ArrayList();
                        }
                        List<String> list11 = c0bm7.h;
                        if (list11 != null) {
                            String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                            ((ArrayList) list11).add(fileLocalUriPath);
                        }
                        List<Integer> list12 = c0bm7.g;
                        if (list12 != null) {
                            ((ArrayList) list12).add(Integer.valueOf(adapterPosition));
                        }
                        List<Integer> list13 = c0bm7.g;
                        Intrinsics.checkNotNull(list13);
                        int size3 = ((ArrayList) list13).size() - 1;
                        TextView textView3 = c0bm5.b;
                        if (textView3 != null) {
                            textView3.setText(String.valueOf(size3 + 1));
                        }
                        TextView textView4 = c0bm5.b;
                        if (textView4 != null) {
                            textView4.setBackgroundResource(R.drawable.__res_0x7f0841ea);
                        }
                        List<Integer> list14 = c0bm7.g;
                        Intrinsics.checkNotNull(list14);
                        final int size4 = ((ArrayList) list14).size();
                        List<Integer> list15 = c0bm7.f;
                        Intrinsics.checkNotNull(list15);
                        ((ArrayList) list15).set(adapterPosition, Integer.valueOf(size4 - 1));
                        RemoteImageView remoteImageView2 = c0bm5.a;
                        if (remoteImageView2 != null) {
                            remoteImageView2.animate().scaleY(1.1f).scaleX(1.1f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0BM4
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i2 = size4;
                                    C0BM7 c0bm72 = c0bm7;
                                    if (i2 == c0bm72.b) {
                                        if (c0bm72.d) {
                                            c0bm72.notifyItemRangeChanged(0, c0bm72.e.size(), C0BM6.LIZ);
                                        } else {
                                            c0bm72.notifyDataSetChanged();
                                        }
                                    } else {
                                        c0bm72.notifyItemChanged(adapterPosition);
                                    }
                                    C0BM7 c0bm73 = c0bm7;
                                    Function1<? super List<String>, Unit> function12 = c0bm73.l;
                                    if (function12 != null) {
                                        function12.invoke(c0bm73.h);
                                    }
                                }
                            }).start();
                        }
                        View view3 = c0bm5.d;
                        if (view3 != null) {
                            view3.setAlpha(0.0f);
                            view3.setVisibility(0);
                            view3.animate().alpha(1.0f).setDuration(300L).start();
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
                sb.append(aCListenerS7S0300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.ImageChooseAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS7S0300000_6(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
