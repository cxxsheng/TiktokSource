package Y;

import O.O;
import X.AbstractC21647719h2;
import X.AbstractC842700Wuv;
import X.AbstractC851310XLa;
import X.AbstractC858890Xfw;
import X.AnonymousClass1417;
import X.C01NO;
import X.C08P0;
import X.C09B9;
import X.C0G0B;
import X.C0LWW;
import X.C0UUU;
import X.C0WNN;
import X.C0WQL;
import X.C0WRB;
import X.C0X8N;
import X.C0X8O;
import X.C0XAX;
import X.C0XB4;
import X.C0XF5;
import X.C0XF8;
import X.C0XGI;
import X.C0XHT;
import X.C0XKL;
import X.C0XL1;
import X.C0XLI;
import X.C0XLP;
import X.C0XLT;
import X.C0XLU;
import X.C0XLX;
import X.C0XLY;
import X.C0XLZ;
import X.C0XMG;
import X.C0XNL;
import X.C0XOG;
import X.C0XOL;
import X.C0XP2;
import X.C0XP6;
import X.C0XPC;
import X.C0XW4;
import X.C0XW9;
import X.C0XX3;
import X.C0XX5;
import X.C0XX6;
import X.C0XX8;
import X.C0XX9;
import X.C0XXA;
import X.C0XXE;
import X.C0XXY;
import X.C0XYZ;
import X.C0XZ1;
import X.C0XZV;
import X.C0YOV;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1055690dTA;
import X.C1068460dnl;
import X.C10IO;
import X.C10W7;
import X.C1220130hkO;
import X.C1245604nL;
import X.C1489270okU;
import X.C1673020tWr;
import X.C1694890u68;
import X.C192188100p;
import X.C19289910Ry;
import X.C19312810aJ;
import X.C19460310y6;
import X.C1BQX;
import X.C20282814Hv;
import X.C2376509Cu;
import X.C2397141Ilx;
import X.C283600AxH;
import X.C3192015n;
import X.C566820M4v;
import X.C616740O0v;
import X.C776040UPn;
import X.C819590Vyk;
import X.C829030WXi;
import X.C829260WYf;
import X.C829270WYg;
import X.C831150WcI;
import X.C831170WcK;
import X.C831460Wcn;
import X.C832910Wf8;
import X.C838810Woe;
import X.C842030Wtq;
import X.C842180Wu5;
import X.C842350WuM;
import X.C842570Wui;
import X.C842580Wuj;
import X.C842590Wuk;
import X.C842600Wul;
import X.C842690Wuu;
import X.C842710Wuw;
import X.C843010WvQ;
import X.C843020WvR;
import X.C843030WvS;
import X.C843040WvT;
import X.C843060WvV;
import X.C843100WvZ;
import X.C843110Wva;
import X.C843120Wvb;
import X.C843710WwY;
import X.C844080Wx9;
import X.C844120WxD;
import X.C845903Cc;
import X.C846280X1r;
import X.C849310XDi;
import X.C849530XEe;
import X.C850490XHw;
import X.C850500XHx;
import X.C852130XOe;
import X.C852470XPm;
import X.C853060XRt;
import X.C853070XRu;
import X.C854410XWy;
import X.C858860Xft;
import X.C985103mQ;
import X.InterfaceC829820Wa9;
import X.InterfaceC831900WdV;
import X.InterfaceC842820Wv7;
import X.InterfaceC843090WvY;
import X.InterfaceC843780Wwf;
import X.InterfaceC848240X9f;
import X.InterfaceC849330XDk;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorFullscreenDialog;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorImageAdapter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.brightness.LiveBrightnessService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.caijing.sdk.biz.ccm.api.host.ICJSideBarListener;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.TrackType;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.ClassroomRoundImageView;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.vm.EPSeekbarTrackEvent;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.challenge.ui.title.FormatTitleBarWidget;
import com.ss.android.ugc.aweme.cjpay.hostimpl.ccm.ProfileSideBarCcmComponent;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.ImagePresenter;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.ImagePresenter$1$2$1;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageIconEntity;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageIconEntity$handleInputHide$2$1$1;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxBottomView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.blocking.ModifyType;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalGuidePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalVisiblePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuActionBubble;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListLandscapePanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListPortraitPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuLandscapeSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuSurfaceViewCompat;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanPlayWidget;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.aweme.following.group.FollowGroupDetailActivity;
import com.ss.android.ugc.aweme.following.group.FollowGroupSelectFragment;
import com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment;
import com.ss.android.ugc.aweme.following.group.FollowingCustomGroupFragment;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.following.group.QueryFollowingGroupListResponse;
import com.ss.android.ugc.aweme.following.group.UpdateFollowingGroupResponse;
import com.ss.android.ugc.aweme.following.group.adapter.FollowingGroupDetailAdapter;
import com.ss.android.ugc.aweme.following.group.view.IndexView;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupSelectViewModel;
import com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeMixPanelFragment;
import com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent;
import com.ss.android.ugc.aweme.miniluna.collection.MDLunaOtherCollectFragment;
import com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanel;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelListLoadingPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelPagerPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.RootLoadingPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.RootMetaRequestPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.view.PanelVacantView;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.SeqViewHolder;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.SeqViewModel;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.SplitScreenBottomSheetDialog;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumVideoViewHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfilePagerInfo;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameUser;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileCommonTitleBarButton;
import com.ss.android.ugc.aweme.search.ai.entrance.sidebar.SearchAiSideBarComponent;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleDeletePresenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListActivity;
import com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListViewHolder;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.banner.BaseSideBarBannerComponent;
import com.ss.android.ugc.aweme.sidebar.business.activity.ActivitySideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager;
import com.ss.android.ugc.aweme.sidebar.component.BaseListCellComponentProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.component.DefaultSideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoComponent;
import com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent;
import com.ss.android.ugc.aweme.sidebar.component.playlet.SideBarPlayletComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.RecentlyHistoryComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUsersComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeSendBottomDialog;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS48S0100100_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class AObjectS158S0100000_20 implements Observer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void onChanged$21(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((Function1) aObjectS158S0100000_20.l0).invoke(obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
            case 65:
                onChanged$65(this, obj);
                break;
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
            case 68:
                onChanged$68(this, obj);
                break;
            case 69:
                onChanged$69(this, obj);
                break;
            case 70:
                onChanged$70(this, obj);
                break;
            case 71:
                onChanged$71(this, obj);
                break;
            case 72:
                onChanged$72(this, obj);
                break;
            case 73:
                onChanged$73(this, obj);
                break;
            case 74:
                onChanged$74(this, obj);
                break;
            case 75:
                onChanged$75(this, obj);
                break;
            case 76:
                onChanged$76(this, obj);
                break;
            case 77:
                onChanged$77(this, obj);
                break;
            case 78:
                onChanged$78(this, obj);
                break;
            case 79:
                onChanged$79(this, obj);
                break;
            case 80:
                onChanged$80(this, obj);
                break;
            case 81:
                onChanged$81(this, obj);
                break;
            case 82:
                onChanged$82(this, obj);
                break;
            case 83:
                onChanged$83(this, obj);
                break;
            case 84:
                onChanged$84(this, obj);
                break;
            case 85:
                onChanged$85(this, obj);
                break;
            case 86:
                onChanged$86(this, obj);
                break;
            case 87:
                onChanged$87(this, obj);
                break;
            case 88:
                onChanged$88(this, obj);
                break;
            case 89:
                onChanged$89(this, obj);
                break;
            case 90:
                onChanged$90(this, obj);
                break;
            case 91:
                onChanged$91(this, obj);
                break;
            case 92:
                onChanged$92(this, obj);
                break;
            case 93:
                onChanged$93(this, obj);
                break;
            case 94:
                onChanged$94(this, obj);
                break;
            case 95:
                onChanged$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onChanged$96(this, obj);
                break;
            case 97:
                onChanged$97(this, obj);
                break;
            case 98:
                onChanged$98(this, obj);
                break;
            case 99:
                onChanged$99(this, obj);
                break;
            case 100:
                onChanged$100(this, obj);
                break;
            case 101:
                onChanged$101(this, obj);
                break;
            case 102:
                onChanged$102(this, obj);
                break;
            case 103:
                onChanged$103(this, obj);
                break;
            case 104:
                onChanged$104(this, obj);
                break;
            case 105:
                onChanged$105(this, obj);
                break;
            case 106:
                onChanged$106(this, obj);
                break;
            case 107:
                onChanged$107(this, obj);
                break;
            case 108:
                onChanged$108(this, obj);
                break;
            case 109:
                onChanged$109(this, obj);
                break;
            case 110:
                onChanged$110(this, obj);
                break;
            case 111:
                onChanged$111(this, obj);
                break;
            case 112:
                onChanged$112(this, obj);
                break;
            case 113:
                onChanged$113(this, obj);
                break;
            case 114:
                onChanged$114(this, obj);
                break;
            case 115:
                onChanged$115(this, obj);
                break;
            case 116:
                onChanged$116(this, obj);
                break;
            case 117:
                onChanged$117(this, obj);
                break;
            case 118:
                onChanged$118(this, obj);
                break;
            case 119:
                onChanged$119(this, obj);
                break;
            case 120:
                onChanged$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onChanged$121(this, obj);
                break;
            case 122:
                onChanged$122(this, obj);
                break;
            case 123:
                onChanged$123(this, obj);
                break;
            case 124:
                onChanged$124(this, obj);
                break;
            case 125:
                onChanged$125(this, obj);
                break;
            case 126:
                onChanged$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                onChanged$127(this, obj);
                break;
            case 128:
                onChanged$128(this, obj);
                break;
            case 129:
                onChanged$129(this, obj);
                break;
            case 130:
                onChanged$130(this, obj);
                break;
            case 131:
                onChanged$131(this, obj);
                break;
            case 132:
                onChanged$132(this, obj);
                break;
            case 133:
                onChanged$133(this, obj);
                break;
            case 134:
                onChanged$134(this, obj);
                break;
            case 135:
                onChanged$135(this, obj);
                break;
            case 136:
                onChanged$136(this, obj);
                break;
            case 137:
                onChanged$137(this, obj);
                break;
            case 138:
                onChanged$138(this, obj);
                break;
            case 139:
                onChanged$139(this, obj);
                break;
            case 140:
                onChanged$140(this, obj);
                break;
            case 141:
                onChanged$141(this, obj);
                break;
            case 142:
                onChanged$142(this, obj);
                break;
            case 143:
                onChanged$143(this, obj);
                break;
            case 144:
                onChanged$144(this, obj);
                break;
            case 145:
                onChanged$145(this, obj);
                break;
            case 146:
                onChanged$146(this, obj);
                break;
        }
    }

    public static final void onChanged$118(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((RecommendGameComponent) aObjectS158S0100000_20.l0).LJJLIIIIJ();
    }

    public static final void onChanged$119(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((RecommendGameComponent) aObjectS158S0100000_20.l0).LJJLIIIIJ();
    }

    public static final void onChanged$56(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((SplitListBasePresenter) aObjectS158S0100000_20.l0).Z();
    }

    public static final void onChanged$58(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((C849310XDi) aObjectS158S0100000_20.l0).a0();
    }

    public static final void onChanged$64(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((BottomEpisodePanel) aObjectS158S0100000_20.l0).dismissAllowingStateLoss();
    }

    public static final void onChanged$68(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((RootMetaRequestPresenter) aObjectS158S0100000_20.l0).LLJL();
    }

    public static final void onChanged$72(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((C0WQL) aObjectS158S0100000_20.l0).W();
    }

    public AObjectS158S0100000_20(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void onChanged$102(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num = (Integer) obj;
        C853060XRt c853060XRt = (C853060XRt) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(num);
        c853060XRt.g = num.intValue();
    }

    public static final void onChanged$103(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num = (Integer) obj;
        C853060XRt c853060XRt = (C853060XRt) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(num);
        c853060XRt.f = num.intValue();
    }

    public static final void onChanged$104(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num = (Integer) obj;
        C853070XRu c853070XRu = (C853070XRu) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(num);
        c853070XRu.f = num.intValue();
    }

    public static final void onChanged$105(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num = (Integer) obj;
        C853070XRu c853070XRu = (C853070XRu) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(num);
        c853070XRu.e = num.intValue();
    }

    public static final void onChanged$113(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        AssetInfoComponent assetInfoComponent = (AssetInfoComponent) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(str);
        assetInfoComponent.LJJLIIIIJ(str, false);
    }

    public static final void onChanged$114(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        MyCollectComponent myCollectComponent = (MyCollectComponent) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(str);
        myCollectComponent.LJJL(str, false);
    }

    public static final void onChanged$116(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        SideBarPlayletComponent sideBarPlayletComponent = (SideBarPlayletComponent) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(str);
        sideBarPlayletComponent.LJJJLZIJ(str);
    }

    public static final void onChanged$117(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        RecommendGameComponent recommendGameComponent = (RecommendGameComponent) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(str);
        recommendGameComponent.LJJLIIIJ(str, false);
    }

    public static final void onChanged$120(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        RecentlyHistoryComponent recentlyHistoryComponent = (RecentlyHistoryComponent) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(str);
        recentlyHistoryComponent.LJJLI(str, false);
    }

    public static final void onChanged$121(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        RecentlyHistoryComponent recentlyHistoryComponent = (RecentlyHistoryComponent) aObjectS158S0100000_20.l0;
        recentlyHistoryComponent.LJJL(recentlyHistoryComponent.r.getItemCount(), true);
    }

    public static final void onChanged$122(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        RecentlyHistoryComponent recentlyHistoryComponent = (RecentlyHistoryComponent) aObjectS158S0100000_20.l0;
        recentlyHistoryComponent.LJJL(recentlyHistoryComponent.r.getItemCount(), true);
    }

    public static final void onChanged$126(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        C0XGI c0xgi = ((C829030WXi) aObjectS158S0100000_20.l0).f2370t;
        if (c0xgi != null) {
            c0xgi.LIZLLL(str);
        }
    }

    public static final void onChanged$130(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SideBarEntryAnimManager) aObjectS158S0100000_20.l0).LIZ();
        }
    }

    public static final void onChanged$131(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SideBarEntryAnimManager) aObjectS158S0100000_20.l0).LIZ();
        }
    }

    public static final void onChanged$132(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SideBarEntryAnimManager) aObjectS158S0100000_20.l0).LIZ();
        }
    }

    public static final void onChanged$143(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((InterfaceC831900WdV) aObjectS158S0100000_20.l0).LIZ((Configuration) obj);
    }

    public static final void onChanged$66(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        MetaInfo2 metaInfo2 = (MetaInfo2) obj;
        PanelPagerPresenter panelPagerPresenter = (PanelPagerPresenter) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(metaInfo2);
        panelPagerPresenter.LLJL(metaInfo2);
    }

    public static final void onChanged$70(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        ((SplitScreenBottomSheetDialog) aObjectS158S0100000_20.l0).checkOrientation();
    }

    public static final void onChanged$80(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C19289910Ry c19289910Ry = (C19289910Ry) obj;
        ((PandaMoles) aObjectS158S0100000_20.l0).LJLLI(c19289910Ry.LIZJ, c19289910Ry.LIZ, c19289910Ry.LIZIZ);
    }

    public static final void onChanged$9(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C843030WvS c843030WvS = (C843030WvS) obj;
        EPSeekBar ePSeekBar = ((C843120Wvb) aObjectS158S0100000_20.l0).e;
        if (ePSeekBar != null) {
            ePSeekBar.onTouchEvent(c843030WvS.LIZ);
        }
    }

    public AObjectS158S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C20282814Hv c20282814Hv = (C20282814Hv) aObjectS158S0100000_20.l0;
        if (c20282814Hv.h != null) {
            c20282814Hv.vV();
        }
        C20282814Hv c20282814Hv2 = (C20282814Hv) aObjectS158S0100000_20.l0;
        C831460Wcn c831460Wcn = c20282814Hv2.h;
        if (c831460Wcn != null && c20282814Hv2.wV()) {
            c831460Wcn.LIZLLL();
        }
    }

    public static final void onChanged$10(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        DuxTextView duxTextView;
        C843060WvV c843060WvV = (C843060WvV) obj;
        if (c843060WvV.LIZIZ && (duxTextView = ((C843100WvZ) aObjectS158S0100000_20.l0).e) != null) {
            duxTextView.setText(C0LWW.LIZIZ(c843060WvV.LIZ));
        }
    }

    public static final void onChanged$115(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        int i;
        View viewLJJ = BaseSideBarCellComponent.LJJ((C852130XOe) aObjectS158S0100000_20.l0);
        if (viewLJJ != null) {
            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                i = 0;
            } else {
                i = 8;
            }
            viewLJJ.setVisibility(i);
        }
    }

    public static final void onChanged$123(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        if (SettingServiceImpl.LIZ().hasFrequentlyVisitedPermission()) {
            RecentlyUsersComponent recentlyUsersComponent = (RecentlyUsersComponent) aObjectS158S0100000_20.l0;
            Intrinsics.checkNotNull(str);
            recentlyUsersComponent.LJJLI(str, false);
        }
    }

    public static final void onChanged$124(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = ((RecentlyUsersComponent) aObjectS158S0100000_20.l0).LJJIII();
        if (interfaceC829820Wa9LJJIII != null && interfaceC829820Wa9LJJIII.LJIILIIL()) {
            RecentlyUsersComponent recentlyUsersComponent = (RecentlyUsersComponent) aObjectS158S0100000_20.l0;
            recentlyUsersComponent.LJJJLZIJ(recentlyUsersComponent.r.a, true);
        }
    }

    public static final void onChanged$125(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = ((RecentlyUsersComponent) aObjectS158S0100000_20.l0).LJJIII();
        if (interfaceC829820Wa9LJJIII != null && interfaceC829820Wa9LJJIII.LJIILIIL()) {
            RecentlyUsersComponent recentlyUsersComponent = (RecentlyUsersComponent) aObjectS158S0100000_20.l0;
            recentlyUsersComponent.LJJJLZIJ(recentlyUsersComponent.r.a, true);
        }
    }

    public static final void onChanged$134(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            AbstractGenericEffectView abstractGenericEffectView = (AbstractGenericEffectView) aObjectS158S0100000_20.l0;
            if (bool.booleanValue()) {
                abstractGenericEffectView.A.onNext(new C0WNN() { // from class: X.0WNP
                });
            } else {
                abstractGenericEffectView.getClass();
            }
        }
    }

    public static final void onChanged$14(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        ICJSideBarListener iCJSideBarListener = ((ProfileSideBarCcmComponent) aObjectS158S0100000_20.l0).q;
        if (iCJSideBarListener != null) {
            Intrinsics.checkNotNull(str);
            iCJSideBarListener.onRefreshData(str);
        }
    }

    public static final void onChanged$142(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C854410XWy) aObjectS158S0100000_20.l0).setBackgroundResource(R.drawable.__res_0x7f08249d);
        } else {
            ((C854410XWy) aObjectS158S0100000_20.l0).setBackgroundResource(R.drawable.__res_0x7f08249e);
        }
    }

    public static final void onChanged$144(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        TagLayout tagLayout = ((C1673020tWr) aObjectS158S0100000_20.l0).D;
        if (tagLayout != null && (viewPropertyAnimatorAnimate = tagLayout.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null) {
            viewPropertyAnimatorAlpha.setDuration(100L);
            viewPropertyAnimatorAlpha.start();
        }
    }

    public static final void onChanged$15(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((ImagePresenter) aObjectS158S0100000_20.l0).LJIIL();
        C842030Wtq c842030Wtq = C842030Wtq.LIZ;
        ImagePresenter$1$2$1 imagePresenter$1$2$1 = new ImagePresenter$1$2$1((ImagePresenter) aObjectS158S0100000_20.l0);
        c842030Wtq.getClass();
        C842030Wtq.LIZLLL.remove(imagePresenter$1$2$1);
    }

    public static final void onChanged$2(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C20282814Hv c20282814Hv = (C20282814Hv) aObjectS158S0100000_20.l0;
        if (c20282814Hv.h != null) {
            c20282814Hv.vV();
        }
        C20282814Hv c20282814Hv2 = (C20282814Hv) aObjectS158S0100000_20.l0;
        if (c20282814Hv2.h != null) {
            c20282814Hv2.wV();
        }
    }

    public static final void onChanged$22(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DanVerticalVisiblePresenter danVerticalVisiblePresenter = (DanVerticalVisiblePresenter) aObjectS158S0100000_20.l0;
            if (!danVerticalVisiblePresenter.g) {
                DanVerticalGuidePresenter danVerticalGuidePresenter = danVerticalVisiblePresenter.d;
                if (danVerticalGuidePresenter != null) {
                    danVerticalGuidePresenter.a0();
                }
                ((DanVerticalVisiblePresenter) aObjectS158S0100000_20.l0).U();
            }
        }
    }

    public static final void onChanged$23(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0XAX c0xax = (C0XAX) aObjectS158S0100000_20.l0;
            if (!c0xax.e) {
                c0xax.U();
            }
        }
    }

    public static final void onChanged$29(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        DanPlayWidget danPlayWidget = ((DanmakuModule.Presenter) aObjectS158S0100000_20.l0).e;
        if (danPlayWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("danPlayWidget");
            danPlayWidget = null;
        }
        danPlayWidget.LIZJ(Intrinsics.areEqual(obj, Boolean.TRUE));
    }

    public static final void onChanged$30(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ = ((DanmakuSurfaceViewCompat) aObjectS158S0100000_20.l0).LIZ();
        if (danmakuSurfaceViewRenderAdapterLIZ != null) {
            boolean z = !bool.booleanValue();
            C0XB4 c0xb4 = danmakuSurfaceViewRenderAdapterLIZ.u;
            if (c0xb4 != null) {
                c0xb4.LIZJ = z;
                c0xb4.LIZ();
            }
        }
    }

    public static final void onChanged$31(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ = ((DanmakuSurfaceViewCompat) aObjectS158S0100000_20.l0).LIZ();
        if (danmakuSurfaceViewRenderAdapterLIZ != null) {
            Intrinsics.checkNotNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            C0XB4 c0xb4 = danmakuSurfaceViewRenderAdapterLIZ.u;
            if (c0xb4 != null) {
                c0xb4.LIZIZ = zBooleanValue;
                c0xb4.LIZ();
            }
        }
    }

    public static final void onChanged$32(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                PadPIPComponent.LLILLJJLI((PadPIPComponent) aObjectS158S0100000_20.l0, true, true, 4);
                ALog.i("PadPIPComponent", "pausePlay by observer");
            }
        }
    }

    public static final void onChanged$33(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                ((PadPIPComponent) aObjectS158S0100000_20.l0).LLILZIL();
                ALog.i("PadPIPComponent", "resumePlay by observer");
            }
        }
    }

    public static final void onChanged$48(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        QueryFollowingGroupListResponse queryFollowingGroupListResponse = (QueryFollowingGroupListResponse) obj;
        C0XOG c0xog = ((SelfFollowingRelationFragment) aObjectS158S0100000_20.l0).A;
        if (c0xog != null) {
            c0xog.LIZJ((int) queryFollowingGroupListResponse.getTotal());
        }
    }

    public static final void onChanged$49(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XL1 c0xl1 = (C0XL1) obj;
        if (!C3192015n.LIZ) {
            SelfFollowingRelationFragment selfFollowingRelationFragment = (SelfFollowingRelationFragment) aObjectS158S0100000_20.l0;
            Intrinsics.checkNotNull(c0xl1);
            C0XOG c0xog = selfFollowingRelationFragment.A;
            if (c0xog != null) {
                c0xog.LIZ(c0xl1);
            }
        }
    }

    public static final void onChanged$51(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ValueAnimator) aObjectS158S0100000_20.l0).resume();
        } else {
            ((ValueAnimator) aObjectS158S0100000_20.l0).cancel();
        }
    }

    public static final void onChanged$61(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        RecentlyUseAppsComponent recentlyUseAppsComponent = (RecentlyUseAppsComponent) aObjectS158S0100000_20.l0;
        recentlyUseAppsComponent.LJJLIIJ(recentlyUseAppsComponent.r.getItemCount(), true);
        ((RecentlyUseAppsComponent) aObjectS158S0100000_20.l0).LJJLJ(0L);
    }

    public static final void onChanged$62(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        RecentlyUseAppsComponent recentlyUseAppsComponent = (RecentlyUseAppsComponent) aObjectS158S0100000_20.l0;
        recentlyUseAppsComponent.LJJLIIJ(recentlyUseAppsComponent.r.getItemCount(), true);
        ((RecentlyUseAppsComponent) aObjectS158S0100000_20.l0).LJJLJ(0L);
    }

    public static final void onChanged$95(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        TimonPermissionManagerListFragment timonPermissionManagerListFragment = (TimonPermissionManagerListFragment) aObjectS158S0100000_20.l0;
        String str = timonPermissionManagerListFragment.j;
        Intrinsics.checkNotNull(bool);
        timonPermissionManagerListFragment.uV(str, bool.booleanValue());
    }

    public static final void onChanged$96(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        TimonPermissionManagerListFragment timonPermissionManagerListFragment = (TimonPermissionManagerListFragment) aObjectS158S0100000_20.l0;
        String str = timonPermissionManagerListFragment.h;
        Intrinsics.checkNotNull(bool);
        timonPermissionManagerListFragment.uV(str, bool.booleanValue());
    }

    public static final void onChanged$97(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        TimonPermissionManagerListFragment timonPermissionManagerListFragment = (TimonPermissionManagerListFragment) aObjectS158S0100000_20.l0;
        String str = timonPermissionManagerListFragment.k;
        Intrinsics.checkNotNull(bool);
        timonPermissionManagerListFragment.uV(str, bool.booleanValue());
    }

    public static final void onChanged$11(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        EPSeekbarTrackEvent ePSeekbarTrackEvent = ((C842350WuM) obj).LIZ;
        if (ePSeekbarTrackEvent != null) {
            int i = C842590Wuk.LIZ[ePSeekbarTrackEvent.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((C843100WvZ) aObjectS158S0100000_20.l0).getView().setVisibility(8);
                    return;
                }
                return;
            }
            ((C843100WvZ) aObjectS158S0100000_20.l0).getView().setVisibility(0);
        }
    }

    public static final void onChanged$111(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XF8 c0xf8;
        if ((obj instanceof C0XF8) && (c0xf8 = (C0XF8) obj) != null) {
            BaseListCellComponentProxy baseListCellComponentProxy = (BaseListCellComponentProxy) aObjectS158S0100000_20.l0;
            if (c0xf8.LIZIZ) {
                baseListCellComponentProxy.LJJI("render_dot");
                return;
            }
            baseListCellComponentProxy.LJIJJ("render_dot");
            Keva keva = C838810Woe.LIZ;
            String businessId = baseListCellComponentProxy.LIZIZ.LIZJ;
            long j = ((C0XF8) obj).LIZ;
            Intrinsics.checkNotNullParameter(businessId, "businessId");
            Keva keva2 = C838810Woe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dot_tip_has_shown_");
            sb.append(businessId);
            keva2.storeLong(StringBuilderCache.release(sb), j);
        }
    }

    public static final void onChanged$13(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Challenge challenge = (Challenge) obj;
        DmtTextView dmtTextView = ((FormatTitleBarWidget) aObjectS158S0100000_20.l0).n;
        if (dmtTextView != null) {
            Object[] objArr = new Object[1];
            String challengeName = challenge.getChallengeName();
            if (challengeName == null) {
                challengeName = "";
            }
            objArr[0] = challengeName;
            String str = String.format("#%s", Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView.setText(str);
        }
    }

    public static final void onChanged$135(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        if (!Intrinsics.areEqual(str, ((AbstractSearchViewContainer) aObjectS158S0100000_20.l0).LJ().getText().toString())) {
            ((AbstractSearchViewContainer) aObjectS158S0100000_20.l0).LJ().setText(str);
        }
    }

    public static final void onChanged$137(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str;
        String str2;
        C846280X1r c846280X1r = (C846280X1r) obj;
        String str3 = null;
        if (c846280X1r != null) {
            str = c846280X1r.LIZ;
        } else {
            str = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            String str4 = ((GoldLikeSendBottomDialog) aObjectS158S0100000_20.l0).aid;
            if (c846280X1r != null) {
                str2 = c846280X1r.LIZ;
            } else {
                str2 = null;
            }
            if (TextUtils.equals(str4, str2)) {
                ((GoldLikeSendBottomDialog) aObjectS158S0100000_20.l0).setConfirmed(true);
                GoldLikeSendBottomDialog goldLikeSendBottomDialog = (GoldLikeSendBottomDialog) aObjectS158S0100000_20.l0;
                if (c846280X1r != null) {
                    str3 = c846280X1r.LIZIZ;
                }
                goldLikeSendBottomDialog.lottieToast = str3;
                goldLikeSendBottomDialog.doTranslationAnimation();
            }
        }
    }

    public static final void onChanged$138(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        C0XX3 c0xx3 = (C0XX3) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(bool);
        c0xx3.c = bool.booleanValue();
        if (bool.booleanValue()) {
            ((C0XX3) aObjectS158S0100000_20.l0).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
        } else {
            ((C0XX3) aObjectS158S0100000_20.l0).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
        }
    }

    public static final void onChanged$16(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        QmiHandler.removeMessages2(((ImageIconEntity) aObjectS158S0100000_20.l0).LJIIIIZZ(), 100);
        ((ImageIconEntity) aObjectS158S0100000_20.l0).LJIIIZ();
        C842030Wtq c842030Wtq = C842030Wtq.LIZ;
        ImageIconEntity$handleInputHide$2$1$1 imageIconEntity$handleInputHide$2$1$1 = new ImageIconEntity$handleInputHide$2$1$1((ImageIconEntity) aObjectS158S0100000_20.l0);
        c842030Wtq.getClass();
        C842030Wtq.LIZLLL.remove(imageIconEntity$handleInputHide$2$1$1);
    }

    public static final void onChanged$18(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        final View coverView;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        SearchAdLynxBottomView searchAdLynxBottomView = ((C0YOV) aObjectS158S0100000_20.l0).LJ;
        if (searchAdLynxBottomView != null && (coverView = searchAdLynxBottomView.getCoverView()) != null) {
            coverView.setAlpha(1.0f);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = coverView.animate();
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null) {
                duration.withEndAction(new Runnable() { // from class: X.0Wdz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        coverView.setVisibility(8);
                    }
                });
            }
        }
    }

    public static final void onChanged$19(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        View coverView;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        SearchAdLynxBottomView searchAdLynxBottomView = ((C0YOV) aObjectS158S0100000_20.l0).LJ;
        if (searchAdLynxBottomView != null && (coverView = searchAdLynxBottomView.getCoverView()) != null) {
            coverView.setAlpha(0.0f);
            coverView.setVisibility(0);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = coverView.animate();
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null) {
                duration.start();
            }
        }
    }

    public static final void onChanged$20(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        MusicLoadingDialog musicLoadingDialog = ((MDCollectFragment) aObjectS158S0100000_20.l0).r;
        if (musicLoadingDialog != null) {
            musicLoadingDialog.hide();
        }
        Context context = ((MDCollectFragment) aObjectS158S0100000_20.l0).getContext();
        if (context != null) {
            UIUtils.displayToast(context, context.getResources().getString(R.string.__res_0x7f115738));
        }
    }

    public static final void onChanged$24(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0X8N c0x8n;
        C0X8O c0x8o = (C0X8O) obj;
        InterfaceC848240X9f interfaceC848240X9f = null;
        if (c0x8o != null) {
            interfaceC848240X9f = c0x8o.LIZIZ;
        }
        if ((interfaceC848240X9f instanceof C0X8N) && (c0x8n = (C0X8N) interfaceC848240X9f) != null) {
            DanmakuBlockingWordsListLandscapePanel danmakuBlockingWordsListLandscapePanel = (DanmakuBlockingWordsListLandscapePanel) aObjectS158S0100000_20.l0;
            if (c0x8n.LIZ != ModifyType.CHANGE || !Intrinsics.areEqual(c0x8n.LIZJ, c0x8n.LIZIZ)) {
                danmakuBlockingWordsListLandscapePanel.getDanConfigAdapter().LIZLLL(C0X8N.LIZ(c0x8n, c0x8o.LIZ.toString()));
                danmakuBlockingWordsListLandscapePanel.processShieldWord();
            }
        }
    }

    public static final void onChanged$26(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        DanmakuLandscapeSettingPanel danmakuLandscapeSettingPanel = (DanmakuLandscapeSettingPanel) aObjectS158S0100000_20.l0;
        danmakuLandscapeSettingPanel.onAlphaChanged(danmakuLandscapeSettingPanel.getDanConfigAdapter().getAlpha(), false, false);
        DanmakuLandscapeSettingPanel danmakuLandscapeSettingPanel2 = (DanmakuLandscapeSettingPanel) aObjectS158S0100000_20.l0;
        danmakuLandscapeSettingPanel2.onRegionChanged(danmakuLandscapeSettingPanel2.getDanConfigAdapter().LJJIIZ(false), false, false);
        DanmakuLandscapeSettingPanel danmakuLandscapeSettingPanel3 = (DanmakuLandscapeSettingPanel) aObjectS158S0100000_20.l0;
        danmakuLandscapeSettingPanel3.onFontSizeChanged(danmakuLandscapeSettingPanel3.getDanConfigAdapter().LJIILJJIL(), false, false);
        DanmakuLandscapeSettingPanel danmakuLandscapeSettingPanel4 = (DanmakuLandscapeSettingPanel) aObjectS158S0100000_20.l0;
        danmakuLandscapeSettingPanel4.onSpeedChanged(danmakuLandscapeSettingPanel4.getDanConfigAdapter().LJIIJJI(), false, false);
    }

    public static final void onChanged$28(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        DuxPopover duxPopover = ((DanmakuActionBubble) aObjectS158S0100000_20.l0).LJIIIZ;
        if (duxPopover != null && duxPopover.isShowing()) {
            DuxPopover duxPopover2 = ((DanmakuActionBubble) aObjectS158S0100000_20.l0).LJIIIZ;
            if (duxPopover2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
            }
            ((DanmakuActionBubble) aObjectS158S0100000_20.l0).LJIIIZ = null;
        }
    }

    public static final void onChanged$3(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C20282814Hv c20282814Hv = (C20282814Hv) aObjectS158S0100000_20.l0;
        if (c20282814Hv.h != null) {
            c20282814Hv.wV();
        }
        Context context = ((C20282814Hv) aObjectS158S0100000_20.l0).getContext();
        if (context != null) {
            String string = ((C20282814Hv) aObjectS158S0100000_20.l0).getString(R.string.__res_0x7f1187e7);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, string, 0));
        }
    }

    public static final void onChanged$35(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        int iD61;
        Triple triple = (Triple) obj;
        if (triple != null) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility != null) {
                iD61 = iMFPageAbility.d61();
            } else {
                iD61 = -1;
            }
            C2397141Ilx.LIZIZ.LJJJJL((FragmentActivity) aObjectS158S0100000_20.l0, iD61, ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).floatValue(), ((Number) triple.getThird()).intValue());
        }
    }

    public static final void onChanged$36(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        int iD61;
        Triple triple = (Triple) obj;
        if (triple != null) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility != null) {
                iD61 = iMFPageAbility.d61();
            } else {
                iD61 = -1;
            }
            C2397141Ilx.LIZIZ.LJJJJL((FragmentActivity) aObjectS158S0100000_20.l0, iD61, ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).floatValue(), ((Number) triple.getThird()).intValue());
        }
    }

    public static final void onChanged$4(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        CommentEditorImageAdapter commentEditorImageAdapter = ((CommentEditorFullscreenDialog) aObjectS158S0100000_20.l0).commentEditorImageAdapter;
        if (commentEditorImageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentEditorImageAdapter");
            commentEditorImageAdapter = null;
        }
        commentEditorImageAdapter.h.clear();
        if (arrayList != null) {
            commentEditorImageAdapter.h.addAll(arrayList);
        }
        commentEditorImageAdapter.LLLLIL();
        commentEditorImageAdapter.notifyDataSetChanged();
    }

    public static final void onChanged$42(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        if (abstractC851310XLa instanceof C0XLX) {
            IFollowRelationService iFollowRelationService = C985103mQ.LIZ;
            Long l = ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).d;
            Intrinsics.checkNotNull(l);
            iFollowRelationService.LJJ(new C0XL1(2, l.longValue(), ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).e));
            ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).finish();
            return;
        }
        if (!(abstractC851310XLa instanceof C0XLY)) {
            return;
        }
        C819590Vyk.LJFF((FollowGroupDetailActivity) aObjectS158S0100000_20.l0, ((C0XLY) abstractC851310XLa).LIZ, R.string.__res_0x7f116fed);
    }

    public static final void onChanged$54(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        ((LandscapeMixPanelFragment) aObjectS158S0100000_20.l0).uV().j.setValue(Boolean.valueOf(((LandscapeActivityVM) ((LandscapeMixPanelFragment) aObjectS158S0100000_20.l0).h.getValue()).Bl1()));
    }

    public static final void onChanged$60(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str = (String) obj;
        RecentlyUseAppsComponent recentlyUseAppsComponent = (RecentlyUseAppsComponent) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(str);
        recentlyUseAppsComponent.LJJLL(str, false);
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated updateData Observer data length ");
        sb.append(str.length());
        c1bqx.LIZLLL("RecentlyAppsComponent", StringBuilderCache.release(sb));
    }

    public static final void onChanged$63(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Object second;
        MusicLoadingDialog musicLoadingDialog = ((MDLunaOtherCollectFragment) aObjectS158S0100000_20.l0).s;
        if (musicLoadingDialog != null) {
            musicLoadingDialog.hide();
        }
        Pair pair = new Pair(((MDLunaOtherCollectFragment) aObjectS158S0100000_20.l0).getContext(), obj);
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            UIUtils.displayToast((Context) first, (String) second);
        }
    }

    public static final void onChanged$76(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C10W7 c10w7 = (C10W7) obj;
        User user = ((C10IO) aObjectS158S0100000_20.l0).f;
        if (user != null && c10w7 != null) {
            Intrinsics.checkNotNull(user);
            if (TextUtils.equals(user.getUid(), c10w7.LIZ)) {
                User user2 = ((C10IO) aObjectS158S0100000_20.l0).f;
                if (user2 != null) {
                    user2.setRemarkName(c10w7.LIZJ);
                }
                C10IO c10io = (C10IO) aObjectS158S0100000_20.l0;
                c10io.LJJZ(c10io.f);
            }
        }
    }

    public static final void onChanged$79(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        PandaMoles pandaMoles = (PandaMoles) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(pageVisibleChangedEvent);
        pandaMoles.getClass();
        if (pageVisibleChangedEvent.pageChangeBySwipOrPage == 0) {
            pandaMoles.LJLLL();
        }
        Iterator it = ((ArrayList) pandaMoles.r).iterator();
        while (it.hasNext()) {
            ((C0XZ1) it.next()).LJIILLIIL(pageVisibleChangedEvent);
        }
    }

    public static final void onChanged$8(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        EPSeekBar ePSeekBar;
        C843060WvV c843060WvV = (C843060WvV) obj;
        if (!c843060WvV.LIZIZ) {
            EPSeekBar ePSeekBar2 = ((C843120Wvb) aObjectS158S0100000_20.l0).e;
            if ((ePSeekBar2 != null && c843060WvV.LIZ == ePSeekBar2.getProgress()) || !c843060WvV.LIZJ || (ePSeekBar = ((C843120Wvb) aObjectS158S0100000_20.l0).e) == null) {
                return;
            }
            ePSeekBar.setProgress(c843060WvV.LIZ);
        }
    }

    public static final void onChanged$81(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        C0XYZ c0xyz = ((C0XW9) aObjectS158S0100000_20.l0).e;
        if (c0xyz != null) {
            Intrinsics.checkNotNull(bool);
            c0xyz.g = bool.booleanValue();
            ProfileCommonTitleBarButton profileCommonTitleBarButton = c0xyz.d;
            if ((profileCommonTitleBarButton instanceof ProfileCommonTitleBarButton) && profileCommonTitleBarButton != null) {
                c0xyz.LJLI(c0xyz.LJJIJIIJI(), profileCommonTitleBarButton);
            }
        }
    }

    public static final void onChanged$83(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 2) {
                AbstractC858890Xfw abstractC858890Xfw = ((C858860Xft) aObjectS158S0100000_20.l0).LJIIIZ;
                if (abstractC858890Xfw != null && C858860Xft.LIZIZ(abstractC858890Xfw)) {
                    ((C858860Xft) aObjectS158S0100000_20.l0).LJIIL = true;
                }
                ((C858860Xft) aObjectS158S0100000_20.l0).LIZJ();
                return;
            }
            if (num.intValue() != 1) {
                return;
            }
            C858860Xft c858860Xft = (C858860Xft) aObjectS158S0100000_20.l0;
            if (!c858860Xft.LJIIL) {
                return;
            }
            c858860Xft.LIZ();
        }
    }

    public static final void onChanged$85(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (!QPresenterKt.getActivity((ArticleDeletePresenter) aObjectS158S0100000_20.l0).isFinishing()) {
            C1068460dnl c1068460dnl = (C1068460dnl) ((ArticleDeletePresenter) aObjectS158S0100000_20.l0).b.getValue();
            c1068460dnl.getClass();
            c1068460dnl.n.setValue("delete");
        }
    }

    public static final void onChanged$87(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String uid;
        User user = (User) obj;
        User user2 = ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).a;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, user.getUid())) {
            PrivacyListViewHolder privacyListViewHolder = (PrivacyListViewHolder) aObjectS158S0100000_20.l0;
            User user3 = privacyListViewHolder.a;
            if (user3 != null) {
                user3.userNotSee = user.userNotSee;
            }
            privacyListViewHolder.h2();
        }
    }

    public static final void onChanged$88(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String uid;
        User user = (User) obj;
        User user2 = ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).a;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, user.getUid())) {
            PrivacyListViewHolder privacyListViewHolder = (PrivacyListViewHolder) aObjectS158S0100000_20.l0;
            User user3 = privacyListViewHolder.a;
            if (user3 != null) {
                user3.userNotShow = user.userNotShow;
            }
            privacyListViewHolder.h2();
        }
    }

    public static final void onChanged$89(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String uid;
        C845903Cc c845903Cc = (C845903Cc) obj;
        User user = ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).a;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, c845903Cc.LIZ)) {
            User user2 = ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).a;
            if (user2 != null) {
                C192188100p.LIZIZ(user2, 2, c845903Cc.LIZIZ);
            }
            ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).h2();
        }
    }

    public static final void onChanged$90(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String uid;
        C845903Cc c845903Cc = (C845903Cc) obj;
        User user = ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).a;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, c845903Cc.LIZ)) {
            User user2 = ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).a;
            if (user2 != null) {
                C192188100p.LIZIZ(user2, 1, c845903Cc.LIZIZ);
            }
            ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).h2();
        }
    }

    public static final void onChanged$99(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XPC c0xpc = (C0XPC) obj;
        ((HomeSideBarFragmentV2) aObjectS158S0100000_20.l0).KV("UpdateSideBarData(change account)");
        HomeSideBarFragmentV2 homeSideBarFragmentV2 = (HomeSideBarFragmentV2) aObjectS158S0100000_20.l0;
        if (homeSideBarFragmentV2.P0) {
            Intrinsics.checkNotNull(c0xpc);
            boolean zBV = homeSideBarFragmentV2.BV(c0xpc);
            ((HomeSideBarFragmentV2) aObjectS158S0100000_20.l0).NV(c0xpc);
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initComponentsManager:");
            sb.append(zBV);
            sb.append(" from updateData");
            c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
        }
    }

    public static final void onChanged$100(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Pair pair = (Pair) obj;
        C0XPC c0xpc = (C0XPC) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        ((HomeSideBarFragmentV2) aObjectS158S0100000_20.l0).KV("SideBarHotSwitch");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseComponents from hotSwitch, hotSwitchType = ");
        sb.append(iIntValue);
        c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
        if (iIntValue == 2) {
            HomeSideBarFragmentV2 homeSideBarFragmentV2 = (HomeSideBarFragmentV2) aObjectS158S0100000_20.l0;
            if (homeSideBarFragmentV2.s) {
                boolean zBV = homeSideBarFragmentV2.BV(c0xpc);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initComponentsManager:");
                sb2.append(zBV);
                sb2.append(" from hotSwitch, hotSwitchType = ");
                sb2.append(iIntValue);
                c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb2));
                ((HomeSideBarFragmentV2) aObjectS158S0100000_20.l0).NV(c0xpc);
            }
        }
    }

    public static final void onChanged$101(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Pair<C0XP2, C0XP2> pair = (Pair) obj;
        ((ProfileSideBarFragment) aObjectS158S0100000_20.l0).HV();
        ((ProfileSideBarFragment) aObjectS158S0100000_20.l0).zV(pair);
        if (((ProfileSideBarFragment) aObjectS158S0100000_20.l0).o) {
            ProfileSideBarFragment profileSideBarFragment = (ProfileSideBarFragment) aObjectS158S0100000_20.l0;
            Intrinsics.checkNotNull(pair);
            profileSideBarFragment.EV(pair);
            ((ProfileSideBarFragment) aObjectS158S0100000_20.l0).GV();
        }
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initComponentsManager from updateData, current inSideBar:");
        sb.append(((ProfileSideBarFragment) aObjectS158S0100000_20.l0).o);
        c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
    }

    public static final void onChanged$106(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        if (Intrinsics.areEqual(obj, ((BaseSideBarBannerComponent) aObjectS158S0100000_20.l0).a.LIZJ)) {
            BaseSideBarBannerComponent baseSideBarBannerComponent = (BaseSideBarBannerComponent) aObjectS158S0100000_20.l0;
            InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = baseSideBarBannerComponent.LJJIII();
            String str = "";
            if (interfaceC829820Wa9LJJIII == null || (enterFrom = interfaceC829820Wa9LJJIII.getEnterFrom()) == null) {
                enterFrom = "";
            }
            InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = baseSideBarBannerComponent.LJJIII();
            if (interfaceC829820Wa9LJJIII2 == null || (enterMethod = interfaceC829820Wa9LJJIII2.getEnterMethod()) == null) {
                enterMethod = "";
            }
            InterfaceC829820Wa9 interfaceC829820Wa9LJJIII3 = baseSideBarBannerComponent.LJJIII();
            if (interfaceC829820Wa9LJJIII3 != null && (strLJJIIJZLJL = interfaceC829820Wa9LJJIII3.LJJIIJZLJL()) != null) {
                str = strLJJIIJZLJL;
            }
            C0XOL.LIZIZ.LJIJ(baseSideBarBannerComponent.LJJJJLL(), enterFrom, enterMethod, str, baseSideBarBannerComponent.a.LIZJ);
            Keva keva = (Keva) baseSideBarBannerComponent.w.getValue();
            if (keva != null) {
                keva.storeInt(baseSideBarBannerComponent.LJJJJLI(), 0);
            }
        }
    }

    public static final void onChanged$108(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            HomeSideBarLogicManager homeSideBarLogicManager = (HomeSideBarLogicManager) aObjectS158S0100000_20.l0;
            homeSideBarLogicManager.w = true;
            if (homeSideBarLogicManager.x) {
                C1BQX.LIZIZ.LIZLLL("HomeSideBarLogicManager", "change to more page ,call performComponentHideWithout");
                ((HomeSideBarLogicManager) aObjectS158S0100000_20.l0).b.LJ();
                return;
            }
            return;
        }
        HomeSideBarLogicManager homeSideBarLogicManager2 = (HomeSideBarLogicManager) aObjectS158S0100000_20.l0;
        homeSideBarLogicManager2.w = false;
        if (!homeSideBarLogicManager2.x) {
            return;
        }
        C1BQX.LIZIZ.LIZLLL("HomeSideBarLogicManager", "change to first page ,call performComponentHideWithout");
        ((HomeSideBarLogicManager) aObjectS158S0100000_20.l0).b.LJFF();
    }

    public static final void onChanged$109(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XPC c0xpc = (C0XPC) obj;
        HomeSideBarLogicManager homeSideBarLogicManager = (HomeSideBarLogicManager) aObjectS158S0100000_20.l0;
        if (!homeSideBarLogicManager.q) {
            homeSideBarLogicManager.LJJIIJ("UpdateSideBarData");
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hotSwitch by getUpdateSideBarData abort, hasInitRootView=");
            sb.append(((HomeSideBarLogicManager) aObjectS158S0100000_20.l0).q);
            c1bqx.LJIIIIZZ("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            return;
        }
        homeSideBarLogicManager.LJJIIJ("UpdateSideBarData");
        HomeSideBarLogicManager homeSideBarLogicManager2 = (HomeSideBarLogicManager) aObjectS158S0100000_20.l0;
        if (!homeSideBarLogicManager2.L) {
            return;
        }
        Intrinsics.checkNotNull(c0xpc);
        boolean zLJIIZILJ = homeSideBarLogicManager2.LJIIZILJ(c0xpc);
        ((HomeSideBarLogicManager) aObjectS158S0100000_20.l0).LJJIIZI(c0xpc);
        C1BQX c1bqx2 = C1BQX.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initComponentsManager:");
        sb2.append(zLJIIZILJ);
        sb2.append(" from updateData");
        c1bqx2.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
    }

    public static final void onChanged$127(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = (HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        if (homeSideBarEntranceLogicManager.f12687m && homeSideBarEntranceLogicManager.p != zBooleanValue) {
            homeSideBarEntranceLogicManager.p = zBooleanValue;
            C0XHT c0xht = homeSideBarEntranceLogicManager.l;
            if (c0xht.a >= 1) {
                c0xht.b.lock();
                try {
                    Iterator it = c0xht.d.entrySet().iterator();
                    while (it.hasNext()) {
                        BaseSideBarEntranceComponent baseSideBarEntranceComponent = (BaseSideBarEntranceComponent) ((Map.Entry) it.next()).getValue();
                        if (baseSideBarEntranceComponent != null) {
                            baseSideBarEntranceComponent.LJIIZILJ(zBooleanValue);
                        }
                    }
                } finally {
                    c0xht.b.unlock();
                }
            }
        }
    }

    public static final void onChanged$128(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XPC c0xpc = (C0XPC) obj;
        if (((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).f12687m) {
            ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).LJJIJIIJI();
            HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = (HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0;
            Intrinsics.checkNotNull(c0xpc);
            boolean zLJJII = homeSideBarEntranceLogicManager.LJJII(homeSideBarEntranceLogicManager.LJIILJJIL(c0xpc));
            if (zLJJII) {
                ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).l.LJIILIIL();
                if (((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).LJJIIJ() && ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).a.isResumed()) {
                    ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).l.LJIJ();
                }
            }
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initComponentsManager:");
            sb.append(zLJJII);
            sb.append(" from updateData");
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
        }
    }

    public static final void onChanged$133(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Object objCreateFailure;
        Pair pair = (Pair) obj;
        if (((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).f12687m && ((Number) pair.getSecond()).intValue() != 0) {
            final C0XPC c0xpc = (C0XPC) pair.getFirst();
            final HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = (HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0;
            try {
                homeSideBarEntranceLogicManager.getClass();
                homeSideBarEntranceLogicManager.C.add(Observable.create(new ObservableOnSubscribe() { // from class: X.0XHS
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<ArrayMap<String, BaseSideBarEntranceComponent>> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.onNext(homeSideBarEntranceLogicManager.LJIILJJIL(c0xpc));
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(homeSideBarEntranceLogicManager, 75)));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.ent.HomeSideBarEntranceLogicManager$triggerLoadComponents$subscribe$2$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1BQX.LIZIZ.LIZIZ("HomeSideBarEntranceLogicManager", "HomeSideBarHotSwitch", thM1869exceptionOrNullimpl);
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HomeSideBarHotSwitch");
            }
        }
    }

    public static final void onChanged$136(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 2) {
            ((TeenAlbumFeedFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.rda).setVisibility(8);
            ((TeenAlbumFeedFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.rdb).setVisibility(8);
        } else {
            ((TeenAlbumFeedFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.rda).setVisibility(0);
            ((TeenAlbumFeedFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.rdb).setVisibility(0);
        }
    }

    public static final void onChanged$145(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        int action;
        int action2;
        C843040WvT c843040WvTT;
        MotionEvent motionEvent = (MotionEvent) obj;
        C843010WvQ c843010WvQ = (C843010WvQ) aObjectS158S0100000_20.l0;
        if (motionEvent == null) {
            c843010WvQ.getClass();
            return;
        }
        AbstractC842700Wuv value = c843010WvQ.V().a.getValue();
        if (((!(value instanceof C842690Wuu) || ((C842690Wuu) value).LIZ != TrackType.SEEK) && !(value instanceof C842710Wuw) && (action = motionEvent.getAction()) != 0 && action != 5 && (action2 = motionEvent.getAction()) != 6 && action2 != 1 && action2 != 3) || (c843040WvTT = ((C843010WvQ) aObjectS158S0100000_20.l0).T()) == null) {
            return;
        }
        C09B9<C843030WvS> c09b9 = c843040WvTT.c;
        C843030WvS c843030WvS = new C843030WvS();
        c843030WvS.LIZ = motionEvent;
        c09b9.postValue(c843030WvS);
    }

    public static final void onChanged$25(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        InterfaceC848240X9f interfaceC848240X9f;
        C0X8N c0x8n;
        C0X8O c0x8o = (C0X8O) obj;
        if (c0x8o != null) {
            interfaceC848240X9f = c0x8o.LIZIZ;
        } else {
            interfaceC848240X9f = null;
        }
        if ((interfaceC848240X9f instanceof C0X8N) && (c0x8n = (C0X8N) interfaceC848240X9f) != null) {
            DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel = (DanmakuBlockingWordsListPortraitPanel) aObjectS158S0100000_20.l0;
            if (c0x8n.LIZ != ModifyType.CHANGE || !Intrinsics.areEqual(c0x8n.LIZJ, c0x8n.LIZIZ)) {
                danmakuBlockingWordsListPortraitPanel.getDanConfigAdapter().LIZLLL(C0X8N.LIZ(c0x8n, c0x8o.LIZ.toString()));
                if (c0x8n.LIZ == ModifyType.ADD) {
                    C1245604nL.LIZLLL = null;
                }
                danmakuBlockingWordsListPortraitPanel.processShieldWord();
            }
        }
    }

    public static final void onChanged$27(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        DanmakuSettingPanel danmakuSettingPanel = (DanmakuSettingPanel) aObjectS158S0100000_20.l0;
        danmakuSettingPanel.onAlphaChanged(danmakuSettingPanel.getDanConfigAdapter().getAlpha(), false, false);
        DanmakuSettingPanel danmakuSettingPanel2 = (DanmakuSettingPanel) aObjectS158S0100000_20.l0;
        danmakuSettingPanel2.onRegionChanged(danmakuSettingPanel2.getDanConfigAdapter().LJJIIZ(false), false, false);
        DanmakuSettingPanel danmakuSettingPanel3 = (DanmakuSettingPanel) aObjectS158S0100000_20.l0;
        danmakuSettingPanel3.onFontSizeChanged(danmakuSettingPanel3.getDanConfigAdapter().LJIILJJIL(), false, false);
        DanmakuSettingPanel danmakuSettingPanel4 = (DanmakuSettingPanel) aObjectS158S0100000_20.l0;
        danmakuSettingPanel4.onSpeedChanged(danmakuSettingPanel4.getDanConfigAdapter().LJIIJJI(), false, false);
        DanmakuSettingPanel danmakuSettingPanel5 = (DanmakuSettingPanel) aObjectS158S0100000_20.l0;
        danmakuSettingPanel5.onSmartSwitchChanged(danmakuSettingPanel5.getDanConfigAdapter().LIZJ(), false, false);
    }

    public static final void onChanged$34(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        final C0XW4 c0xw4;
        Boolean bool = (Boolean) obj;
        AnonymousClass1417 anonymousClass1417 = (AnonymousClass1417) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(bool);
        anonymousClass1417.LJJII = bool.booleanValue();
        if (bool.booleanValue()) {
            C0XW4 c0xw42 = ((AnonymousClass1417) aObjectS158S0100000_20.l0).LJJ;
            if (c0xw42 != null) {
                c0xw42.LIZ();
                return;
            }
            return;
        }
        AnonymousClass1417 anonymousClass14172 = (AnonymousClass1417) aObjectS158S0100000_20.l0;
        if (anonymousClass14172.LJIL || anonymousClass14172.LJIIJ.size() == 0 || (c0xw4 = ((AnonymousClass1417) aObjectS158S0100000_20.l0).LJJ) == null || c0xw4.LIZLLL.getVisibility() == 0) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c0xw4.LIZ, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0XW7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                c0xw4.LIZLLL.setVisibility(0);
            }
        });
        objectAnimatorOfFloat.start();
    }

    public static final void onChanged$53(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        boolean z;
        Integer num = (Integer) obj;
        if (((C832910Wf8) aObjectS158S0100000_20.l0).getAdapterPosition() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (num != null) {
            if ((num.intValue() == 1 && !z) || (num.intValue() == 0 && z)) {
                ((C832910Wf8) aObjectS158S0100000_20.l0).itemView.setVisibility(4);
                return;
            } else if (num.intValue() == -1) {
                ((C832910Wf8) aObjectS158S0100000_20.l0).itemView.setVisibility(0);
                return;
            }
        }
        ((C832910Wf8) aObjectS158S0100000_20.l0).itemView.setVisibility(0);
    }

    public static final void onChanged$55(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Long l = (Long) obj;
        LandscapeMixPanelFragment landscapeMixPanelFragment = (LandscapeMixPanelFragment) aObjectS158S0100000_20.l0;
        landscapeMixPanelFragment.f11110m = true;
        InterfaceC849330XDk interfaceC849330XDk = landscapeMixPanelFragment.n;
        if (interfaceC849330XDk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixDataSource");
            interfaceC849330XDk = null;
        }
        Intrinsics.checkNotNull(l);
        interfaceC849330XDk.LIZIZ(l.longValue());
        ((LandscapeMixPanelFragment) aObjectS158S0100000_20.l0).uV().f2431m.setValue(Boolean.TRUE);
        if (!((LandscapeMixPanelFragment) aObjectS158S0100000_20.l0).uV().refresh(false)) {
            ((LandscapeMixPanelFragment) aObjectS158S0100000_20.l0).uV().f2431m.setValue(Boolean.FALSE);
        }
    }

    public static final void onChanged$57(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        LinearLayoutManager linearLayoutManager;
        Long l = (Long) obj;
        SplitListBasePresenter splitListBasePresenter = (SplitListBasePresenter) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        int i = 0;
        for (Object obj2 : splitListBasePresenter.U().getData().getData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (jLongValue == C1694890u68.LJFF(((LandscapeFeedItem) obj2).getAweme())) {
                RecyclerView recyclerView = splitListBasePresenter.b;
                RecyclerView.LayoutManager layoutManager = null;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(i, 0);
                }
            }
            i = i2;
        }
    }

    public static final void onChanged$59(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C2376509Cu mixPreStateBean = (C2376509Cu) obj;
        C849310XDi c849310XDi = (C849310XDi) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(mixPreStateBean);
        c849310XDi.getClass();
        Intrinsics.checkNotNullParameter(mixPreStateBean, "mixPreStateBean");
        SmartRefreshLayout smartRefreshLayout = c849310XDi.c;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.finishRefresh();
        }
        SmartRefreshLayout smartRefreshLayout2 = c849310XDi.c;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.finishLoadMore();
        }
        SmartRefreshLayout smartRefreshLayout3 = c849310XDi.c;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.setEnableRefresh(mixPreStateBean.LIZIZ);
        }
        if (mixPreStateBean.LIZ) {
            C616740O0v c616740O0v = c849310XDi.j;
            if (c616740O0v != null) {
                c616740O0v.setEmpty(false);
            }
            SmartRefreshLayout smartRefreshLayout4 = c849310XDi.c;
            if (smartRefreshLayout4 != null) {
                smartRefreshLayout4.LJJI(false);
                return;
            }
            return;
        }
        SmartRefreshLayout smartRefreshLayout5 = c849310XDi.c;
        if (smartRefreshLayout5 != null) {
            smartRefreshLayout5.finishLoadMoreWithNoMoreData();
        }
        C616740O0v c616740O0v2 = c849310XDi.j;
        if (c616740O0v2 == null) {
            return;
        }
        c616740O0v2.setEmpty(true);
    }

    public static final void onChanged$67(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 0) {
                DoubleColorBallAnimationView doubleColorBallAnimationView2 = ((RootLoadingPresenter) aObjectS158S0100000_20.l0).a;
                if (doubleColorBallAnimationView2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(doubleColorBallAnimationView2);
                }
                PanelVacantView panelVacantView = ((RootLoadingPresenter) aObjectS158S0100000_20.l0).b;
                if (panelVacantView != null) {
                    ViewExtensionsKt.makeGone(panelVacantView);
                    return;
                }
                return;
            }
            if (num.intValue() == -1) {
                DoubleColorBallAnimationView doubleColorBallAnimationView3 = ((RootLoadingPresenter) aObjectS158S0100000_20.l0).a;
                if (doubleColorBallAnimationView3 != null) {
                    ViewExtensionsKt.makeGone(doubleColorBallAnimationView3);
                }
                PanelVacantView panelVacantView2 = ((RootLoadingPresenter) aObjectS158S0100000_20.l0).b;
                if (panelVacantView2 == null) {
                    return;
                }
                ViewExtensionsKt.LJIIIIZZ(panelVacantView2);
                return;
            }
            if (num.intValue() == 1) {
                DoubleColorBallAnimationView doubleColorBallAnimationView4 = ((RootLoadingPresenter) aObjectS158S0100000_20.l0).a;
                if (doubleColorBallAnimationView4 != null) {
                    ViewExtensionsKt.makeGone(doubleColorBallAnimationView4);
                }
                PanelVacantView panelVacantView3 = ((RootLoadingPresenter) aObjectS158S0100000_20.l0).b;
                if (panelVacantView3 == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(panelVacantView3);
                return;
            }
            if (num.intValue() != -2 || (doubleColorBallAnimationView = ((RootLoadingPresenter) aObjectS158S0100000_20.l0).a) == null) {
                return;
            }
            ViewExtensionsKt.makeGone(doubleColorBallAnimationView);
        }
    }

    public static final void onChanged$69(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == -2) {
            C850500XHx c850500XHxLJIIIIZZ = C850490XHw.LJIIIIZZ((SeqViewHolder) aObjectS158S0100000_20.l0);
            SeqViewModel seqViewModelLJI = C850490XHw.LJI((SeqViewHolder) aObjectS158S0100000_20.l0);
            SeqViewHolder seqViewHolder = (SeqViewHolder) aObjectS158S0100000_20.l0;
            c850500XHxLJIIIIZZ.a = seqViewHolder.c;
            if (seqViewHolder.b >= 0) {
                seqViewHolder.getAdapter().notifyItemChanged(((SeqViewHolder) aObjectS158S0100000_20.l0).b);
            }
            if (seqViewModelLJI.h > 0) {
                ((SeqViewHolder) aObjectS158S0100000_20.l0).getAdapter().notifyItemChanged(seqViewModelLJI.h);
            }
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, ((SeqViewHolder) aObjectS158S0100000_20.l0).getContext(), "切换失败，请重试", null, null, 0, true, null, false, 220, null);
        }
    }

    public static final void onChanged$7(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        InterfaceC843780Wwf interfaceC843780Wwf;
        EPSeekbarTrackEvent ePSeekbarTrackEvent = ((C842350WuM) obj).LIZ;
        if (ePSeekbarTrackEvent != null) {
            int i = C842580Wuj.LIZ[ePSeekbarTrackEvent.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((C843110Wva) aObjectS158S0100000_20.l0).getView().setVisibility(8);
                    ClassroomRoundImageView classroomRoundImageView = ((C843110Wva) aObjectS158S0100000_20.l0).e;
                    if (classroomRoundImageView != null) {
                        classroomRoundImageView.setImageDrawable(null);
                        return;
                    }
                    return;
                }
                return;
            }
            ((C843110Wva) aObjectS158S0100000_20.l0).getView().setVisibility(0);
            C843040WvT c843040WvTT = ((C843110Wva) aObjectS158S0100000_20.l0).T();
            if (c843040WvTT == null || (interfaceC843780Wwf = c843040WvTT.d) == null) {
                return;
            }
            interfaceC843780Wwf.LJFF();
        }
    }

    public static final void onChanged$71(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C829270WYg c829270WYg;
        boolean z;
        if ((obj instanceof C829270WYg) && (c829270WYg = (C829270WYg) obj) != null) {
            C849530XEe c849530XEe = (C849530XEe) aObjectS158S0100000_20.l0;
            Keva keva = C829260WYf.LIZ;
            String businessId = c849530XEe.a.LIZIZ;
            long j = c829270WYg.LIZ;
            Intrinsics.checkNotNullParameter(businessId, "businessId");
            Keva keva2 = C829260WYf.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("outer_dot_has_shown_");
            sb.append(businessId);
            if (j <= keva2.getLong(StringBuilderCache.release(sb), 0L)) {
                z = true;
            } else {
                z = false;
            }
            if (c829270WYg.LIZIZ && !z) {
                C0XF5 c0xf5LJ = c849530XEe.LJ();
                if (c0xf5LJ != null) {
                    c0xf5LJ.showDotTips(c849530XEe.a.LIZIZ, null, null, null);
                }
            } else {
                C0XF5 c0xf5LJ2 = c849530XEe.LJ();
                if (c0xf5LJ2 != null) {
                    c0xf5LJ2.hideDotTips(c849530XEe.a.LIZIZ, 1);
                }
            }
            String businessId2 = c849530XEe.a.LIZIZ;
            long j2 = c829270WYg.LIZ;
            Intrinsics.checkNotNullParameter(businessId2, "businessId");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("outer_dot_has_shown_");
            sb2.append(businessId2);
            keva2.storeLong(StringBuilderCache.release(sb2), j2);
        }
    }

    public static final void onChanged$73(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (TextUtils.equals((String) obj, UGCMonitor.TYPE_PHOTO)) {
            if (((PoiAlbumVideoViewHolder) aObjectS158S0100000_20.l0).p2()) {
                ((PoiAlbumVideoViewHolder) aObjectS158S0100000_20.l0).h.LJIIL();
                return;
            } else {
                if (!Intrinsics.areEqual(((PoiAlbumVideoViewHolder) aObjectS158S0100000_20.l0).h.LIZLLL(), Boolean.FALSE)) {
                    return;
                }
                ((PoiAlbumVideoViewHolder) aObjectS158S0100000_20.l0).j.setVisibility(0);
                ((PoiAlbumVideoViewHolder) aObjectS158S0100000_20.l0).i.setVisibility(0);
                return;
            }
        }
        ((PoiAlbumVideoViewHolder) aObjectS158S0100000_20.l0).h.LJFF();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    public static final void onChanged$77(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        boolean z;
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        PandaNickNameMy pandaNickNameMy = (PandaNickNameMy) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(pageVisibleChangedEvent);
        pandaNickNameMy.getClass();
        if (pageVisibleChangedEvent.isVisible() && pandaNickNameMy.x && pandaNickNameMy.LJLIL()) {
            pandaNickNameMy.LJLLJ(null);
        }
        if (pageVisibleChangedEvent.isVisible()) {
            IHtsAccountSwitchService iHtsAccountSwitchService = (IHtsAccountSwitchService) ((PandaNickNameMy) aObjectS158S0100000_20.l0).I.getValue();
            if (iHtsAccountSwitchService != null) {
                View view = ((PandaNickNameMy) aObjectS158S0100000_20.l0).q;
                if (view != null && view.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                iHtsAccountSwitchService.onAccountSwitchVisible(z);
            }
            ((PandaNickNameMy) aObjectS158S0100000_20.l0).getClass();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }

    public static final void onChanged$78(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        DuxPopover duxPopover;
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        PandaNickNameUser pandaNickNameUser = (PandaNickNameUser) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(pageVisibleChangedEvent);
        pandaNickNameUser.getClass();
        if (pageVisibleChangedEvent.pageChangeBySwipOrPage == 1) {
            if (pageVisibleChangedEvent.isVisible()) {
                pandaNickNameUser.LJLIL(false);
            } else {
                pandaNickNameUser.q = false;
            }
        }
        if (pageVisibleChangedEvent.isVisible()) {
            pandaNickNameUser.s = false;
            if (pandaNickNameUser.LJLJL(pandaNickNameUser.f)) {
                pandaNickNameUser.LJLJJLL();
            } else {
                pandaNickNameUser.LJJZ(pandaNickNameUser.f);
            }
        }
        if (!pageVisibleChangedEvent.isVisible() && (duxPopover = pandaNickNameUser.h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    public static final void onChanged$82(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String str;
        final PandaProfilePagerInfo pandaProfilePagerInfo = (PandaProfilePagerInfo) aObjectS158S0100000_20.l0;
        final ConstraintLayout constraintLayout = pandaProfilePagerInfo.d;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProfileInfoBelowHeader");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(constraintLayout);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        int i = C0XZV.LIZ;
        Context context = constraintLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = constraintLayout.getContext().getString(R.string.__res_0x7f116154);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = constraintLayout.getContext().getString(R.string.__res_0x7f116fc8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = constraintLayout.getContext().getString(R.string.__res_0x7f116fc9);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        pandaProfilePagerInfo.LJJZ(constraintLayout, C0XZV.LJ(context, string, string2, string3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.profile.panda.PandaProfilePagerInfo$onLoadUserFailed$childView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, PandaProfilePagerInfo$onLoadUserFailed$childView$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(PandaProfilePagerInfo$onLoadUserFailed$childView$1 pandaProfilePagerInfo$onLoadUserFailed$childView$1, View view) {
                String str2;
                pandaProfilePagerInfo.LJJJIL().AV("UserProfileFragment_refreshPage", false, new ALambdaS545S0200000_20(constraintLayout, pandaProfilePagerInfo, 82));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(constraintLayout);
                ConstraintLayout constraintLayout2 = constraintLayout;
                String simpleName = null;
                DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(constraintLayout.getContext(), null);
                PandaProfilePagerInfo pandaProfilePagerInfo2 = pandaProfilePagerInfo;
                int iDp2px = DuxUnitExtensionKt.dp2px(30);
                int iDp2px2 = DuxUnitExtensionKt.dp2px(30);
                pandaProfilePagerInfo2.getClass();
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(iDp2px, iDp2px2);
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = 0;
                layoutParams2.startToStart = 0;
                layoutParams2.endToEnd = 0;
                constraintLayout2.addView(doubleColorBallAnimationView, layoutParams2);
                if (pandaProfilePagerInfo.LJJJLIIL()) {
                    str2 = "personal_homepage";
                } else {
                    str2 = "others_homepage";
                }
                C566820M4v.LIZIZ("homepage_net_error_click", str2, "retry", null, null);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(pandaProfilePagerInfo$onLoadUserFailed$childView$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaProfilePagerInfo$onLoadUserFailed$childView$1", "com_ss_android_ugc_aweme_profile_panda_PandaProfilePagerInfo$onLoadUserFailed$childView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }), layoutParams);
        if (pandaProfilePagerInfo.LJJJLIIL()) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C566820M4v.LIZIZ("homepage_net_error_show", str, null, null, null);
    }

    public static final void onChanged$84(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0WRB c0wrb;
        QLiveData<String> qLiveData;
        String str = (String) obj;
        SearchAiSideBarComponent searchAiSideBarComponent = (SearchAiSideBarComponent) aObjectS158S0100000_20.l0;
        try {
            String strLIZ = ((C01NO) searchAiSideBarComponent.u.fromJson(str, C01NO.class)).LIZ();
            if (strLIZ != null && strLIZ.length() > 0 && (c0wrb = (C0WRB) searchAiSideBarComponent.f12003t.getValue()) != null && (qLiveData = c0wrb.a) != null) {
                qLiveData.postValue(strLIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.ent.si.SearchAiSideBarComponent", "updateDynamicData", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("SearchAiSideBarComponent parseDynamicData: ", e.getMessage()));
        }
    }

    public static final void onChanged$86(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String uid;
        boolean z;
        C10W7 c10w7 = (C10W7) obj;
        User user = ((PrivacyListViewHolder) aObjectS158S0100000_20.l0).a;
        String nickname = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, c10w7.LIZ)) {
            String str = c10w7.LIZJ;
            PrivacyListViewHolder privacyListViewHolder = (PrivacyListViewHolder) aObjectS158S0100000_20.l0;
            User user2 = privacyListViewHolder.a;
            if (user2 != null) {
                user2.setRemarkName(str);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(privacyListViewHolder.itemView, R.id.un3);
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!Boolean.valueOf(z).booleanValue()) {
                User user3 = privacyListViewHolder.a;
                if (user3 != null) {
                    nickname = user3.getNickname();
                }
                str = nickname;
            }
            textView.setText(str);
        }
    }

    public static final void onChanged$91(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Object uid;
        User user;
        User user2 = (User) obj;
        Iterator<T> it = ((PrivacyListActivity) aObjectS158S0100000_20.l0).Z3().getData().getData().iterator();
        while (true) {
            uid = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            User user3 = ((C0XKL) next).LIZ;
            if (user3 != null) {
                uid = user3.getUid();
            }
            if (Intrinsics.areEqual(uid, user2.getUid())) {
                uid = next;
                break;
            }
        }
        C0XKL c0xkl = (C0XKL) uid;
        if (c0xkl != null && (user = c0xkl.LIZ) != null) {
            user.userNotSee = user2.userNotSee;
        }
    }

    public static final void onChanged$92(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Object uid;
        User user;
        User user2 = (User) obj;
        Iterator<T> it = ((PrivacyListActivity) aObjectS158S0100000_20.l0).Z3().getData().getData().iterator();
        while (true) {
            uid = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            User user3 = ((C0XKL) next).LIZ;
            if (user3 != null) {
                uid = user3.getUid();
            }
            if (Intrinsics.areEqual(uid, user2.getUid())) {
                uid = next;
                break;
            }
        }
        C0XKL c0xkl = (C0XKL) uid;
        if (c0xkl != null && (user = c0xkl.LIZ) != null) {
            user.userNotShow = user2.userNotShow;
        }
    }

    public static final void onChanged$93(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Object uid;
        User user;
        C845903Cc c845903Cc = (C845903Cc) obj;
        Iterator<T> it = ((PrivacyListActivity) aObjectS158S0100000_20.l0).Z3().getData().getData().iterator();
        while (true) {
            uid = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            User user2 = ((C0XKL) next).LIZ;
            if (user2 != null) {
                uid = user2.getUid();
            }
            if (Intrinsics.areEqual(uid, c845903Cc.LIZ)) {
                uid = next;
                break;
            }
        }
        C0XKL c0xkl = (C0XKL) uid;
        if (c0xkl != null && (user = c0xkl.LIZ) != null) {
            C192188100p.LIZIZ(user, 2, c845903Cc.LIZIZ);
        }
    }

    public static final void onChanged$94(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Object uid;
        User user;
        C845903Cc c845903Cc = (C845903Cc) obj;
        Iterator<T> it = ((PrivacyListActivity) aObjectS158S0100000_20.l0).Z3().getData().getData().iterator();
        while (true) {
            uid = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            User user2 = ((C0XKL) next).LIZ;
            if (user2 != null) {
                uid = user2.getUid();
            }
            if (Intrinsics.areEqual(uid, c845903Cc.LIZ)) {
                uid = next;
                break;
            }
        }
        C0XKL c0xkl = (C0XKL) uid;
        if (c0xkl != null && (user = c0xkl.LIZ) != null) {
            C192188100p.LIZIZ(user, 1, c845903Cc.LIZIZ);
        }
    }

    public static final void onChanged$98(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            HomeSideBarFragmentV2 homeSideBarFragmentV2 = (HomeSideBarFragmentV2) aObjectS158S0100000_20.l0;
            homeSideBarFragmentV2.U = true;
            if (homeSideBarFragmentV2.V) {
                C1BQX.LIZIZ.LIZLLL("HomeSideBarFragV2", "change to more page ,call performComponentHideWithout");
                ((HomeSideBarFragmentV2) aObjectS158S0100000_20.l0).x.LJ();
                return;
            }
            return;
        }
        HomeSideBarFragmentV2 homeSideBarFragmentV22 = (HomeSideBarFragmentV2) aObjectS158S0100000_20.l0;
        homeSideBarFragmentV22.U = false;
        if (!homeSideBarFragmentV22.V) {
            return;
        }
        C1BQX.LIZIZ.LIZLLL("HomeSideBarFragV2", "change to first page ,call performComponentHideWithout");
        ((HomeSideBarFragmentV2) aObjectS158S0100000_20.l0).x.LJFF();
    }

    public static final void onChanged$0(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        InterfaceC842820Wv7 videoStateInquirer;
        EPSeekBar ePSeekBar;
        int progress;
        int max;
        long jDuration;
        EPSeekbarTrackEvent ePSeekbarTrackEvent = ((C842350WuM) obj).LIZ;
        if (ePSeekbarTrackEvent != null) {
            int i = C842570Wui.LIZ[ePSeekbarTrackEvent.ordinal()];
            Long lValueOf = null;
            if (i != 1) {
                if (i == 2) {
                    EPSeekBar ePSeekBar2 = ((C843020WvR) aObjectS158S0100000_20.l0).d;
                    if (ePSeekBar2 != null && Integer.valueOf(ePSeekBar2.getMax()) != null && ((ePSeekBar = ((C843020WvR) aObjectS158S0100000_20.l0).d) == null || ePSeekBar.getMax() != 0)) {
                        EPSeekBar ePSeekBar3 = ((C843020WvR) aObjectS158S0100000_20.l0).d;
                        if (ePSeekBar3 != null) {
                            progress = ePSeekBar3.getProgress();
                        } else {
                            progress = 0;
                        }
                        EPSeekBar ePSeekBar4 = ((C843020WvR) aObjectS158S0100000_20.l0).d;
                        if (ePSeekBar4 != null) {
                            max = ePSeekBar4.getMax();
                        } else {
                            max = 0;
                        }
                        InterfaceC843090WvY interfaceC843090WvY = ((C843020WvR) aObjectS158S0100000_20.l0).a;
                        if (interfaceC843090WvY != null) {
                            jDuration = interfaceC843090WvY.duration();
                        } else {
                            jDuration = 0;
                        }
                        C844120WxD.LJIILJJIL(((C843710WwY) ((C843020WvR) aObjectS158S0100000_20.l0).e.getValue()).Zk1(), ((C843020WvR) aObjectS158S0100000_20.l0).f, Long.valueOf((long) ((progress / max) * jDuration)));
                    }
                    C843020WvR c843020WvR = (C843020WvR) aObjectS158S0100000_20.l0;
                    c843020WvR.getClass();
                    InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(c843020WvR);
                    if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null && videoStateInquirer.isPaused()) {
                        interfaceC843780WwfLIZIZ.resume();
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C843020WvR c843020WvR2 = (C843020WvR) aObjectS158S0100000_20.l0;
            c843020WvR2.getClass();
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(c843020WvR2);
            if (interfaceC843780WwfLIZIZ2 != null) {
                lValueOf = Long.valueOf(interfaceC843780WwfLIZIZ2.getCurrentPlayPosition());
            }
            c843020WvR2.f = lValueOf;
        }
    }

    public static final void onChanged$107(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XF8 c0xf8;
        C0XF5 c0xf5LJ;
        if ((obj instanceof C0XF8) && (c0xf8 = (C0XF8) obj) != null) {
            ActivitySideBarEntryComponent activitySideBarEntryComponent = (ActivitySideBarEntryComponent) aObjectS158S0100000_20.l0;
            Keva keva = C838810Woe.LIZ;
            if (!C838810Woe.LIZIZ(c0xf8.LIZ, activitySideBarEntryComponent.a.LIZIZ)) {
                if (c0xf8.LIZIZ) {
                    C0XF5 c0xf5LJ2 = activitySideBarEntryComponent.LJ();
                    if (c0xf5LJ2 != null) {
                        c0xf5LJ2.showDotTips(activitySideBarEntryComponent.a.LIZIZ, null, null, null);
                    }
                    activitySideBarEntryComponent.i.add(Observable.timer(601L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS48S0100100_20(activitySideBarEntryComponent, c0xf8.LIZ, 4), 58)));
                } else {
                    C0XF5 c0xf5LJ3 = activitySideBarEntryComponent.LJ();
                    if (c0xf5LJ3 != null) {
                        c0xf5LJ3.hideDotTips(activitySideBarEntryComponent.a.LIZIZ, 1);
                    }
                }
                String businessId = activitySideBarEntryComponent.a.LIZIZ;
                long j = c0xf8.LIZ;
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                Keva keva2 = C838810Woe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("outer_dot_has_shown_");
                sb.append(businessId);
                keva2.storeLong(StringBuilderCache.release(sb), j);
                return;
            }
            if (c0xf8.LIZIZ || (c0xf5LJ = activitySideBarEntryComponent.LJ()) == null) {
                return;
            }
            c0xf5LJ.hideDotTips(activitySideBarEntryComponent.a.LIZIZ, 1);
        }
    }

    public static final void onChanged$110(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Pair pair = (Pair) obj;
        HomeSideBarLogicManager homeSideBarLogicManager = (HomeSideBarLogicManager) aObjectS158S0100000_20.l0;
        if (!homeSideBarLogicManager.q) {
            homeSideBarLogicManager.LJJIIJ("SideBarHotSwitch");
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hotSwitch by getSideBarHotSwitchData abort, hasInitRootView=");
            sb.append(((HomeSideBarLogicManager) aObjectS158S0100000_20.l0).q);
            c1bqx.LJIIIIZZ("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            return;
        }
        C0XPC c0xpc = (C0XPC) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        ((HomeSideBarLogicManager) aObjectS158S0100000_20.l0).LJJIIJ("SideBarHotSwitch");
        C1BQX c1bqx2 = C1BQX.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("releaseComponents from hotSwitch, hotSwitchType = ");
        sb2.append(iIntValue);
        c1bqx2.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
        if (iIntValue != 2) {
            return;
        }
        HomeSideBarLogicManager homeSideBarLogicManager2 = (HomeSideBarLogicManager) aObjectS158S0100000_20.l0;
        if (!homeSideBarLogicManager2.u1) {
            return;
        }
        boolean zLJIIZILJ = homeSideBarLogicManager2.LJIIZILJ(c0xpc);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("initComponentsManager:");
        sb3.append(zLJIIZILJ);
        sb3.append(" from hotSwitch, hotSwitchType = ");
        sb3.append(iIntValue);
        c1bqx2.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb3));
        ((HomeSideBarLogicManager) aObjectS158S0100000_20.l0).LJJIIZI(c0xpc);
    }

    public static final void onChanged$112(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XF8 c0xf8;
        C0XF5 c0xf5LJ;
        if ((obj instanceof C0XF8) && (c0xf8 = (C0XF8) obj) != null) {
            DefaultSideBarEntryComponent defaultSideBarEntryComponent = (DefaultSideBarEntryComponent) aObjectS158S0100000_20.l0;
            Keva keva = C838810Woe.LIZ;
            if (!C838810Woe.LIZIZ(c0xf8.LIZ, defaultSideBarEntryComponent.a.LIZIZ)) {
                if (c0xf8.LIZIZ) {
                    C0XF5 c0xf5LJ2 = defaultSideBarEntryComponent.LJ();
                    if (c0xf5LJ2 != null) {
                        c0xf5LJ2.showDotTips(defaultSideBarEntryComponent.a.LIZIZ, null, null, null);
                    }
                    defaultSideBarEntryComponent.i.add(Observable.timer(601L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS48S0100100_20(defaultSideBarEntryComponent, c0xf8.LIZ, 5), 63)));
                } else {
                    C0XF5 c0xf5LJ3 = defaultSideBarEntryComponent.LJ();
                    if (c0xf5LJ3 != null) {
                        c0xf5LJ3.hideDotTips(defaultSideBarEntryComponent.a.LIZIZ, 1);
                    }
                }
                String businessId = defaultSideBarEntryComponent.a.LIZIZ;
                long j = c0xf8.LIZ;
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                Keva keva2 = C838810Woe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("outer_dot_has_shown_");
                sb.append(businessId);
                keva2.storeLong(StringBuilderCache.release(sb), j);
                return;
            }
            if (c0xf8.LIZIZ || (c0xf5LJ = defaultSideBarEntryComponent.LJ()) == null) {
                return;
            }
            c0xf5LJ.hideDotTips(defaultSideBarEntryComponent.a.LIZIZ, 1);
        }
    }

    public static final void onChanged$12(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String strLJIIIZ;
        Pair pair;
        C0XX8 c0xx8;
        List<C0XX8> listLIZLLL;
        List<C0XX8> listLIZLLL2;
        C0XX8 c0xx82;
        List<C0XX8> listLIZLLL3;
        List<C0XX8> listLIZLLL4;
        List<C0XX8> listLIZLLL5;
        C0XX8 c0xx83;
        Boolean bool = (Boolean) obj;
        C0XX8 c0xx84 = ((C0XXY) aObjectS158S0100000_20.l0).d;
        C0XX8 c0xx85 = null;
        if (c0xx84 != null && (listLIZLLL5 = c0xx84.LIZLLL()) != null && (c0xx83 = listLIZLLL5.get(0)) != null) {
            strLJIIIZ = c0xx83.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIZ, "homepage_hot")) {
            C0XX8 c0xx86 = ((C0XXY) aObjectS158S0100000_20.l0).d;
            if (c0xx86 != null && (listLIZLLL4 = c0xx86.LIZLLL()) != null) {
                c0xx82 = listLIZLLL4.get(0);
            } else {
                c0xx82 = null;
            }
            C0XX8 c0xx87 = ((C0XXY) aObjectS158S0100000_20.l0).d;
            if (c0xx87 != null && (listLIZLLL3 = c0xx87.LIZLLL()) != null) {
                c0xx85 = listLIZLLL3.get(1);
            }
            pair = new Pair(c0xx82, c0xx85);
        } else {
            C0XX8 c0xx88 = ((C0XXY) aObjectS158S0100000_20.l0).d;
            if (c0xx88 != null && (listLIZLLL2 = c0xx88.LIZLLL()) != null) {
                c0xx8 = listLIZLLL2.get(1);
            } else {
                c0xx8 = null;
            }
            C0XX8 c0xx89 = ((C0XXY) aObjectS158S0100000_20.l0).d;
            if (c0xx89 != null && (listLIZLLL = c0xx89.LIZLLL()) != null) {
                c0xx85 = listLIZLLL.get(0);
            }
            pair = new Pair(c0xx8, c0xx85);
        }
        C0XX8 c0xx810 = (C0XX8) pair.getFirst();
        C0XX8 c0xx811 = (C0XX8) pair.getSecond();
        C0XXY c0xxy = (C0XXY) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(bool);
        c0xxy.LJIIJ(bool.booleanValue(), c0xx810, c0xx811);
        ((C0XXY) aObjectS158S0100000_20.l0).LJIIL();
    }

    public static final void onChanged$129(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        String strCurrentShowTab;
        Integer numValueOf;
        String str;
        HomeSideBarContainerViewModel homeSideBarContainerViewModel;
        Integer num = (Integer) obj;
        if (((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).f12687m) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            C852470XPm c852470XPm = C852470XPm.LIZIZ;
            if (Intrinsics.areEqual(strCurrentShowTab, c852470XPm.LIZ())) {
                AbstractC21647719h2 abstractC21647719h2LJJ = ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).LJJ();
                if (abstractC21647719h2LJJ != null) {
                    numValueOf = Integer.valueOf(abstractC21647719h2LJJ.kl1("page_feed"));
                } else {
                    numValueOf = null;
                }
                if (Intrinsics.areEqual(num, numValueOf)) {
                    ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).l.LJIJ();
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).s;
                    if (homeSideBarContainerViewModel2 != null) {
                        homeSideBarContainerViewModel2.f12685m = "";
                        homeSideBarContainerViewModel2.n = "";
                    }
                } else {
                    AbstractC21647719h2 abstractC21647719h2LJJ2 = ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).LJJ();
                    if (abstractC21647719h2LJJ2 != null && ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).q == abstractC21647719h2LJJ2.kl1("page_feed")) {
                        HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = (HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0;
                        Intrinsics.checkNotNull(num);
                        int iIntValue = num.intValue();
                        homeSideBarEntranceLogicManager.getClass();
                        if (Intrinsics.areEqual(c852470XPm.LIZ(), "homepage_profile")) {
                            str = "page_setting";
                        } else {
                            str = "page_side_bar";
                        }
                        AbstractC21647719h2 abstractC21647719h2LJJ3 = homeSideBarEntranceLogicManager.LJJ();
                        if (abstractC21647719h2LJJ3 != null && iIntValue == abstractC21647719h2LJJ3.kl1(str) && ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).hasAnyDotTipShowing() && (homeSideBarContainerViewModel = ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).s) != null) {
                            homeSideBarContainerViewModel.f12685m = "";
                            homeSideBarContainerViewModel.n = "";
                            homeSideBarContainerViewModel.n = homeSideBarContainerViewModel.KY0(null);
                            homeSideBarContainerViewModel.f12685m = homeSideBarContainerViewModel.oH0(null);
                        }
                        ((HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0).l.LJIIJJI();
                    }
                }
                HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager2 = (HomeSideBarEntranceLogicManager) aObjectS158S0100000_20.l0;
                Intrinsics.checkNotNull(num);
                homeSideBarEntranceLogicManager2.q = num.intValue();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$139(Y.AObjectS158S0100000_20 r7, java.lang.Object r8) {
        /*
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r0 = r8.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            java.lang.Object r0 = r8.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r3 = r0.booleanValue()
            java.lang.Object r4 = r7.l0
            X.0XX7 r4 = (X.C0XX7) r4
            r4.getClass()
            java.lang.String r8 = "#FF161823"
            r7 = 1
            java.lang.String r6 = "#FFFFFFFF"
            r5 = 2131379537(0x7f0a4551, float:1.8379337E38)
            if (r2 == 0) goto L41
            if (r3 == 0) goto L5f
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r6)
            r4.LJ(r0, r7)
            android.view.View r1 = r4.LJFF(r5)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r8)
            r1.setTextColor(r0)
        L3d:
            r4.LJI(r3, r2)
            return
        L41:
            r1 = 0
            if (r2 != 0) goto L5d
            if (r3 == 0) goto L78
            java.lang.String r0 = "#26FFFFFF"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r4.LJ(r0, r1)
            android.view.View r1 = r4.LJFF(r5)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r6)
            r1.setTextColor(r0)
            goto L3d
        L5d:
            if (r3 != 0) goto L78
        L5f:
            java.lang.String r0 = "#14FE2C55"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r4.LJ(r0, r7)
            android.view.View r1 = r4.LJFF(r5)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r0 = "#FFFE2C55"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r1.setTextColor(r0)
            goto L3d
        L78:
            java.lang.String r0 = "#0D161823"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r4.LJ(r0, r1)
            android.view.View r1 = r4.LJFF(r5)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r8)
            r1.setTextColor(r0)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS158S0100000_20.onChanged$139(Y.AObjectS158S0100000_20, java.lang.Object):void");
    }

    public static final void onChanged$146(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC842820Wv7 videoStateInquirer2;
        EPSeekBar ePSeekBar;
        int progress;
        int max;
        C842350WuM c842350WuM = (C842350WuM) obj;
        EPSeekbarTrackEvent ePSeekbarTrackEvent = c842350WuM.LIZ;
        if (ePSeekbarTrackEvent != null) {
            int i = C842600Wul.LIZ[ePSeekbarTrackEvent.ordinal()];
            long currentPlayPosition = 0;
            if (i != 1) {
                if (i == 2) {
                    ((C843010WvQ) aObjectS158S0100000_20.l0).V().c.postValue(c842350WuM);
                    EPSeekBar ePSeekBar2 = ((C843010WvQ) aObjectS158S0100000_20.l0).d;
                    if (ePSeekBar2 != null && Integer.valueOf(ePSeekBar2.getMax()) != null && ((ePSeekBar = ((C843010WvQ) aObjectS158S0100000_20.l0).d) == null || ePSeekBar.getMax() != 0)) {
                        EPSeekBar ePSeekBar3 = ((C843010WvQ) aObjectS158S0100000_20.l0).d;
                        if (ePSeekBar3 != null) {
                            progress = ePSeekBar3.getProgress();
                        } else {
                            progress = 0;
                        }
                        EPSeekBar ePSeekBar4 = ((C843010WvQ) aObjectS158S0100000_20.l0).d;
                        if (ePSeekBar4 != null) {
                            max = ePSeekBar4.getMax();
                        } else {
                            max = 0;
                        }
                        InterfaceC843090WvY interfaceC843090WvY = ((C843010WvQ) aObjectS158S0100000_20.l0).a;
                        if (interfaceC843090WvY != null) {
                            currentPlayPosition = interfaceC843090WvY.duration();
                        }
                        C844120WxD.LJIILJJIL(((C843710WwY) ((C843010WvQ) aObjectS158S0100000_20.l0).f.getValue()).Zk1(), ((C843010WvQ) aObjectS158S0100000_20.l0).g, Long.valueOf((long) ((progress / max) * currentPlayPosition)));
                    }
                    C843010WvQ c843010WvQ = (C843010WvQ) aObjectS158S0100000_20.l0;
                    c843010WvQ.getClass();
                    InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(c843010WvQ);
                    if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer2 = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null && videoStateInquirer2.isPaused()) {
                        interfaceC843780WwfLIZIZ.resume();
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ((C843010WvQ) aObjectS158S0100000_20.l0).V().c.setValue(c842350WuM);
            C843010WvQ c843010WvQ2 = (C843010WvQ) aObjectS158S0100000_20.l0;
            c843010WvQ2.getClass();
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(c843010WvQ2);
            if (interfaceC843780WwfLIZIZ2 != null) {
                interfaceC843780WwfLIZIZ2.getCurrentPlayPosition();
            }
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ3 = C842180Wu5.LIZIZ(c843010WvQ2);
            if (interfaceC843780WwfLIZIZ3 != null && (videoStateInquirer = interfaceC843780WwfLIZIZ3.getVideoStateInquirer()) != null) {
                currentPlayPosition = videoStateInquirer.getCurrentPlayPosition();
            }
            c843010WvQ2.g = Long.valueOf(currentPlayPosition);
        }
    }

    public static final void onChanged$17(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        boolean zAreEqual;
        String aid;
        ImageView imageView;
        CommentRoot<?> commentRoot;
        Video video;
        CommentRoot<?> commentRoot2;
        Aweme awemeLIZIZ;
        ImageIconEntity imageIconEntity = (ImageIconEntity) aObjectS158S0100000_20.l0;
        UrlModel cover = null;
        if (!imageIconEntity.LJIIJ(imageIconEntity.LIZIZ)) {
            ((ImageIconEntity) aObjectS158S0100000_20.l0).LIZJ = null;
            return;
        }
        C1055690dTA c1055690dTA = ((ImageIconEntity) aObjectS158S0100000_20.l0).LIZIZ;
        if (c1055690dTA != null) {
            zAreEqual = Intrinsics.areEqual(c1055690dTA.v, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            ImageIconEntity imageIconEntity2 = (ImageIconEntity) aObjectS158S0100000_20.l0;
            String str = imageIconEntity2.LIZJ;
            C1055690dTA c1055690dTA2 = imageIconEntity2.LIZIZ;
            if (c1055690dTA2 != null && (commentRoot2 = c1055690dTA2.d) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null) {
                aid = awemeLIZIZ.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(str, aid)) {
                ImageIconEntity imageIconEntity3 = (ImageIconEntity) aObjectS158S0100000_20.l0;
                View view = imageIconEntity3.LIZ;
                if (!(view instanceof ImageView) || (imageView = (ImageView) view) == null) {
                    return;
                }
                C1055690dTA c1055690dTA3 = imageIconEntity3.LIZIZ;
                if (c1055690dTA3 != null) {
                    commentRoot = c1055690dTA3.d;
                } else {
                    commentRoot = null;
                }
                Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot);
                if (awemeLIZIZ2 != null && (video = awemeLIZIZ2.getVideo()) != null) {
                    cover = video.getCover();
                }
                ImageIconEntity imageIconEntity4 = (ImageIconEntity) aObjectS158S0100000_20.l0;
                C842030Wtq.LIZ.getClass();
                imageIconEntity4.LJ = C842030Wtq.LIZ(imageView, cover);
                Handler handlerLJIIIIZZ = ((ImageIconEntity) aObjectS158S0100000_20.l0).LJIIIIZZ();
                Message messageObtainMessage = ((ImageIconEntity) aObjectS158S0100000_20.l0).LJIIIIZZ().obtainMessage(100);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                if (QmiHandler.hasMessages2(handlerLJIIIIZZ, messageObtainMessage.what)) {
                    return;
                }
                handlerLJIIIIZZ.sendMessageDelayed(messageObtainMessage, PageSessionHandleDelay.DEFAULT);
                return;
            }
        }
        Handler handlerLJIIIIZZ2 = ((ImageIconEntity) aObjectS158S0100000_20.l0).LJIIIIZZ();
        Message messageObtainMessage2 = ((ImageIconEntity) aObjectS158S0100000_20.l0).LJIIIIZZ().obtainMessage(101);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
        if (QmiHandler.hasMessages2(handlerLJIIIIZZ2, messageObtainMessage2.what)) {
            return;
        }
        handlerLJIIIIZZ2.sendMessageDelayed(messageObtainMessage2, 0L);
    }

    public static final void onChanged$37(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        if (abstractC851310XLa instanceof C0XLX) {
            FollowingBaseGroupFragment followingBaseGroupFragment = (FollowingBaseGroupFragment) aObjectS158S0100000_20.l0;
            followingBaseGroupFragment.getClass();
            C0XLP<T, E> c0xlp = ((C0XLX) abstractC851310XLa).LIZ;
            if (c0xlp.LIZLLL) {
                if (c0xlp.LIZIZ.isEmpty()) {
                    followingBaseGroupFragment.xV(true);
                    return;
                } else {
                    followingBaseGroupFragment.vV().setData(TypeIntrinsics.asMutableList(c0xlp.LIZIZ));
                    followingBaseGroupFragment.xV(false);
                }
            } else {
                followingBaseGroupFragment.vV().setData(TypeIntrinsics.asMutableList(c0xlp.LIZIZ));
            }
            if (c0xlp.LIZJ) {
                followingBaseGroupFragment.vV().resetLoadMoreState();
            } else {
                followingBaseGroupFragment.vV().setShowFooter(false);
            }
            ((DmtStatusView) followingBaseGroupFragment._$_findCachedViewById(R.id.uje)).reset();
            return;
        }
        if (abstractC851310XLa instanceof C0XLY) {
            FollowingBaseGroupFragment followingBaseGroupFragment2 = (FollowingBaseGroupFragment) aObjectS158S0100000_20.l0;
            Collection collection = followingBaseGroupFragment2.vV().mItems;
            if (collection != null && !collection.isEmpty()) {
                followingBaseGroupFragment2.vV().LLLLLLZZ();
                return;
            } else {
                ((DmtStatusView) followingBaseGroupFragment2._$_findCachedViewById(R.id.uje)).showError();
                return;
            }
        }
        if (!(abstractC851310XLa instanceof C0XLZ)) {
            return;
        }
        FollowingBaseGroupFragment followingBaseGroupFragment3 = (FollowingBaseGroupFragment) aObjectS158S0100000_20.l0;
        Collection collection2 = followingBaseGroupFragment3.vV().mItems;
        if (collection2 != null && !collection2.isEmpty()) {
            ((DmtStatusView) followingBaseGroupFragment3._$_findCachedViewById(R.id.uje)).reset();
        } else {
            ((DmtStatusView) followingBaseGroupFragment3._$_findCachedViewById(R.id.uje)).showLoading();
        }
        followingBaseGroupFragment3.vV().showLoadMoreLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$40(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        if (abstractC851310XLa instanceof C0XLX) {
            T t2 = ((C0XLX) abstractC851310XLa).LIZ.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) t2).intValue();
            FollowingGroupDetailAdapter followingGroupDetailAdapter = ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).h;
            FollowingGroupDetailAdapter followingGroupDetailAdapter2 = null;
            if (followingGroupDetailAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                followingGroupDetailAdapter = null;
            }
            if (followingGroupDetailAdapter.mItems == null) {
                followingGroupDetailAdapter.mItems = new ArrayList();
            }
            if (iIntValue <= followingGroupDetailAdapter.mItems.size() && iIntValue >= 0) {
                followingGroupDetailAdapter.mItems.remove(iIntValue);
                followingGroupDetailAdapter.notifyItemRemoved(iIntValue);
            }
            FollowingGroupDetailAdapter followingGroupDetailAdapter3 = ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).h;
            if (followingGroupDetailAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                followingGroupDetailAdapter2 = followingGroupDetailAdapter3;
            }
            if (followingGroupDetailAdapter2.getItemCount() == 0) {
                ((DmtStatusView) ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
                ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.pcd).setVisibility(8);
                ((DmtStatusView) ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showEmpty();
            }
            FollowGroupDetailActivity followGroupDetailActivity = (FollowGroupDetailActivity) aObjectS158S0100000_20.l0;
            followGroupDetailActivity.g = true;
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJIIL("follow_group_detail", "all_follow_group", "remove_member", followGroupDetailActivity.Z3().a.LIZJ, ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).Z3().a.LIZIZ, null, null, null);
            return;
        }
        if (!(abstractC851310XLa instanceof C0XLY)) {
            return;
        }
        C819590Vyk.LJFF((FollowGroupDetailActivity) aObjectS158S0100000_20.l0, ((C0XLY) abstractC851310XLa).LIZ, R.string.__res_0x7f116fed);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$41(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        if (abstractC851310XLa instanceof C0XLX) {
            T t2 = ((C0XLX) abstractC851310XLa).LIZ.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.UpdateFollowingGroupResponse");
            UpdateFollowingGroupResponse updateFollowingGroupResponse = (UpdateFollowingGroupResponse) t2;
            if (updateFollowingGroupResponse.getStatusCode() == 0) {
                String str = ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).Z3().a.LIZJ;
                FollowGroupDetailActivity followGroupDetailActivity = (FollowGroupDetailActivity) aObjectS158S0100000_20.l0;
                followGroupDetailActivity.e = str;
                TextView textView = (TextView) followGroupDetailActivity._$_findCachedViewById(R.id.tv_title);
                if (textView != null) {
                    textView.setText(str);
                }
                DmtToast.makeNeutralToast((FollowGroupDetailActivity) aObjectS158S0100000_20.l0, R.string.__res_0x7f116efb).show();
                ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).c4("edit_name");
                FollowGroupDetailActivity followGroupDetailActivity2 = (FollowGroupDetailActivity) aObjectS158S0100000_20.l0;
                Long l = followGroupDetailActivity2.d;
                if (l != null) {
                    C985103mQ.LIZ.LJJ(new C0XL1(1, l.longValue(), followGroupDetailActivity2.e));
                    return;
                }
                return;
            }
            DmtToast.makeNeutralToast((FollowGroupDetailActivity) aObjectS158S0100000_20.l0, updateFollowingGroupResponse.getStatusMsg()).show();
            return;
        }
        if (!(abstractC851310XLa instanceof C0XLY)) {
            return;
        }
        C819590Vyk.LJFF((FollowGroupDetailActivity) aObjectS158S0100000_20.l0, ((C0XLY) abstractC851310XLa).LIZ, R.string.__res_0x7f116fed);
    }

    public static final void onChanged$43(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) throws Throwable {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        if (abstractC851310XLa instanceof C0XLX) {
            if (((C0XLX) abstractC851310XLa).LIZ.LIZIZ.isEmpty()) {
                ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showEmpty();
                return;
            }
            final FollowingGroupSelectViewModel followingGroupSelectViewModelVV = ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV();
            followingGroupSelectViewModelVV.getClass();
            FollowingGroupApi.LIZ.getClass();
            Single.fromObservable(C0G0B.LIZ(C1489270okU.LIZ().queryFollowingGroupList(0L, UserPublishActiveness.INVALID_VALUE, 0, followingGroupSelectViewModelVV.f10218m, 0, 3, 1))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<QueryFollowingGroupListResponse>() { // from class: X.0XL7
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    followingGroupSelectViewModelVV.c.setValue(C0XLZ.LIZ);
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    followingGroupSelectViewModelVV.c.setValue(new C0XLY(e));
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
                /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
                @Override // io.reactivex.SingleObserver
                public final void onSuccess(QueryFollowingGroupListResponse queryFollowingGroupListResponse) {
                    ?? EmptyList;
                    boolean z;
                    boolean z2;
                    QueryFollowingGroupListResponse it = queryFollowingGroupListResponse;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<FollowGroup> groups = it.getGroups();
                    if (groups != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(groups, 10));
                        for (FollowGroup followGroup : groups) {
                            String name = followGroup.getName();
                            Intrinsics.checkNotNull(name);
                            EmptyList.add(new C08P2(followGroup.getGroupId(), null, name, 2));
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<C08P2> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) EmptyList);
                    mutableList.add(0, new C08P2(0L, TypeIntrinsics.asMutableList(followingGroupSelectViewModelVV.h), "全部", 4));
                    C407870FsE c407870FsE = followingGroupSelectViewModelVV.g;
                    c407870FsE.getClass();
                    c407870FsE.LIZ = mutableList;
                    if (it.getHasMore() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c407870FsE.LIZIZ = z;
                    c407870FsE.LIZJ = it.getCursor();
                    FollowingGroupSelectViewModel followingGroupSelectViewModel = followingGroupSelectViewModelVV;
                    NextLiveData<AbstractC851310XLa> nextLiveData = followingGroupSelectViewModel.c;
                    List<C08P2> list = followingGroupSelectViewModel.g.LIZ;
                    if (it.getHasMore() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nextLiveData.setValue(new C0XLX(new C0XLP(null, list, z2, true, 1)));
                }
            });
            return;
        }
        if (abstractC851310XLa instanceof C0XLY) {
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showError();
        } else {
            if (!(abstractC851310XLa instanceof C0XLZ)) {
                return;
            }
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showLoading();
        }
    }

    public static final void onChanged$44(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        if (abstractC851310XLa instanceof C0XLX) {
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
            List list = ((C0XLX) abstractC851310XLa).LIZ.LIZIZ;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.following.group.viewModel.FollowingSystemGroupInfo>");
            if (list.size() > 1) {
                ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.zsw).setVisibility(0);
                C08P0 c08p0 = (C08P0) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).k.getValue();
                c08p0.getClass();
                c08p0.a = list;
                c08p0.notifyDataSetChanged();
            }
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).uV().setData(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV().h);
            ((IndexView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.lqd)).LIZ(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV().i, ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV().j);
            return;
        }
        if (abstractC851310XLa instanceof C0XLY) {
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.zsw).setVisibility(8);
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).uV().setData(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV().h);
            ((IndexView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.lqd)).LIZ(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV().i, ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV().j);
            return;
        }
        if (!(abstractC851310XLa instanceof C0XLZ)) {
            return;
        }
        ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showLoading();
    }

    public static final void onChanged$45(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        if (abstractC851310XLa instanceof C0XLX) {
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
            C0XLU c0xluUV = ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).uV();
            Collection collection = ((C0XLX) abstractC851310XLa).LIZ.LIZIZ;
            Intrinsics.checkNotNull(collection, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.im.service.model.IMUser>");
            c0xluUV.setData(collection);
            ((IndexView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.lqd)).LIZ(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV().i, ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).vV().j);
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.lqd).setVisibility(0);
            return;
        }
        if (abstractC851310XLa instanceof C0XLY) {
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).uV().setData(CollectionsKt__CollectionsKt.emptyList());
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).setBuilder(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).p);
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.lqd).setVisibility(8);
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showError();
            return;
        }
        if (!(abstractC851310XLa instanceof C0XLZ)) {
            return;
        }
        ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$47(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        if (abstractC851310XLa instanceof C0XLX) {
            C0XLX c0xlx = (C0XLX) abstractC851310XLa;
            T t2 = c0xlx.LIZ.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupOperateMemberResponse");
            C0XLI c0xli = (C0XLI) t2;
            IMUser iMUser = c0xli.LIZ;
            int i = c0xli.LIZIZ;
            List<E> list = c0xlx.LIZ.LIZIZ;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            FollowGroupSelectFragment followGroupSelectFragment = (FollowGroupSelectFragment) aObjectS158S0100000_20.l0;
            if (!list.isEmpty()) {
                String str = (String) list.get(0);
                Iterator<T> it = followGroupSelectFragment.vV().h.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.equals$default(((IMUser) it.next()).getUid(), str, false, 2, null)) {
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), followGroupSelectFragment.getString(R.string.__res_0x7f116ee7));
                        return;
                    }
                }
            }
            if (iMUser == null) {
                return;
            }
            Set<String> set = followGroupSelectFragment.vV().k;
            String uid = iMUser.getUid();
            if (uid == null) {
                uid = "";
            }
            set.add(uid);
            RecyclerView.Adapter adapter = ((RecyclerView) followGroupSelectFragment._$_findCachedViewById(R.id.spn)).getAdapter();
            if (adapter == null) {
                return;
            }
            adapter.notifyItemChanged(i, "add");
            return;
        }
        if (!(abstractC851310XLa instanceof C0XLY)) {
            return;
        }
        C819590Vyk.LJFF(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).getActivity(), ((C0XLY) abstractC851310XLa).LIZ, R.string.__res_0x7f116fed);
    }

    public static final void onChanged$50(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num;
        C19312810aJ followerStatusChangedModel = (C19312810aJ) obj;
        C831150WcI c831150WcI = (C831150WcI) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(followerStatusChangedModel);
        c831150WcI.getClass();
        Intrinsics.checkNotNullParameter(followerStatusChangedModel, "followerStatusChangedModel");
        if (c831150WcI.getItemCount() != 0 && (num = c831150WcI.LLLLIL().s) != null) {
            int iIntValue = num.intValue();
            SelfFollowerRelationViewModel selfFollowerRelationViewModelLLLLIL = c831150WcI.LLLLIL();
            int i = followerStatusChangedModel.LIZJ;
            if (i != followerStatusChangedModel.LJ) {
                if (i == 1) {
                    iIntValue++;
                } else if (i == 0) {
                    iIntValue--;
                }
            }
            selfFollowerRelationViewModelLLLLIL.s = Integer.valueOf(iIntValue);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" (");
            AhaUtil.Companion.getClass();
            DecimalFormat decimalFormat = C831170WcK.LIZ.get();
            String str = null;
            Integer numValueOf = null;
            if (decimalFormat != null) {
                Integer num2 = c831150WcI.LLLLIL().s;
                if (num2 != null) {
                    numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(num2.intValue(), 0));
                }
                str = decimalFormat.format(numValueOf);
            }
            sb.append(str);
            sb.append("人)");
            String strRelease = StringBuilderCache.release(sb);
            List<C0UUU> list = c831150WcI.b;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.following.ui.adapter.FansGroupData>");
            List listAsMutableList = TypeIntrinsics.asMutableList(list);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c831150WcI.LLLLIL().o.get(0));
            sb2.append(strRelease);
            listAsMutableList.set(0, new C0UUU(0, StringBuilderCache.release(sb2)));
            c831150WcI.notifyItemChanged(0);
        }
    }

    public static final void onChanged$6(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Callable<C283600AxH> callableLJ;
        InterfaceC843780Wwf interfaceC843780Wwf;
        C843060WvV c843060WvV = (C843060WvV) obj;
        if (c843060WvV.LIZIZ) {
            C843110Wva c843110Wva = (C843110Wva) aObjectS158S0100000_20.l0;
            int i = c843060WvV.LIZ;
            c843110Wva.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoSnapshot:pro: ");
            sb.append(i);
            C844080Wx9.LIZ("FramePreviewPresenter", StringBuilderCache.release(sb));
            if (i != c843110Wva.g) {
                c843110Wva.g = i;
                long j = c843110Wva.f;
                if (j > 0) {
                    float f = (i / j) * 100;
                    try {
                        C843040WvT c843040WvTT = c843110Wva.T();
                        if (c843040WvTT != null && (interfaceC843780Wwf = c843040WvTT.d) != null) {
                            callableLJ = interfaceC843780Wwf.LJ(f);
                        } else {
                            callableLJ = null;
                        }
                        Disposable disposable = Observable.fromCallable(callableLJ).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(c843110Wva, 81), 10), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(50), 10));
                        Intrinsics.checkNotNull(disposable);
                        Intrinsics.checkNotNullParameter(disposable, "disposable");
                        c843110Wva.b.add(disposable);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.pl.see.pre.epf", "sevisn", "java/lang/Throwable", ProfileManager.VERSION);
                        C844080Wx9.LIZJ("FramePreviewPresenter", th);
                    }
                }
            }
        }
    }

    public static final void onChanged$65(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() != 0 && num.intValue() != 100) {
                if (num.intValue() != 1 && num.intValue() != 200) {
                    if (num.intValue() == -1) {
                        DoubleColorBallAnimationView doubleColorBallAnimationView = ((PanelListLoadingPresenter) aObjectS158S0100000_20.l0).a;
                        if (doubleColorBallAnimationView != null) {
                            ViewExtensionsKt.makeGone(doubleColorBallAnimationView);
                        }
                        PanelVacantView panelVacantView = ((PanelListLoadingPresenter) aObjectS158S0100000_20.l0).b;
                        if (panelVacantView != null) {
                            ViewExtensionsKt.LJIIIIZZ(panelVacantView);
                        }
                        PanelListLoadingPresenter panelListLoadingPresenter = (PanelListLoadingPresenter) aObjectS158S0100000_20.l0;
                        PanelVacantView panelVacantView2 = panelListLoadingPresenter.b;
                        if (panelVacantView2 != null) {
                            panelVacantView2.setRefreshClickListener(new ALambdaS851S0100000_20(panelListLoadingPresenter, 521));
                            return;
                        }
                        return;
                    }
                    if (num.intValue() != 300) {
                        return;
                    }
                    DoubleColorBallAnimationView doubleColorBallAnimationView2 = ((PanelListLoadingPresenter) aObjectS158S0100000_20.l0).a;
                    if (doubleColorBallAnimationView2 != null) {
                        ViewExtensionsKt.makeGone(doubleColorBallAnimationView2);
                    }
                    PanelVacantView panelVacantView3 = ((PanelListLoadingPresenter) aObjectS158S0100000_20.l0).b;
                    if (panelVacantView3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(panelVacantView3);
                    }
                    PanelListLoadingPresenter panelListLoadingPresenter2 = (PanelListLoadingPresenter) aObjectS158S0100000_20.l0;
                    PanelVacantView panelVacantView4 = panelListLoadingPresenter2.b;
                    if (panelVacantView4 == null) {
                        return;
                    }
                    panelVacantView4.setRefreshClickListener(new ALambdaS851S0100000_20(panelListLoadingPresenter2, 522));
                    return;
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView3 = ((PanelListLoadingPresenter) aObjectS158S0100000_20.l0).a;
                if (doubleColorBallAnimationView3 != null) {
                    ViewExtensionsKt.makeGone(doubleColorBallAnimationView3);
                }
                PanelVacantView panelVacantView5 = ((PanelListLoadingPresenter) aObjectS158S0100000_20.l0).b;
                if (panelVacantView5 == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(panelVacantView5);
                return;
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView4 = ((PanelListLoadingPresenter) aObjectS158S0100000_20.l0).a;
            if (doubleColorBallAnimationView4 != null) {
                ViewExtensionsKt.LJIIIIZZ(doubleColorBallAnimationView4);
            }
            PanelVacantView panelVacantView6 = ((PanelListLoadingPresenter) aObjectS158S0100000_20.l0).b;
            if (panelVacantView6 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(panelVacantView6);
        }
    }

    public static final void onChanged$74(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        boolean z = true;
        try {
            if (pageVisibleChangedEvent.pageChangeBySwipOrPage == 0) {
                ((PandaProfileUserPager) aObjectS158S0100000_20.l0).LLD(pageVisibleChangedEvent.isVisible());
            }
            if (pageVisibleChangedEvent.pageChangeBySwipOrPage == 1) {
                ProfileTabManager profileTabManagerLJLIIIL = ((PandaProfileUserPager) aObjectS158S0100000_20.l0).LJLIIIL();
                PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) aObjectS158S0100000_20.l0;
                pageVisibleChangedEvent.isVisible();
                pandaProfileUserPager.LJJZ();
                Iterator it = ((ArrayList) profileTabManagerLJLIIIL.LJIILL).iterator();
                while (it.hasNext()) {
                }
                ((PandaProfileUserPager) aObjectS158S0100000_20.l0).LJLIIIL().LJJIIZI(pageVisibleChangedEvent.isVisible(), IProfileTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaProfileUserPager$initObserver$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errMsg=");
            sb.append(e.getMessage());
            sb.append(" localizedMessage=");
            sb.append(e.getLocalizedMessage());
            sb.append(" it=");
            sb.append(pageVisibleChangedEvent);
            sb.append(" isLiftcycleOwnerNull=");
            if (((PandaProfileUserPager) aObjectS158S0100000_20.l0).LJJJIL() != null) {
                z = false;
            }
            sb.append(z);
            sb.append(" this=");
            sb.append((PandaProfileUserPager) aObjectS158S0100000_20.l0);
            Ensure.ensureNotReachHere(new Exception(StringBuilderCache.release(sb)), "panda_profile_user_pager_observeShowOrHide");
        }
    }

    public static final void onChanged$75(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Integer numValueOf;
        boolean z;
        C19289910Ry c19289910Ry = (C19289910Ry) obj;
        try {
            ((PandaProfileUserPager) aObjectS158S0100000_20.l0).LJLLLL(c19289910Ry.LIZJ, c19289910Ry.LIZ, c19289910Ry.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaProfileUserPager$initObserver$8", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("errMsg=");
            sb.append(e.getMessage());
            sb.append(" localizedMessage=");
            sb.append(e.getLocalizedMessage());
            sb.append(" currentY=");
            Integer numValueOf2 = null;
            if (c19289910Ry != null) {
                numValueOf = Integer.valueOf(c19289910Ry.LIZ);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" maxY=");
            if (c19289910Ry != null) {
                numValueOf2 = Integer.valueOf(c19289910Ry.LIZIZ);
            }
            sb.append(numValueOf2);
            sb.append(" scrollPercent=");
            sb.append(c19289910Ry.LIZJ);
            sb.append(" isLiftcycleOwnerNull=");
            if (((PandaProfileUserPager) aObjectS158S0100000_20.l0).LJJJIL() == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" this=");
            sb.append((PandaProfileUserPager) aObjectS158S0100000_20.l0);
            Ensure.ensureNotReachHere(new Exception(sb.toString()), "panda_profile_user_pager_observeScroll");
        }
    }

    public static final void onChanged$140(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XX9 c0xx9LIZJ;
        String strLIZIZ;
        C0XXA c0xxaLIZ;
        String strLIZIZ2;
        C0XX9 c0xx9LIZJ2;
        String strLIZ;
        C0XXA c0xxaLIZ2;
        String strLIZ2;
        if (((Boolean) obj).booleanValue()) {
            ((TextView) ((C0XX6) aObjectS158S0100000_20.l0).LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            ((TextView) ((C0XX6) aObjectS158S0100000_20.l0).LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            C0XX8 c0xx8 = ((C0XX6) aObjectS158S0100000_20.l0).g;
            if (c0xx8 != null && (c0xxaLIZ2 = c0xx8.LIZ()) != null && (strLIZ2 = c0xxaLIZ2.LIZ()) != null) {
                C0XX6 c0xx6 = (C0XX6) aObjectS158S0100000_20.l0;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ2);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into((ISmartImageView) c0xx6.LJFF(R.id.j8w));
                lightenImageRequestBuilderLoad.display();
            }
            C0XX8 c0xx82 = ((C0XX6) aObjectS158S0100000_20.l0).g;
            if (c0xx82 != null && (c0xx9LIZJ2 = c0xx82.LIZJ()) != null && (strLIZ = c0xx9LIZJ2.LIZ()) != null) {
                C0XX6 c0xx62 = (C0XX6) aObjectS158S0100000_20.l0;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(strLIZ);
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.into((ISmartImageView) c0xx62.LJFF(R.id.j8t));
                lightenImageRequestBuilderLoad2.display();
                return;
            }
            return;
        }
        ((TextView) ((C0XX6) aObjectS158S0100000_20.l0).LJFF(R.id.j85)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        ((TextView) ((C0XX6) aObjectS158S0100000_20.l0).LJFF(R.id.j84)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        C0XX8 c0xx83 = ((C0XX6) aObjectS158S0100000_20.l0).g;
        if (c0xx83 != null && (c0xxaLIZ = c0xx83.LIZ()) != null && (strLIZIZ2 = c0xxaLIZ.LIZIZ()) != null) {
            C0XX6 c0xx63 = (C0XX6) aObjectS158S0100000_20.l0;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(strLIZIZ2);
            lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad3.into((ISmartImageView) c0xx63.LJFF(R.id.j8w));
            lightenImageRequestBuilderLoad3.display();
        }
        C0XX8 c0xx84 = ((C0XX6) aObjectS158S0100000_20.l0).g;
        if (c0xx84 == null || (c0xx9LIZJ = c0xx84.LIZJ()) == null || (strLIZIZ = c0xx9LIZJ.LIZIZ()) == null) {
            return;
        }
        C0XX6 c0xx64 = (C0XX6) aObjectS158S0100000_20.l0;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(strLIZIZ);
        lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad4.into((ISmartImageView) c0xx64.LJFF(R.id.j8t));
        lightenImageRequestBuilderLoad4.display();
    }

    public static final void onChanged$141(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        C0XX8 c0xx8 = ((C0XX5) aObjectS158S0100000_20.l0).g;
        if (c0xx8 != null && c0xx8.LJII() == 0) {
            ((C0XX5) aObjectS158S0100000_20.l0).setBackgroundColor(0);
        }
        C0XX8 c0xx82 = ((C0XX5) aObjectS158S0100000_20.l0).g;
        if (c0xx82 != null && c0xx82.LJII() == 1) {
            ((C0XX5) aObjectS158S0100000_20.l0).setPadding(0, DuxUnitExtensionKt.dp2px(16), 0, DuxUnitExtensionKt.dp2px(20));
            C1044620dBJ.LJJJLL(((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.dip), DuxUnitExtensionKt.dp2px(76));
            C1044620dBJ.LJJJZ(((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.dip), DuxUnitExtensionKt.dp2px(76));
            C1044620dBJ.LJJJLL(((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.dit), DuxUnitExtensionKt.dp2px(76));
            C1044620dBJ.LJJJZ(((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.dit), DuxUnitExtensionKt.dp2px(76));
        }
        C0XX5 c0xx5 = (C0XX5) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(bool);
        c0xx5.LJI(bool.booleanValue());
        if (bool.booleanValue()) {
            ((TextView) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.vbk)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            ((TextView) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.dir)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            ((TextView) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.diw)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            ((AppCompatRadioButton) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.diq)).setButtonDrawable(R.drawable.__res_0x7f082492);
            ((AppCompatRadioButton) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.diu)).setButtonDrawable(R.drawable.__res_0x7f082492);
            return;
        }
        ((TextView) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.vbk)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        ((TextView) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.dir)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        ((TextView) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.diw)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        ((AppCompatRadioButton) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.diq)).setButtonDrawable(R.drawable.__res_0x7f082493);
        ((AppCompatRadioButton) ((C0XX5) aObjectS158S0100000_20.l0).LJFF(R.id.diu)).setButtonDrawable(R.drawable.__res_0x7f082493);
    }

    public static final void onChanged$38(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XL1 c0xl1 = (C0XL1) obj;
        FollowingCustomGroupFragment followingCustomGroupFragment = (FollowingCustomGroupFragment) aObjectS158S0100000_20.l0;
        Intrinsics.checkNotNull(c0xl1);
        followingCustomGroupFragment.getClass();
        int i = c0xl1.LIZ;
        if (i != 0) {
            int i2 = -1;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        FollowingGroupApi.LIZ.getClass();
                        C0G0B.LIZ(C1489270okU.LIZ().queryFollowingGroupUserList(c0xl1.LIZIZ, 0L, 5)).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS493S0200000_20(followingCustomGroupFragment, c0xl1, 56), 28), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(followingCustomGroupFragment, 177), 28));
                        return;
                    }
                    return;
                }
                List<T> list = followingCustomGroupFragment.vV().mItems;
                String string = null;
                if (list != 0) {
                    Iterator it = list.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        FollowGroup followGroup = (FollowGroup) it.next();
                        if (followGroup != null && followGroup.getGroupId() == c0xl1.LIZIZ) {
                            i2 = i3;
                            break;
                        }
                        i3++;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    if (numValueOf != null && numValueOf.intValue() >= 0) {
                        followingCustomGroupFragment.vV().mItems.remove(numValueOf.intValue());
                        followingCustomGroupFragment.vV().notifyItemRemoved(numValueOf.intValue());
                    }
                }
                Collection collection = followingCustomGroupFragment.vV().mItems;
                if (collection == null || collection.isEmpty()) {
                    followingCustomGroupFragment.xV(true);
                }
                Context context = followingCustomGroupFragment.getContext();
                Context context2 = followingCustomGroupFragment.getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f116ef8);
                }
                DmtToast.makeNeutralToast(context, string).show();
                return;
            }
            List<T> list2 = followingCustomGroupFragment.vV().mItems;
            Intrinsics.checkNotNullExpressionValue(list2, "getData(...)");
            int i4 = 0;
            for (T t2 : list2) {
                if (t2 != null && t2.getGroupId() == c0xl1.LIZIZ) {
                    if (i4 < 0) {
                        return;
                    }
                    Object obj2 = followingCustomGroupFragment.vV().mItems.get(i4);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.FollowGroup");
                    ((FollowGroup) obj2).setName(c0xl1.LIZJ);
                    followingCustomGroupFragment.vV().notifyItemChanged(i4);
                    return;
                }
                i4++;
            }
            return;
        }
        followingCustomGroupFragment.vV().LLLLLZ(0, new FollowGroup(c0xl1.LIZIZ, c0xl1.LIZJ, "", 0, new ArrayList()));
        ((RecyclerView) followingCustomGroupFragment._$_findCachedViewById(R.id.j_e)).scrollToPosition(0);
        if (followingCustomGroupFragment.vV().mItems.size() == 1) {
            followingCustomGroupFragment.xV(false);
            followingCustomGroupFragment.vV().LLLLL();
        }
        if (followingCustomGroupFragment.getContext() == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(followingCustomGroupFragment.getContext(), "//profile/following/group/detail");
        smartRouteBuildRoute.withParam("enter_from", "all_follow_group");
        smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, c0xl1.LIZJ);
        smartRouteBuildRoute.withParam("group_id", c0xl1.LIZIZ);
        smartRouteBuildRoute.withParam("order", 1);
        smartRouteBuildRoute.withParam("follow_group_type", "custom");
        smartRouteBuildRoute.withParam("user_num", 0);
        smartRouteBuildRoute.open();
    }

    public static final void onChanged$39(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        AbstractC851310XLa abstractC851310XLa = (AbstractC851310XLa) obj;
        FollowingGroupDetailAdapter followingGroupDetailAdapter = null;
        if (abstractC851310XLa instanceof C0XLX) {
            C0XLP<T, E> c0xlp = ((C0XLX) abstractC851310XLa).LIZ;
            FollowGroupDetailActivity followGroupDetailActivity = (FollowGroupDetailActivity) aObjectS158S0100000_20.l0;
            if (c0xlp.LIZLLL) {
                FollowingGroupDetailAdapter followingGroupDetailAdapter2 = followGroupDetailActivity.h;
                if (followingGroupDetailAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    followingGroupDetailAdapter2 = null;
                }
                followingGroupDetailAdapter2.setData(CollectionsKt__CollectionsKt.emptyList());
                if (c0xlp.LIZIZ.isEmpty()) {
                    followGroupDetailActivity._$_findCachedViewById(R.id.pcd).setVisibility(8);
                    ((DmtStatusView) followGroupDetailActivity._$_findCachedViewById(R.id.uje)).showEmpty();
                    return;
                }
            }
            ((DmtStatusView) followGroupDetailActivity._$_findCachedViewById(R.id.uje)).reset();
            if (Intrinsics.areEqual(followGroupDetailActivity.Z3().a.LIZIZ, "custom")) {
                followGroupDetailActivity._$_findCachedViewById(R.id.pcd).setVisibility(0);
            }
            FollowingGroupDetailAdapter followingGroupDetailAdapter3 = followGroupDetailActivity.h;
            if (followingGroupDetailAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                followingGroupDetailAdapter3 = null;
            }
            followingGroupDetailAdapter3.setData(TypeIntrinsics.asMutableList(c0xlp.LIZIZ));
            if (c0xlp.LIZJ) {
                if (followGroupDetailActivity.Z3().c.LIZJ) {
                    if (followGroupDetailActivity._$_findCachedViewById(R.id.spn) == null) {
                        return;
                    }
                    FollowingGroupDetailAdapter followingGroupDetailAdapter4 = followGroupDetailActivity.h;
                    if (followingGroupDetailAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        followingGroupDetailAdapter = followingGroupDetailAdapter4;
                    }
                    followingGroupDetailAdapter.LLLLLLLZIL((RecyclerView) followGroupDetailActivity._$_findCachedViewById(R.id.spn), false);
                    return;
                }
                FollowingGroupDetailAdapter followingGroupDetailAdapter5 = followGroupDetailActivity.h;
                if (followingGroupDetailAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    followingGroupDetailAdapter = followingGroupDetailAdapter5;
                }
                followingGroupDetailAdapter.resetLoadMoreState();
                return;
            }
            FollowingGroupDetailAdapter followingGroupDetailAdapter6 = followGroupDetailActivity.h;
            if (followingGroupDetailAdapter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                followingGroupDetailAdapter6 = null;
            }
            followingGroupDetailAdapter6.LLLLLILLIL(followGroupDetailActivity.getResources().getString(R.string.__res_0x7f116f07));
            FollowingGroupDetailAdapter followingGroupDetailAdapter7 = followGroupDetailActivity.h;
            if (followingGroupDetailAdapter7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                followingGroupDetailAdapter = followingGroupDetailAdapter7;
            }
            followingGroupDetailAdapter.LLLLLLLLLL();
            return;
        }
        if (abstractC851310XLa instanceof C0XLZ) {
            FollowingGroupDetailAdapter followingGroupDetailAdapter8 = ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).h;
            if (followingGroupDetailAdapter8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                followingGroupDetailAdapter8 = null;
            }
            List<T> list = followingGroupDetailAdapter8.mItems;
            if (list != 0 && !list.isEmpty()) {
                ((DmtStatusView) ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
            } else {
                ((DmtStatusView) ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showLoading();
            }
            FollowingGroupDetailAdapter followingGroupDetailAdapter9 = ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).h;
            if (followingGroupDetailAdapter9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                followingGroupDetailAdapter = followingGroupDetailAdapter9;
            }
            followingGroupDetailAdapter.showLoadMoreLoading();
            return;
        }
        if (!(abstractC851310XLa instanceof C0XLY)) {
            return;
        }
        FollowingGroupDetailAdapter followingGroupDetailAdapter10 = ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).h;
        if (followingGroupDetailAdapter10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            followingGroupDetailAdapter10 = null;
        }
        List<T> list2 = followingGroupDetailAdapter10.mItems;
        if (list2 != 0 && !list2.isEmpty()) {
            FollowingGroupDetailAdapter followingGroupDetailAdapter11 = ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0).h;
            if (followingGroupDetailAdapter11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                followingGroupDetailAdapter = followingGroupDetailAdapter11;
            }
            followingGroupDetailAdapter.LLLLLLZZ();
            return;
        }
        ((DmtStatusView) ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
        ((DmtStatusView) ((FollowGroupDetailActivity) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).showError();
    }

    public static final void onChanged$46(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        if (((C776040UPn) obj).LIZ == 0) {
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).reset();
            ((DmtStatusView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.uje)).setBuilder(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).o);
            ((TextView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.et_search_kw)).setCursorVisible(false);
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.et_search_kw).clearFocus();
            View view_$_findCachedViewById = ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.et_search_kw);
            Intrinsics.checkNotNull(view_$_findCachedViewById, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view_$_findCachedViewById).setText("");
            C1220130hkO.LIZJ(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).getActivity(), ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.et_search_kw));
            FollowGroupSelectFragment followGroupSelectFragment = (FollowGroupSelectFragment) aObjectS158S0100000_20.l0;
            followGroupSelectFragment.f10216m = "";
            ((ImageView) followGroupSelectFragment._$_findCachedViewById(R.id.btn_clear)).setVisibility(8);
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.lqd).setVisibility(0);
            if (((RecyclerView.Adapter) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).k.getValue()).getItemCount() > 1) {
                ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.zsw).setVisibility(0);
            }
            ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).wV().setData(new ArrayList());
            C0XLT c0xltWV = ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).wV();
            String searchKeyWord = ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).f10216m;
            c0xltWV.getClass();
            Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
            c0xltWV.A = searchKeyWord;
            FollowGroupSelectFragment followGroupSelectFragment2 = (FollowGroupSelectFragment) aObjectS158S0100000_20.l0;
            C0XMG c0xmg = followGroupSelectFragment2.q;
            if (c0xmg != null) {
                ((RecyclerView) followGroupSelectFragment2._$_findCachedViewById(R.id.spn)).addItemDecoration(c0xmg);
            }
            ((RecyclerView) ((FollowGroupSelectFragment) aObjectS158S0100000_20.l0)._$_findCachedViewById(R.id.spn)).setAdapter(((FollowGroupSelectFragment) aObjectS158S0100000_20.l0).uV());
        }
    }

    public static final void onChanged$5(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        Object objCreateFailure;
        WindowManager.LayoutParams attributes;
        Float fValueOf;
        int i;
        float fFloatValue;
        Activity activity;
        Window window;
        long j;
        Activity activity2;
        Window window2;
        WindowManager.LayoutParams attributes2;
        IMiddlewareHostApp iMiddlewareHostApp;
        Activity activity3;
        Window window3;
        Activity activity4;
        Window window4;
        Map map = (Map) obj;
        if (!Intrinsics.areEqual(map, ((LiveBrightnessService) aObjectS158S0100000_20.l0).noStrategyMark)) {
            LiveBrightnessService liveBrightnessService = (LiveBrightnessService) aObjectS158S0100000_20.l0;
            try {
                WeakReference<Activity> weakReference = liveBrightnessService.activityContext;
                Boolean boolValueOf = null;
                if (weakReference != null && (activity4 = weakReference.get()) != null && (window4 = activity4.getWindow()) != null) {
                    attributes = window4.getAttributes();
                } else {
                    attributes = null;
                }
                if (map.isEmpty()) {
                    if (liveBrightnessService.haveChanged && (iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)) != null && iMiddlewareHostApp.getMainActivity() != null) {
                        if (attributes != null) {
                            attributes.screenBrightness = -1.0f;
                        }
                        WeakReference<Activity> weakReference2 = liveBrightnessService.activityContext;
                        if (weakReference2 != null && (activity3 = weakReference2.get()) != null && (window3 = activity3.getWindow()) != null) {
                            window3.setAttributes(attributes);
                        }
                    }
                } else {
                    String str = (String) map.get("target");
                    if (str != null) {
                        fValueOf = Float.valueOf(Float.parseFloat(str));
                    } else {
                        fValueOf = null;
                    }
                    String str2 = (String) map.get("smooth");
                    if (str2 != null) {
                        boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str2));
                    }
                    String str3 = (String) map.get("limit");
                    if (str3 != null) {
                        i = Integer.parseInt(str3);
                    } else {
                        i = -1;
                    }
                    if (fValueOf != null) {
                        if (i != -1 && liveBrightnessService.adjustTimes >= i) {
                            return;
                        }
                        WeakReference<Activity> weakReference3 = liveBrightnessService.activityContext;
                        if (weakReference3 != null && (activity2 = weakReference3.get()) != null && (window2 = activity2.getWindow()) != null && (attributes2 = window2.getAttributes()) != null) {
                            fFloatValue = attributes2.screenBrightness;
                        } else {
                            fFloatValue = -1.0f;
                        }
                        if (fFloatValue == -1.0f) {
                            fFloatValue = fValueOf.floatValue();
                        }
                        liveBrightnessService.adjustTimes++;
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fValueOf.floatValue());
                            String str4 = (String) map.get("duration");
                            if (str4 != null) {
                                j = Long.parseLong(str4);
                            } else {
                                j = 1000;
                            }
                            ValueAnimator duration = valueAnimatorOfFloat.setDuration(j);
                            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                            duration.addUpdateListener(new AUListenerS218S0200000_20(attributes, liveBrightnessService, 6));
                            duration.start();
                        } else {
                            if (attributes != null) {
                                attributes.screenBrightness = fValueOf.floatValue();
                            }
                            WeakReference<Activity> weakReference4 = liveBrightnessService.activityContext;
                            if (weakReference4 != null && (activity = weakReference4.get()) != null && (window = activity.getWindow()) != null) {
                                window.setAttributes(attributes);
                            }
                            liveBrightnessService.haveChanged = true;
                        }
                    } else {
                        return;
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bri6.LiveBrightnessService$brightnessStrategyObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                ALogger.i("LiveBrightnessUtil", "Brightness changed fail");
            }
        }
    }

    public static final void onChanged$52(AObjectS158S0100000_20 aObjectS158S0100000_20, Object obj) {
        C0XX8 c0xx8;
        C0XXA c0xxaLIZ;
        String strLIZIZ;
        C0XXA c0xxaLIZ2;
        String strLIZIZ2;
        C0XXA c0xxaLIZ3;
        String strLIZ;
        C0XXA c0xxaLIZ4;
        String strLIZ2;
        List<C0XX8> listLIZLLL;
        List<C0XX8> listLIZLLL2;
        Boolean bool = (Boolean) obj;
        C0XX8 c0xx82 = ((C0XXE) aObjectS158S0100000_20.l0).d;
        C0XX8 c0xx83 = null;
        if (c0xx82 != null && (listLIZLLL2 = c0xx82.LIZLLL()) != null) {
            c0xx8 = listLIZLLL2.get(0);
        } else {
            c0xx8 = null;
        }
        C0XX8 c0xx84 = ((C0XXE) aObjectS158S0100000_20.l0).d;
        if (c0xx84 != null && (listLIZLLL = c0xx84.LIZLLL()) != null) {
            c0xx83 = listLIZLLL.get(1);
        }
        Pair pair = new Pair(c0xx8, c0xx83);
        C0XX8 c0xx85 = (C0XX8) pair.getFirst();
        C0XX8 c0xx86 = (C0XX8) pair.getSecond();
        if (bool.booleanValue()) {
            if (c0xx85 != null && (c0xxaLIZ4 = c0xx85.LIZ()) != null && (strLIZ2 = c0xxaLIZ4.LIZ()) != null) {
                C0XXE c0xxe = (C0XXE) aObjectS158S0100000_20.l0;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ2);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                Object obj2 = c0xxe.e;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.controller.templateui.GridDoubleRadioBoxView");
                lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) obj2, R.id.dip));
                lightenImageRequestBuilderLoad.display();
            }
            if (c0xx86 != null && (c0xxaLIZ3 = c0xx86.LIZ()) != null && (strLIZ = c0xxaLIZ3.LIZ()) != null) {
                C0XXE c0xxe2 = (C0XXE) aObjectS158S0100000_20.l0;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(strLIZ);
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                Object obj3 = c0xxe2.e;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.controller.templateui.GridDoubleRadioBoxView");
                lightenImageRequestBuilderLoad2.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) obj3, R.id.dit));
                lightenImageRequestBuilderLoad2.display();
                return;
            }
            return;
        }
        if (c0xx85 != null && (c0xxaLIZ2 = c0xx85.LIZ()) != null && (strLIZIZ2 = c0xxaLIZ2.LIZIZ()) != null) {
            C0XXE c0xxe3 = (C0XXE) aObjectS158S0100000_20.l0;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(strLIZIZ2);
            lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
            Object obj4 = c0xxe3.e;
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.controller.templateui.GridDoubleRadioBoxView");
            lightenImageRequestBuilderLoad3.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) obj4, R.id.dip));
            lightenImageRequestBuilderLoad3.display();
        }
        if (c0xx86 == null || (c0xxaLIZ = c0xx86.LIZ()) == null || (strLIZIZ = c0xxaLIZ.LIZIZ()) == null) {
            return;
        }
        C0XXE c0xxe4 = (C0XXE) aObjectS158S0100000_20.l0;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(strLIZIZ);
        lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.CENTER_CROP);
        Object obj5 = c0xxe4.e;
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.controller.templateui.GridDoubleRadioBoxView");
        lightenImageRequestBuilderLoad4.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) obj5, R.id.dit));
        lightenImageRequestBuilderLoad4.display();
    }
}
