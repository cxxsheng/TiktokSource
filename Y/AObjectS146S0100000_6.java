package Y;

import X.AbstractC280440AsB;
import X.AbstractC280870Ass;
import X.AbstractC285920B2l;
import X.AbstractC286040B2x;
import X.AbstractC307930BvQ;
import X.BinderC280170Ark;
import X.C078V;
import X.C0B2X;
import X.C0B2Y;
import X.C0B6F;
import X.C0B6O;
import X.C0B6S;
import X.C0BB1;
import X.C0BB2;
import X.C0BBC;
import X.C0BBI;
import X.C0BKJ;
import X.C0BKK;
import X.C0BKM;
import X.C0BTH;
import X.C0BUO;
import X.C0BVD;
import X.C0BZ7;
import X.C0C07;
import X.C0C4H;
import X.C0C4M;
import X.C0C4V;
import X.C0C4W;
import X.C0C58;
import X.C0C5J;
import X.C0C7H;
import X.C0CAV;
import X.C0CCT;
import X.C0CID;
import X.C0CIG;
import X.C0CIO;
import X.C0CN0;
import X.C0CN1;
import X.C0CN2;
import X.C0CNM;
import X.C0CNQ;
import X.C0Q7A;
import X.C1298460jmj;
import X.C12M5;
import X.C1463260o4X;
import X.C1472450oJM;
import X.C1596160rWt;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1673506aA;
import X.C1674810tZk;
import X.C1776360wDX;
import X.C1EWD;
import X.C2359291HGy;
import X.C270180Abd;
import X.C274780Aj3;
import X.C277400AnH;
import X.C279530Aqi;
import X.C279560Aql;
import X.C279790Ar8;
import X.C280420As9;
import X.C280680AsZ;
import X.C280860Asr;
import X.C280880Ast;
import X.C280890Asu;
import X.C280900Asv;
import X.C280910Asw;
import X.C280920Asx;
import X.C280950At0;
import X.C285840B2d;
import X.C285910B2k;
import X.C286030B2w;
import X.C286050B2y;
import X.C286900B6f;
import X.C287000B6p;
import X.C288140BAz;
import X.C289910BHu;
import X.C292810BSy;
import X.C293600BVz;
import X.C294720Ba7;
import X.C294740Ba9;
import X.C294800BaF;
import X.C294890BaO;
import X.C294930BaS;
import X.C295060Baf;
import X.C295180Bar;
import X.C298990Bh0;
import X.C299130BhE;
import X.C302670Bmw;
import X.C304860BqT;
import X.C307660Buz;
import X.C309290Bxc;
import X.C309430Bxq;
import X.C309480Bxv;
import X.C309570By4;
import X.C309850ByW;
import X.C309870ByY;
import X.C310290BzE;
import X.C315150CGw;
import X.C315560CIl;
import X.C316640CMp;
import X.C316690CMu;
import X.C316720CMx;
import X.C316730CMy;
import X.C316740CMz;
import X.C445490HSe;
import X.C633800Oml;
import X.C671040QDr;
import X.C849740XEz;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC918970Zue;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.adapter.OpenFeatureTabPageAdapter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab;
import com.bytedance.android.live.liveinteract.awemeplay.view.LiveVideoCommentSelectAwemePanelView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongSingState;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongWidget;
import com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager;
import com.bytedance.android.live.liveinteract.interactivesong.speech.SpeechRecognizerProxy;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.IncreasePriceApplyDialog;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.widget.GuestApplyContentWidget;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkApplyListWidget;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget;
import com.bytedance.android.live.liveinteract.manager.MultiLinkAdminManager;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.GetInfoBeforeAddPriceResponse;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForAudience;
import com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog;
import com.bytedance.android.live.livepkaudience.dialog.PkAudiencePreApplyDialog;
import com.bytedance.android.live.livepkaudience.dialog.PkGuestApplyDialog;
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceAnchorWidget;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget;
import com.bytedance.android.live.lynx.ui.paidlive.LynxLiveFeature;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapterV2;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.search.impl.search.ILiveSearchApi;
import com.bytedance.android.live.search.impl.search.LiveSearchHistoryManager;
import com.bytedance.android.live.search.impl.search.LiveSearchIntermediateFragment;
import com.bytedance.android.live.search.impl.search.LiveSearchIntermediateView;
import com.bytedance.android.live.search.impl.search.model.LiveSearchResultParam;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchIntermediateViewModel;
import com.bytedance.android.live.ui.CenterScrollLayoutManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelite.LiveLiteFragment;
import com.bytedance.android.livelite.LivePluginState;
import com.bytedance.android.livelite.event.LiveLiteEvent;
import com.bytedance.android.livelite.progress.ProgressViewHolderImpl;
import com.bytedance.android.livelite.utils.LiveBundleOptUtils;
import com.bytedance.android.livelite.view.LiveLiteCoverView;
import com.bytedance.android.livesdk.chatroom.end.LiveCoverStreamPlayView;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchData;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.OrderSingItemAction;
import com.bytedance.android.livesdk.chatroom.tabliveguide.InnerCardTabliveGuideView;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabliveGuideFragment;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.drawer.LiveSingleDrawerDialog;
import com.bytedance.android.livesdk.feed.drawerfeed.singledraw.SingleListDrawFragment;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiAnchorStartDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting.KtvChallengeSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.guest.RealTimeChorusGuestWidget;
import com.bytedance.android.livesdk.live.listprovider.DouyinXTabListProvider;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashSearchDialogFragment;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.desc.CountDownWithDescTextView;
import com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2;
import com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI;
import com.bytedance.android.shopping.store.tabkit.TabKitPresenter;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment;
import com.ss.android.ugc.aweme.account.business.trusted.dialog.TrustedEnvLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.ad.AdLiveWindowSession;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.FeedVideoSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dsp.MusicDspActivity;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.UserPlaylistActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.ui.CountdownTextView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder;
import com.ss.android.ugc.aweme.im.sdk.detail.FansGroupBadMembersManageFragmentOld;
import com.ss.android.ugc.aweme.im.sdk.detail.adapter.BadMemberListAdapterOld;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistActivity;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchMiddleFragment;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultFeedFragment;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryLast;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS14S1101000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class AObjectS146S0100000_6 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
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
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                onChanged$147(this, obj);
                break;
            case 148:
                onChanged$148(this, obj);
                break;
            case 149:
                onChanged$149(this, obj);
                break;
            case 150:
                onChanged$150(this, obj);
                break;
            case 151:
                onChanged$151(this, obj);
                break;
            case 152:
                onChanged$152(this, obj);
                break;
        }
    }

    public static final void onChanged$114(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((AdLiveWindowSession) aObjectS146S0100000_6.l0).LIZLLL();
    }

    public static final void onChanged$141(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((Function1) aObjectS146S0100000_6.l0).invoke(obj);
    }

    public static final void onChanged$142(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((Function0) aObjectS146S0100000_6.l0).invoke();
    }

    public static final void onChanged$75(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((LiveLiteCoverView) aObjectS146S0100000_6.l0).LJI();
    }

    public static final void onChanged$84(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((LiveCoverStreamPlayView) aObjectS146S0100000_6.l0).D1();
    }

    public static final void onChanged$98(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((KtvChallengeSettingDialog) aObjectS146S0100000_6.l0).updateChallengeSettingData();
    }

    public AObjectS146S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$101(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (obj != null) {
            RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = ((RealTimeChorusAnchorWidget) aObjectS146S0100000_6.l0).L;
        }
    }

    public static final void onChanged$102(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (obj != null) {
            RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = ((RealTimeChorusGuestWidget) aObjectS146S0100000_6.l0).g2;
        }
    }

    public static final void onChanged$105(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((LiveFlashSearchDialogFragment) aObjectS146S0100000_6.l0).dismiss();
        }
    }

    public static final void onChanged$121(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        DmtToast.makeNeutralToast((UserPlaylistActivity) aObjectS146S0100000_6.l0, (String) obj).show();
    }

    public static final void onChanged$129(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        DmtToast.makeNeutralToast((LunaUserPlaylistActivity) aObjectS146S0100000_6.l0, (String) obj).show();
    }

    public static final void onChanged$14(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((IncreasePriceApplyDialog) aObjectS146S0100000_6.l0).dismiss();
        }
    }

    public static final void onChanged$151(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C294930BaS c294930BaS = (C294930BaS) obj;
        if (c294930BaS != null) {
            ((BasePaidLinkMicWidget) aObjectS146S0100000_6.l0).Jg(c294930BaS);
        }
    }

    public static final void onChanged$23(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((C294800BaF) aObjectS146S0100000_6.l0).Ig((IText) obj);
    }

    public static final void onChanged$26(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((C292810BSy) aObjectS146S0100000_6.l0).Jg((IText) obj);
    }

    public static final void onChanged$35(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String str = (String) obj;
        if (str != null) {
            ((GuestLinkMainPageDialogForAudience) aObjectS146S0100000_6.l0).onSeiUpdate(str);
        }
    }

    public static final void onChanged$40(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((ChatMatchDialog) aObjectS146S0100000_6.l0).updateMatching(Intrinsics.areEqual(obj, Boolean.TRUE));
    }

    public static final void onChanged$43(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((PkAudiencePreApplyDialog) aObjectS146S0100000_6.l0).updateTitleText((Text) obj);
    }

    public static final void onChanged$48(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((PkGuestApplyDialog) aObjectS146S0100000_6.l0).updateTitleText((Text) obj);
    }

    public static final void onChanged$49(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        WaitingListUser waitingListUser = (WaitingListUser) obj;
        if (waitingListUser != null) {
            ((PkGuestApplyDialog) aObjectS146S0100000_6.l0).updateWaitingInfo(waitingListUser);
        }
    }

    public static final void onChanged$61(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String str = (String) obj;
        LiveSearchIntermediateFragment liveSearchIntermediateFragment = (LiveSearchIntermediateFragment) aObjectS146S0100000_6.l0;
        if (str == null) {
            str = "";
        }
        liveSearchIntermediateFragment.g = str;
    }

    public static final void onChanged$72(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((LiveLiteCoverView) aObjectS146S0100000_6.l0).N = SystemClock.elapsedRealtime();
    }

    public static final void onChanged$8(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C849740XEz c849740XEz = ((C0C4W) aObjectS146S0100000_6.l0).n;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
    }

    public static final void onChanged$81(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LiveCoverStreamPlayView) aObjectS146S0100000_6.l0).D1();
        }
    }

    public static final void onChanged$85(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LiveCoverStreamPlayView) aObjectS146S0100000_6.l0).D1();
        }
    }

    public static final void onChanged$87(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LiveInnerTabGuideManager manager = ((InnerCardTabliveGuideView) aObjectS146S0100000_6.l0).getManager();
        if (manager != null) {
            manager.el1();
        }
    }

    public static final void onChanged$88(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LiveInnerTabGuideManager manager = ((InnerCardTabliveGuideView) aObjectS146S0100000_6.l0).getManager();
        if (manager != null) {
            manager.el1();
        }
    }

    public static final void onChanged$89(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = ((LiveInnerTabliveGuideFragment) aObjectS146S0100000_6.l0).uV();
        if (liveInnerTabGuideManagerUV != null) {
            liveInnerTabGuideManagerUV.el1();
        }
    }

    public static final void onChanged$90(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = ((LiveInnerTabliveGuideFragment) aObjectS146S0100000_6.l0).uV();
        if (liveInnerTabGuideManagerUV != null) {
            liveInnerTabGuideManagerUV.el1();
        }
    }

    public static final void onChanged$92(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LiveSingleDrawerDialog) aObjectS146S0100000_6.l0).dismiss();
        }
    }

    public static final void onChanged$95(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C286030B2w c286030B2w = (C286030B2w) obj;
        if (c286030B2w != null) {
            ((SingleListDrawFragment) aObjectS146S0100000_6.l0).uV(c286030B2w.LIZ, c286030B2w.LIZIZ);
        }
    }

    public static final void onChanged$97(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ((MediaMultiAnchorStartDialog) aObjectS146S0100000_6.l0).updateInviteBtn();
        ((MediaMultiAnchorStartDialog) aObjectS146S0100000_6.l0).updateTitle();
    }

    public static final void onChanged$100(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        KtvRoomContainerWidget ktvRoomContainerWidget;
        C0CCT c0cct;
        IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) obj;
        if (iVoiceLiveTheme != null && (ktvRoomContainerWidget = ((KtvRoomGuestWidget) aObjectS146S0100000_6.l0).g2) != null && (c0cct = ktvRoomContainerWidget.l) != null) {
            c0cct.LJLZ(iVoiceLiveTheme);
        }
    }

    public static final void onChanged$104(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        List list = (List) obj;
        C287000B6p c287000B6p = ((LiveFlashSearchDialogFragment) aObjectS146S0100000_6.l0).adapter;
        if (c287000B6p != null) {
            ((ArrayList) c287000B6p.b).clear();
            if (list != null) {
                ((ArrayList) c287000B6p.b).addAll(list);
            }
            c287000B6p.notifyDataSetChanged();
        }
    }

    public static final void onChanged$107(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (((Number) obj).intValue() == 0) {
            StatusView statusView = ((TabKitPresenter) aObjectS146S0100000_6.l0).k;
            if (statusView != null) {
                statusView.showError();
                return;
            }
            return;
        }
        StatusView statusView2 = ((TabKitPresenter) aObjectS146S0100000_6.l0).k;
        if (statusView2 == null) {
            return;
        }
        statusView2.reset();
    }

    public static final void onChanged$108(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        BaseAccountFlowActivity baseAccountFlowActivity = (BaseAccountFlowActivity) aObjectS146S0100000_6.l0;
        baseAccountFlowActivity.getClass();
        Window window = baseAccountFlowActivity.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iIntValue);
        }
    }

    public static final void onChanged$109(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String str = (String) obj;
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((TrustedEnvLoginPadDialog) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id._08b_res_0x7f0ab0df);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.LJ(str, "", null);
        }
    }

    public static final void onChanged$111(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String str = (String) obj;
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BaseTrustedEnvLogicFragment) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id._08b_res_0x7f0ab0df);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.LJ(str, "", null);
        }
    }

    public static final void onChanged$113(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        AdLiveWindowSession adLiveWindowSession;
        View view;
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && (view = (adLiveWindowSession = (AdLiveWindowSession) aObjectS146S0100000_6.l0).LJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(adLiveWindowSession.LIZIZ(), view);
        }
    }

    public static final void onChanged$118(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            View view = (View) aObjectS146S0100000_6.l0;
            if (view != null) {
                view.setImportantForAccessibility(4);
                return;
            }
            return;
        }
        View view2 = (View) aObjectS146S0100000_6.l0;
        if (view2 == null) {
            return;
        }
        view2.setImportantForAccessibility(1);
    }

    public static final void onChanged$120(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        PlaylistAddSongFragment playlistAddSongFragment = (PlaylistAddSongFragment) aObjectS146S0100000_6.l0;
        playlistAddSongFragment.getClass();
        playlistAddSongFragment.FV(new ACListenerS43S0100000_6(playlistAddSongFragment, 445));
    }

    public static final void onChanged$127(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            final FansGroupBadMembersManageFragmentOld fansGroupBadMembersManageFragmentOld = (FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0;
            fansGroupBadMembersManageFragmentOld.n = false;
            CountDownTimer countDownTimer = new CountDownTimer() { // from class: X.0BOv
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ() {
                    Integer value = fansGroupBadMembersManageFragmentOld.zV().f.getValue();
                    if (value != null && value.intValue() > 0) {
                        TextView textView = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                        if (textView != null) {
                            textView.setEnabled(true);
                        }
                        TextView textView2 = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                        if (textView2 != null) {
                            String string = fansGroupBadMembersManageFragmentOld.getString(R.string.__res_0x7f1140ac);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String str = String.format(string, Arrays.copyOf(new Object[]{value}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            textView2.setText(str);
                        }
                        TextView textView3 = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                        if (textView3 != null) {
                            textView3.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060f72));
                        }
                    } else {
                        TextView textView4 = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                        if (textView4 != null) {
                            textView4.setEnabled(false);
                        }
                        TextView textView5 = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                        if (textView5 != null) {
                            textView5.setText(fansGroupBadMembersManageFragmentOld.getString(R.string.__res_0x7f1140ab));
                        }
                        TextView textView6 = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                        if (textView6 != null) {
                            textView6.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060187));
                        }
                    }
                    fansGroupBadMembersManageFragmentOld.n = true;
                }

                {
                    super(5000L, 1000L);
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j) {
                    TextView textView = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                    if (textView != null) {
                        textView.setEnabled(false);
                    }
                    TextView textView2 = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                    if (textView2 != null) {
                        textView2.setText(fansGroupBadMembersManageFragmentOld.getString(R.string.__res_0x7f1140ae, Long.valueOf((j / 1000) + 1)));
                    }
                    TextView textView3 = (TextView) fansGroupBadMembersManageFragmentOld._$_findCachedViewById(R.id.dui);
                    if (textView3 != null) {
                        textView3.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060187));
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(countDownTimer);
            fansGroupBadMembersManageFragmentOld.k = countDownTimer.start();
        }
    }

    public static final void onChanged$140(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        EnterRoomInfoResult enterRoomInfoResult;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            enterRoomInfoResult = (EnterRoomInfoResult) kVData.getData();
        } else {
            enterRoomInfoResult = null;
        }
        ((AbstractC307930BvQ) aObjectS146S0100000_6.l0).onPreGetEnterInfo(enterRoomInfoResult, true);
        ((AbstractC307930BvQ) aObjectS146S0100000_6.l0).removePreGetEnterInfoObserver();
    }

    public static final void onChanged$15(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C849740XEz c849740XEz;
        List<?> list = (List) obj;
        if (list != null && !list.isEmpty() && (c849740XEz = ((AudioTalkSettingFragment) aObjectS146S0100000_6.l0).s) != null) {
            c849740XEz.a = list;
            c849740XEz.notifyDataSetChanged();
        }
    }

    public static final void onChanged$22(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() != WaitingListType.UNKNOWN.ordinal()) {
                ((GuestApplyContentWidget) aObjectS146S0100000_6.l0).q = num.intValue();
            }
        }
    }

    public static final void onChanged$27(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
            ((MultiLinkAdminManager) aObjectS146S0100000_6.l0).LJJLIIIJILLIZJL();
        }
    }

    public static final void onChanged$28(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
            ((AdminLinkManager) aObjectS146S0100000_6.l0).LJ();
        }
    }

    public static final void onChanged$3(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C1463260o4X) aObjectS146S0100000_6.l0).zV(true);
        } else {
            ((C1463260o4X) aObjectS146S0100000_6.l0).zV(false);
        }
    }

    public static final void onChanged$33(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) obj;
        if (iVoiceLiveTheme != null) {
            C309480Bxv c309480Bxv = (C309480Bxv) aObjectS146S0100000_6.l0;
            if (c309480Bxv.b == c309480Bxv.b) {
                c309480Bxv.LIZ().LJFF(iVoiceLiveTheme);
            }
        }
    }

    public static final void onChanged$41(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ChatMatchDialog) aObjectS146S0100000_6.l0).updateApplyText(0);
        }
    }

    public static final void onChanged$42(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ChatMatchDialog) aObjectS146S0100000_6.l0).updateApplyText(1);
        }
    }

    public static final void onChanged$44(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        PrepareApplyUser prepareApplyUser = (PrepareApplyUser) obj;
        if (prepareApplyUser != null) {
            ((PkAudiencePreApplyDialog) aObjectS146S0100000_6.l0).updateWaitingInfo(prepareApplyUser);
            return;
        }
        View view = ((PkAudiencePreApplyDialog) aObjectS146S0100000_6.l0).userInfoContainer;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public static final void onChanged$46(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() != WaitingListType.UNKNOWN.ordinal()) {
                ((PkGuestApplyDialog) aObjectS146S0100000_6.l0).mCurrentWaitingListType = num.intValue();
            }
        }
    }

    public static final void onChanged$64(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String str = (String) obj;
        if (str != null) {
            C0BBC c0bbc = (C0BBC) aObjectS146S0100000_6.l0;
            EditText editText = c0bbc.f;
            if (editText != null) {
                editText.setText(str);
            }
            EditText editText2 = c0bbc.f;
            if (editText2 != null) {
                editText2.setSelection(str.length());
            }
            C293600BVz.LIZIZ(c0bbc.f);
        }
    }

    public static final void onChanged$80(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        boolean zBooleanValue;
        Boolean bool = (Boolean) obj;
        LiveCoverStreamPlayView liveCoverStreamPlayView = (LiveCoverStreamPlayView) aObjectS146S0100000_6.l0;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        liveCoverStreamPlayView.e = zBooleanValue;
    }

    public static final void onChanged$83(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LivePlayerView livePlayerView = ((LiveCoverStreamPlayView) aObjectS146S0100000_6.l0).d;
            if (livePlayerView != null) {
                livePlayerView.setVisibility(0);
            }
            LiveCoverStreamPlayView liveCoverStreamPlayView = (LiveCoverStreamPlayView) aObjectS146S0100000_6.l0;
            System.currentTimeMillis();
            liveCoverStreamPlayView.getClass();
        }
    }

    public static final void onChanged$9(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        VideoTab videoTab = (VideoTab) obj;
        C0C4W c0c4w = (C0C4W) aObjectS146S0100000_6.l0;
        if (c0c4w.p) {
            c0c4w.vV(videoTab);
        } else {
            c0c4w.q = videoTab;
        }
    }

    public static final void onChanged$91(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV;
        if (((Boolean) obj).booleanValue() && (liveInnerTabGuideManagerUV = ((LiveInnerTabliveGuideFragment) aObjectS146S0100000_6.l0).uV()) != null) {
            liveInnerTabGuideManagerUV.cl1((LiveInnerTabliveGuideFragment) aObjectS146S0100000_6.l0);
        }
    }

    public static final void onChanged$96(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (((MediaMultiAnchorStartDialog) aObjectS146S0100000_6.l0).isShowing()) {
            ((MediaMultiAnchorStartDialog) aObjectS146S0100000_6.l0).dismiss();
        }
    }

    public static final void onChanged$99(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        KtvRoomContainerWidget ktvRoomContainerWidget;
        C0CCT c0cct;
        IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) obj;
        if (iVoiceLiveTheme != null && (ktvRoomContainerWidget = ((KtvRoomAnchorWidget) aObjectS146S0100000_6.l0).f6767J) != null && (c0cct = ktvRoomContainerWidget.l) != null) {
            c0cct.LJLZ(iVoiceLiveTheme);
        }
    }

    public static final void onChanged$0(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C1463260o4X c1463260o4X = (C1463260o4X) aObjectS146S0100000_6.l0;
            if (c1463260o4X.isAdded()) {
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.hvb), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.icb), false);
                c1463260o4X.wV();
            }
        }
    }

    public static final void onChanged$110(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        int iIntValue = ((Number) ((Pair) obj).getFirst()).intValue();
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                ((LottieAnimationView) ((TrustedEnvLoginPadDialog) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.rp)).pauseAnimation();
                return;
            }
            return;
        }
        ((LottieAnimationView) ((TrustedEnvLoginPadDialog) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.rp)).playAnimation();
    }

    public static final void onChanged$112(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LottieAnimationView lottieAnimationView;
        int iIntValue = ((Number) ((Pair) obj).getFirst()).intValue();
        if (iIntValue != 2) {
            if (iIntValue == 3 && (lottieAnimationView = (LottieAnimationView) ((BaseTrustedEnvLogicFragment) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.rp)) != null) {
                lottieAnimationView.pauseAnimation();
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ((BaseTrustedEnvLogicFragment) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.rp);
        if (lottieAnimationView2 == null) {
            return;
        }
        lottieAnimationView2.playAnimation();
    }

    public static final void onChanged$119(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) throws Resources.NotFoundException {
        Pair pair = (Pair) obj;
        ViewPager viewPager = ((MusicDspActivity) aObjectS146S0100000_6.l0).j;
        if (viewPager != null) {
            viewPager.setCurrentItem(((Number) pair.getFirst()).intValue(), ((Boolean) pair.getSecond()).booleanValue());
        }
    }

    public static final void onChanged$123(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Lifecycle.Event event = (Lifecycle.Event) obj;
        if (event != null) {
            int i = C277400AnH.LIZ[event.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((IMMediaEditBaseHolder) aObjectS146S0100000_6.l0).q2();
                    return;
                }
                return;
            }
            ((IMMediaEditBaseHolder) aObjectS146S0100000_6.l0).r2();
        }
    }

    public static final void onChanged$128(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SplitListBasePresenter splitListBasePresenter = (SplitListBasePresenter) aObjectS146S0100000_6.l0;
            View view = splitListBasePresenter.e;
            if (view != null) {
                view.setVisibility(0);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = splitListBasePresenter.f;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.setVisibility(0);
                return;
            }
            return;
        }
        ((SplitListBasePresenter) aObjectS146S0100000_6.l0).X();
    }

    public static final void onChanged$130(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LinearLayoutManager linearLayoutManager;
        Integer num = (Integer) obj;
        RecyclerView recyclerView = ((TeenSearchResultFeedFragment) aObjectS146S0100000_6.l0).s;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (iFindFirstVisibleItemPosition <= iIntValue && iIntValue <= iFindLastVisibleItemPosition) {
                return;
            }
            linearLayoutManager.scrollToPositionWithOffset(num.intValue(), 0);
        }
    }

    public static final void onChanged$134(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long l = (Long) obj;
        if (l != null && l.longValue() >= 0) {
            ((AbstractC286040B2x) aObjectS146S0100000_6.l0).LIZ();
            ((AbstractC286040B2x) aObjectS146S0100000_6.l0).LIZJ(l.longValue());
        }
    }

    public static final void onChanged$135(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long l = (Long) obj;
        if (l != null && l.longValue() >= 0) {
            ((AbstractC286040B2x) aObjectS146S0100000_6.l0).LIZ();
            ((AbstractC286040B2x) aObjectS146S0100000_6.l0).LIZLLL(l.longValue());
        }
    }

    public static final void onChanged$136(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long l = (Long) obj;
        if (l != null && l.longValue() >= 0) {
            ((AbstractC286040B2x) aObjectS146S0100000_6.l0).LIZ();
            ((AbstractC286040B2x) aObjectS146S0100000_6.l0).LIZIZ(l.longValue());
        }
    }

    public static final void onChanged$137(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long lValueOf;
        Room room = ((C0B2Y) aObjectS146S0100000_6.l0).g;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        if (!Intrinsics.areEqual(obj, lValueOf)) {
            C0B2Y c0b2y = (C0B2Y) aObjectS146S0100000_6.l0;
            if (c0b2y.v) {
                UtilityKotlinExtentionsKt.LJIJI(c0b2y.s);
                UtilityKotlinExtentionsKt.LJIJI(c0b2y.r);
                c0b2y.s.pauseAnimation();
                c0b2y.v = false;
            }
        }
    }

    public static final void onChanged$138(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long lValueOf;
        Room room = ((C0B2X) aObjectS146S0100000_6.l0).g;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        if (!Intrinsics.areEqual(obj, lValueOf)) {
            C0B2X c0b2x = (C0B2X) aObjectS146S0100000_6.l0;
            if (c0b2x.o) {
                UtilityKotlinExtentionsKt.LJIJI(c0b2x.l);
                UtilityKotlinExtentionsKt.LJIJI(c0b2x.k);
                c0b2x.l.pauseAnimation();
                c0b2x.o = false;
            }
        }
    }

    public static final void onChanged$2(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        List<?> list = (List) obj;
        if (list != null) {
            C1463260o4X c1463260o4X = (C1463260o4X) aObjectS146S0100000_6.l0;
            if (c1463260o4X.isAdded()) {
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.icb), true);
                C849740XEz c849740XEz = c1463260o4X.h;
                if (c849740XEz != null) {
                    c849740XEz.a = list;
                    c849740XEz.notifyDataSetChanged();
                }
            }
        }
    }

    public static final void onChanged$36(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C0CAV c0cavLJJIJIIJI;
        Pair pair = (Pair) obj;
        if (pair != null && (c0cavLJJIJIIJI = ((MultiLinkVideoTalkRoomGuestWidget) aObjectS146S0100000_6.l0).LJJIJIIJI()) != null) {
            c0cavLJJIJIIJI.z(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        }
    }

    public static final void onChanged$38(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        TextView textView;
        IText iText = (IText) obj;
        ((ChatMatchDialog) aObjectS146S0100000_6.l0).setTitleText(iText);
        if (((ChatMatchDialog) aObjectS146S0100000_6.l0).getTitleText() != null && (textView = ((ChatMatchDialog) aObjectS146S0100000_6.l0).tvMatchTitle) != null) {
            textView.setText(C1596160rWt.LJII(iText, "", false));
        }
    }

    public static final void onChanged$39(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        IFastMatchData iFastMatchData = (IFastMatchData) obj;
        if (iFastMatchData != null) {
            ((ChatMatchDialog) aObjectS146S0100000_6.l0).startVibratorForMatch(2);
            ChatMatchDialog chatMatchDialog = (ChatMatchDialog) aObjectS146S0100000_6.l0;
            chatMatchDialog.adjustDialogHeightWithAnim(iFastMatchData, new ALambdaS531S0200000_6(chatMatchDialog, iFastMatchData, 18));
        } else {
            ((ChatMatchDialog) aObjectS146S0100000_6.l0).setFastMatchIcon();
            ImageView imageView = ((ChatMatchDialog) aObjectS146S0100000_6.l0).ivGender;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(4);
        }
    }

    public static final void onChanged$47(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            PkGuestApplyDialog pkGuestApplyDialog = (PkGuestApplyDialog) aObjectS146S0100000_6.l0;
            int iIntValue = num.intValue();
            if (iIntValue != pkGuestApplyDialog.sortStrategyPaid && iIntValue != 41) {
                PluginProperty<Integer> pluginProperty = C0C07.LLJJJJJIL;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, 40);
                return;
            } else {
                PluginProperty<Integer> pluginProperty2 = C0C07.LLJJJJJIL;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, 41);
                return;
            }
        }
        PluginProperty<Integer> pluginProperty3 = C0C07.LLJJJJJIL;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, 40);
    }

    public static final void onChanged$52(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (obj == RevPkState.PK) {
            LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget = (LinkPkInteractAudienceGuestWidget) aObjectS146S0100000_6.l0;
            linkPkInteractAudienceGuestWidget.Z = false;
            linkPkInteractAudienceGuestWidget.Ci().cl1();
        } else if (obj == RevPkState.PENAL) {
            ((LinkPkInteractAudienceGuestWidget) aObjectS146S0100000_6.l0).Z = true;
        } else {
            if (obj != RevPkState.FINISHED) {
                return;
            }
            LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget2 = (LinkPkInteractAudienceGuestWidget) aObjectS146S0100000_6.l0;
            if (linkPkInteractAudienceGuestWidget2.g1 == 0) {
                return;
            }
            linkPkInteractAudienceGuestWidget2.Pi(!linkPkInteractAudienceGuestWidget2.Z, false);
        }
    }

    public static final void onChanged$53(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long l = (Long) obj;
        if (l != null) {
            LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget = (LinkPkInteractAudienceGuestWidget) aObjectS146S0100000_6.l0;
            long jLongValue = l.longValue();
            linkPkInteractAudienceGuestWidget.g1 = jLongValue;
            RevPkState revPkStateLJII = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJII();
            if (jLongValue == 0) {
                int i = C316720CMx.LIZ[revPkStateLJII.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        linkPkInteractAudienceGuestWidget.Pi(false, false);
                        return;
                    }
                    return;
                }
                linkPkInteractAudienceGuestWidget.Pi(true, false);
            }
        }
    }

    public static final void onChanged$54(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long lValueOf;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first frame: room id=");
            Room room = ((LynxLiveFeature) aObjectS146S0100000_6.l0).l;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            ALogger.i("LynxLiveFeature", StringBuilderCache.release(sb));
        }
    }

    public static final void onChanged$57(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (obj != null) {
            OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.title_bar);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("展示页(");
            sb.append(obj);
            sb.append(')');
            openPlatformTitleBar.setTitle(StringBuilderCache.release(sb));
        }
    }

    public static final void onChanged$59(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LivePlayerWidget livePlayerWidget = (LivePlayerWidget) aObjectS146S0100000_6.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("player widget @");
            sb.append(((LivePlayerWidget) aObjectS146S0100000_6.l0).hashCode());
            sb.append(" onPlaying() after observe");
            livePlayerWidget.wi(StringBuilderCache.release(sb));
            ((LivePlayerWidget) aObjectS146S0100000_6.l0).Mi();
        }
    }

    public static final void onChanged$60(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        boolean zBooleanValue;
        Boolean bool = (Boolean) obj;
        try {
            NewLiveProfileDialogFragment newLiveProfileDialogFragment = (NewLiveProfileDialogFragment) aObjectS146S0100000_6.l0;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            newLiveProfileDialogFragment.dismiss(zBooleanValue);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.NewLiveProfileDialogFragment$onViewCreated$2$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("TriangleManager", e.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$66(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        boolean z;
        AbstractC280440AsB abstractC280440AsB = (AbstractC280440AsB) obj;
        if (abstractC280440AsB != null) {
            if (abstractC280440AsB instanceof C280420As9) {
                Room room = (Room) ((C280420As9) abstractC280440AsB).LIZ;
                MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS146S0100000_6.l0;
                if (room.getStatus() != 4) {
                    z = true;
                } else {
                    z = false;
                }
                mediatorLiveData.postValue(Boolean.valueOf(z));
                return;
            }
            com.bytedance.android.livelite.utils.ALogger.LIZJ("LiveLiteDataSource", "getRoomStatus error or fail");
        }
    }

    public static final void onChanged$69(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C280910Asw c280910Asw = (C280910Asw) aObjectS146S0100000_6.l0;
            if (c280910Asw.LIZIZ.getVisibility() != 0) {
                com.bytedance.android.livelite.utils.ALogger.LIZJ("LivePluginProgressViewHolder", "showContainer");
                c280910Asw.LIZIZ.setVisibility(0);
            }
        }
    }

    public static final void onChanged$71(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                LiveLiteCoverView liveLiteCoverView = (LiveLiteCoverView) aObjectS146S0100000_6.l0;
                if (liveLiteCoverView.N > 0) {
                    C280680AsZ c280680AsZ = liveLiteCoverView.M;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - ((LiveLiteCoverView) aObjectS146S0100000_6.l0).N;
                    c280680AsZ.LIZ += jElapsedRealtime;
                    c280680AsZ.LIZIZ += jElapsedRealtime;
                }
                ((LiveLiteCoverView) aObjectS146S0100000_6.l0).N = -1L;
            }
        }
    }

    public static final void onChanged$78(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            ((LiveLiteCoverView) aObjectS146S0100000_6.l0).o = ((Number) pair.getFirst()).intValue();
            ((LiveLiteCoverView) aObjectS146S0100000_6.l0).p = ((Number) pair.getSecond()).intValue();
            ((LiveLiteCoverView) aObjectS146S0100000_6.l0).LIZJ(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        }
    }

    public static final void onChanged$93(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C286900B6f c286900B6f = (C286900B6f) aObjectS146S0100000_6.l0;
            c286900B6f.a.setVisibility(0);
            c286900B6f.a.startAnimate();
        } else {
            C286900B6f c286900B6f2 = (C286900B6f) aObjectS146S0100000_6.l0;
            c286900B6f2.a.setVisibility(8);
            c286900B6f2.a.stopAnimate();
        }
    }

    public static final void onChanged$106(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        boolean z;
        String str = (String) obj;
        CommentTitleUI commentTitleUI = (CommentTitleUI) aObjectS146S0100000_6.l0;
        Intrinsics.checkNotNull(str);
        commentTitleUI.getClass();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !Intrinsics.areEqual(str, "选款式")) {
            ImageView imageView = commentTitleUI.f7021m;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0818f2);
            }
            LinearLayout linearLayout = commentTitleUI.l;
            if (linearLayout != null) {
                linearLayout.setSelected(true);
            }
            TextView textView = commentTitleUI.n;
            if (textView != null) {
                textView.setText(str);
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setTextColor(companion.getColor(context, R.color.__res_0x7f060886));
                return;
            }
            return;
        }
        ImageView imageView2 = commentTitleUI.f7021m;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f0818f3);
        }
        TextView textView2 = commentTitleUI.n;
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f11276e);
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(companion2.getColor(context2, R.color.__res_0x7f06081f));
        }
        LinearLayout linearLayout2 = commentTitleUI.l;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setSelected(false);
    }

    public static final void onChanged$116(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C1674810tZk c1674810tZk = (C1674810tZk) obj;
        FeedVideoSubLokiController feedVideoSubLokiController = (FeedVideoSubLokiController) aObjectS146S0100000_6.l0;
        try {
            for (Map.Entry<Runnable, Long> entry : feedVideoSubLokiController.y.entrySet()) {
                if (c1674810tZk.LIZJ >= entry.getValue().longValue()) {
                    entry.getKey().run();
                    feedVideoSubLokiController.y.remove(entry.getKey());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.con2.FeedVideoSubLokiController$playerProgressUpdateEvent$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onChanged$117(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C1674810tZk c1674810tZk = (C1674810tZk) obj;
        AsyncFeedVideoSubLokiController asyncFeedVideoSubLokiController = (AsyncFeedVideoSubLokiController) aObjectS146S0100000_6.l0;
        try {
            for (Map.Entry<Runnable, Long> entry : asyncFeedVideoSubLokiController.d.entrySet()) {
                if (c1674810tZk.LIZJ >= entry.getValue().longValue()) {
                    entry.getKey().run();
                    asyncFeedVideoSubLokiController.d.remove(entry.getKey());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.con2.asy.AsyncFeedVideoSubLokiController$playerProgressUpdateEvent$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onChanged$122(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long l = (Long) obj;
        CountdownTextView countdownTextView = (CountdownTextView) aObjectS146S0100000_6.l0;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        countdownTextView.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = 60;
        String str = String.format(countdownTextView.b, Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(jLongValue)), Long.valueOf(timeUnit.toMinutes(jLongValue) % j), Long.valueOf(timeUnit.toSeconds(jLongValue) % j)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        countdownTextView.setText(str);
    }

    public static final void onChanged$126(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            TextView textView = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
            if (textView != null) {
                textView.setEnabled(false);
            }
            TextView textView2 = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
            if (textView2 != null) {
                textView2.setText(((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).getString(R.string.__res_0x7f1140ad));
            }
            TextView textView3 = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
            if (textView3 != null) {
                textView3.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060187));
            }
        }
    }

    public static final void onChanged$131(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Integer num = (Integer) obj;
        TeenSearchMiddleFragment teenSearchMiddleFragment = (TeenSearchMiddleFragment) aObjectS146S0100000_6.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        if (teenSearchMiddleFragment.isViewValid() && iIntValue == 1) {
            C0BKK c0bkk = (C0BKK) teenSearchMiddleFragment.j.getValue();
            c0bkk.getClass();
            TeenSearchHistoryManager.LIZ.getClass();
            List listLIZIZ = TeenSearchHistoryManager.LIZIZ();
            if (listLIZIZ.isEmpty()) {
                c0bkk.d = TeenSearchHistoryLast.TYPE_NULL;
            } else if (listLIZIZ.size() > 4) {
                listLIZIZ = listLIZIZ.subList(0, 4);
                c0bkk.d = TeenSearchHistoryLast.TYPE_SHOW_MORE;
            } else {
                c0bkk.d = TeenSearchHistoryLast.TYPE_NONE;
            }
            c0bkk.b.setValue(TuplesKt.to(listLIZIZ, c0bkk.d));
        }
    }

    public static final void onChanged$132(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        List listSubList = (List) obj;
        C0BKM c0bkm = (C0BKM) ((TeenSearchMiddleFragment) aObjectS146S0100000_6.l0).k.getValue();
        ((ArrayList) c0bkm.f.getValue()).clear();
        if (listSubList != null && !listSubList.isEmpty() && listSubList.size() > 3) {
            if (listSubList.size() > 12) {
                listSubList = listSubList.subList(0, 12);
            }
            ((ArrayList) c0bkm.f.getValue()).addAll(listSubList);
        }
        c0bkm.LLLLJI();
    }

    public static final void onChanged$139(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePlayerClient, update isMute: ");
        sb.append(obj);
        sb.append(", LivePlayerMediaManager: ");
        sb.append((C298990Bh0) aObjectS146S0100000_6.l0);
        ALogger.i("LivePlayerMediaManager", StringBuilderCache.release(sb));
        if (((C298990Bh0) aObjectS146S0100000_6.l0).LIZIZ && Intrinsics.areEqual(obj, Boolean.FALSE)) {
            ALogger.i("LivePlayerMediaManager", "keep mute");
            ((C298990Bh0) aObjectS146S0100000_6.l0).LIZIZ(true);
            C299130BhE.LIZJ();
        }
    }

    public static final void onChanged$143(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String key;
        boolean zAreEqual;
        KVData kVData = (KVData) obj;
        C0CN0 c0cn0 = (C0CN0) aObjectS146S0100000_6.l0;
        c0cn0.getClass();
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (!Intrinsics.areEqual("data_intimate_chat_support_send_gift_to_linker", key) || !C270180Abd.LIZ(linkMode, 2)) {
            if (kVData != null) {
                key2 = kVData.getKey();
            }
            if (!Intrinsics.areEqual("data_big_party_support_send_gift_to_linker", key2) || !C270180Abd.LIZ(linkMode, 32)) {
                return;
            }
        }
        if (kVData != null) {
            zAreEqual = Intrinsics.areEqual(kVData.getData(Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Iterator<C0CN2> it = c0cn0.g.iterator();
        while (it.hasNext()) {
            it.next().setIsOpenSendGift(zAreEqual);
        }
    }

    public static final void onChanged$146(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String key;
        boolean zAreEqual;
        KVData kVData = (KVData) obj;
        C0CN1 c0cn1 = (C0CN1) aObjectS146S0100000_6.l0;
        c0cn1.getClass();
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (!Intrinsics.areEqual("data_intimate_chat_support_send_gift_to_linker", key) || !C270180Abd.LIZ(linkMode, 2)) {
            if (kVData != null) {
                key2 = kVData.getKey();
            }
            if (!Intrinsics.areEqual("data_big_party_support_send_gift_to_linker", key2) || !C270180Abd.LIZ(linkMode, 32)) {
                return;
            }
        }
        if (kVData != null) {
            zAreEqual = Intrinsics.areEqual(kVData.getData(Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Iterator<C0CN2> it = c0cn1.j.iterator();
        while (it.hasNext()) {
            it.next().setIsOpenSendGift(zAreEqual);
        }
    }

    public static final void onChanged$147(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C316640CMp c316640CMp;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk12;
        C316640CMp c316640CMp2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk13;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk14;
        C0CN1 c0cn1 = (C0CN1) aObjectS146S0100000_6.l0;
        c0cn1.getClass();
        if (obj == RevPkState.PK) {
            C316640CMp c316640CMp3 = c0cn1.g;
            if ((c316640CMp3 != null && (interfaceC1162204ZtZk14 = c316640CMp3.Zk1()) != null && interfaceC1162204ZtZk14.getValue().longValue() == 0) || (c316640CMp2 = c0cn1.g) == null || (interfaceC1162204ZtZk13 = c316640CMp2.Zk1()) == null) {
                return;
            }
            interfaceC1162204ZtZk13.setValue(Long.valueOf(System.currentTimeMillis()));
            return;
        }
        if (obj != RevPkState.PENAL) {
            return;
        }
        C316640CMp c316640CMp4 = c0cn1.g;
        if ((c316640CMp4 != null && (interfaceC1162204ZtZk12 = c316640CMp4.Zk1()) != null && interfaceC1162204ZtZk12.getValue().longValue() == 0) || (c316640CMp = c0cn1.g) == null || (interfaceC1162204ZtZk1 = c316640CMp.Zk1()) == null) {
            return;
        }
        interfaceC1162204ZtZk1.setValue(Long.valueOf(System.currentTimeMillis()));
    }

    public static final void onChanged$149(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String tips = (String) obj;
        BasePaidLinkMicWidget basePaidLinkMicWidget = (BasePaidLinkMicWidget) aObjectS146S0100000_6.l0;
        basePaidLinkMicWidget.getClass();
        if (!TextUtils.isEmpty(tips)) {
            Context context = basePaidLinkMicWidget.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNull(tips);
            Intrinsics.checkNotNullParameter(tips, "tips");
            C0BVD.LIZ().getClass();
            LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
            builder.LJI(R.string.__res_0x7f11b1e8);
            builder.LIZ.LIZLLL = tips;
            builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS535S0100000_6(context, 36));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0BeL
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LJII();
        }
    }

    public static final void onChanged$150(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List<T> listC;
        Integer numValueOf;
        BasePaidLinkMicWidget basePaidLinkMicWidget = (BasePaidLinkMicWidget) aObjectS146S0100000_6.l0;
        basePaidLinkMicWidget.getClass();
        int iLIZ = C294890BaO.LIZ();
        DataCenter dataCenter = basePaidLinkMicWidget.dataCenter;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        String string = null;
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (listC = linkUserInfoCenter.C()) != 0 && (numValueOf = Integer.valueOf(listC.size())) != null && (numValueOf.intValue() > 99 || (numValueOf = Integer.valueOf(numValueOf.intValue() + iLIZ)) != null)) {
            string = numValueOf.toString();
            if (numValueOf.intValue() > 99) {
                string = "99+";
            }
            if (numValueOf.intValue() <= 0) {
                string = "";
            }
        }
        if (C309430Bxq.LJJIJIL()) {
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", string);
            }
        } else if (C309430Bxq.LJ() == 4) {
            if (dataCenter == null) {
                return;
            }
            dataCenter.lambda$put$1("data_interact_number_dot_show", string);
        } else {
            if (!C309430Bxq.LJIILL() || dataCenter == null) {
                return;
            }
            dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", string);
        }
    }

    public static final void onChanged$18(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        BaseTalkApplyListPresenter baseTalkApplyListPresenter;
        Pair pair = (Pair) obj;
        if (pair != null) {
            if (pair.getFirst() == null && pair.getSecond() == null) {
                return;
            }
            if (pair.getSecond() != null) {
                LinkApplyListWidget linkApplyListWidget = (LinkApplyListWidget) aObjectS146S0100000_6.l0;
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second);
                linkApplyListWidget.onFailed((Throwable) second);
                ((LinkApplyListWidget) aObjectS146S0100000_6.l0).getClass();
                return;
            }
            C12M5<IWaitingListResponse> c12m5 = (C12M5) pair.getFirst();
            if (c12m5 == null) {
                return;
            }
            T t2 = ((LinkApplyListWidget) aObjectS146S0100000_6.l0).b;
            if (!(t2 instanceof BaseTalkApplyListPresenter) || (baseTalkApplyListPresenter = (BaseTalkApplyListPresenter) t2) == null) {
                return;
            }
            baseTalkApplyListPresenter.LJIIL(true, c12m5, "onCheckApplySuccessListNotEmpty", false);
        }
    }

    public static final void onChanged$19(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            if (pair.getFirst() == null && pair.getSecond() == null) {
                return;
            }
            if (pair.getSecond() != null) {
                LinkInviteListWidget linkInviteListWidget = (LinkInviteListWidget) aObjectS146S0100000_6.l0;
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second);
                linkInviteListWidget.onFailed((Throwable) second);
                return;
            }
            ExtraResponse extraResponse = (ExtraResponse) pair.getFirst();
            if (extraResponse == null) {
                return;
            }
            LinkInviteListWidget linkInviteListWidget2 = (LinkInviteListWidget) aObjectS146S0100000_6.l0;
            if (LinkPanelUtilKt.LJIJ(linkInviteListWidget2.l)) {
                linkInviteListWidget2.Lg((PlayerInfoListData) extraResponse.LIZJ);
                return;
            }
            List<ILinkPlayerInfoBridge> playerInfo = ((PlayerInfoListData) extraResponse.LIZJ).getPlayerInfo();
            if (playerInfo == null) {
                playerInfo = CollectionsKt__CollectionsKt.emptyList();
            }
            linkInviteListWidget2.Ig(playerInfo);
        }
    }

    public static final void onChanged$20(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (((C294930BaS) obj).LIZ && LinkPanelUtilKt.LJJ(((GuestApplyContentWidget) aObjectS146S0100000_6.l0).b)) {
            GuestApplyContentWidget guestApplyContentWidget = (GuestApplyContentWidget) aObjectS146S0100000_6.l0;
            TextView textView = guestApplyContentWidget.l;
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(guestApplyContentWidget, 157));
                return;
            }
            return;
        }
        if (LinkPanelUtilKt.LJIL()) {
            GuestApplyContentWidget guestApplyContentWidget2 = (GuestApplyContentWidget) aObjectS146S0100000_6.l0;
            TextView textView2 = guestApplyContentWidget2.l;
            if (textView2 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(guestApplyContentWidget2, 158));
            return;
        }
        GuestApplyContentWidget guestApplyContentWidget3 = (GuestApplyContentWidget) aObjectS146S0100000_6.l0;
        TextView textView3 = guestApplyContentWidget3.l;
        if (textView3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS43S0100000_6(guestApplyContentWidget3, 159));
    }

    public static final void onChanged$21(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C294740Ba9 c294740Ba9;
        MutableLiveData<IWaitingListUser> mutableLiveData;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            GuestApplyContentWidget guestApplyContentWidget = (GuestApplyContentWidget) aObjectS146S0100000_6.l0;
            guestApplyContentWidget.getClass();
            if (!LinkPanelUtilKt.LJJIL() && !LinkPanelUtilKt.LJIL()) {
                TextView textView = guestApplyContentWidget.l;
                if (textView != null) {
                    textView.setBackgroundResource(R.drawable.__res_0x7f086243);
                }
                TextView textView2 = guestApplyContentWidget.l;
                if (textView2 != null) {
                    textView2.setClickable(false);
                }
                TextView textView3 = guestApplyContentWidget.l;
                if (textView3 != null) {
                    textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a218));
                }
            }
            if (LinkPanelUtilKt.LJJI() && (c294740Ba9 = guestApplyContentWidget.a) != null && (mutableLiveData = c294740Ba9.l) != null) {
                mutableLiveData.getValue();
                return;
            }
            return;
        }
        GuestApplyContentWidget guestApplyContentWidget2 = (GuestApplyContentWidget) aObjectS146S0100000_6.l0;
        TextView textView4 = guestApplyContentWidget2.l;
        if (textView4 != null) {
            textView4.setBackgroundResource(R.drawable.__res_0x7f08633b);
        }
        TextView textView5 = guestApplyContentWidget2.l;
        if (textView5 != null) {
            textView5.setClickable(true);
        }
        TextView textView6 = guestApplyContentWidget2.l;
        if (textView6 == null) {
            return;
        }
        textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a21f));
    }

    public static final void onChanged$25(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        List<?> list = (List) obj;
        if (list != null) {
            C295060Baf c295060Baf = (C295060Baf) aObjectS146S0100000_6.l0;
            if (list.isEmpty()) {
                FrameLayout frameLayout = c295060Baf.d;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            } else {
                FrameLayout frameLayout2 = c295060Baf.d;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                RecyclerView recyclerView = c295060Baf.c;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
            }
            C849740XEz c849740XEz = c295060Baf.j;
            c849740XEz.a = list;
            c849740XEz.notifyDataSetChanged();
            return;
        }
        FrameLayout frameLayout3 = ((C295060Baf) aObjectS146S0100000_6.l0).d;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        RecyclerView recyclerView2 = ((C295060Baf) aObjectS146S0100000_6.l0).c;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$29(Y.AObjectS146S0100000_6 r4, java.lang.Object r5) {
        /*
            X.0BaS r5 = (X.C294930BaS) r5
            if (r5 == 0) goto L49
            boolean r0 = r5.LIZ
            r3 = 1
            if (r0 != r3) goto L49
        L9:
            java.lang.Object r0 = r4.l0
            com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler r0 = (com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler) r0
            boolean r0 = r0.f
            if (r0 == r3) goto L48
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "mPaidLinkMicStateObserver, change from "
            r1.append(r0)
            java.lang.Object r0 = r4.l0
            com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler r0 = (com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler) r0
            boolean r0 = r0.f
            r1.append(r0)
            java.lang.String r0 = " to "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "PaidLinkMicPlayModeHandler"
            r0 = 0
            X.C307660Buz.LIZ(r1, r2, r0)
            java.lang.Object r0 = r4.l0
            com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler r0 = (com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler) r0
            r0.f = r3
            X.0CHS r1 = r0.LIZ()
            java.lang.Object r0 = r4.l0
            com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler r0 = (com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler) r0
            boolean r0 = r0.f
            r1.LIZ(r0)
        L48:
            return
        L49:
            r3 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS146S0100000_6.onChanged$29(Y.AObjectS146S0100000_6, java.lang.Object):void");
    }

    public static final void onChanged$31(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        C315560CIl c315560CIl = (C315560CIl) aObjectS146S0100000_6.l0;
        if (kVData != null && kVData.getData() != null) {
            Object data = kVData.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) data).booleanValue();
        } else {
            zBooleanValue = false;
        }
        c315560CIl.b = zBooleanValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state changed isGuestBattleShowing: ");
        sb.append(((C315560CIl) aObjectS146S0100000_6.l0).b);
        sb.append(' ');
        C307660Buz.LIZ("UniversalPlayModeExtHandler", StringBuilderCache.release(sb), false);
        ((C315560CIl) aObjectS146S0100000_6.l0).LIZ().LJIILLIIL(((C315560CIl) aObjectS146S0100000_6.l0).b);
    }

    public static final void onChanged$32(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual("data_big_party_support_send_gift_to_linker", kVData.getKey())) {
            if (kVData.getData() != null) {
                Object data = kVData.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) data).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (!Intrinsics.areEqual(((C309870ByY) aObjectS146S0100000_6.l0).LIZJ, Boolean.valueOf(zBooleanValue))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call isSupportSendGift change from ");
                sb.append(((C309870ByY) aObjectS146S0100000_6.l0).LIZJ);
                sb.append(" to ");
                sb.append(zBooleanValue);
                C307660Buz.LIZ("RemoteSupportSendGiftSettingHandler", StringBuilderCache.release(sb), false);
                ((C309870ByY) aObjectS146S0100000_6.l0).LIZJ = Boolean.valueOf(zBooleanValue);
                ((C309870ByY) aObjectS146S0100000_6.l0).LIZLLL();
            }
        }
    }

    public static final void onChanged$34(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UiLayoutOnChanged.curScene:");
            sb.append(((C0Q7A) aObjectS146S0100000_6.l0).a);
            sb.append(",key:");
            sb.append(kVData.getKey());
            sb.append(",data:");
            sb.append(kVData.getData());
            ALogger.i("[FM]RadioWidget", StringBuilderCache.release(sb));
        }
        if (((C0Q7A) aObjectS146S0100000_6.l0).a == 5 && kVData != null && kVData.getKey() != null && kVData.getKey().equals("data_room_audio_chat_ui_layout")) {
            int iIntValue = ((Integer) kVData.getData()).intValue();
            C0Q7A c0q7a = (C0Q7A) aObjectS146S0100000_6.l0;
            int i = c0q7a.G;
            if (iIntValue != i && i != 0) {
                c0q7a.G = iIntValue;
                View view = c0q7a.contentView;
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new ARunnableS344S0100000_6(aObjectS146S0100000_6, 3));
                    return;
                }
                return;
            }
            c0q7a.G = iIntValue;
        }
    }

    public static final void onChanged$45(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        List<?> list = (List) obj;
        if (list != null) {
            PkAudiencePreApplyDialog pkAudiencePreApplyDialog = (PkAudiencePreApplyDialog) aObjectS146S0100000_6.l0;
            if (list.isEmpty()) {
                FrameLayout frameLayout = pkAudiencePreApplyDialog.emptyListTip;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            } else {
                FrameLayout frameLayout2 = pkAudiencePreApplyDialog.emptyListTip;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                RecyclerView recyclerView = pkAudiencePreApplyDialog.waitingList;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
            }
            pkAudiencePreApplyDialog.mAdapter.setItems(list);
            pkAudiencePreApplyDialog.mAdapter.notifyDataSetChanged();
            return;
        }
        FrameLayout frameLayout3 = ((PkAudiencePreApplyDialog) aObjectS146S0100000_6.l0).emptyListTip;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        RecyclerView recyclerView2 = ((PkAudiencePreApplyDialog) aObjectS146S0100000_6.l0).waitingList;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setVisibility(4);
    }

    public static final void onChanged$50(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        RecyclerView recyclerView;
        List<?> list = (List) obj;
        if (list != null) {
            final PkGuestApplyDialog pkGuestApplyDialog = (PkGuestApplyDialog) aObjectS146S0100000_6.l0;
            if (list.isEmpty()) {
                FrameLayout frameLayout = pkGuestApplyDialog.emptyListTip;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            } else {
                FrameLayout frameLayout2 = pkGuestApplyDialog.emptyListTip;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                RecyclerView recyclerView2 = pkGuestApplyDialog.waitingList;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
            }
            pkGuestApplyDialog.mAdapter.setItems(list);
            RecyclerView recyclerView3 = pkGuestApplyDialog.waitingList;
            if (recyclerView3 != null && !recyclerView3.isComputingLayout() && (recyclerView = pkGuestApplyDialog.waitingList) != null && recyclerView.getScrollState() == 0) {
                pkGuestApplyDialog.mAdapter.notifyDataSetChanged();
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PkGuestApplyDialog$onViewCreated$6_onChanged");
            transmitHandler.post(new Runnable() { // from class: X.0BaI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    pkGuestApplyDialog.mAdapter.notifyDataSetChanged();
                }
            });
            return;
        }
        FrameLayout frameLayout3 = ((PkGuestApplyDialog) aObjectS146S0100000_6.l0).emptyListTip;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        RecyclerView recyclerView4 = ((PkGuestApplyDialog) aObjectS146S0100000_6.l0).waitingList;
        if (recyclerView4 == null) {
            return;
        }
        recyclerView4.setVisibility(4);
    }

    public static final void onChanged$51(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (obj == RevPkState.PK) {
            C0CNM.w2.getClass();
            C0CNM c0cnmLIZ = C316690CMu.LIZ();
            if (c0cnmLIZ != null) {
                c0cnmLIZ.hideInteractDialog();
            }
            RevLinkDialog revLinkDialog = ((LinkPkInteractAudienceAnchorWidget) aObjectS146S0100000_6.l0).q;
            if (revLinkDialog != null) {
                revLinkDialog.dismiss();
            }
            ((LinkPkInteractAudienceAnchorWidget) aObjectS146S0100000_6.l0).f5995m.cl1();
            Integer num = (Integer) ((LinkPkInteractAudienceAnchorWidget) aObjectS146S0100000_6.l0).dataCenter.get("data_link_state", (String) 0);
            if (C304860BqT.LIZ()) {
                Intrinsics.checkNotNull(num);
                if (C270180Abd.LIZ(num.intValue(), 32)) {
                    ((LinkPkInteractAudienceAnchorWidget) aObjectS146S0100000_6.l0).finishInteract("switchToBreakThrough");
                }
            }
        }
    }

    public static final void onChanged$55(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C0C5J c0c5j = (C0C5J) aObjectS146S0100000_6.l0;
        if (c0c5j.l) {
            C078V c078vLJFF = C1673506aA.LJFF();
            ToolbarButton toolbarButton = ToolbarButton.INTERACTION;
            c078vLJFF.LIZ(toolbarButton.extended());
            if (c0c5j.Rh()) {
                C1673506aA.LJFF().LJ(toolbarButton.extended());
            }
            if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI()) {
                if (obj != RevPkState.DISABLE) {
                    if (((Boolean) c0c5j.dataCenter.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE)).booleanValue()) {
                        c0c5j.u.LJI(1.0f, R.drawable.__res_0x7f0869de, R.drawable.__res_0x7f0869de);
                    } else {
                        c0c5j.u.LJI(1.0f, R.drawable.__res_0x7f0868b6, R.drawable.__res_0x7f0868b6);
                    }
                    c0c5j.v.setAlpha(0.34f);
                    return;
                }
                c0c5j.u.LJI(1.0f, R.drawable.__res_0x7f086a30, R.drawable.__res_0x7f086a31);
                return;
            }
            c0c5j.Mg();
        }
    }

    public static final void onChanged$58(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Map map = (Map) obj;
        Intrinsics.checkNotNull(map);
        if (!map.isEmpty()) {
            ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.ctr).setVisibility(0);
            ((C1472450oJM) ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0).e.getValue()).LLLLIL(CollectionsKt___CollectionsKt.toList(map.values()));
        } else {
            ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.ctr).setVisibility(8);
        }
    }

    public static final void onChanged$68(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progressProducer.canShowProgress new canShowProgress ");
        sb.append(bool);
        com.bytedance.android.livelite.utils.ALogger.LIZJ("ProgressViewHolderImpl", StringBuilderCache.release(sb));
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            if (((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LIZIZ.getVisibility() != i) {
                ((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LIZIZ.setVisibility(i);
            }
            if (i == 0) {
                if (!((Animator) ((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LJIIIIZZ.getValue()).isStarted()) {
                    ((Animator) ((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LJIIIIZZ.getValue()).start();
                    return;
                }
                return;
            }
            ((Animator) ((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LJIIIIZZ.getValue()).cancel();
        }
    }

    public static final void onChanged$7(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        int i;
        C0C4M c0c4m;
        C0C4H c0c4h = (C0C4H) obj;
        LiveVideoCommentSelectAwemePanelView liveVideoCommentSelectAwemePanelView = (LiveVideoCommentSelectAwemePanelView) aObjectS146S0100000_6.l0;
        if (liveVideoCommentSelectAwemePanelView.v) {
            if (c0c4h != null && (c0c4m = liveVideoCommentSelectAwemePanelView.n) != null) {
                c0c4m.LIZLLL(new C0C4V(c0c4h.LIZ(), c0c4h.LIZIZ(), c0c4h.LIZJ(), c0c4h.LIZLLL(), Integer.valueOf(((LiveVideoCommentSelectAwemePanelView) aObjectS146S0100000_6.l0).getCurrentTabType()), c0c4h.LJ()));
                return;
            }
            return;
        }
        if (c0c4h == null) {
            i = R.drawable.__res_0x7f087263;
        } else {
            i = R.drawable.__res_0x7f087264;
        }
        ImageView imageView = liveVideoCommentSelectAwemePanelView.l;
        if (imageView == null) {
            return;
        }
        imageView.setBackgroundResource(i);
    }

    public static final void onChanged$73(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            LiveLiteCoverView liveLiteCoverView = (LiveLiteCoverView) aObjectS146S0100000_6.l0;
            Room room = liveLiteCoverView.n;
            if (room != null) {
                boolean zLJII = liveLiteCoverView.LJII();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("firstFrameObserver, firstFrame: ");
                sb.append(bool);
                sb.append(", isPlaying: ");
                sb.append(zLJII);
                C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
                if (bool.booleanValue() || zLJII) {
                    LiveLiteEvent.LIZ.LJ(((LiveLiteCoverView) aObjectS146S0100000_6.l0).getMRoomArgs(), room, ((LiveLiteCoverView) aObjectS146S0100000_6.l0).getEnterParam());
                    LivePlayerView mPlayerView$live_host_fuse_impl_release = ((LiveLiteCoverView) aObjectS146S0100000_6.l0).getMPlayerView$live_host_fuse_impl_release();
                    if (mPlayerView$live_host_fuse_impl_release != null && (client = mPlayerView$live_host_fuse_impl_release.getClient()) != null && (eventHub = client.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                        firstFrame.removeObserver(aObjectS146S0100000_6);
                    }
                }
            }
        }
    }

    public static final void onChanged$74(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Room room;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue() && (room = ((LiveLiteCoverView) aObjectS146S0100000_6.l0).n) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomid: ");
                sb.append(room.getRoomId());
                sb.append(" playComplete");
                C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
                ((LiveLiteCoverView) aObjectS146S0100000_6.l0).LJIIL();
                ((LiveLiteCoverView) aObjectS146S0100000_6.l0).LJ(room);
            }
        }
    }

    public static final void onChanged$76(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Room room;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (!bool.booleanValue() && (room = ((LiveLiteCoverView) aObjectS146S0100000_6.l0).n) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomStatusObserver, roomId: ");
                sb.append(room.getRoomId());
                sb.append(" RoomFinish");
                C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
                room.setStatus(4);
                ((LiveLiteCoverView) aObjectS146S0100000_6.l0).LJIILIIL();
                ((LiveLiteCoverView) aObjectS146S0100000_6.l0).c.LIZ(room.getRoomId());
            }
        }
    }

    public static final void onChanged$79(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Long l = (Long) obj;
        if (l != null) {
            com.bytedance.android.livesdk.antiaddiction.view.CountdownTextView countdownTextView = (com.bytedance.android.livesdk.antiaddiction.view.CountdownTextView) aObjectS146S0100000_6.l0;
            long jLongValue = l.longValue();
            countdownTextView.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long j = 60;
            String str = String.format(countdownTextView.b, Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(jLongValue)), Long.valueOf(timeUnit.toMinutes(jLongValue) % j), Long.valueOf(timeUnit.toSeconds(jLongValue) % j)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            countdownTextView.setText(str);
        }
    }

    public static final void onChanged$82(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String strOptString;
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            ((LiveCoverStreamPlayView) aObjectS146S0100000_6.l0).D1();
            return;
        }
        try {
            LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
            Intrinsics.checkNotNull(str);
            JSONObject rawSeiJsonObject = liveSeiUtil.getRawSeiJsonObject(str);
            if (!TextUtils.isEmpty(rawSeiJsonObject.optString("stream_type"))) {
                ((LiveCoverStreamPlayView) aObjectS146S0100000_6.l0).D1();
                return;
            }
            String strOptString2 = rawSeiJsonObject.optString("app_data");
            if (strOptString2 == null || !(!TextUtils.isEmpty(strOptString2)) || (strOptString = new JSONObject(strOptString2).optString(MicroConstants.Key.VERSION)) == null || !(!((LiveCoverStreamPlayView) aObjectS146S0100000_6.l0).i.contains(strOptString))) {
                return;
            }
            ((LiveCoverStreamPlayView) aObjectS146S0100000_6.l0).D1();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LiveCoverStreamPlayView$registerPlayerEvent$1$3", "ocha1", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static final void onChanged$86(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout.LayoutParams layoutParams;
        Pair pair = (Pair) obj;
        if (pair != null) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            ViewGroup playerViewContainer = ((InnerCardTabliveGuideView) aObjectS146S0100000_6.l0).getPlayerViewContainer();
            ViewGroup.LayoutParams layoutParams2 = null;
            if (playerViewContainer != null) {
                layoutParams2 = playerViewContainer.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.width = (int) (marginLayoutParams.height * (iIntValue / iIntValue2));
                if ((marginLayoutParams instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) marginLayoutParams) != null) {
                    layoutParams.gravity = 1;
                }
                ViewGroup playerViewContainer2 = ((InnerCardTabliveGuideView) aObjectS146S0100000_6.l0).getPlayerViewContainer();
                if (playerViewContainer2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(playerViewContainer2, marginLayoutParams);
                }
            }
        }
    }

    public static final void onChanged$94(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        int i;
        AbstractC285920B2l abstractC285920B2l;
        C285910B2k c285910B2k = (C285910B2k) obj;
        C285840B2d c285840B2d = ((SingleListDrawFragment) aObjectS146S0100000_6.l0).B;
        int i2 = 0;
        if (c285840B2d != null && c285910B2k != null) {
            List<FeedItem> list = c285910B2k.LIZ;
            boolean z = c285910B2k.LIZIZ;
            if (list != null) {
                if (z) {
                    c285840B2d.e.clear();
                    c285840B2d.e.addAll(list);
                    c285840B2d.notifyDataSetChanged();
                } else {
                    int size = c285840B2d.e.size();
                    c285840B2d.e.addAll(list);
                    c285840B2d.notifyItemRangeInserted(size, list.size());
                }
            }
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = ((SingleListDrawFragment) aObjectS146S0100000_6.l0).j;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        SingleListDrawFragment singleListDrawFragment = (SingleListDrawFragment) aObjectS146S0100000_6.l0;
        CenterScrollLayoutManager centerScrollLayoutManager = singleListDrawFragment.s;
        if (centerScrollLayoutManager != null) {
            C286050B2y c286050B2y = singleListDrawFragment.e;
            if (c286050B2y != null && (abstractC285920B2l = c286050B2y.d) != null) {
                i = abstractC285920B2l.LJFF;
            } else {
                i = 0;
                if (c286050B2y != null) {
                }
                centerScrollLayoutManager.scrollToPositionWithOffset(i, i2);
            }
            AbstractC285920B2l abstractC285920B2l2 = c286050B2y.d;
            if (abstractC285920B2l2 != null) {
                i2 = abstractC285920B2l2.LJI;
            }
            centerScrollLayoutManager.scrollToPositionWithOffset(i, i2);
        }
    }

    public static final void onChanged$1(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C1463260o4X c1463260o4X = (C1463260o4X) aObjectS146S0100000_6.l0;
            if (c1463260o4X.isAdded()) {
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.ib__res_0x7f0a39e2), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.ich), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.icb), true);
                OpenFeatureTabPageAdapter openFeatureTabPageAdapter = c1463260o4X.e;
                if (openFeatureTabPageAdapter != null) {
                    openFeatureTabPageAdapter.LJJ(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                }
                c1463260o4X.BV(60, 80, c1463260o4X._$_findCachedViewById(R.id._3pv_res_0x7f0ac0dc));
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.hvb), true);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.r3__res_0x7f0a775c), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.v6n), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id._3pv_res_0x7f0ac0dc), true);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.lm5), false);
                ((TextView) c1463260o4X._$_findCachedViewById(R.id._3pv_res_0x7f0ac0dc)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a8ef));
            }
        }
    }

    public static final void onChanged$11(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        C309570By4 c309570By4 = (C309570By4) aObjectS146S0100000_6.l0;
        KVData kVData = (KVData) obj;
        c309570By4.getClass();
        if (kVData != null) {
            boolean zBooleanValue = false;
            if ("data_intimate_chat_support_send_gift_to_linker".equals(kVData.getKey())) {
                if (kVData.getData() != null) {
                    zBooleanValue = ((Boolean) kVData.getData()).booleanValue();
                }
                Iterator<InteractAudienceGuestWindow> it = c309570By4.f.iterator();
                while (it.hasNext()) {
                    it.next().setIsOpenSendGift(zBooleanValue);
                }
                return;
            }
            if ("data_support_send_gift_to_official_channel_host".equals(kVData.getKey())) {
                if (kVData.getData() != null) {
                    zBooleanValue = ((Boolean) kVData.getData()).booleanValue();
                }
                for (InteractAudienceGuestWindow interactAudienceGuestWindow : c309570By4.f) {
                    if (interactAudienceGuestWindow.n) {
                        interactAudienceGuestWindow.setIsOpenSendGift(zBooleanValue);
                    }
                }
                return;
            }
            if ("data_interact_audience_video_translation".equals(kVData.getKey())) {
                c309570By4.j = ((Boolean) c309570By4.F.get("data_interact_audience_video_translation", (String) Boolean.FALSE)).booleanValue();
                c309570By4.LIZLLL(true);
            }
        }
    }

    public static final void onChanged$115(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) throws Throwable {
        User owner;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            AdLiveWindowSession adLiveWindowSession = (AdLiveWindowSession) aObjectS146S0100000_6.l0;
            ILivePlayerClient iLivePlayerClientLIZ = adLiveWindowSession.LIZ();
            if (iLivePlayerClientLIZ != null) {
                iLivePlayerClientLIZ.stop(adLiveWindowSession.LIZ.getContext());
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(adLiveWindowSession.LIZ.getContext()), R.layout.__res_0x7f0d221a, adLiveWindowSession.LIZ, false);
            Room room = adLiveWindowSession.LJI;
            if (room != null && (owner = room.getOwner()) != null) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUri(owner.getAvatarMedium().getUri());
                urlModel.setUrlList(owner.getAvatarMedium().mUrls);
                FrescoHelper.LJIIJJI(urlModel, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lkm));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o84)).setText(owner.getNickName());
                FrescoHelper.LIZLLL((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b1p), urlModel, -1, -1, new C1776360wDX(3.0f));
            }
            adLiveWindowSession.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            adLiveWindowSession.LIZIZ().addView(adLiveWindowSession.LJ);
        }
    }

    public static final void onChanged$125(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Integer num = (Integer) obj;
        if (((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).n) {
            if (num.intValue() > 0) {
                TextView textView = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
                if (textView != null) {
                    textView.setEnabled(true);
                }
                TextView textView2 = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
                if (textView2 != null) {
                    String string = ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).getString(R.string.__res_0x7f1140ac);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{num}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView2.setText(str);
                }
                TextView textView3 = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
                if (textView3 != null) {
                    textView3.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060f72));
                    return;
                }
                return;
            }
            TextView textView4 = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
            if (textView4 != null) {
                textView4.setEnabled(false);
            }
            TextView textView5 = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
            if (textView5 != null) {
                textView5.setText(((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).getString(R.string.__res_0x7f1140ab));
            }
            TextView textView6 = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.dui);
            if (textView6 == null) {
                return;
            }
            textView6.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060187));
        }
    }

    public static final void onChanged$133(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Pair pair = (Pair) obj;
        C0BKM c0bkm = (C0BKM) ((TeenSearchMiddleFragment) aObjectS146S0100000_6.l0).k.getValue();
        List list = (List) pair.getFirst();
        TeenSearchHistoryLast teenSearchHistoryLast = (TeenSearchHistoryLast) pair.getSecond();
        c0bkm.getClass();
        if (list != null && !list.isEmpty()) {
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("action_type", "show");
                eventMapBuilderNewBuilder.appendParam("order", i);
                eventMapBuilderNewBuilder.appendParam("search_keyword", ((C0BKJ) obj2).LIZ());
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("search_history", mapBuilder);
                i = i2;
            }
        }
        ((ArrayList) c0bkm.e.getValue()).clear();
        if (list != null && !list.isEmpty()) {
            if (teenSearchHistoryLast != null) {
                c0bkm.d = teenSearchHistoryLast;
            }
            ((ArrayList) c0bkm.e.getValue()).addAll(list);
            c0bkm.LLLLJI();
            return;
        }
        c0bkm.d = TeenSearchHistoryLast.TYPE_NULL;
        c0bkm.LLLLJI();
    }

    public static final void onChanged$144(AObjectS146S0100000_6 aObjectS146S0100000_6, Object state) {
        C316640CMp c316640CMp;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk12;
        C316640CMp c316640CMp2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk13;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk14;
        C0CN0 c0cn0 = (C0CN0) aObjectS146S0100000_6.l0;
        Intrinsics.checkNotNull(state);
        c0cn0.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == RevPkState.PK) {
            C316640CMp c316640CMp3 = c0cn0.d;
            if ((c316640CMp3 != null && (interfaceC1162204ZtZk14 = c316640CMp3.Zk1()) != null && interfaceC1162204ZtZk14.getValue().longValue() == 0) || (c316640CMp2 = c0cn0.d) == null || (interfaceC1162204ZtZk13 = c316640CMp2.Zk1()) == null) {
                return;
            }
            interfaceC1162204ZtZk13.setValue(Long.valueOf(System.currentTimeMillis()));
            return;
        }
        if (state == RevPkState.PENAL) {
            C316640CMp c316640CMp4 = c0cn0.d;
            if ((c316640CMp4 != null && (interfaceC1162204ZtZk12 = c316640CMp4.Zk1()) != null && interfaceC1162204ZtZk12.getValue().longValue() == 0) || (c316640CMp = c0cn0.d) == null || (interfaceC1162204ZtZk1 = c316640CMp.Zk1()) == null) {
                return;
            }
            interfaceC1162204ZtZk1.setValue(Long.valueOf(System.currentTimeMillis()));
            return;
        }
        if (state != RevPkState.DISABLE) {
            return;
        }
        C0CNQ c0cnq = c0cn0.q;
        if (c0cnq != null) {
            c0cnq.LIZJ();
        }
        c0cn0.q = null;
    }

    public static final void onChanged$145(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl12;
        long jLongValue2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk12;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl12;
        Long l = (Long) obj;
        C0CN0 c0cn0 = (C0CN0) aObjectS146S0100000_6.l0;
        c0cn0.getClass();
        if (l != null && l.longValue() == 1) {
            int i = C316730CMy.LIZ[c0cn0.C.LJII().ordinal()];
            long jLongValue3 = 0;
            if (i != 1) {
                if (i == 2) {
                    C316640CMp c316640CMp = c0cn0.d;
                    if (c316640CMp != null && (interfaceC1162204ZtAl12 = c316640CMp.al1()) != null) {
                        jLongValue2 = interfaceC1162204ZtAl12.getValue().longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    C316640CMp c316640CMp2 = c0cn0.d;
                    if (c316640CMp2 != null && (interfaceC1162204ZtAl1 = c316640CMp2.al1()) != null) {
                        long jCurrentTimeMillis = jLongValue2 + System.currentTimeMillis();
                        C316640CMp c316640CMp3 = c0cn0.d;
                        if (c316640CMp3 != null && (interfaceC1162204ZtZk12 = c316640CMp3.Zk1()) != null) {
                            jLongValue3 = interfaceC1162204ZtZk12.getValue().longValue();
                        }
                        interfaceC1162204ZtAl1.setValue(Long.valueOf((jCurrentTimeMillis - jLongValue3) / 1000));
                        return;
                    }
                    return;
                }
                return;
            }
            C316640CMp c316640CMp4 = c0cn0.d;
            if (c316640CMp4 != null && (interfaceC1162204ZtBl12 = c316640CMp4.bl1()) != null) {
                jLongValue = interfaceC1162204ZtBl12.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            C316640CMp c316640CMp5 = c0cn0.d;
            if (c316640CMp5 == null || (interfaceC1162204ZtBl1 = c316640CMp5.bl1()) == null) {
                return;
            }
            long jCurrentTimeMillis2 = jLongValue + System.currentTimeMillis();
            C316640CMp c316640CMp6 = c0cn0.d;
            if (c316640CMp6 != null && (interfaceC1162204ZtZk1 = c316640CMp6.Zk1()) != null) {
                jLongValue3 = interfaceC1162204ZtZk1.getValue().longValue();
            }
            interfaceC1162204ZtBl1.setValue(Long.valueOf((jCurrentTimeMillis2 - jLongValue3) / 1000));
        }
    }

    public static final void onChanged$148(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl12;
        long jLongValue2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk12;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl12;
        Long l = (Long) obj;
        C0CN1 c0cn1 = (C0CN1) aObjectS146S0100000_6.l0;
        c0cn1.getClass();
        if (l != null && l.longValue() == 1) {
            int i = C316740CMz.LIZ[c0cn1.N.LJII().ordinal()];
            long jLongValue3 = 0;
            if (i != 1) {
                if (i == 2) {
                    C316640CMp c316640CMp = c0cn1.g;
                    if (c316640CMp != null && (interfaceC1162204ZtAl12 = c316640CMp.al1()) != null) {
                        jLongValue2 = interfaceC1162204ZtAl12.getValue().longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    C316640CMp c316640CMp2 = c0cn1.g;
                    if (c316640CMp2 != null && (interfaceC1162204ZtAl1 = c316640CMp2.al1()) != null) {
                        long jCurrentTimeMillis = jLongValue2 + System.currentTimeMillis();
                        C316640CMp c316640CMp3 = c0cn1.g;
                        if (c316640CMp3 != null && (interfaceC1162204ZtZk12 = c316640CMp3.Zk1()) != null) {
                            jLongValue3 = interfaceC1162204ZtZk12.getValue().longValue();
                        }
                        interfaceC1162204ZtAl1.setValue(Long.valueOf((jCurrentTimeMillis - jLongValue3) / 1000));
                        return;
                    }
                    return;
                }
                return;
            }
            C316640CMp c316640CMp4 = c0cn1.g;
            if (c316640CMp4 != null && (interfaceC1162204ZtBl12 = c316640CMp4.bl1()) != null) {
                jLongValue = interfaceC1162204ZtBl12.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            C316640CMp c316640CMp5 = c0cn1.g;
            if (c316640CMp5 == null || (interfaceC1162204ZtBl1 = c316640CMp5.bl1()) == null) {
                return;
            }
            long jCurrentTimeMillis2 = jLongValue + System.currentTimeMillis();
            C316640CMp c316640CMp6 = c0cn1.g;
            if (c316640CMp6 != null && (interfaceC1162204ZtZk1 = c316640CMp6.Zk1()) != null) {
                jLongValue3 = interfaceC1162204ZtZk1.getValue().longValue();
            }
            interfaceC1162204ZtBl1.setValue(Long.valueOf((jCurrentTimeMillis2 - jLongValue3) / 1000));
        }
    }

    public static final void onChanged$17(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        ViewTreeObserver viewTreeObserver;
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView;
        List<?> list = (List) obj;
        final GuestApplyContentWidget guestApplyContentWidget = (GuestApplyContentWidget) aObjectS146S0100000_6.l0;
        if (list != null) {
            guestApplyContentWidget.getClass();
            if (list.isEmpty()) {
                FrameLayout frameLayout = guestApplyContentWidget.g;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            } else {
                FrameLayout frameLayout2 = guestApplyContentWidget.g;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                RecyclerView recyclerView2 = guestApplyContentWidget.f;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
            }
            guestApplyContentWidget.r.a = list;
            RecyclerView recyclerView3 = guestApplyContentWidget.f;
            if (recyclerView3 != null && !recyclerView3.isComputingLayout() && (recyclerView = guestApplyContentWidget.f) != null && recyclerView.getScrollState() == 0) {
                guestApplyContentWidget.r.notifyDataSetChanged();
            } else {
                C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
                if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
                    View view = guestApplyContentWidget.contentView;
                    if (view != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0BYq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                guestApplyContentWidget.r.notifyDataSetChanged();
                            }
                        });
                    }
                } else {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "GuestApplyContentWidget_handleWaitingListData");
                    transmitHandler.post(new Runnable() { // from class: X.0BYr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            guestApplyContentWidget.r.notifyDataSetChanged();
                        }
                    });
                }
            }
            if (!C315150CGw.LIZ("apply_panel")) {
                C315150CGw.LJIIIIZZ("apply_panel");
                RecyclerView recyclerView4 = guestApplyContentWidget.f;
                if (recyclerView4 != null && (adapter = recyclerView4.getAdapter()) != null && adapter.getItemCount() == 0) {
                    C315150CGw.LJ("apply_panel");
                    return;
                }
                RecyclerView recyclerView5 = guestApplyContentWidget.f;
                if (recyclerView5 == null || (viewTreeObserver = recyclerView5.getViewTreeObserver()) == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0BYp
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewTreeObserver viewTreeObserver2;
                        RecyclerView recyclerView6 = guestApplyContentWidget.f;
                        if (recyclerView6 != null && (viewTreeObserver2 = recyclerView6.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        C315150CGw.LJ("apply_panel");
                    }
                });
                return;
            }
            return;
        }
        FrameLayout frameLayout3 = guestApplyContentWidget.g;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        RecyclerView recyclerView6 = guestApplyContentWidget.f;
        if (recyclerView6 == null) {
            return;
        }
        recyclerView6.setVisibility(4);
    }

    public static final void onChanged$24(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        IImageModel avatarThumb;
        DraweeController controller;
        PrepareApplyUser prepareApplyUser = (PrepareApplyUser) obj;
        if (prepareApplyUser != null) {
            C295060Baf c295060Baf = (C295060Baf) aObjectS146S0100000_6.l0;
            View view = c295060Baf.i;
            if (view != null) {
                view.setVisibility(0);
            }
            IBaseUser baseUser = prepareApplyUser.getBaseUser();
            String nickName = null;
            if (baseUser != null) {
                avatarThumb = baseUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, avatarThumb));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
            HSImageView hSImageView = c295060Baf.f;
            if (hSImageView != null) {
                controller = hSImageView.getController();
            } else {
                controller = null;
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView2 = c295060Baf.f;
            if (hSImageView2 != null) {
                hSImageView2.setController(abstractDraweeControllerBuild);
            }
            TextView textView = c295060Baf.g;
            if (textView != null) {
                IBaseUser baseUser2 = prepareApplyUser.getBaseUser();
                if (baseUser2 != null) {
                    nickName = baseUser2.getNickName();
                }
                textView.setText(nickName);
            }
            boolean zLJIILJJIL = C0C7H.LJIIJ().LJIILJJIL();
            String strValueOf = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            if (zLJIILJJIL) {
                int iLIZIZ = prepareApplyUser.LIZIZ();
                TextView textView2 = c295060Baf.e;
                if (textView2 != null) {
                    if (iLIZIZ >= 100) {
                        strValueOf = "99+";
                    } else if (iLIZIZ != 0) {
                        strValueOf = String.valueOf(iLIZIZ);
                    }
                    textView2.setText(strValueOf);
                }
                TextView textView3 = c295060Baf.h;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                TextView textView4 = c295060Baf.h;
                if (textView4 != null) {
                    long j = 1000;
                    textView4.setText(TimeUtils.getTimeDescription(C1621630sBy.LJI(), prepareApplyUser.LIZ() * j, prepareApplyUser.LJI * j));
                    return;
                }
                return;
            }
            TextView textView5 = c295060Baf.e;
            if (textView5 != null) {
                textView5.setText(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            TextView textView6 = c295060Baf.h;
            if (textView6 == null) {
                return;
            }
            textView6.setVisibility(8);
            return;
        }
        View view2 = ((C295060Baf) aObjectS146S0100000_6.l0).i;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public static final void onChanged$30(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            boolean zBooleanValue = false;
            if (Intrinsics.areEqual("data_big_party_support_send_gift_to_linker", kVData.getKey())) {
                if (kVData.getData() != null) {
                    Object data = kVData.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Boolean");
                    zBooleanValue = ((Boolean) data).booleanValue();
                }
                if (!Intrinsics.areEqual(((C309850ByW) aObjectS146S0100000_6.l0).d, Boolean.valueOf(zBooleanValue))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("call isSupportSendGift change from ");
                    sb.append(((C309850ByW) aObjectS146S0100000_6.l0).d);
                    sb.append(" to ");
                    sb.append(zBooleanValue);
                    sb.append(", on VideoTalkRoom");
                    C307660Buz.LIZ("SupportSendGiftSettingHandler", StringBuilderCache.release(sb), false);
                    ((C309850ByW) aObjectS146S0100000_6.l0).d = Boolean.valueOf(zBooleanValue);
                    ((C309850ByW) aObjectS146S0100000_6.l0).LJ();
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual("data_audio_chat_support_send_gift_to_linker", kVData.getKey())) {
                return;
            }
            if (kVData.getData() != null) {
                Object data2 = kVData.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) data2).booleanValue();
            }
            if (Intrinsics.areEqual(((C309850ByW) aObjectS146S0100000_6.l0).d, Boolean.valueOf(zBooleanValue))) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call isSupportSendGift change from ");
            sb2.append(((C309850ByW) aObjectS146S0100000_6.l0).d);
            sb2.append(" to ");
            sb2.append(zBooleanValue);
            sb2.append(", on VoiceChatRoom");
            C307660Buz.LIZ("SupportSendGiftSettingHandler", StringBuilderCache.release(sb2), false);
            ((C309850ByW) aObjectS146S0100000_6.l0).d = Boolean.valueOf(zBooleanValue);
            ((C309850ByW) aObjectS146S0100000_6.l0).LJ();
        }
    }

    public static final void onChanged$37(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String strLJJIIJ;
        Integer num = (Integer) obj;
        if (num == null) {
            UIUtils.updateLayoutMargin(((ChatMatchDialog) aObjectS146S0100000_6.l0).tvBodyDes, -3, -3, UtilityKotlinExtentionsKt.LJIIJ(95), -3);
            UIUtils.updateLayoutMargin(((ChatMatchDialog) aObjectS146S0100000_6.l0).tvBodyTitle, -3, -3, UtilityKotlinExtentionsKt.LJIIJ(95), -3);
        } else {
            UIUtils.updateLayoutMargin(((ChatMatchDialog) aObjectS146S0100000_6.l0).tvBodyDes, -3, -3, UtilityKotlinExtentionsKt.LJIIJ(122), -3);
            UIUtils.updateLayoutMargin(((ChatMatchDialog) aObjectS146S0100000_6.l0).tvBodyTitle, -3, -3, UtilityKotlinExtentionsKt.LJIIJ(122), -3);
        }
        CountDownWithDescTextView countDownWithDescTextView = ((ChatMatchDialog) aObjectS146S0100000_6.l0).btn;
        if (countDownWithDescTextView != null) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b10);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            if (num == null) {
                strLJJIIJ = "";
            } else {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119b11, num.toString());
            }
            Intrinsics.checkNotNull(strLJJIIJ);
            countDownWithDescTextView.setDescTextWithCountDown(strLJJIII, strLJJIIJ);
        }
        CountDownWithDescTextView countDownWithDescTextView2 = ((ChatMatchDialog) aObjectS146S0100000_6.l0).btn;
        if (countDownWithDescTextView2 != null) {
            countDownWithDescTextView2.setContainerBackgroundResource(R.drawable.__res_0x7f086637);
        }
        CountDownWithDescTextView countDownWithDescTextView3 = ((ChatMatchDialog) aObjectS146S0100000_6.l0).btn;
        if (countDownWithDescTextView3 != null) {
            countDownWithDescTextView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061cef));
        }
        ((ChatMatchDialog) aObjectS146S0100000_6.l0).jumpIfNeed(num);
    }

    public static final void onChanged$4(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            C1463260o4X c1463260o4X = (C1463260o4X) aObjectS146S0100000_6.l0;
            bool.booleanValue();
            if (c1463260o4X.isAdded()) {
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.icb), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.ib__res_0x7f0a39e2), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.ich), false);
                c1463260o4X.wV();
                OpenFeatureTabPageAdapter openFeatureTabPageAdapter = c1463260o4X.e;
                if (openFeatureTabPageAdapter != null) {
                    openFeatureTabPageAdapter.LJJ(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                }
                c1463260o4X.BV(100, 0, c1463260o4X._$_findCachedViewById(R.id.lm5));
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.hvb), true);
                OfflineImageUtils.INSTANCE.loadImage((HSImageView) c1463260o4X._$_findCachedViewById(R.id.lm5), "/broadcastgame/ttlive_open_feature_empty_list.png");
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.lm5), true);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id._3pv_res_0x7f0ac0dc), true);
                ((TextView) c1463260o4X._$_findCachedViewById(R.id._3pv_res_0x7f0ac0dc)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a8ef));
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.r3__res_0x7f0a775c), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.v6n), false);
            }
        }
    }

    public static final void onChanged$5(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            C1463260o4X c1463260o4X = (C1463260o4X) aObjectS146S0100000_6.l0;
            bool.booleanValue();
            if (c1463260o4X.isAdded()) {
                c1463260o4X.zV(false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.icb), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.ib__res_0x7f0a39e2), false);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.ich), false);
                c1463260o4X.wV();
                OpenFeatureTabPageAdapter openFeatureTabPageAdapter = c1463260o4X.e;
                if (openFeatureTabPageAdapter != null) {
                    openFeatureTabPageAdapter.LJJ(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                }
                c1463260o4X.BV(70, 0, c1463260o4X._$_findCachedViewById(R.id.lm5));
                c1463260o4X.BV(10, 0, c1463260o4X._$_findCachedViewById(R.id._3pv_res_0x7f0ac0dc));
                c1463260o4X.BV(30, 0, c1463260o4X._$_findCachedViewById(R.id.v6n));
                c1463260o4X.CV(120, c1463260o4X._$_findCachedViewById(R.id.lm5));
                c1463260o4X.CV(0, c1463260o4X._$_findCachedViewById(R.id.v6n));
                c1463260o4X._$_findCachedViewById(R.id.r3__res_0x7f0a775c).setAlpha(0.5f);
                c1463260o4X._$_findCachedViewById(R.id.v6n).requestLayout();
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.hvb), true);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.lm5), true);
                ((SimpleDraweeView) c1463260o4X._$_findCachedViewById(R.id.lm5)).setImageResource(R.drawable.__res_0x7f086f96);
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.r3__res_0x7f0a775c), true);
                ((TextView) c1463260o4X._$_findCachedViewById(R.id.r3__res_0x7f0a775c)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a8f2));
                UtilityKotlinExtentionsKt.LJIJJLI(c1463260o4X._$_findCachedViewById(R.id.v6n), true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1463260o4X._$_findCachedViewById(R.id.v6n), new ACListenerS43S0100000_6(c1463260o4X, 94));
            }
        }
    }

    public static final void onChanged$56(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        String strRelease;
        int i;
        boolean z;
        List list = (List) obj;
        if (list != null) {
            ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2W3 = ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0).W3();
            shelfManagementCardListAdapterV2W3.getClass();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            shelfManagementCardListAdapterV2W3.h = arrayList;
            shelfManagementCardListAdapterV2W3.notifyDataSetChanged();
            ((CompoundButton) ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.xn1)).setChecked(((ShelfManagementActivityV2) aObjectS146S0100000_6.l0).Y3().fl1());
            int iEl1 = ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0).Y3().el1();
            TextView textView = (TextView) ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.bqw);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a896));
            if (iEl1 > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('(');
                sb2.append(iEl1);
                sb2.append(')');
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "";
            }
            sb.append(strRelease);
            textView.setText(StringBuilderCache.release(sb));
            TextView textView2 = (TextView) ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.bqw);
            if (iEl1 > 0) {
                i = R.color.__res_0x7f062342;
            } else {
                i = R.color.__res_0x7f061ec7;
            }
            textView2.setTextColor(C1621630sBy.LJ(i));
            TextView textView3 = (TextView) ((ShelfManagementActivityV2) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.bqw);
            if (iEl1 > 0) {
                z = true;
            } else {
                z = false;
            }
            textView3.setEnabled(z);
        }
    }

    public static final void onChanged$63(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LiveSearchIntermediateView liveSearchIntermediateView;
        LiveSearchIntermediateFragment liveSearchIntermediateFragment;
        LiveData liveData;
        LiveSearchResultParam liveSearchResultParam;
        Integer num = (Integer) obj;
        if (num != null) {
            FragmentManager fragmentManager = null;
            if (((LiveSearchIntermediateView) aObjectS146S0100000_6.l0).e != num.intValue() && num.intValue() == 0) {
                LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = ((LiveSearchIntermediateView) aObjectS146S0100000_6.l0).a;
                if (liveSearchIntermediateViewModel != null && (liveData = (LiveData) liveSearchIntermediateViewModel.c.getValue()) != null && (liveSearchResultParam = (LiveSearchResultParam) liveData.getValue()) != null) {
                    C0BBI c0bbi = ((LiveSearchIntermediateView) aObjectS146S0100000_6.l0).b;
                    if (c0bbi == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("responder");
                        c0bbi = null;
                    }
                    c0bbi.At(liveSearchResultParam);
                    ((LiveSearchIntermediateView) aObjectS146S0100000_6.l0).setVisibility(8);
                }
            } else {
                ((LiveSearchIntermediateView) aObjectS146S0100000_6.l0).setVisibility(0);
            }
            if (num.intValue() == 0 && (liveSearchIntermediateFragment = (liveSearchIntermediateView = (LiveSearchIntermediateView) aObjectS146S0100000_6.l0).d) != null) {
                FragmentManager fragmentManager2 = liveSearchIntermediateView.c;
                if (fragmentManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragmentManager");
                } else {
                    fragmentManager = fragmentManager2;
                }
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.hide(liveSearchIntermediateFragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            ((LiveSearchIntermediateView) aObjectS146S0100000_6.l0).e = num.intValue();
        }
    }

    public static final void onChanged$67(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        AbstractC280870Ass abstractC280870Ass = (AbstractC280870Ass) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progressProducer.loadState new state ");
        sb.append(abstractC280870Ass);
        com.bytedance.android.livelite.utils.ALogger.LIZJ("ProgressViewHolderImpl", StringBuilderCache.release(sb));
        if (abstractC280870Ass != null) {
            if (abstractC280870Ass instanceof C280880Ast) {
                ((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LJFF.setProgress(((C280880Ast) abstractC280870Ass).LIZ);
                ProgressViewHolderImpl progressViewHolderImpl = (ProgressViewHolderImpl) aObjectS146S0100000_6.l0;
                progressViewHolderImpl.LJI.setText(progressViewHolderImpl.LJ.getString(R.string.__res_0x7f119ff1));
                return;
            }
            if (abstractC280870Ass instanceof C280900Asv) {
                ProgressViewHolderImpl progressViewHolderImpl2 = (ProgressViewHolderImpl) aObjectS146S0100000_6.l0;
                progressViewHolderImpl2.LJI.setText(progressViewHolderImpl2.LJ.getString(R.string.__res_0x7f119ff2));
                Context context = ((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LJ;
                C0BUO.LIZ(context, context.getString(R.string.__res_0x7f119ff4), 1);
                return;
            }
            if (abstractC280870Ass instanceof C280890Asu) {
                ProgressViewHolderImpl progressViewHolderImpl3 = (ProgressViewHolderImpl) aObjectS146S0100000_6.l0;
                progressViewHolderImpl3.LJI.setText(progressViewHolderImpl3.LJ.getString(R.string.__res_0x7f119fef));
                Context context2 = ((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LJ;
                C0BUO.LIZ(context2, context2.getString(R.string.__res_0x7f119ff3), 0);
                ((ProgressViewHolderImpl) aObjectS146S0100000_6.l0).LJI.setClickable(true);
                ProgressViewHolderImpl progressViewHolderImpl4 = (ProgressViewHolderImpl) aObjectS146S0100000_6.l0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(progressViewHolderImpl4.LJI, new ACListenerS40S0100000_2(progressViewHolderImpl4, 521));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$10(Y.AObjectS146S0100000_6 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS146S0100000_6.onChanged$10(Y.AObjectS146S0100000_6, java.lang.Object):void");
    }

    public static final void onChanged$124(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        boolean z;
        List list = (List) obj;
        MutableLiveData<Boolean> mutableLiveData = ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).zV().d;
        if (list.size() <= 0) {
            z = true;
        } else {
            z = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
        if (list.size() > 0) {
            Integer value = ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).zV().c.getValue();
            if (value != null && value.intValue() == 1) {
                View view_$_findCachedViewById = ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.u4c);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(0);
                }
                TextView textView = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.u4c);
                if (textView != null) {
                    String string = ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).getString(R.string.__res_0x7f114171);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(list.size())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
            } else {
                View view_$_findCachedViewById2 = ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.u4c);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setVisibility(0);
                }
                TextView textView2 = (TextView) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.u4c);
                if (textView2 != null) {
                    String string2 = ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).getString(R.string.__res_0x7f114170);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(list.size())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView2.setText(str2);
                }
            }
        } else {
            View view_$_findCachedViewById3 = ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0)._$_findCachedViewById(R.id.u4c);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(8);
            }
        }
        BadMemberListAdapterOld badMemberListAdapterOld = (BadMemberListAdapterOld) ((FansGroupBadMembersManageFragmentOld) aObjectS146S0100000_6.l0).l.getValue();
        Intrinsics.checkNotNull(list);
        badMemberListAdapterOld.getClass();
        if (badMemberListAdapterOld.LLLLIL().size() > 0) {
            badMemberListAdapterOld.LLLLIL().clear();
        }
        badMemberListAdapterOld.LLLLIL().addAll(list);
        badMemberListAdapterOld.notifyDataSetChanged();
    }

    public static final void onChanged$13(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        boolean z;
        boolean z2;
        String ownerUserIdString;
        Long lValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        String string;
        GetInfoBeforeAddPriceResponse getInfoBeforeAddPriceResponse = (GetInfoBeforeAddPriceResponse) obj;
        if (getInfoBeforeAddPriceResponse != null) {
            IncreasePriceApplyDialog increasePriceApplyDialog = (IncreasePriceApplyDialog) aObjectS146S0100000_6.l0;
            increasePriceApplyDialog.findViewById(R.id._2uo_res_0x7f0abb4d).setVisibility(0);
            LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
            ImageLoader.load(liveCoinConfigUtils.getCoinIcon()).LIZ((HSImageView) increasePriceApplyDialog.findViewById(R.id.iv_icon));
            TextView textView = (TextView) increasePriceApplyDialog.findViewById(R.id._2uo_res_0x7f0abb4d);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(increasePriceApplyDialog.paidCount());
            sb.append(liveCoinConfigUtils.getCurrency());
            textView.setText(StringBuilderCache.release(sb));
            increasePriceApplyDialog.setAfterIncreasePriceApplyTitle();
            View viewFindViewById = increasePriceApplyDialog.findViewById(R.id.tqx);
            if (increasePriceApplyDialog.paidCount() < increasePriceApplyDialog.maxAddPriceCount()) {
                z = true;
            } else {
                z = false;
            }
            viewFindViewById.setEnabled(z);
            View viewFindViewById2 = increasePriceApplyDialog.findViewById(R.id.rcl);
            if (increasePriceApplyDialog.paidCount() > increasePriceApplyDialog.minAddPriceCount(getInfoBeforeAddPriceResponse)) {
                z2 = true;
            } else {
                z2 = false;
            }
            viewFindViewById2.setEnabled(z2);
            if (!increasePriceApplyDialog.hasExposureReport) {
                C294740Ba9 c294740Ba9 = increasePriceApplyDialog.guestApplyViewModel;
                if (c294740Ba9 != null && c294740Ba9.dl1() != null) {
                    IRoom iRoom = increasePriceApplyDialog.room;
                    if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
                        ownerUserIdString = "";
                    }
                    IRoom iRoom2 = increasePriceApplyDialog.room;
                    if (iRoom2 != null) {
                        lValueOf = Long.valueOf(iRoom2.getId());
                    } else {
                        lValueOf = null;
                    }
                    String roomId = String.valueOf(lValueOf);
                    C294740Ba9 c294740Ba92 = increasePriceApplyDialog.guestApplyViewModel;
                    if (c294740Ba92 != null) {
                        numValueOf = Integer.valueOf(c294740Ba92.el1());
                    } else {
                        numValueOf = null;
                    }
                    String addPrice = String.valueOf(numValueOf);
                    C294740Ba9 c294740Ba93 = increasePriceApplyDialog.guestApplyViewModel;
                    if (c294740Ba93 != null) {
                        numValueOf2 = Integer.valueOf(c294740Ba93.fl1());
                    } else {
                        numValueOf2 = null;
                    }
                    String expectedLineUp = String.valueOf(numValueOf2);
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(addPrice, "addPrice");
                    Intrinsics.checkNotNullParameter(expectedLineUp, "expectedLineUp");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
                    C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
                    C0BTH.LJFF(linkedHashMap);
                    linkedHashMap.put("anchor_id", ownerUserIdString);
                    linkedHashMap.put("room_id", roomId);
                    linkedHashMap.put("play_mode", C294720Ba7.LIZJ());
                    linkedHashMap.put("time", String.valueOf(C294720Ba7.LIZIZ()));
                    linkedHashMap.put("recharge_price", String.valueOf(C294720Ba7.LIZ()));
                    IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
                    if (iWaitingListUser == null || (string = Long.valueOf(iWaitingListUser.getOffset()).toString()) == null) {
                        string = "0";
                    }
                    linkedHashMap.put("line_up", string);
                    linkedHashMap.put("add_price", addPrice);
                    linkedHashMap.put("expected_line_up", expectedLineUp);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_rechargeble_premium_show", linkedHashMap, IRoom.class, C274780Aj3.class);
                }
                increasePriceApplyDialog.hasExposureReport = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$152(Y.AObjectS146S0100000_6 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS146S0100000_6.onChanged$152(Y.AObjectS146S0100000_6, java.lang.Object):void");
    }

    public static final void onChanged$62(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel;
        NextLiveData<Integer> nextLiveDataYk1;
        Integer value;
        C0BB1 c0bb1;
        LiveSearchIntermediateFragment liveSearchIntermediateFragment = (LiveSearchIntermediateFragment) aObjectS146S0100000_6.l0;
        if (liveSearchIntermediateFragment.isViewValid() && liveSearchIntermediateFragment.getUserVisibleHint() && (liveSearchIntermediateViewModel = liveSearchIntermediateFragment.f) != null && (nextLiveDataYk1 = liveSearchIntermediateViewModel.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null) {
            if (value.intValue() == 1) {
                ((CopyOnWriteArrayList) liveSearchIntermediateFragment.h.getValue()).clear();
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) liveSearchIntermediateFragment.h.getValue();
                LiveSearchHistoryManager.LIZ.getClass();
                List listLIZ = LiveSearchHistoryManager.LIZ();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listLIZ) {
                    if (((C0B6F) obj2).LIZIZ() == 1) {
                        arrayList.add(obj2);
                    }
                }
                copyOnWriteArrayList.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                C0B6S c0b6s = liveSearchIntermediateFragment.e;
                if (c0b6s != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) liveSearchIntermediateFragment.h.getValue();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList2, 10));
                    Iterator it = copyOnWriteArrayList2.iterator();
                    while (it.hasNext()) {
                        C0B6F history = (C0B6F) it.next();
                        Intrinsics.checkNotNull(history);
                        Intrinsics.checkNotNullParameter(history, "history");
                        C288140BAz c288140BAz = new C288140BAz();
                        c288140BAz.LJFF();
                        c288140BAz.LJ(history.LIZ());
                        arrayList2.add(c288140BAz);
                    }
                    List list = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                    Intrinsics.checkNotNullParameter(list, "list");
                    ((ArrayList) c0b6s.a).clear();
                    ((ArrayList) c0b6s.a).addAll(list);
                }
                RecyclerView recyclerView = liveSearchIntermediateFragment.c;
                if (recyclerView != null) {
                    recyclerView.setAdapter(liveSearchIntermediateFragment.e);
                }
                HashMap map = new HashMap();
                map.put("action_type", "show");
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck("search_history", false, map, new Object[0]);
                return;
            }
            if (value.intValue() == 2) {
                C0B6O c0b6o = liveSearchIntermediateFragment.d;
                if (c0b6o != null) {
                    c0b6o.LLLLIL("", "", new ArrayList());
                }
                C0B6O c0b6o2 = liveSearchIntermediateFragment.d;
                if (c0b6o2 != null) {
                    c0b6o2.notifyDataSetChanged();
                }
                RecyclerView recyclerView2 = liveSearchIntermediateFragment.c;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(liveSearchIntermediateFragment.d);
                }
                if (new SSettingKey<Boolean>() { // from class: X.0BB3
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue() && (c0bb1 = liveSearchIntermediateFragment.j) != null) {
                    String keyword = liveSearchIntermediateFragment.g;
                    Intrinsics.checkNotNullParameter(keyword, "keyword");
                    Disposable disposable = c0bb1.LIZJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    int i = c0bb1.LIZLLL + 1;
                    c0bb1.LIZLLL = i;
                    Observable<C0BB2> sugList = ((ILiveSearchApi) LiveClient.get().getService(ILiveSearchApi.class)).getSugList("https://search.amemv.com/aweme/v1/search/sug/", keyword, "live");
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    c0bb1.LIZJ = ((InterfaceC918970Zue) sugList.compose(new C945080aal()).as(C1634230sWI.LJFF(c0bb1.LIZ))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS14S1101000_6(keyword, c0bb1, i, 3), 296), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c0bb1, 533), 296));
                    return;
                }
                return;
            }
            value.intValue();
        }
    }

    public static final void onChanged$65(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        FragmentActivity activity;
        Room room;
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        boolean z;
        Bitmap bitmapLJFF;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                com.bytedance.android.livelite.utils.ALogger.LIZJ("LiveLiteFragment", "enterRoom");
                LiveLiteCoverView liveLiteCoverViewXV = ((LiveLiteFragment) aObjectS146S0100000_6.l0).xV();
                if (liveLiteCoverViewXV != null) {
                    C1EWD.LIZJ(4, "LiveLiteCoverView_", "enterRoom");
                    Context context = liveLiteCoverViewXV.getContext();
                    if (context != null && (room = liveLiteCoverViewXV.n) != null && (livePlayerView = liveLiteCoverViewXV.l) != null && (client = livePlayerView.getClient()) != null) {
                        Bundle bundle = new Bundle();
                        if (!liveLiteCoverViewXV.D.LIZ && liveLiteCoverViewXV.LJII()) {
                            z = true;
                            client.setShouldDestroy(false);
                            String multiStreamData = room.getMultiStreamData();
                            Lazy lazy = LiveBundleOptUtils.LIZ;
                            if (multiStreamData != null) {
                                if (((Boolean) LiveBundleOptUtils.LIZ.getValue()).booleanValue()) {
                                    C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_SHARE_URL", new BinderC280170Ark(multiStreamData));
                                } else {
                                    bundle.putString("live.intent.extra.PULL_SHARE_URL", multiStreamData);
                                }
                            }
                            bundle.putBoolean("enter_preview_smooth", true);
                        } else {
                            z = false;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("live.intent.extra.ROOM_ID", String.valueOf(room.getRoomId()));
                        bundle2.putString("enter_from_merge", liveLiteCoverViewXV.j);
                        bundle2.putString("enter_method", liveLiteCoverViewXV.k);
                        bundle2.putString("live.intent.extra.PULL_STREAM_URL", room.buildPullUrl());
                        bundle2.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
                        UserIdCompat.Companion companion = UserIdCompat.Companion;
                        bundle2.putLong("anchor_id", companion.toAwemeUserId(room.getOwnerUserIdString()));
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("enter_from_merge", liveLiteCoverViewXV.j);
                        bundle3.putString("enter_method", liveLiteCoverViewXV.k);
                        bundle3.putLong("anchor_id", companion.toAwemeUserId(room.getOwnerUserIdString()));
                        bundle3.putString("request_id", room.getRequestId());
                        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle3);
                        bundle2.putInt("live.intent.extra.STREAM_TYPE", room.getStreamType().ordinal());
                        boolean zLIZIZ = liveLiteCoverViewXV.c.LIZIZ(room.getId(), bundle2, bundle);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enterActionCallback.enterRoom: ");
                        sb.append(zLIZIZ);
                        sb.append(" roomId: ");
                        sb.append(room.getId());
                        C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
                        if (zLIZIZ) {
                            liveLiteCoverViewXV.q = z;
                            Activity activityLIZ = C280860Asr.LIZ(context);
                            if (activityLIZ != null) {
                                activityLIZ.overridePendingTransition(0, 0);
                                if (z && (bitmapLJFF = liveLiteCoverViewXV.LJFF(client)) != null) {
                                    liveLiteCoverViewXV.LJIIJJI(bitmapLJFF, client);
                                }
                                activityLIZ.finish();
                                return;
                            }
                        }
                    }
                }
                if (!((LiveLiteFragment) aObjectS146S0100000_6.l0).uV(new Bundle()) || (activity = ((LiveLiteFragment) aObjectS146S0100000_6.l0).getActivity()) == null) {
                    return;
                }
                activity.finish();
            }
        }
    }

    public static final void onChanged$70(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        int i;
        Context context;
        LivePluginState livePluginState = (LivePluginState) obj;
        if (livePluginState != null) {
            C280910Asw c280910Asw = (C280910Asw) aObjectS146S0100000_6.l0;
            c280910Asw.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateToPluginState: ");
            sb.append(livePluginState);
            com.bytedance.android.livelite.utils.ALogger.LIZJ("LivePluginProgressViewHolder", StringBuilderCache.release(sb));
            int i2 = C280920Asx.LIZ[livePluginState.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    i = R.string.__res_0x7f119ff1;
                } else {
                    i = R.string.__res_0x7f119ff2;
                }
            } else {
                i = R.string.__res_0x7f119fef;
            }
            c280910Asw.LJIIIIZZ.setText(c280910Asw.LJI.getResources().getString(i));
            Animator animator = c280910Asw.LJIIJ;
            if (animator != null) {
                animator.cancel();
            }
            if (livePluginState.hasProgress()) {
                int progress = c280910Asw.LJII.getProgress();
                if (progress < livePluginState.getProgress() || progress > livePluginState.getNextProgress()) {
                    progress = livePluginState.getProgress();
                }
                if (progress >= 0) {
                    c280910Asw.LJII.setProgress(progress);
                }
            }
            if (!livePluginState.needFakeAnimation()) {
                ((Animator) c280910Asw.LJIIJJI.getValue()).cancel();
            } else {
                if (!((Animator) c280910Asw.LJIIJJI.getValue()).isStarted()) {
                    ((Animator) c280910Asw.LJIIJJI.getValue()).start();
                }
                int progress2 = c280910Asw.LJII.getProgress();
                int nextProgress = livePluginState.getNextProgress();
                if (nextProgress > progress2) {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(progress2, nextProgress);
                    valueAnimatorOfInt.setDuration((C280950At0.LIZ().totalProgressLengthInMillis() * (nextProgress - progress2)) / 100);
                    valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS193S0100000_6(c280910Asw, 4));
                    c280910Asw.LJIIJ = valueAnimatorOfInt;
                    valueAnimatorOfInt.start();
                }
            }
            if (livePluginState == LivePluginState.INITED) {
                Context context2 = c280910Asw.LJI;
                if (context2 == null) {
                    com.bytedance.android.livelite.utils.ALogger.LIZJ("LivePluginProgressViewHolder", "onLivePluginLoadSuccess context is NULL? will return.");
                } else {
                    c280910Asw.LJIILJJIL = true;
                    com.bytedance.android.livelite.utils.ALogger.LIZJ("LivePluginProgressViewHolder", "onLivePluginLoadSuccess");
                    if (System.currentTimeMillis() - c280910Asw.LJFF > c280910Asw.LJIIL + 10) {
                        C0BUO.LIZ(context2, context2.getString(R.string.__res_0x7f119ff4), 1);
                    }
                    c280910Asw.LIZ();
                }
            }
            if (livePluginState == LivePluginState.ERROR && (context = c280910Asw.LJI) != null) {
                com.bytedance.android.livelite.utils.ALogger.LIZJ("LivePluginProgressViewHolder", "onLivePluginLoadFail");
                if (System.currentTimeMillis() - c280910Asw.LJFF > c280910Asw.LJIIL + 10) {
                    C0BUO.LIZ(context, context.getString(R.string.__res_0x7f119ff3), 0);
                }
            }
        }
    }

    public static final void onChanged$103(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        Integer numValueOf;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        int size;
        int i;
        ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).g.clear();
        DouyinXTabListProvider douyinXTabListProvider = (DouyinXTabListProvider) aObjectS146S0100000_6.l0;
        douyinXTabListProvider.g.addAll(douyinXTabListProvider.LJJJIL().getRoomList());
        DouyinXTabListProvider douyinXTabListProvider2 = (DouyinXTabListProvider) aObjectS146S0100000_6.l0;
        int iLIZIZ = ((C279530Aqi) douyinXTabListProvider2.k.getValue()).LIZIZ();
        if (((C279530Aqi) douyinXTabListProvider2.k.getValue()).LIZ() && douyinXTabListProvider2.g.size() > iLIZIZ && iLIZIZ > 0 && (i = douyinXTabListProvider2.f6807m) < (size = douyinXTabListProvider2.g.size() - iLIZIZ)) {
            for (i = douyinXTabListProvider2.f6807m; i < size; i++) {
                if (douyinXTabListProvider2.g.size() > i) {
                    Room room = douyinXTabListProvider2.g.get(i);
                    Intrinsics.checkNotNullExpressionValue(room, "get(...)");
                    Room room2 = room;
                    Room room3 = new Room();
                    room3.setId(room2.getRoomId());
                    room3.setUserCount(room2.getUserCount());
                    room3.setIdStr(room2.getIdStr());
                    room3.liveReason = room2.liveReason;
                    room3.itemExplicitInfo = room2.itemExplicitInfo;
                    room3.withAggregateColumn = room2.withAggregateColumn;
                    room3.mVerticalTypeInfo = room2.mVerticalTypeInfo;
                    room3.isSimilarRoom = room2.isSimilarRoom;
                    User user = new User();
                    user.setIdString(room2.getOwnerUserIdString());
                    room3.setOwner(user);
                    douyinXTabListProvider2.g.set(i, room3);
                }
            }
            douyinXTabListProvider2.f6807m = size;
        }
        DouyinXTabListProvider douyinXTabListProvider3 = (DouyinXTabListProvider) aObjectS146S0100000_6.l0;
        int iLIZIZ2 = ((C279560Aql) douyinXTabListProvider3.l.getValue()).LIZIZ();
        if (((C279560Aql) douyinXTabListProvider3.l.getValue()).LIZ() && douyinXTabListProvider3.g.size() > iLIZIZ2 && iLIZIZ2 > 0) {
            int size2 = (douyinXTabListProvider3.g.size() - iLIZIZ2) - 3;
            int i2 = douyinXTabListProvider3.f - 3;
            if (size2 > i2) {
                size2 = i2;
            }
            if (size2 >= 0) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < size2; i3++) {
                    if (i3 < douyinXTabListProvider3.g.size()) {
                        arrayList.add(Long.valueOf(douyinXTabListProvider3.g.get(i3).getRoomId()));
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("optRoomListCacheV2 canRemoveRoomIds.size:");
                sb.append(arrayList.size());
                sb.append(", optIndex:");
                sb.append(size2);
                sb.append(", currentIndex:");
                sb.append(douyinXTabListProvider3.f);
                sb.append("， roomIds: ");
                sb.append(arrayList);
                ALogger.i("DouyinXTabListProvider", StringBuilderCache.release(sb));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    douyinXTabListProvider3.LJJJI(((Number) it.next()).longValue(), AFLambdaS358S0000000_6.get$arr$(246));
                }
            }
        }
        XTabRoomCacheService.INSTANCE.getClass();
        if (XTabRoomCacheService.LJIIJJI) {
            ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).h.clear();
            int size3 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).g.size();
            for (int i4 = 0; i4 < size3; i4++) {
                long id = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).g.get(i4).getId();
                DouyinXTabListProvider douyinXTabListProvider4 = (DouyinXTabListProvider) aObjectS146S0100000_6.l0;
                if (id == douyinXTabListProvider4.j) {
                    douyinXTabListProvider4.h.add(douyinXTabListProvider4.c);
                } else {
                    ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).h.add(ArgumentsBuilder.LIZJ(douyinXTabListProvider4.g.get(i4)));
                }
            }
        } else {
            int size4 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).g.size();
            for (int size5 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).h.size(); size5 < size4; size5++) {
                long id2 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).g.get(size5).getId();
                DouyinXTabListProvider douyinXTabListProvider5 = (DouyinXTabListProvider) aObjectS146S0100000_6.l0;
                if (id2 == douyinXTabListProvider5.j) {
                    douyinXTabListProvider5.h.add(douyinXTabListProvider5.c);
                } else {
                    ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).h.add(ArgumentsBuilder.LIZJ(douyinXTabListProvider5.g.get(size5)));
                }
            }
        }
        if (((DouyinXTabListProvider) aObjectS146S0100000_6.l0).LJJJIL().isLandscape()) {
            List<Room> precessRoomList = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).LJJJIL().getPrecessRoomList();
            ArrayList<Room> arrayList2 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).p;
            if (arrayList2 != null) {
                arrayList2.addAll(precessRoomList);
            }
            DouyinXTabListProvider douyinXTabListProvider6 = (DouyinXTabListProvider) aObjectS146S0100000_6.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update room: ");
            sb2.append(((DouyinXTabListProvider) aObjectS146S0100000_6.l0).g.size());
            sb2.append(" | internal: ");
            ArrayList<Room> arrayList3 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).p;
            if (arrayList3 != null) {
                numValueOf = Integer.valueOf(arrayList3.size());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            douyinXTabListProvider6.LJJJJ(StringBuilderCache.release(sb2));
            ArrayList<Room> arrayList4 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).p;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                C279790Ar8 c279790Ar8 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).q;
                if (c279790Ar8 != null && (interfaceC1162204ZtFl1 = c279790Ar8.fl1()) != null) {
                    interfaceC1162204ZtFl1.setValue(Boolean.TRUE);
                }
                C279790Ar8 c279790Ar82 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).q;
                if (c279790Ar82 != null && (interfaceC1162204ZtEl12 = c279790Ar82.el1()) != null) {
                    interfaceC1162204ZtEl12.setValue(Boolean.FALSE);
                }
                ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).LJJI();
            } else {
                C279790Ar8 c279790Ar83 = ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).q;
                if (c279790Ar83 != null && (interfaceC1162204ZtEl1 = c279790Ar83.el1()) != null) {
                    interfaceC1162204ZtEl1.setValue(Boolean.TRUE);
                }
            }
        } else {
            ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).LJJI();
        }
        ((DouyinXTabListProvider) aObjectS146S0100000_6.l0).i = false;
    }

    public static final void onChanged$12(AObjectS146S0100000_6 aObjectS146S0100000_6, Object obj) {
        List<Long> arrayList;
        List<Long> arrayList2;
        boolean zBooleanValue;
        boolean zIsHighQuality;
        IOrderSingMVInfo iOrderSingMVInfo;
        IOrderSingMVInfo iOrderSingMVInfo2;
        IMVBaseInfo mvBaseInfo;
        String vid;
        IOrderSingMVInfo mvInfo;
        IMVBaseInfo mvBaseInfo2;
        Map<Integer, Long> map;
        String idString;
        int value;
        int microPhoneNum;
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl12;
        Object next;
        String idString2;
        IBaseUser orderUser;
        InterfaceC1162304Zu interfaceC1162304Zu;
        IOrderSingInfoV2 iOrderSingInfoV2 = (IOrderSingInfoV2) obj;
        if (iOrderSingInfoV2 != null) {
            InteractiveSongWidget interactiveSongWidget = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
            List<Long> giftIds = iOrderSingInfoV2.getGiftIds();
            if (giftIds == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) giftIds)) == null) {
                arrayList = new ArrayList<>();
            }
            interactiveSongWidget.vh(arrayList);
            InteractiveSongWidget interactiveSongWidget2 = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
            List<Long> auditionGiftIds = iOrderSingInfoV2.getAuditionGiftIds();
            if (auditionGiftIds == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) auditionGiftIds)) == null) {
                arrayList2 = new ArrayList<>();
            }
            interactiveSongWidget2.wh(arrayList2);
            InteractiveSongWidget interactiveSongWidget3 = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
            Boolean showGiftInfo = iOrderSingInfoV2.getShowGiftInfo();
            if (showGiftInfo != null) {
                zBooleanValue = showGiftInfo.booleanValue();
            } else {
                zBooleanValue = false;
            }
            interactiveSongWidget3.l = zBooleanValue;
            C0CID c0cid = InteractiveSongContext.x;
            c0cid.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ.n.LIZ(interactiveSongContextLIZIZ, InteractiveSongContext.y[11])) != null) {
                interfaceC1162304Zu.setValue(Boolean.valueOf(zBooleanValue));
            }
            ((InteractiveSongWidget) aObjectS146S0100000_6.l0).uh(iOrderSingInfoV2.getAutoEnlarge());
            ((InteractiveSongWidget) aObjectS146S0100000_6.l0).Bh();
            ((InteractiveSongWidget) aObjectS146S0100000_6.l0).g = iOrderSingInfoV2.getAiLyricsSwitchOn();
            SpeechRecognizerProxy speechRecognizerProxy = ((InteractiveSongWidget) aObjectS146S0100000_6.l0).x;
            if (speechRecognizerProxy != null) {
                boolean aiLyricsSwitchOn = iOrderSingInfoV2.getAiLyricsSwitchOn();
                if (!C633800Oml.LIZ.booleanValue()) {
                    speechRecognizerProxy.LJ = false;
                } else {
                    speechRecognizerProxy.LJ = aiLyricsSwitchOn;
                }
            }
            SpeechRecognizerProxy speechRecognizerProxy2 = ((InteractiveSongWidget) aObjectS146S0100000_6.l0).x;
            if (speechRecognizerProxy2 != null) {
                speechRecognizerProxy2.LJII();
            }
            String userId = null;
            String str = "";
            if (Lists.notEmpty(iOrderSingInfoV2.getUserMicrophoneList())) {
                InteractiveSongWidget interactiveSongWidget4 = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
                interactiveSongWidget4.Ah(new ALambdaS531S0200000_6(interactiveSongWidget4, iOrderSingInfoV2, 2), true);
                InteractiveSongWidget interactiveSongWidget5 = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
                List<IUserMicrophoneItem> userMicrophoneList = iOrderSingInfoV2.getUserMicrophoneList();
                interactiveSongWidget5.getClass();
                if (userMicrophoneList != null && !userMicrophoneList.isEmpty()) {
                    c0cid.getClass();
                    InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
                    if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtHl12 = interactiveSongContextLIZIZ2.hl1()) != null) {
                        Iterator<T> it = userMicrophoneList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((IUserMicrophoneItem) next).isSinging()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        IUserMicrophoneItem iUserMicrophoneItem = (IUserMicrophoneItem) next;
                        if (iUserMicrophoneItem == null || (orderUser = iUserMicrophoneItem.getOrderUser()) == null || (idString2 = orderUser.getIdString()) == null) {
                            idString2 = "";
                        }
                        interfaceC1162204ZtHl12.setValue(idString2);
                    }
                    for (IUserMicrophoneItem iUserMicrophoneItem2 : userMicrophoneList) {
                        IBaseUser orderUser2 = iUserMicrophoneItem2.getOrderUser();
                        if (orderUser2 == null || (idString = orderUser2.getIdString()) == null) {
                            idString = "";
                        }
                        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(idString)) {
                            if (iUserMicrophoneItem2.isSinging()) {
                                value = RequestSongSingState.STATE_SINGING.getValue();
                            } else {
                                value = RequestSongSingState.STATE_NOSING.getValue();
                            }
                            if (iUserMicrophoneItem2.isSinging()) {
                                InteractiveSongContext.x.getClass();
                                InteractiveSongContext interactiveSongContextLIZIZ3 = C0CID.LIZIZ();
                                if (interactiveSongContextLIZIZ3 != null && (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ3.hl1()) != null) {
                                    interfaceC1162204ZtHl1.setValue(idString);
                                }
                            }
                            InteractiveSongContext.x.getClass();
                            InteractiveSongContext interactiveSongContextLIZIZ4 = C0CID.LIZIZ();
                            if (interactiveSongContextLIZIZ4 != null && (concurrentHashMap = interactiveSongContextLIZIZ4.q) != null) {
                                concurrentHashMap.put(idString, Integer.valueOf(value));
                            }
                            if (iUserMicrophoneItem2.isSinging()) {
                                IMicrophoneItem iMicrophoneItemLIZIZ = C302670Bmw.LIZIZ(iUserMicrophoneItem2.getMicrophoneList());
                                if (iMicrophoneItemLIZIZ != null) {
                                    microPhoneNum = iMicrophoneItemLIZIZ.getMicroPhoneNum();
                                } else {
                                    microPhoneNum = 0;
                                }
                                interactiveSongWidget5.Ch(new C0CIO(idString, microPhoneNum, Integer.valueOf(OrderSingItemAction.ORDER_SING_START_ITEM.getValue()), null, null, 24));
                            }
                        }
                    }
                } else {
                    ALogger.d("InteractiveSongWidget", "updateMicSeatState ;; userMicrophoneList is null");
                }
            } else {
                InteractiveSongWidget interactiveSongWidget6 = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
                interactiveSongWidget6.Ah(new ALambdaS837S0100000_6(interactiveSongWidget6, 81), false);
            }
            InteractiveSongWidget interactiveSongWidget7 = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
            if (!interactiveSongWidget7.a) {
                interactiveSongWidget7.a = true;
                if (!interactiveSongWidget7.isAnchor()) {
                    C309290Bxc.LJIIIIZZ(((InteractiveSongWidget) aObjectS146S0100000_6.l0).g);
                } else if (C302670Bmw.LIZJ()) {
                    TalkRoomLogUtils.LJIIZILJ.put(19, Long.valueOf(System.currentTimeMillis()));
                } else {
                    C310290BzE c310290BzELIZ = C309290Bxc.LIZ();
                    if (c310290BzELIZ != null && (map = c310290BzELIZ.LJFF) != null) {
                        map.put(19, Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }
            ((InteractiveSongWidget) aObjectS146S0100000_6.l0).Jg();
            if (((InteractiveSongWidget) aObjectS146S0100000_6.l0).isAnchor() && (mvInfo = iOrderSingInfoV2.getMvInfo()) != null && mvInfo.getMvType() == 2) {
                ((InteractiveSongWidget) aObjectS146S0100000_6.l0).getClass();
                IOrderSingMVInfo mvInfo2 = iOrderSingInfoV2.getMvInfo();
                if (mvInfo2 != null && (mvBaseInfo2 = mvInfo2.getMvBaseInfo()) != null && mvBaseInfo2.getVid() != null) {
                    ((InteractiveSongWidget) aObjectS146S0100000_6.l0).getClass();
                }
            }
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ5 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ5 != null) {
                interactiveSongContextLIZIZ5.f5884t = iOrderSingInfoV2.getCurSingItemId();
            }
            C0CIG c0cig = ((InteractiveSongWidget) aObjectS146S0100000_6.l0).b;
            if (c0cig != null) {
                IOrderSingMVInfo mvInfo3 = iOrderSingInfoV2.getMvInfo();
                if (mvInfo3 != null) {
                    userId = mvInfo3.getUserId();
                }
                c0cig.d = String.valueOf(userId);
            }
            InteractiveSongMvManager interactiveSongMvManager = ((InteractiveSongWidget) aObjectS146S0100000_6.l0).v;
            if (interactiveSongMvManager != null) {
                IOrderSingMVInfo mvInfo4 = iOrderSingInfoV2.getMvInfo();
                boolean zIsAnchor = ((InteractiveSongWidget) aObjectS146S0100000_6.l0).isAnchor();
                InteractiveSongWidget interactiveSongWidget8 = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
                interactiveSongMvManager.LJIIIZ(mvInfo4, zIsAnchor, false, interactiveSongWidget8.z, new ALambdaS837S0100000_6(interactiveSongWidget8, 82));
            }
            if (iOrderSingInfoV2.getMvInfo() != null && !((InteractiveSongWidget) aObjectS146S0100000_6.l0).isAnchor()) {
                InteractiveSongWidget interactiveSongWidget9 = (InteractiveSongWidget) aObjectS146S0100000_6.l0;
                if (interactiveSongWidget9.w) {
                    InteractiveSongMvManager interactiveSongMvManager2 = interactiveSongWidget9.v;
                    if (interactiveSongMvManager2 != null && (iOrderSingMVInfo2 = interactiveSongMvManager2.LJIIIIZZ) != null && (mvBaseInfo = iOrderSingMVInfo2.getMvBaseInfo()) != null && (vid = mvBaseInfo.getVid()) != null) {
                        str = vid;
                    }
                    InteractiveSongMvManager interactiveSongMvManager3 = ((InteractiveSongWidget) aObjectS146S0100000_6.l0).v;
                    if (interactiveSongMvManager3 != null && (iOrderSingMVInfo = interactiveSongMvManager3.LJIIIIZZ) != null) {
                        zIsHighQuality = iOrderSingMVInfo.isHighQuality();
                    } else {
                        zIsHighQuality = false;
                    }
                    C309290Bxc.LIZJ(str, zIsHighQuality);
                    ((InteractiveSongWidget) aObjectS146S0100000_6.l0).w = false;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$6(Y.AObjectS146S0100000_6 r10, java.lang.Object r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS146S0100000_6.onChanged$6(Y.AObjectS146S0100000_6, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0164 A[Catch: JSONException -> 0x022d, TRY_ENTER, TryCatch #0 {JSONException -> 0x022d, blocks: (B:68:0x0157, B:71:0x0164, B:73:0x016a, B:75:0x0176, B:76:0x017c, B:78:0x0184, B:80:0x018c, B:81:0x0191, B:83:0x01a1, B:85:0x01be, B:87:0x01c4, B:89:0x01ce, B:90:0x01d1, B:92:0x01d5, B:94:0x01db, B:95:0x01e8, B:97:0x01f4, B:99:0x0200, B:101:0x020c, B:103:0x0210, B:105:0x0216), top: B:122:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0184 A[Catch: JSONException -> 0x022d, TryCatch #0 {JSONException -> 0x022d, blocks: (B:68:0x0157, B:71:0x0164, B:73:0x016a, B:75:0x0176, B:76:0x017c, B:78:0x0184, B:80:0x018c, B:81:0x0191, B:83:0x01a1, B:85:0x01be, B:87:0x01c4, B:89:0x01ce, B:90:0x01d1, B:92:0x01d5, B:94:0x01db, B:95:0x01e8, B:97:0x01f4, B:99:0x0200, B:101:0x020c, B:103:0x0210, B:105:0x0216), top: B:122:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a1 A[Catch: JSONException -> 0x022d, TryCatch #0 {JSONException -> 0x022d, blocks: (B:68:0x0157, B:71:0x0164, B:73:0x016a, B:75:0x0176, B:76:0x017c, B:78:0x0184, B:80:0x018c, B:81:0x0191, B:83:0x01a1, B:85:0x01be, B:87:0x01c4, B:89:0x01ce, B:90:0x01d1, B:92:0x01d5, B:94:0x01db, B:95:0x01e8, B:97:0x01f4, B:99:0x0200, B:101:0x020c, B:103:0x0210, B:105:0x0216), top: B:122:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e8 A[Catch: JSONException -> 0x022d, TryCatch #0 {JSONException -> 0x022d, blocks: (B:68:0x0157, B:71:0x0164, B:73:0x016a, B:75:0x0176, B:76:0x017c, B:78:0x0184, B:80:0x018c, B:81:0x0191, B:83:0x01a1, B:85:0x01be, B:87:0x01c4, B:89:0x01ce, B:90:0x01d1, B:92:0x01d5, B:94:0x01db, B:95:0x01e8, B:97:0x01f4, B:99:0x0200, B:101:0x020c, B:103:0x0210, B:105:0x0216), top: B:122:0x0157 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$77(Y.AObjectS146S0100000_6 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS146S0100000_6.onChanged$77(Y.AObjectS146S0100000_6, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0495  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$16(Y.AObjectS146S0100000_6 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS146S0100000_6.onChanged$16(Y.AObjectS146S0100000_6, java.lang.Object):void");
    }
}
