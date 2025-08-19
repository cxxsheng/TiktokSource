package com.bytedance.android.livesdk.chatroom.broadcast.interact;

import X.AbstractC1554105w0;
import X.AbstractC15790060b;
import X.AbstractC15869063c;
import X.AnonymousClass0610;
import X.AnonymousClass0611;
import X.AnonymousClass0624;
import X.AnonymousClass0630;
import X.AnonymousClass0632;
import X.AnonymousClass0639;
import X.C04L5;
import X.C04OR;
import X.C04YF;
import X.C04YG;
import X.C05GZ;
import X.C060N;
import X.C060O;
import X.C060X;
import X.C061H;
import X.C061L;
import X.C061O;
import X.C061U;
import X.C062A;
import X.C062K;
import X.C062L;
import X.C062R;
import X.C062U;
import X.C062V;
import X.C062W;
import X.C063H;
import X.C063K;
import X.C066C;
import X.C066Q;
import X.C068T;
import X.C068X;
import X.C069B;
import X.C06AS;
import X.C06PW;
import X.C079L;
import X.C07O9;
import X.C07Y3;
import X.C0AZE;
import X.C0C5J;
import X.C0C5X;
import X.C0C6V;
import X.C0CB7;
import X.C0WAJ;
import X.C1415705Zg;
import X.C1431860nFt;
import X.C1461740o25;
import X.C1479200oUF;
import X.C1481430oXq;
import X.C1483620obN;
import X.C1486070ofK;
import X.C1528505rs;
import X.C1537505tK;
import X.C1544105uO;
import X.C1549405vF;
import X.C1551605vb;
import X.C1552705vm;
import X.C1553605vv;
import X.C1554005vz;
import X.C1555905wI;
import X.C1564005xb;
import X.C1566205xx;
import X.C1567305y8;
import X.C1567405y9;
import X.C1571005yj;
import X.C1576205zZ;
import X.C15791060c;
import X.C15821061g;
import X.C15831061q;
import X.C15841062a;
import X.C15842062b;
import X.C15843062c;
import X.C15850062j;
import X.C15860062t;
import X.C15861062u;
import X.C15863062w;
import X.C15864062x;
import X.C15865062y;
import X.C15868063b;
import X.C15873063g;
import X.C15874063h;
import X.C15877063k;
import X.C15913064u;
import X.C1593530rSe;
import X.C15938065t;
import X.C15976067f;
import X.C15986067p;
import X.C15987067q;
import X.C15988067r;
import X.C16000068d;
import X.C1611380rvR;
import X.C1621630sBy;
import X.C1624706Hq;
import X.C1626690sK8;
import X.C1630906Ka;
import X.C1634230sWI;
import X.C1638706Na;
import X.C1641106Ny;
import X.C1644006Pb;
import X.C1713006gX;
import X.C1773106qE;
import X.C1774606qT;
import X.C1797806uD;
import X.C1808606vx;
import X.C18495076c;
import X.C1952607e5;
import X.C20993716yq;
import X.C2359291HGy;
import X.C270020AbN;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C277990AoE;
import X.C289910BHu;
import X.C639420Ovp;
import X.C668970Q5s;
import X.C672110QHu;
import X.C935140aKj;
import X.C937190aO2;
import X.C944660aa5;
import X.InterfaceC1419010mvA;
import X.InterfaceC1439640nSR;
import X.InterfaceC1439650nSS;
import X.InterfaceC1448780nhB;
import X.InterfaceC1525205rL;
import X.InterfaceC1526005rT;
import X.InterfaceC1546405ul;
import X.InterfaceC1549605vH;
import X.InterfaceC1561705xE;
import X.InterfaceC1574005zD;
import X.InterfaceC15845062e;
import X.InterfaceC15853062m;
import X.InterfaceC15858062r;
import X.InterfaceC15859062s;
import X.InterfaceC1588630rKk;
import X.InterfaceC15989067s;
import X.InterfaceC1702506eq;
import X.InterfaceC1939807c1;
import X.InterfaceC1950507dk;
import X.InterfaceC20865516eA;
import X.InterfaceC2350821GtR;
import X.InterfaceC316240CLb;
import X.InterfaceC637670Ot0;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import X.RunnableC15804060p;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS5S0300000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS102S0000000_3;
import Y.AObjectS13S0000000_3;
import Y.AObjectS183S0200000_3;
import Y.AObjectS296S0100000_3;
import Y.AObjectS486S0100000_3;
import Y.AObserverS237S0100000_3;
import Y.ARunnableS145S0000000_3;
import Y.ARunnableS145S0200000_3;
import Y.ARunnableS342S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.app.Dialog;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.AnchorInteractionData;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveLinkWidget;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.setting.LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.gesture.EffectGestureDetectorV2;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.radio.api.IRadioService;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomAnchorWidget;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.platform.depend.Properties;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.LimitTimeShieldController;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.LinkWidgetDelegate;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.RoomCreateStatusHelper;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.VideoTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.room.business.interact.IRoomEnterDegradeHelper;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.StartZoomGuideDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveCommerceTipsWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.PopularCardIconModel;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.bytedance.android.livesdk.chatroom.widget.degrade.LiveAnchorPerformanceStrategyTask;
import com.bytedance.android.livesdk.chatroom.widget.unionlive.anchor.AnchorUnionLiveDataContext;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_ADJUST_FULL_DISPLAY;
import com.bytedance.android.livesdk.config.LIVE_FANS_GROUP_GUIDE_SHARE;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.AnchorPublicScreenSettingDialog;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationManager;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.room.util.ConvertorKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.android.livesdkapi.message.TextPieceTextImage;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.utils.TEBundle;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class AnchorPortraitInteractionFragment extends AbsInteractionFragment implements InterfaceC1439650nSS, InterfaceC1439640nSR, InterfaceC15859062s {
    public View decorationView;
    public C1553605vv gameAnchorInteractionDelegate;
    public AnimationSet l2RAnimationSet;
    public C061O mAnchorFlingCallback;
    public TextView mAnchorHintTextView;
    public C1638706Na mBroadcastLongPressTip;
    public C1638706Na mBroadcastShortVideoTip;
    public FrameLayout mCleanScreenContainer;
    public ViewGroup mContainer;
    public CountDownView mCountDownView;
    public InterfaceC15845062e mEffectGestureDetector;
    public View mFaceDetectHintView;
    public View mFilterLayout;
    public TextView mFilterText;
    public C079L mFullVideoButtonWidget;
    public LiveWidget mHiBoardWidget;
    public C15860062t mIllegalUpdateTitleCoverPresenter;
    public FrameLayout mInteractPlayContainer;
    public View mKtvContainer;
    public ViewTreeObserver.OnGlobalLayoutListener mLayoutListener;
    public LimitTimeShieldController mLimitTimeShieldController;
    public C061L mLinkMultiControlWidget;
    public C15868063b mLiveStartZoomWidget;
    public AbstractC15869063c mMediaLinkControlWidget;
    public int mMsgContainerOriginHeight;
    public C060X mPkInteractControlWidget;
    public View mRootView;
    public AbstractC15790060b mScreenLinkControlWidget;
    public boolean mSendLiveStartActionOnNextResume;
    public C15865062y mStatusPanelGestureDetector;
    public C15864062x mStatusPanelGestureDetectorV2;
    public InterfaceC316240CLb mVideoClientFactory;
    public AnimationSet r2LAnimationSet;
    public Disposable roomBizDisposable;
    public final LinkWidgetDelegate mLinkWidgetDelegate = new LinkWidgetDelegate();
    public int mNavigationBarHeight = 0;
    public boolean mKtvLyricsShow = false;
    public Runnable anchorBizPanelLazyLoadTask = null;
    public Runnable anchorStatusPanelLazyLoadTask = null;
    public int currentStartPushState = 0;
    public C270020AbN backupSeiAnchorManager = null;
    public RoomCreateStatusHelper mRoomCreateStatus = null;
    public View.OnTouchListener rootViewTouchListener = new ATListenerS614S0100000_3((Object) this, 3);
    public ArrayList<byte[]> list = new ArrayList<>();
    public boolean isLongPressTipShowing = false;
    public List<Integer> hideList = Arrays.asList(Integer.valueOf(R.id.irx), Integer.valueOf(R.id.l34), Integer.valueOf(R.id.jfr));
    public InterfaceC1546405ul gameDelegateCallback = new InterfaceC1546405ul() { // from class: X.062n
    };

    public static void com_bytedance_android_livesdk_chatroom_broadcast_interact_AnchorPortraitInteractionFragment_203363610_com_bytedance_android_live_pushstream_ILiveStream_stop(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200003, interfaceC639450Ovs)) {
            interfaceC639450Ovs.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200003, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(203363610);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200003, "com/bytedance/android/live/pushstream/ILiveStream", "stop", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.stop();
    }

    public static /* synthetic */ void lambda$holdCommonWidgetStyle$19() {
    }

    public static /* synthetic */ TextPieceTextImage lambda$semisugar$$init$$0() {
        return new TextPieceTextImage();
    }

    private void liveOptimizeStyleAdapterForDyOuter(View view) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void adjustMatchRoomForPad(PadOrientation padOrientation) {
    }

    public void changeViewsRelatedToTrial(View view) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public View getOrientationSwitch() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/broadcast/interact/AnchorPortraitInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnchorPortraitInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isAnchorPortrait() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isLandscapeStyle() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public boolean isPortraitView() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isRightTopBannerVisible(boolean z) {
        return z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public boolean isScreenPortrait() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isShowBanUserTip(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onUpdateTitleOrCover(C1481430oXq c1481430oXq) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRevenueWidgets$8() {
        loadKtvControlWidget();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    static {
        C1549405vF.LIZ = new InterfaceC1549605vH() { // from class: X.062Y
            @Override // X.InterfaceC1549605vH
            public final TextPieceTextImage LIZ() {
                return AnchorPortraitInteractionFragment.lambda$semisugar$$init$$0();
            }
        };
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP1Task() {
        ALogger.i("COMPONENTX_AFTER", "afterP1Task AnchorPortraitInteractionFragment");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP2Task() {
        ALogger.i("COMPONENTX_AFTER", "afterP2Task AnchorPortraitInteractionFragment");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
        super.onStop();
    }

    private boolean checkContinueLiveRoomLinkMic() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        return arguments.getBoolean("data_live_has_continue_room_data", false);
    }

    private boolean isMobileGameLive() {
        if (getLiveMode() == LiveMode.SCREEN_RECORD) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRevenueWidgets$10() {
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).loadAnchorLinkContextWidget(this.mWidgetManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRevenueWidgets$11() {
        this.mWidgetManager.load(R.id.l29, this.mLinkMultiControlWidget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRevenueWidgets$12() {
        this.mLinkWidgetDelegate.LIZJ(this.mWidgetManager, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRevenueWidgets$9() {
        loadDynamicWidget(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$onEvent$23() {
        return Boolean.valueOf(C07Y3.LIZJ(this.dataContext));
    }

    private void observePlatformHeight() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cast_game_panel_height_change", new AObserverS237S0100000_3(this, 2));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP0Task() {
        ALogger.i("COMPONENTX_AFTER", "afterP0Task AnchorPortraitInteractionFragment");
        doOnP0Loaded();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void delayDispatchLiveMessageForAnchorComponentStrategy() {
        if (LiveComponentStrategySwitch.enableAnchorStrategy()) {
            C1611380rvR.LJIIJJI(C1461740o25.LJ(this.dataCenter));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void dispatchMessageForUser() {
        if (!LiveComponentStrategySwitch.enableAnchorStrategy()) {
            super.dispatchMessageForUser();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void endOtherLoad() {
        ALogger.i("COMPONENTX_END", "endOtherLoad AnchorPortraitInteractionFragment");
        afterPOtherTask();
        super.endOtherLoad();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void endP1Load() {
        ALogger.i("COMPONENTX_END", "endP1Load AnchorPortraitInteractionFragment");
        afterP1Task();
        super.endP1Load();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void endP2Load() {
        ALogger.i("COMPONENTX_END", "endP2Load AnchorPortraitInteractionFragment");
        afterP2Task();
        super.endP2Load();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void hideInteractionView() {
        super.hideInteractionView();
        MainThreadPostUtils.LIZLLL(this.anchorBizPanelLazyLoadTask);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isEnableTextMessageWidgetSlide() {
        return !DataCenterExtensionsKt.isBroadcastMedia(this.dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isNeedStatusBarAdapt() {
        return DigHoleScreenUtil.LIZIZ(getContext(), true, true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadRadioStateCallback() {
        if (!LiveComponentStrategySwitch.enableAnchorStrategy()) {
            super.loadRadioStateCallback();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean needShowRecordButton() {
        if (this.mLiveStream != null || C1952607e5.LJFF(this.mRoom, true)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        removeOnTouchEventListener(this.rootViewTouchListener);
        super.onDestroyView();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_INTERACTION_PAUSE);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void onSurfaceRenderReady() {
        if (!isViewValid()) {
            return;
        }
        initTips();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean shouldShowGiftAndGiftTrayWidget() {
        Room room = this.mRoom;
        if (room != null && !room.isMediaRoom()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void stopInteractionLoad() {
        super.stopInteractionLoad();
        MainThreadPostUtils.LIZLLL(this.anchorBizPanelLazyLoadTask);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void stopLive() {
        super.stopLive();
        LimitTimeShieldController limitTimeShieldController = this.mLimitTimeShieldController;
        if (limitTimeShieldController != null) {
            limitTimeShieldController.LIZ();
        }
    }

    private void adaptStatusBar() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
    }

    private boolean enableActivityBanner() {
        RoomAuthStatus roomAuthStatus;
        Room room = this.mRoom;
        if (room != null && (roomAuthStatus = room.mRoomAuthStatus) != null && roomAuthStatus.enableBanner()) {
            return true;
        }
        return false;
    }

    private void initTips() {
        if (DataCenterExtensionsKt.isBroadcastMedia(this.dataCenter)) {
            return;
        }
        this.mFilterLayout.setVisibility(8);
        TTExecutors.getNormalExecutor().submit(new ARunnableS342S0100000_3(this, 8));
    }

    private void initUnionLive() {
        if (this.dataContext != null) {
            AnchorUnionLiveDataContext anchorUnionLiveDataContext = new AnchorUnionLiveDataContext();
            anchorUnionLiveDataContext.cl1(this.dataCenter);
            this.dataContext.Yn1().LIZLLL(anchorUnionLiveDataContext);
        }
    }

    private boolean isStartBroadcastAfterP0Load() {
        if (C062V.LIZ.getValue().booleanValue()) {
            return false;
        }
        return LiveComponentStrategySwitch.enableAnchorStrategy();
    }

    private boolean needShowInviteDialog() {
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter instanceof C274770Aj2) {
            return ((C274770Aj2) filter).LJII;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public GameAbsInteractionDelegate createGameInteractionDelegate() {
        C1553605vv c1553605vv = this.gameAnchorInteractionDelegate;
        if (c1553605vv != null) {
            c1553605vv.LIZJ();
        }
        C1553605vv c1553605vv2 = new C1553605vv(this.dataContext, this.dataCenter, this.gameDelegateCallback);
        this.gameAnchorInteractionDelegate = c1553605vv2;
        return c1553605vv2;
    }

    public void doOnP0Loaded() {
        this.mPortrait2ndDelegate = (ViewLayerDelegate) this.mComponentManager.kj(C15821061g.LIZJ, LayerIndex.INDEX_2);
        initRevenueWidgets();
        AnchorMainPostOptUtils.postAfterP0WidgetLoad("showCountDownView", this.dataCenter, this, new ARunnableS342S0100000_3(this, 10));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public RoomState fetchRoomState() {
        RoomState roomStateFetchRoomState = super.fetchRoomState();
        roomStateFetchRoomState.LJIIL.putBoolean("boolean_commerce_replay_switch_checked", LivePluginProperties.LIVE_COMMERCE_REPLAY_SWITCH_ENABLE.LIZ().booleanValue());
        return roomStateFetchRoomState;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public LayerConfig getLayerConfig() {
        LayerConfig layerConfig = super.getLayerConfig();
        if (DataCenterExtensionsKt.isBroadcastMedia(this.dataCenter)) {
            C15913064u c15913064u = new C15913064u();
            layerConfig.getClass();
            layerConfig.LJ = c15913064u;
        }
        return layerConfig;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void hideFloatFragment() {
        super.hideFloatFragment();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode())).LIZIZ(new C1528505rs() { // from class: X.062o
            });
        }
    }

    public boolean isDylite() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS102S0000000_3(0))).booleanValue();
    }

    private void adaptBottomToolBar() {
        if (LIVE_ENABLE_ADJUST_FULL_DISPLAY.INSTANCE.getValue().booleanValue()) {
            this.mNavigationBarHeight = ScreenUtils.getRealNavigationBarHeight(getContext());
            if (this.mLayoutListener == null) {
                this.mLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.062i
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        this.a.lambda$adaptBottomToolBar$2();
                    }
                };
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.mRootView.getViewTreeObserver(), this.mLayoutListener);
        }
    }

    private void checkAndObserverRoomContinueLinkMic() {
        DataCenter dataCenter;
        boolean zCheckContinueLiveRoomLinkMic = checkContinueLiveRoomLinkMic();
        if (zCheckContinueLiveRoomLinkMic && (dataCenter = this.dataCenter) != null) {
            dataCenter.observe("cmd_anchor_broadcast_start", new AObserverS237S0100000_3(this, 1));
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter instanceof C274770Aj2) {
            ((C274770Aj2) filter).LJIL = zCheckContinueLiveRoomLinkMic;
        }
    }

    private void clearKtvContainerMargins() {
        View view = this.mKtvContainer;
        if (view == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.addRule(3, 0);
        layoutParams.setMargins(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mKtvContainer, layoutParams);
        resetKtvContainerPosition();
        this.mKtvContainer.bringToFront();
    }

    private void hideBroadcastLongPressTip() {
        C1638706Na c1638706Na;
        this.isLongPressTipShowing = false;
        if (isViewValid() && (c1638706Na = this.mBroadcastLongPressTip) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mContainer, c1638706Na);
            C1774606qT.LIZIZ().LIZLLL();
            this.mBroadcastLongPressTip.LIZIZ();
            this.mBroadcastLongPressTip = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$initRevenueWidgets$7() {
        if (isAudioLiveMode()) {
            reportInteractionData(new C066C() { // from class: X.062q
            });
            InterfaceC1574005zD interfaceC1574005zDCreateRadioWidget = ((IRadioService) ServiceManager.getService(IRadioService.class)).createRadioWidget();
            this.mRadioWidget = interfaceC1574005zDCreateRadioWidget;
            this.mWidgetManager.load(R.id.vce, (Widget) interfaceC1574005zDCreateRadioWidget);
        }
        addRadioStateCallback(this.mRadioWidget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTips$27() {
        boolean z;
        if (getLiveMode().isUsingCamera && !C1797806uD.LIZ() && !((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLJLLIL().LIZIZ(Properties.HAS_SHOW_FILTER_GUIDE)) {
            z = true;
        } else {
            z = false;
        }
        if (getActivity() != null && z) {
            TimonTransmit.android_app_Activity_runOnUiThread(getActivity(), new ARunnableS342S0100000_3(this, 9));
        }
    }

    private void resetKtvContainerPosition() {
        if (isAudioLiveMode()) {
            this.mKtvTargetY = C1621630sBy.LIZJ(316.0f);
        } else {
            this.mKtvTargetY = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c39);
        }
        this.mKtvContainer.setY(this.mKtvTargetY);
        ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLiveStartActionAfterBroadcast() {
        if (this.mIsResumed) {
            C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_SEND_START_EVENT);
            c944660aa5LIZIZ.LJIIIIZZ("immediately", "style");
            c944660aa5LIZIZ.LIZ().LIZ();
            postAction(3);
        } else {
            NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_DELAY_SEND_START_EVENT);
            this.mSendLiveStartActionOnNextResume = true;
        }
        InRoomBannerManager inRoomBannerManager = this.inRoomBannerManager;
        if (inRoomBannerManager != null) {
            InRoomBannerManager.LIZJ(inRoomBannerManager, this.mRoom.getId(), true);
        }
        this.mAnchorHintTextView.setVisibility(8);
    }

    private void unbindBackupSeiAnchorManager() {
        if (this.backupSeiAnchorManager != null) {
            int iHashCode = hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unbindBackupSeiAnchorManager: roomId = ");
            sb.append(this.mRoom.getRoomId());
            C069B.LIZ(iHashCode, "AbsInteractionFragment", StringBuilderCache.release(sb), true);
            this.backupSeiAnchorManager.LIZIZ();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public FrameLayout getAnchorStickerContainerView() {
        C1567305y8 c1567305y8;
        View view = null;
        if (this.mComponentManager == null || (c1567305y8 = this.mLiveLayerContext) == null) {
            return null;
        }
        Element<?> elementOj = this.mComponentManager.oj(C15821061g.LJ, c1567305y8.getElementList().getAnchorStickerContainer());
        if (!(elementOj instanceof C16000068d)) {
            return null;
        }
        C16000068d c16000068d = (C16000068d) elementOj;
        View view2 = c16000068d.f1196m;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view2 = null;
        }
        if (!(view2 instanceof FrameLayout)) {
            return null;
        }
        View view3 = c16000068d.f1196m;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        } else {
            view = view3;
        }
        return (FrameLayout) view;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        View view = this.mFilterLayout;
        if (view != null) {
            view.clearAnimation();
        }
        if (this.mLayoutListener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.mRootView.getViewTreeObserver(), this.mLayoutListener);
        }
        super.onDestroy();
        RoomCreateStatusHelper roomCreateStatusHelper = this.mRoomCreateStatus;
        if (roomCreateStatusHelper != null) {
            roomCreateStatusHelper.getClass();
            roomCreateStatusHelper.a = RoomCreateStatusHelper.RoomStatus.DESTROY_INTERACTION_FRAGMENT;
        }
        unbindBackupSeiAnchorManager();
        Disposable disposable = this.roomBizDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_INTERACTION_RESUME);
        c944660aa5LIZIZ.LJIIIIZZ(Boolean.valueOf(this.mSendLiveStartActionOnNextResume), "send_live_start_on_resume");
        c944660aa5LIZIZ.LIZ().LIZ();
        if (this.mSendLiveStartActionOnNextResume) {
            C944660aa5 c944660aa5LIZIZ2 = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_SEND_START_EVENT);
            c944660aa5LIZIZ2.LJIIIIZZ("delay", "style");
            c944660aa5LIZIZ2.LIZ().LIZ();
            postAction(3);
            this.mSendLiveStartActionOnNextResume = false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareCloseRoomInterceptor() {
        LinkRevControlWidget widget;
        if (getLiveMode() != LiveMode.MEDIA || !C1537505tK.LIZ.getValue().booleanValue()) {
            if (this.mLinkMultiControlWidget != null) {
                getCloseRoomInterceptorList().add(0, this.mLinkMultiControlWidget);
            }
            LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
            List<InterfaceC1525205rL> closeRoomInterceptorList = getCloseRoomInterceptorList();
            AnonymousClass0610 anonymousClass0610 = linkWidgetDelegate.LIZ;
            if (anonymousClass0610 != null && (widget = anonymousClass0610.getWidget()) != null && closeRoomInterceptorList != null) {
                closeRoomInterceptorList.add(0, widget);
            }
        }
        super.prepareCloseRoomInterceptor();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void registerRxBusEvent() {
        super.registerRxBusEvent();
        registerRxBus(LiveEvent.class, new AConsumerS91S0100000_3(this, 95));
        registerRxBus(C060O.class, new AConsumerS91S0100000_3(this, 96));
        registerRxBus(C15791060c.class, new AConsumerS91S0100000_3(this, 104));
        registerRxBus(C1415705Zg.class, new AConsumerS91S0100000_3(this, 105));
    }

    private int calcMessageHeight() {
        int i;
        View view = this.mRootView;
        if (view != null && this.mKtvContainer != null) {
            int height = view.getHeight();
            if (((Boolean) this.dataCenter.get("data_is_score_open", (String) Boolean.FALSE)).booleanValue()) {
                i = R.dimen.__res_0x7f070c51;
            } else {
                i = R.dimen.__res_0x7f070c50;
            }
            int iLJIIIIZZ = ((int) this.mKtvTargetY) + C1621630sBy.LJIIIIZZ(i);
            int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(this.mIsAnchor));
            int i2 = this.mMsgContainerOriginHeight;
            if (height < iLJIIIIZZ + i2 + iLJIIIIZZ2) {
                return Math.max((height - iLJIIIIZZ) - iLJIIIIZZ2, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070db0));
            }
            return i2;
        }
        return this.mMsgContainerOriginHeight;
    }

    private void hideAdaptedContainer() {
        if (this.mContainer != null) {
            for (Integer num : this.hideList) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mContainer, num.intValue()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mContainer, num.intValue()).setVisibility(8);
                }
            }
        }
        for (int i = 0; i < this.mLayerMasterView.getChildCount(); i++) {
            this.mLayerMasterView.getChildAt(i).setVisibility(8);
        }
        IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
        if (iGiftCoreService != null) {
            iGiftCoreService.setNeedShowGiftEffectSwitch(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$adaptBottomToolBar$2() {
        if (getContext() != null && this.dataCenter != null) {
            int realNavigationBarHeight = ScreenUtils.getRealNavigationBarHeight(getContext());
            int iIntValue = ((Integer) this.dataCenter.get("data_link_state", (String) 0)).intValue();
            if (realNavigationBarHeight != this.mNavigationBarHeight && iIntValue == 0) {
                this.mNavigationBarHeight = realNavigationBarHeight;
                C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode())).LIZIZ(new C15831061q());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRevenueWidgets$13() {
        if (getRoom().getStreamType() == LiveMode.SCREEN_RECORD && !C05GZ.LIZ.getValue().booleanValue()) {
            this.mWidgetManager.load(R.id.l3i, this.mScreenLinkControlWidget);
        }
        if (C1537505tK.LIZ.getValue().booleanValue()) {
            this.mWidgetManager.load(R.id.l1t, this.mMediaLinkControlWidget);
        }
        this.mWidgetManager.load(R.id.l2__res_0x7f0a5167, this.mPkInteractControlWidget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTips$26() {
        if (getView() == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4n4_res_0x7f0ac6df);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4n5_res_0x7f0ac6e0);
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLJLLIL().LIZJ(Properties.HAS_SHOW_FILTER_GUIDE);
        this.mFilterLayout.setVisibility(0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        this.mFilterText.setText(getString(R.string.__res_0x7f11af6c));
        this.mFilterLayout.setClickable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mFilterLayout, new ACListenerS5S0300000_3(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 3));
    }

    private void recoverZoom() {
        if ((getLiveMode() == LiveMode.VIDEO || getLiveMode() == LiveMode.MEDIA) && this.mLiveStream != null) {
            C062K c062k = (C062K) this.dataCenter.get("cmd_anchor_broadcast_start_zoom", (String) new C062K(1.0f));
            float f = c062k.LIZJ;
            if (f != 1.0f) {
                this.mLiveStream.startZoom(f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recoverZoom,value:");
                sb.append(c062k.LIZJ);
                ALogger.i("AbsInteractionFragment", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCountDownView() {
        if (!this.mLiveMode.isStreamingBackground) {
            if (!needShowInviteDialog()) {
                this.mCountDownView.setVisibility(0);
            }
            this.mCountDownView.setNeedAccessibility(true);
            LiveAccessibilityHelper.LJIILIIL(this.mCountDownView);
            this.mCountDownView.setCountDownListener(new C15850062j(this));
            this.mCountDownView.LIZLLL();
            if (getRoom() != null && getRoom().visibilityRange == 11) {
                String[] strArrLJJIIJZLJL = C1621630sBy.LJJIIJZLJL();
                if (strArrLJJIIJZLJL != null && strArrLJJIIJZLJL.length > 0) {
                    String str = strArrLJJIIJZLJL[new SecureRandom().nextInt(strArrLJJIIJZLJL.length)];
                    TextView textView = this.mAnchorHintTextView;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("小贴士：");
                    sb.append(str);
                    textView.setText(StringBuilderCache.release(sb));
                }
                this.mAnchorHintTextView.setVisibility(0);
            }
        }
    }

    private void showStartZoomGuid() {
        if (C068X.LJ()) {
            ALogger.i("AbsInteractionFragment", "is front camera");
            return;
        }
        C1774606qT.LIZIZ().getClass();
        if (!C1774606qT.LIZJ() && !((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).isPlayingGame()) {
            if (LivePluginProperties.BROADCAST_HAS_SHOW_START_ZOOM_GUIDE.LIZ().booleanValue()) {
                ALogger.i("AbsInteractionFragment", "has show zoom guid");
                return;
            } else {
                ((InterfaceC1419010mvA) Single.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3(this, 101));
                return;
            }
        }
        ALogger.i("AbsInteractionFragment", "cant show zoomguid,other dialog show");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public Map<InterfaceC15989067s, InterfaceC1939807c1> createHolderMap() {
        Map<InterfaceC15989067s, InterfaceC1939807c1> value;
        HashMap map = new HashMap(super.createHolderMap());
        C1641106Ny c1641106Ny = this.interactionContext;
        if (c1641106Ny != null && (value = c1641106Ny.bl1().getValue()) != null) {
            Iterator<Map.Entry<InterfaceC15989067s, InterfaceC1939807c1>> it = value.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<InterfaceC15989067s, InterfaceC1939807c1> next = it.next();
                InterfaceC15989067s key = next.getKey();
                if (key == C15987067q.LIZ) {
                    map.put(key, next.getValue());
                    break;
                }
            }
        }
        map.put(C15986067p.LIZ, new C1483620obN(this.dataCenter));
        map.put(C15988067r.LIZ, new C15938065t(this.dataCenter));
        return map;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public String getScheduleMessageContent() {
        String scheduledTimeWords;
        AnnouncementInfo announcementInfo;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
        if (iAnnouncementService != null && iAnnouncementService.enable()) {
            scheduledTimeWords = "";
            if (iAnnouncementService.announcementIsOpen(getActivity()) && (announcementInfo = iAnnouncementService.getAnnouncementInfo(getActivity(), null)) != null) {
                scheduledTimeWords = announcementInfo.scheduledTimeText;
            }
        } else {
            ScheduledSettingInfo scheduledSettingInfo = (ScheduledSettingInfo) this.dataCenter.get("data_live_scheduled_info", (String) null);
            if (scheduledSettingInfo == null || TextUtils.isEmpty(scheduledSettingInfo.getScheduledTimeWords()) || !scheduledSettingInfo.getMasterSwitch()) {
                return null;
            }
            scheduledTimeWords = scheduledSettingInfo.getScheduledTimeWords();
        }
        if (TextUtils.isEmpty(scheduledTimeWords)) {
            return null;
        }
        return C1621630sBy.LJJIIJ(R.string.__res_0x7f119746, scheduledTimeWords);
    }

    public void loadAnchorBizPanel() {
        if (C1624706Hq.LIZ.getValue().LIZIZ() && checkStageCanLoad()) {
            LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
            C0WAJ c0waj = C1566205xx.LIZ;
            if (c0waj.LIZIZ(IBroadcastService.class) != null && ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).fetchAnchorBizPanelService() != null) {
                layerDescriptorList.add(((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).fetchAnchorBizPanelService().getAnchorBizPanelDescriptor());
                MainThreadPostUtils.LIZLLL(this.anchorBizPanelLazyLoadTask);
                ARunnableS145S0200000_3 aRunnableS145S0200000_3 = new ARunnableS145S0200000_3(this, layerDescriptorList, 1);
                this.anchorBizPanelLazyLoadTask = aRunnableS145S0200000_3;
                MainThreadPostUtils.LIZJ(aRunnableS145S0200000_3, r4.LIZLLL());
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void loadLiveStreamData() {
        boolean z;
        ALogger.i("AbsInteractionFragment", "loadLiveStreamData-start");
        InterfaceC639450Ovs interfaceC639450Ovs = this.mLiveStream;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.getLiveCore() != null) {
            C1555905wI c1555905wI = C1641106Ny.f;
            DataCenter dataCenter = this.dataCenter;
            c1555905wI.getClass();
            if (C1555905wI.LIZ(dataCenter) != null) {
                C1641106Ny c1641106NyLIZ = C1555905wI.LIZ(this.dataCenter);
                boolean z2 = false;
                ((InterfaceC1702506eq) c1641106NyLIZ.b.LIZ(c1641106NyLIZ, C1641106Ny.g[0])).LIZLLL(this.mLiveStream.getLiveCore());
                this.dataContext.getLiveStream().LIZLLL(this.mLiveStream);
                C1564005xb c1564005xb = new C1564005xb();
                if ((C668970Q5s.LJJL().getType() & 2) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1564005xb.LIZIZ(z);
                if ((C668970Q5s.LJJL().getType() & 1) > 0) {
                    z2 = true;
                }
                c1564005xb.LIZJ(this.mLiveStream, z2);
                this.dataCenter.lambda$put$1("live_stream_info_sender_manager", c1564005xb.LIZ());
                ALogger.i("AbsInteractionFragment", "loadLiveStreamData-end");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void notifyEffectStart() {
        IShareGuideService iShareGuideService = (IShareGuideService) C1713006gX.LIZLLL().LIZIZ().LIZ(IShareGuideService.class);
        if (LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue() && this.mRoom.getOwner() != null && (getActivity() instanceof LifecycleOwner) && iShareGuideService != null) {
            iShareGuideService.notifyEffect(this.mRoom.getOwner().getIdStr(), this.mRoom.getId(), getActivity());
        }
    }

    public void reportInteractionData() {
        InterfaceC15853062m interfaceC15853062m;
        DataCenter dataCenter = this.dataCenter;
        C04YF c04yf = MiddlewareRoomContext.y8;
        c04yf.getClass();
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        if (middlewareRoomContextLIZ != null && middlewareRoomContextLIZ.cl1() != null && middlewareRoomContextLIZ.cl1().getValue() != null && (interfaceC15853062m = (InterfaceC15853062m) middlewareRoomContextLIZ.cl1().getValue().L41(InterfaceC15853062m.class)) != null) {
            interfaceC15853062m.LIZ(new AnchorInteractionData("", 5L, 20L, ""), C066Q.LIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void reportInteractionLoadDuration() {
        if (!C04OR.LIZ.getValue().LJIIIZ && getArguments() != null && !this.hasReportLoadDuration && getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME") > 0) {
            this.hasReportLoadDuration = true;
            long jCurrentTimeMillis = System.currentTimeMillis() - getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(jCurrentTimeMillis));
            map.put("room_type", LivePerformanceManager.convertRoomType(LiveMode.valueOf(getArguments().getInt("live.intent.extra.STREAM_TYPE", 0))));
            map.put("is_anchor", ProfileManager.VERSION);
            C2359291HGy.LIZLLL().sendLog("livesdk_interaction_load_duration", map, Room.class, C274780Aj3.class);
        }
    }

    public void showAdaptedContainer() {
        if (this.mContainer != null) {
            for (Integer num : this.hideList) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mContainer, num.intValue()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mContainer, num.intValue()).setVisibility(0);
                }
            }
        }
        for (int i = 0; i < this.mLayerMasterView.getChildCount(); i++) {
            this.mLayerMasterView.getChildAt(i).setVisibility(0);
        }
        IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
        if (iGiftCoreService != null) {
            iGiftCoreService.setNeedShowGiftEffectSwitch(true);
        }
    }

    private void loadZoom() {
        if ((getLiveMode() == LiveMode.VIDEO || getLiveMode() == LiveMode.MEDIA) && this.mLiveStream != null) {
            showStartZoomGuid();
            this.mScaleGestureDetector = new C15861062u(getContext(), this.mLiveStream, this.dataCenter);
            this.mLiveStartZoomWidget = new C15868063b();
            this.mWidgetManager.load(R.id.uk3, this.mLiveStartZoomWidget);
            if (C068T.LJIIIZ != 1.0f) {
                C062K c062k = (C062K) this.dataCenter.get("cmd_anchor_broadcast_start_zoom", (String) new C062K(1.0f));
                C068X.LJFF(c062k, C068T.LJIIIZ);
                this.mLiveStream.startZoom(c062k.LIZJ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadZoom,value:");
                sb.append(c062k.LIZJ);
                ALogger.i("AbsInteractionFragment", StringBuilderCache.release(sb));
                this.mLiveStartZoomWidget.UU0(c062k.LIZJ);
                this.dataCenter.lambda$put$1("cmd_anchor_broadcast_start_zoom", c062k);
                C068T.LJIIIZ = 1.0f;
            }
            this.dataCenter.observe("cmd_anchor_broadcast_start_zoom", new AObserverS237S0100000_3(this, 3));
            this.dataCenter.observe("cmd_anchor_broadcast_revese_camera", new AObserverS237S0100000_3(this, 4));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void continueAfterWidgetLoaded() {
        super.continueAfterWidgetLoaded();
        this.mEffectGestureDetector = new EffectGestureDetectorV2(getContext(), LiveEffectContextFactoryDelegate$Type.DEFAULT);
        this.mStatusPanelGestureDetector = new C15865062y();
        this.mStatusPanelGestureDetectorV2 = new C15864062x(this.dataCenter);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PluginProperty<Long> pluginProperty = LivePluginProperties.CURRENT_ROOM_START_TIME;
        long jLongValue = pluginProperty.LIZ().longValue();
        if (this.mRoom.getId() <= 0 || this.mRoom.getId() != LivePluginProperties.CURRENT_ROOM_ID.LIZ().longValue() || jLongValue <= 0 || jLongValue >= jElapsedRealtime) {
            PluginProperty<Long> pluginProperty2 = LivePluginProperties.CURRENT_ROOM_ID;
            Long lValueOf = Long.valueOf(this.mRoom.getId());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, lValueOf);
            C289910BHu.LJ(pluginProperty, Long.valueOf(jElapsedRealtime));
        }
        if (AnonymousClass0632.LIZ.getValue().getEnable()) {
            ((InterfaceC1419010mvA) Single.timer(3L, TimeUnit.SECONDS).observeOn(Schedulers.single()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3(this, 99));
        }
    }

    public void showBroadcastLongPressTip() {
        String str;
        C1774606qT.LIZIZ().getClass();
        if (C1774606qT.LIZJ() || ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).isPlayingGame() || C062A.LIZ("broadcast_has_used_long_press")) {
            return;
        }
        boolean zBooleanValue = ((Boolean) this.dataCenter.get("from_promote_live", (String) Boolean.FALSE)).booleanValue();
        if (zBooleanValue && C15842062b.LIZ.getValue().LIZJ() == 1) {
            return;
        }
        C1638706Na c1638706Na = new C1638706Na(getContext());
        this.mBroadcastLongPressTip = c1638706Na;
        c1638706Na.LIZJ("ttlive_broadcast_record_long_press_guide.json", "recordimages/");
        C1638706Na c1638706Na2 = this.mBroadcastLongPressTip;
        if (zBooleanValue) {
            str = "你正在参与全民任务\n长按屏幕可打开录屏";
        } else {
            str = "长按屏幕可以打开录屏";
        }
        c1638706Na2.setDestText(str);
        this.mBroadcastLongPressTip.setDestTextSize(24);
        this.mBroadcastLongPressTip.LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBroadcastLongPressTip, new ACListenerS41S0100000_3(this, 105));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.mBroadcastLongPressTip, new View.OnLongClickListener() { // from class: X.062h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.a.lambda$showBroadcastLongPressTip$17(view);
            }
        });
        if (this.mRootView instanceof ViewGroup) {
            this.isLongPressTipShowing = true;
            C062A.LIZLLL(C062A.LIZIZ() + 1);
            ((ViewGroup) this.mRootView).addView(this.mBroadcastLongPressTip);
            C1774606qT.LIZIZ().LIZ();
        }
        ((InterfaceC1419010mvA) Single.timer(15000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3(this, 97));
    }

    private void initRevenueWidgets() {
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        c1479200oUF.startRecord("init_revenue_widgets");
        clearKtvContainerMargins();
        AnchorMainPostOptUtils.post("mRadioWidget", new ARunnableS342S0100000_3(this, 11));
        AnchorMainPostOptUtils.post("loadKtvControlWidget", new ARunnableS342S0100000_3(this, 12));
        AnchorMainPostOptUtils.post("loadDynamicWidget", new ARunnableS342S0100000_3(this, 13));
        AnchorMainPostOptUtils.post("loadAnchorLinkContextWidget", new ARunnableS342S0100000_3(this, 3));
        boolean zCheckContinueLiveRoomLinkMic = checkContinueLiveRoomLinkMic();
        if (getLiveMode() == LiveMode.VIDEO || getLiveMode() == LiveMode.AUDIO || (getLiveMode() == LiveMode.SCREEN_RECORD && C05GZ.LIZ.getValue().booleanValue())) {
            if (getLiveMode() != LiveMode.SCREEN_RECORD) {
                this.mLinkMultiControlWidget = ((IInteractService) ServiceManager.getService(IInteractService.class)).createLinkMultiControlWidget(new C0C5X() { // from class: X.0662
                    @Override // X.C0C5X
                    public final View LJJIJIIJIL() {
                        InterfaceC1574005zD interfaceC1574005zD = this.LIZ.mRadioWidget;
                        if (interfaceC1574005zD != null) {
                            return interfaceC1574005zD.LJJIJIIJIL();
                        }
                        return null;
                    }

                    @Override // X.C0C5X
                    public final View LLILL() {
                        InterfaceC1574005zD interfaceC1574005zD = this.LIZ.mRadioWidget;
                        if (interfaceC1574005zD != null) {
                            return interfaceC1574005zD.LLILL();
                        }
                        return null;
                    }

                    @Override // X.C0C5X
                    public final BaseLiveBackground m() {
                        InterfaceC1574005zD interfaceC1574005zD = this.LIZ.mRadioWidget;
                        if (interfaceC1574005zD != null) {
                            return interfaceC1574005zD.fi();
                        }
                        return null;
                    }

                    @Override // X.C0C5X
                    public final void LLILLIZIL(Widget widget) {
                        this.LIZ.mWidgetManager.unload(widget);
                    }

                    @Override // X.C0C5X
                    public final Widget n(int i, String str) {
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 3) {
                                    if (i != 5) {
                                        if (i != 9) {
                                            return null;
                                        }
                                        ((IInteractService) ServiceManager.getService(IInteractService.class)).getProfileCardOutService().getClass();
                                        C293010BTs c293010BTs = new C293010BTs();
                                        this.LIZ.mWidgetManager.load(R.id.s0e, (Widget) c293010BTs, false);
                                        return c293010BTs;
                                    }
                                    this.LIZ.reportInteractionData();
                                    C0C3F videoTalkService = ((IInteractService) ServiceManager.getService(IInteractService.class)).getVideoTalkService();
                                    AnchorPortraitInteractionFragment anchorPortraitInteractionFragment = this.LIZ;
                                    MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidgetLJJ = videoTalkService.LJJ(anchorPortraitInteractionFragment.mVideoClientFactory, anchorPortraitInteractionFragment.mLiveStream);
                                    this.LIZ.mWidgetManager.load(R.id._4j1_res_0x7f0ac63c, (Widget) multiLinkVideoTalkRoomAnchorWidgetLJJ, false);
                                    return multiLinkVideoTalkRoomAnchorWidgetLJJ;
                                }
                                C0C3I audioTalkService = ((IInteractService) ServiceManager.getService(IInteractService.class)).getAudioTalkService();
                                FragmentManager childFragmentManager = this.LIZ.getChildFragmentManager();
                                AnchorPortraitInteractionFragment anchorPortraitInteractionFragment2 = this.LIZ;
                                C0C8F c0c8fA0 = audioTalkService.a0(childFragmentManager, anchorPortraitInteractionFragment2.mLiveStream, anchorPortraitInteractionFragment2.getRadioStateCallback());
                                this.LIZ.mWidgetManager.load(R.id.r_w_res_0x7f0a78ea, (Widget) c0c8fA0, false);
                                return c0c8fA0;
                            }
                            ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService().getClass();
                            InteractAudienceGuestWidget interactAudienceGuestWidget = new InteractAudienceGuestWidget();
                            this.LIZ.mWidgetManager.load(R.id.r_w_res_0x7f0a78ea, (Widget) interactAudienceGuestWidget, false);
                            return interactAudienceGuestWidget;
                        }
                        InterfaceC271210AdI interactAudienceService = ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService();
                        InterfaceC316240CLb interfaceC316240CLb = this.LIZ.mVideoClientFactory;
                        interactAudienceService.getClass();
                        InteractAudienceAnchorWidget interactAudienceAnchorWidget = new InteractAudienceAnchorWidget(interfaceC316240CLb, C0C58.LJIIL());
                        this.LIZ.mWidgetManager.load(R.id.r_w_res_0x7f0a78ea, (Widget) interactAudienceAnchorWidget, false);
                        return interactAudienceAnchorWidget;
                    }
                }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), Boolean.valueOf(zCheckContinueLiveRoomLinkMic));
            }
            this.mLinkWidgetDelegate.LIZ = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.062I
                @Override // X.InterfaceC20865516eA
                public final C20993716yq getLiveVideoClientFactory() {
                    InterfaceC316240CLb interfaceC316240CLb = this.LIZ.mVideoClientFactory;
                    if (interfaceC316240CLb == null) {
                        return null;
                    }
                    return new C20993716yq(interfaceC316240CLb);
                }

                @Override // X.InterfaceC20865516eA
                public final void LIZ(LiveWidget liveWidget) {
                    this.LIZ.mWidgetManager.unload(liveWidget);
                }

                @Override // X.InterfaceC20865516eA
                public final void LIZIZ(Widget widget) {
                    if (widget == null) {
                        return;
                    }
                    this.LIZ.mWidgetManager.load(R.id.rnj, widget, false);
                }
            }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), Boolean.valueOf(zCheckContinueLiveRoomLinkMic), false);
        }
        this.mPkInteractControlWidget = ((IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)).createRevPkAudienceControlWidget(this.mVideoClientFactory, R.id.tfa);
        if (getRoom().getStreamType() == LiveMode.SCREEN_RECORD && C15843062c.LIZ.getValue().LIZIZ() && !C05GZ.LIZ.getValue().booleanValue()) {
            this.mScreenLinkControlWidget = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createScreenControlWidget(new InterfaceC1448780nhB() { // from class: X.062F
                @Override // X.InterfaceC1448780nhB
                public final InterfaceC316240CLb getLiveVideoClientFactory() {
                    return this.LIZ.mVideoClientFactory;
                }

                @Override // X.InterfaceC1448780nhB
                public final Widget LIZ() {
                    if (this.LIZ.mVideoClientFactory == null) {
                        C0CF8.LJIJ("load_screen_live_widget_error", null);
                        return null;
                    }
                    Widget widgetCreateScreenLiveWidget = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createScreenLiveWidget(this.LIZ.mVideoClientFactory);
                    this.LIZ.mWidgetManager.load(R.id.wx7, widgetCreateScreenLiveWidget);
                    return widgetCreateScreenLiveWidget;
                }

                @Override // X.InterfaceC1448780nhB
                public final void LIZIZ(ScreenLiveLinkWidget screenLiveLinkWidget) {
                    this.LIZ.mWidgetManager.unload(screenLiveLinkWidget);
                }
            }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), null);
        }
        if (C1537505tK.LIZ.getValue().booleanValue()) {
            this.mMediaLinkControlWidget = ((IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class)).createRevMediaControlWidget(getRoom(), new C06AS() { // from class: X.062D
                @Override // X.C06AS
                public final void LIZ(LiveWidget liveWidget) {
                    this.LIZ.mWidgetManager.unload(liveWidget);
                }

                @Override // X.C06AS
                public final Widget LIZIZ(InterfaceC21054317Ko interfaceC21054317Ko) {
                    Widget widgetCreateMediaMultiAnchorWidget = ((IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class)).createMediaMultiAnchorWidget(this.LIZ.mVideoClientFactory, interfaceC21054317Ko);
                    this.LIZ.mWidgetManager.load(R.id.qof, widgetCreateMediaMultiAnchorWidget);
                    return widgetCreateMediaMultiAnchorWidget;
                }
            }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.s32));
        }
        if (getLiveMode() != LiveMode.MEDIA) {
            AnchorMainPostOptUtils.post("mLinkMultiControlWidget", new ARunnableS342S0100000_3(this, 4));
            AnchorMainPostOptUtils.post("mLinkMultiControlWidget", new ARunnableS342S0100000_3(this, 5));
        }
        AnchorMainPostOptUtils.post("mMediaLinkControlWidget", new ARunnableS342S0100000_3(this, 6));
        loadZoom();
        c1479200oUF.LIZ("init_revenue_widgets");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterPOtherTask() {
        ALogger.i("COMPONENTX_AFTER", "afterPOtherTask AnchorPortraitInteractionFragment");
        Lazy<AudioLiveNotificationManager> lazy = AudioLiveNotificationManager.LJFF;
        C1567405y9.LIZ();
        InterfaceC1588630rKk interfaceC1588630rKk = (InterfaceC1588630rKk) this.dataContext.Zm1().getValue();
        if (interfaceC1588630rKk != null) {
            interfaceC1588630rKk.wg0(new InterfaceC2350821GtR() { // from class: X.063F
                @Override // X.InterfaceC2350821GtR
                public final void LIZ() {
                    this.LIZ.mLiveStream.getLiveCore().startAudioPlayer();
                }

                @Override // X.InterfaceC2350821GtR
                public final C0P8U createPlayer() {
                    IAVPlayer iAVPlayerCreatePlayer;
                    InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ.mLiveStream;
                    if (interfaceC639450Ovs != null && (iAVPlayerCreatePlayer = interfaceC639450Ovs.getLiveCore().createPlayer()) != null) {
                        return new C0P8U(iAVPlayerCreatePlayer);
                    }
                    return null;
                }
            });
        }
        this.mWidgetManager.vV(R.id.jx3, ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getWidgetClass(1));
        if (isDylite() && !this.mRoom.isStar()) {
            this.stiFramework.tB(PopularCardIconModel.class);
        }
        this.mWidgetManager.load(new C1773106qE());
        this.mWidgetManager.load(new C063K());
        this.mWidgetManager.load(new C15976067f());
        if (LivePluginProperties.LIVE_FANS_GROUP.LIZ().booleanValue()) {
            this.mWidgetManager.EV(((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getWidgetClass(4), false, false);
        }
        if (this.mLiveMode == LiveMode.THIRD_PARTY) {
            loadLiveRecordToolbarButton();
        }
        if (!C062A.LIZ("broadcast_has_used_long_press") && C062A.LIZIZ() < 3 && C1952607e5.LJFF(this.mRoom, true) && C061H.LIZ.getValue().booleanValue()) {
            ((InterfaceC1419010mvA) Single.timer(C15841062a.LIZ.getValue().LIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3(this, 102));
        }
        AdminRecordManager.LIZ(getActivity(), this.dataCenter);
        Gson gson = C937190aO2.LIZ;
        if (C063H.LIZJ(this.dataCenter)) {
            this.mWidgetManager.load(new LiveCommerceTipsWidget());
        }
        if (!C062U.LIZ.getValue().booleanValue() && getLiveMode() == LiveMode.VIDEO) {
            IFocusContext value = RoomContext.xo1(this.dataCenter).go1().getValue();
            InterfaceC639450Ovs interfaceC639450Ovs = this.mLiveStream;
            if (interfaceC639450Ovs != null && value != null) {
                InterfaceC637670Ot0 interfaceC637670Ot0LJFF = interfaceC639450Ovs.LJFF();
                if (value instanceof C639420Ovp) {
                    ((C639420Ovp) value).Zk1(interfaceC637670Ot0LJFF);
                }
            }
        }
        if ((getLiveMode() == LiveMode.VIDEO || getLiveMode() == LiveMode.MEDIA) && C062W.LIZ.getValue().booleanValue()) {
            LiveAnchorPerformanceStrategyTask liveAnchorPerformanceStrategyTask = new LiveAnchorPerformanceStrategyTask(this.compositeSubscription, this.dataCenter);
            liveAnchorPerformanceStrategyTask.LIZIZ = new InterfaceC15858062r() { // from class: X.062O
                @Override // X.InterfaceC15858062r
                public final void LIZ(int i, String str) {
                    InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ.mLiveStream;
                    if (interfaceC639450Ovs2 != null) {
                        interfaceC639450Ovs2.a0(i, str);
                    }
                }
            };
            IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
            if (iPerformanceStrategyManager != null) {
                iPerformanceStrategyManager.registerPerformanceStrategyTask(100, liveAnchorPerformanceStrategyTask);
            }
        }
        getLiveMode();
        this.mWidgetManager.load(((IInteractService) ServiceManager.getService(IInteractService.class)).createLiveAwemePlayControlWidghet(getChildFragmentManager(), this.mLiveStream));
        IRoomEnterDegradeHelper iRoomEnterDegradeHelperNewRoomEnterDegradeHelper = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newRoomEnterDegradeHelper(this.dataCenter, this.mRoom.getRoomId());
        if (iRoomEnterDegradeHelperNewRoomEnterDegradeHelper != null) {
            iRoomEnterDegradeHelperNewRoomEnterDegradeHelper.trigger();
        }
        loadAnchorBizPanel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$afterPOtherTask$28(Long l) {
        showBroadcastLongPressTip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareOtherChildWidgets$6(Long l) {
        showBroadcastLongPressTip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBroadcastLongPressTip$16(View view) {
        hideBroadcastLongPressTip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBroadcastLongPressTip$18(Long l) {
        hideBroadcastLongPressTip();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onEvent(C060N c060n) {
        super.onEvent(c060n);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void postAction(int i) {
        super.postAction(i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setAnchorFlingCallback(C061O c061o) {
        this.mAnchorFlingCallback = c061o;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.mLiveStream = interfaceC639450Ovs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void continueAudienceLinkAfterEnter(KVData kVData) {
        C061L c061l = this.mLinkMultiControlWidget;
        if (c061l != null) {
            c061l.aW();
        }
    }

    private boolean isAnchorMessage(String str) {
        return "push".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$observePlatformHeight$1(KVData kVData) {
        updatePublicScreenHeight("platform_height_change");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C18495076c lambda$onEvent$24(InterfaceC1950507dk interfaceC1950507dk) {
        return C07O9.LIZ(this.dataCenter, interfaceC1950507dk);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    /* renamed from: execSlideAction */
    public void lambda$initViews$20(float f) {
        onAnchorFling(-f);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    public void onEvent(C060O c060o) {
        hideTitleLayout(c060o.LIZ);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onNewPkProcessChanged(RevPkState revPkState) {
        super.onNewPkProcessChanged(revPkState);
        performanceMonitor(revPkState);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void reportLiveEndMonitor(String str) {
        reportLiveEndMonitor(str, 0, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$holdCommonWidgetStyle$20(IMicRoomService iMicRoomService) {
        this.mWidgetManager.EV(iMicRoomService.getMicRoomAnchorGrabMicWidget(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$loadAnchorBizPanel$14(LayerDescriptorList layerDescriptorList) {
        this.mComponentManager.pj(C15821061g.LJ, layerDescriptorList, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void endP0Load(IRoom iRoom) {
        ALogger.i("COMPONENTX_END", "endP0Load AnchorPortraitInteractionFragment");
        super.endP0Load(iRoom);
        afterP0Task();
    }

    @Override // X.InterfaceC1439640nSR
    public void faceDetectHintView(boolean z) {
        int i;
        View view = this.mFaceDetectHintView;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadRadioWidget(boolean z) {
        if (!LiveComponentStrategySwitch.enableAnchorStrategy()) {
            super.loadRadioWidget(z);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean needHandleStreamMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return isAnchorMessage(str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setDataContext(RoomContext roomContext) {
        super.setDataContext(roomContext);
        this.mLinkWidgetDelegate.LIZIZ(roomContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReverseCamera(KVData kVData) {
        C15868063b c15868063b = this.mLiveStartZoomWidget;
        if (c15868063b != null) {
            c15868063b.Jb();
        }
        C062K c062k = (C062K) this.dataCenter.get("cmd_anchor_broadcast_start_zoom", (String) new C062K(1.0f));
        c062k.LIZIZ = 1.0f;
        c062k.LIZ = 1.0f;
        c062k.LIZJ = 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$continueAfterWidgetLoaded$22(Long l) {
        ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).resetHeap(getLiveMode(), getContext());
    }

    public static /* synthetic */ CallResult lambda$isDylite$5(CallScope callScope) {
        callScope.on(2, new AObjectS13S0000000_3(1));
        return callScope.onDefault(new AObjectS13S0000000_3(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$showBroadcastLongPressTip$17(View view) {
        RxBus.LIZJ().LIZ(new LiveEvent(26, this.mRoom));
        hideBroadcastLongPressTip();
        return true;
    }

    private boolean onAnchorFling(float f) {
        if (getLiveMode().isUsingCamera && this.mAnchorFlingCallback != null) {
            if (C1797806uD.LIZ()) {
                return false;
            }
            this.mAnchorFlingCallback.LIZ(f);
            return true;
        }
        return true;
    }

    private void performanceMonitor(RevPkState revPkState) {
        if (revPkState == RevPkState.PK) {
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("live_pk");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if ("live_short_video_host_fragment".equals(fragment.getTag())) {
            this.dataCenter.lambda$put$1("cmd_set_up_component_for_short_video_fragment", Boolean.TRUE);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareGlobalData(String str) {
        super.prepareGlobalData(str);
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.TRUE;
        dataCenter.lambda$put$1("data_is_anchor", bool);
        this.dataContext.isAnchor().LIZLLL(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEvent(C15791060c c15791060c) {
        if (c15791060c != null && this.dataCenter != null && ServiceManager.getService(IPublicScreenService.class) != null) {
            AnchorPublicScreenSettingDialog anchorPublicScreenSettingDialog = new AnchorPublicScreenSettingDialog(c15791060c.LIZ, getLiveMode(), new AObjectS486S0100000_3(this, 2));
            anchorPublicScreenSettingDialog.setCommentControlSettingItemProvider(new AObjectS296S0100000_3((Object) this, 1));
            anchorPublicScreenSettingDialog.open(getParentFragmentManager());
        }
        sendOpenPublicScreenSettingDialogLog(c15791060c.LIZ);
    }

    private void sendOpenPublicScreenConfigLog(C1415705Zg c1415705Zg) {
        HashMap map = new HashMap();
        map.put("page_from", c1415705Zg.LIZ);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screen_height_setting_click", map, Room.class, C274780Aj3.class);
    }

    private void sendOpenPublicScreenSettingDialogLog(String str) {
        HashMap map = new HashMap();
        map.put("page_from", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screen_message_setting_click", map, Room.class, C274780Aj3.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startZoom(KVData kVData) {
        C062K c062k;
        if (this.mLiveStartZoomWidget != null && this.mLiveStream != null && (c062k = (C062K) kVData.getData()) != null) {
            this.mLiveStream.startZoom(c062k.LIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update zoom,value:");
            sb.append(c062k.LIZJ);
            ALogger.i("AbsInteractionFragment", StringBuilderCache.release(sb));
            this.mLiveStartZoomWidget.wZ(c062k.LIZJ);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isHandleEvent(MotionEvent motionEvent) {
        if (this.mEffectGestureDetector.LIZIZ()) {
            C061U c061u = this.mLiveBroadcastFragment;
            if (c061u != null && c061u.TF() != null) {
                ViewGroup viewGroupTF = this.mLiveBroadcastFragment.TF();
                this.mEffectGestureDetector.LIZ(viewGroupTF.getWidth(), viewGroupTF.getHeight(), viewGroupTF.getTop(), viewGroupTF.getLeft());
            }
            this.mEffectGestureDetector.onTouchEvent(motionEvent);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        IScreenRotateService iScreenRotateService;
        C04L5 c04l5ConfigHandler;
        super.onConfigurationChanged(configuration);
        if (C1552705vm.LIZ.getValue().intValue() == 2 && (iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class)) != null && (c04l5ConfigHandler = iScreenRotateService.configHandler()) != null) {
            c04l5ConfigHandler.LIZ(this.dataCenter, configuration);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onControlActionResume(ControlMessage controlMessage) {
        this.isStreamPaused = false;
        AbstractC1554105w0 abstractC1554105w0 = this.mLiveStatusListener;
        if (abstractC1554105w0 != null) {
            abstractC1554105w0.LIZIZ(2);
        }
        if (this.mIsGameLive) {
            return;
        }
        if (this.mRoom.getMosaicStatus() == 0) {
            UIUtils.setViewVisibility(this.mAnchorPauseTipsView, 8);
        }
        recoverZoom();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C1554005vz.LIZ.getValue().booleanValue() && getActivity() != null) {
            RoomCreateStatusHelper roomCreateStatusHelper = (RoomCreateStatusHelper) ViewModelProviders.of(getActivity()).get(RoomCreateStatusHelper.class);
            this.mRoomCreateStatus = roomCreateStatusHelper;
            roomCreateStatusHelper.getClass();
            roomCreateStatusHelper.a = RoomCreateStatusHelper.RoomStatus.CREATE_INTERACTION_FRAGMENT;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onKtvLyricsStateChanged(boolean z) {
        super.onKtvLyricsStateChanged(z);
        if (z == this.mKtvLyricsShow) {
            return;
        }
        if (!z) {
            adjustAudioKtvMessageHeight(false, false);
        } else {
            DataCenter dataCenter = this.dataCenter;
            Boolean bool = Boolean.FALSE;
            dataCenter.lambda$put$1("data_is_ktv_move", bool);
            this.mKtvContainer.getY();
            if (!((Boolean) this.dataCenter.get("data_is_ktv_move", (String) bool)).booleanValue()) {
                adjustAudioKtvMessageHeight(true, false);
            }
        }
        this.mKtvLyricsShow = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onMultiAnchorRoomStateChange(C672110QHu c672110QHu) {
        super.onMultiAnchorRoomStateChange(c672110QHu);
        if (this.mKtvContainer == null) {
            return;
        }
        int i = c672110QHu.LJ;
        if (i == 1) {
            this.mKtvTargetY = (c672110QHu.LJFF - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c50)) - C1621630sBy.LIZJ(8.0f);
            this.mMultiAnchor = true;
            ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), null);
        } else {
            if (i != 2) {
                return;
            }
            this.mMultiAnchor = false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.live.platformplayer.widget.SeiCallback
    public void onSei(String sei) {
        super.onSei(sei);
        AbstractC15869063c abstractC15869063c = this.mMediaLinkControlWidget;
        if (abstractC15869063c != null) {
            abstractC15869063c.onSei(sei);
        }
        C061L c061l = this.mLinkMultiControlWidget;
        if (c061l != null) {
            ((C0C5J) c061l).onSei(sei);
        }
        LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
        linkWidgetDelegate.getClass();
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!linkWidgetDelegate.LIZIZ) {
            linkWidgetDelegate.LJFF = new RunnableC15804060p(linkWidgetDelegate, sei);
            return;
        }
        AnonymousClass0610 anonymousClass0610 = linkWidgetDelegate.LIZ;
        if (anonymousClass0610 == null) {
            return;
        }
        anonymousClass0610.onSei(sei);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb) {
        this.mVideoClientFactory = interfaceC316240CLb;
        if (getLiveMode() == LiveMode.SCREEN_RECORD && interfaceC316240CLb != null) {
            LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
            C20993716yq c20993716yq = new C20993716yq(interfaceC316240CLb);
            linkWidgetDelegate.getClass();
            if (!linkWidgetDelegate.LIZIZ) {
                linkWidgetDelegate.LJI = new AnonymousClass0611(linkWidgetDelegate, c20993716yq);
                return;
            }
            AnonymousClass0610 anonymousClass0610 = linkWidgetDelegate.LIZ;
            if (anonymousClass0610 == null) {
                return;
            }
            anonymousClass0610.LLLF(c20993716yq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showStartZoomGuid$15(Long l) {
        C1774606qT.LIZIZ().getClass();
        if (!C1774606qT.LIZJ() && !((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).isPlayingGame()) {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                ALogger.i("AbsInteractionFragment", "show zoom guid");
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.BROADCAST_HAS_SHOW_START_ZOOM_GUIDE;
                Boolean bool = Boolean.TRUE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new StartZoomGuideDialog(activity));
                return;
            }
            ALogger.i("AbsInteractionFragment", "activity is finish or destroyed");
            return;
        }
        ALogger.i("AbsInteractionFragment", "cant show zoomguid,other dialog show");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.C1415705Zg r4) {
        /*
            r3 = this;
            r3.sendOpenPublicScreenConfigLog(r4)
            android.view.View r1 = r3.getView()
            if (r1 != 0) goto La
            return
        La:
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.IPublicScreenService> r0 = com.bytedance.android.livesdk.interactivity.api.IPublicScreenService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.interactivity.api.IPublicScreenService r2 = (com.bytedance.android.livesdk.interactivity.api.IPublicScreenService) r2
            if (r2 == 0) goto L4d
            r3.hideAdaptedContainer()
            r0 = 2131394544(0x7f0a7ff0, float:1.8409775E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r0 = 8
            com.bytedance.common.utility.UIUtils.setViewVisibility(r1, r0)
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.dataCenter
            if (r0 == 0) goto L4e
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
            com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo r0 = r0.sceneTypeInfo
            if (r0 == 0) goto L4e
            int r0 = r0.isLandscapeVerticalRoom()
            r1 = 1
            if (r0 != r1) goto L4e
        L36:
            java.lang.Integer r0 = X.C638160Otn.LIZIZ()
            X.05v9 r1 = r2.createAnchorPublicScreenConfigDialog(r1, r0)
            X.05vd r0 = new X.05vd
            r0.<init>()
            r1.setCallback(r0)
            androidx.fragment.app.FragmentManager r0 = r3.getParentFragmentManager()
            r1.openDialog(r0)
        L4d:
            return
        L4e:
            r1 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment.onEvent(X.05Zg):void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void adjustAudioKtvContainer(boolean z) {
        int iLIZJ;
        if (this.isKtvLoaded && this.mKtvContainer != null && isAudioLiveMode()) {
            if (z) {
                if (isNeedStatusBarAdapt()) {
                    iLIZJ = C1621630sBy.LIZJ(423.0f);
                } else {
                    iLIZJ = (C1621630sBy.LIZJ(122.0f) + (C1621630sBy.LJIL() / 2)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c50);
                }
                this.mKtvTargetY = iLIZJ;
            }
            this.dataCenter.lambda$put$1("data_is_ktv_move", Boolean.FALSE);
            if (this.mKtvLyricsShow) {
                adjustAudioKtvMessageHeight(true, false);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean handleFlingEvent(MotionEvent motionEvent) {
        AnonymousClass0630 anonymousClass0630 = (AnonymousClass0630) getFourthDelegate().LJ(this.mLiveLayerContext.getElementList().getAnchorStatusPanel(), AnonymousClass0630.class);
        if (anonymousClass0630 != null) {
            if (this.mStatusPanelGestureDetector != null && C1797806uD.LIZ() && !C1797806uD.LIZIZ()) {
                this.mStatusPanelGestureDetector.LIZ(motionEvent, anonymousClass0630);
                return true;
            }
            if (this.mStatusPanelGestureDetectorV2 != null && C1797806uD.LIZ() && C1797806uD.LIZIZ()) {
                this.mStatusPanelGestureDetectorV2.LIZ(motionEvent, anonymousClass0630);
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void handleIllegalLiveBlock(C1481430oXq c1481430oXq) {
        AbstractC1554105w0 abstractC1554105w0;
        if (c1481430oXq == null) {
            return;
        }
        this.dataCenter.lambda$put$1("cmd_force_close_linkin", Boolean.TRUE);
        if (C1551605vb.LIZ.getValue().LIZLLL() && this.mRoom.getRoomOthers() != null && c1481430oXq.c >= 2 && c1481430oXq.b == 2) {
            this.mRoom.getRoomOthers().setMV(2L);
        }
        this.mRoom.setMosaicStatus(1);
        if (!handleLimitTimeShied(c1481430oXq) && (abstractC1554105w0 = this.mLiveStatusListener) != null) {
            abstractC1554105w0.LIZ(c1481430oXq);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void initViews(View view) {
        super.initViews(view);
        this.mRootView = view;
        this.mContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s32);
        this.mCountDownView = (CountDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e9w);
        this.mAnchorHintTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.amd);
        this.mFilterLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ipe);
        this.mFaceDetectHintView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pj1);
        this.mFilterText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ipf);
        this.mKtvContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nzi);
        this.mInteractPlayContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ami);
        this.mCleanScreenContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dup);
        adaptStatusBar();
        adaptBottomToolBar();
        changeViewsRelatedToTrial(view);
        this.decorationView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o32);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onKtvScoreChanged(boolean z) {
        super.onKtvScoreChanged(z);
        if (!((Boolean) this.dataCenter.get("data_is_ktv_move", (String) Boolean.FALSE)).booleanValue()) {
            adjustAudioKtvMessageHeight(true, true);
            if (this.mMultiAnchor) {
                C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c51);
                C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c50);
            }
        }
        if (this.mPkShow && z && calcMessageHeight() != this.mMsgContainerOriginHeight) {
            this.mKtvTargetY = C1621630sBy.LIZJ(186.0f);
        }
    }

    private void bindBackupSeiAnchorManager(Room room) {
        DataCenter dataCenter;
        if (!C0C6V.LIZ(room, true)) {
            return;
        }
        if (this.mVideoClientFactory != null && (dataCenter = this.dataCenter) != null) {
            IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
            LiveCore liveCore = this.mVideoClientFactory.getLiveCore();
            int iHashCode = hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindBackupSeiAnchorManager: roomId = ");
            sb.append(room.getRoomId());
            sb.append(", liveCore = ");
            sb.append(liveCore);
            sb.append(", messageManager = ");
            sb.append(iMessageManager);
            C069B.LIZ(iHashCode, "AbsInteractionFragment", StringBuilderCache.release(sb), true);
            if (liveCore != null && iMessageManager != null) {
                C270020AbN c270020AbN = new C270020AbN(liveCore, iMessageManager, new C0AZE() { // from class: X.0623
                    @Override // X.C0AZE
                    public final void LIZ(long j) {
                        C061L c061l = this.LIZ.mLinkMultiControlWidget;
                        if (c061l != null) {
                            c061l.yo();
                        }
                    }
                });
                this.backupSeiAnchorManager = c270020AbN;
                c270020AbN.LIZ();
                return;
            }
            C069B.LIZ(hashCode(), "AbsInteractionFragment", "bindBackupSeiAnchorManager: failure", true);
            return;
        }
        int iHashCode2 = hashCode();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bindBackupSeiAnchorManager exception: roomId = ");
        sb2.append(room.getRoomId());
        sb2.append(", mVideoClientFactory = ");
        sb2.append(this.mVideoClientFactory);
        sb2.append(", dataCenter = ");
        sb2.append(this.dataCenter);
        C069B.LIZ(iHashCode2, "AbsInteractionFragment", StringBuilderCache.release(sb2), true);
    }

    private AnimationSet generateAnimationSet(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int iLJJI = (C1621630sBy.LJJI() - this.mFilterText.getWidth()) / 2;
        AnimationSet animationSet = new AnimationSet(false);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(new LinearOutSlowInInterpolator());
        alphaAnimation.setDuration(300L);
        if (z) {
            f = -iLJJI;
        } else {
            f = iLJJI;
        }
        float f6 = -50.0f;
        if (z) {
            f2 = -50.0f;
        } else {
            f2 = 50.0f;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, 0.0f, 0.0f);
        translateAnimation.setInterpolator(new LinearOutSlowInInterpolator());
        translateAnimation.setDuration(300L);
        if (z) {
            f3 = -50.0f;
            f4 = 50.0f;
        } else {
            f3 = 50.0f;
            f4 = -50.0f;
        }
        TranslateAnimation translateAnimation2 = new TranslateAnimation(f3, f4, 0.0f, 0.0f);
        translateAnimation2.setInterpolator(new LinearInterpolator());
        translateAnimation2.setStartOffset(300L);
        translateAnimation2.setDuration(200L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setStartOffset(500L);
        alphaAnimation2.setInterpolator(new FastOutSlowInInterpolator());
        alphaAnimation2.setDuration(300L);
        if (z) {
            f6 = 50.0f;
            f5 = iLJJI;
        } else {
            f5 = -iLJJI;
        }
        TranslateAnimation translateAnimation3 = new TranslateAnimation(f6, f5, 0.0f, 0.0f);
        translateAnimation3.setStartOffset(500L);
        translateAnimation3.setInterpolator(new FastOutSlowInInterpolator());
        translateAnimation3.setDuration(300L);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(translateAnimation2);
        animationSet.addAnimation(alphaAnimation2);
        animationSet.addAnimation(translateAnimation3);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.062T
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                this.a.mFilterLayout.setVisibility(4);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                this.a.mFilterLayout.setVisibility(0);
            }
        });
        return animationSet;
    }

    private boolean handleLimitTimeShied(C1481430oXq c1481430oXq) {
        if (c1481430oXq.o <= 0) {
            return false;
        }
        try {
            if (C1551605vb.LIZ.getValue().LIZLLL() && c1481430oXq.c >= 2 && c1481430oXq.b == 2 && !TextUtils.isEmpty(c1481430oXq.d)) {
                Uri.Builder builderBuildUpon = Uri.parse(c1481430oXq.d).buildUpon();
                if (!TextUtils.isEmpty(c1481430oXq.e)) {
                    builderBuildUpon.appendQueryParameter("mega_object", c1481430oXq.e);
                }
                ((ILiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)).handle(getContext(), builderBuildUpon.build().toString());
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.int3.anc24", "hlimtishi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLimitTimeShied: ");
            sb.append(e.getMessage());
            ALogger.e("AbsInteractionFragment", StringBuilderCache.release(sb));
        }
        if (getActivity() != null && this.mRoom != null) {
            if (this.mLimitTimeShieldController == null) {
                this.mLimitTimeShieldController = new LimitTimeShieldController(getActivity(), this.mRoom, this.mIsGameLive);
            }
            this.mLimitTimeShieldController.LIZJ(c1481430oXq);
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onChanged(KVData kVData) {
        String strChangeMode2String;
        boolean z;
        super.onChanged(kVData);
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key:");
            sb.append(key);
            sb.append("---top:");
            sb.append(this.mKtvContainer.getTop());
            ALogger.i("fragment_onChanged", StringBuilderCache.release(sb));
            key.getClass();
            if (key.equals("data_link_state")) {
                int iIntValue = ((Integer) kVData.getData()).intValue();
                IFocusContext value = RoomContext.xo1(this.dataCenter).go1().getValue();
                if (value != null) {
                    if (iIntValue <= 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    value.setEnable(z);
                }
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    strChangeMode2String = iInteractService.changeMode2String(iIntValue);
                } else {
                    strChangeMode2String = "";
                }
                PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_LAST_START_LIVE_SCENE;
                if (!StringUtils.equal(strChangeMode2String, pluginProperty.LIZ())) {
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, strChangeMode2String);
                }
            }
        }
    }

    public void onEvent(LiveEvent liveEvent) {
        final boolean z;
        if (liveEvent != null && liveEvent.getAction() == 26 && C1952607e5.LJFF(this.mRoom, true) && C061H.LIZ.getValue().booleanValue() && !((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).isPlayingGame() && !C1713006gX.LIZLLL().LJ().isRecording() && getView() != null) {
            C062A.LIZJ("broadcast_has_used_long_press");
            C0WAJ c0waj = C1566205xx.LIZ;
            ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).init();
            final InterfaceC639450Ovs recordLiveStream = this.mLiveStream;
            if (recordLiveStream == null) {
                z = true;
                ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).init();
                recordLiveStream = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getRecordLiveStream(getContext());
            } else {
                z = false;
            }
            RxBus.LIZJ().LIZ(new C1644006Pb(recordLiveStream, new C06PW() { // from class: X.06PS
                @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                public final void onStartRecorder() {
                    InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                    if (interfaceC639450Ovs != null && z) {
                        if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                            Object[] objArr = {"live record"};
                            if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                extraInfo.setHashTokenValue(372766447);
                                extraInfo.psm = 0;
                                if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                    return;
                                }
                            }
                        }
                        interfaceC639450Ovs.LJJJJL("live record");
                    }
                }

                @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                public final void onRecorderStoped(String str) {
                    InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                    if (interfaceC639450Ovs != null && z) {
                        if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                            Object[] objArr = {"live record"};
                            if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                extraInfo.setHashTokenValue(-298767338);
                                extraInfo.psm = 0;
                                if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                    return;
                                }
                            }
                        }
                        interfaceC639450Ovs.LJJJJLI("live record");
                    }
                }

                @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                public final void onRecorderError(int i, Exception exc) {
                    InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                    if (interfaceC639450Ovs != null && z) {
                        if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                            Object[] objArr = {"live record"};
                            if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                extraInfo.setHashTokenValue(-887554756);
                                extraInfo.psm = 0;
                                if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                    return;
                                }
                            }
                        }
                        interfaceC639450Ovs.LJJJJLI("live record");
                    }
                }
            }, "long_press"));
            HashMap map = new HashMap();
            map.put("anchor_id", this.mRoom.author().getIdString());
            map.put("room_id", String.valueOf(this.mRoom.getId()));
            String str = ProfileManager.VERSION;
            map.put("is_anchor", ProfileManager.VERSION);
            map.put("event_from", liveEvent.LJI);
            if (isScreenPortrait()) {
                str = "0";
            }
            map.put("room_orientation", str);
            map.put("enter_way", "long_press");
            C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_screen_click", map, new C274780Aj3(), Room.class);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onPkStateChanged(LinkCrossRoomEvent linkCrossRoomEvent) {
        Pair<C1593530rSe, Disposable> pair;
        if (!this.mIsViewValid) {
            return;
        }
        super.onPkStateChanged(linkCrossRoomEvent);
        if (this.mKtvContainer != null && (pair = this.mWidgetYPosContextRef) != null && pair.getFirst() != null) {
            int i = linkCrossRoomEvent.LIZ;
            if (i == 0) {
                this.mPkShow = true;
                this.mMsgContainerOriginHeight = this.mWidgetYPosContextRef.getFirst().hl1().getValue().intValue();
                if (!isNeedStatusBarAdapt()) {
                    this.mKtvTargetY = C1621630sBy.LIZJ(186.0f);
                } else if (linkCrossRoomEvent.LIZIZ instanceof Integer) {
                    int iLIZJ = C1621630sBy.LIZJ(10.0f);
                    ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal();
                    this.mKtvTargetY = ((Integer) linkCrossRoomEvent.LIZIZ).intValue() - (iLIZJ + (-C1621630sBy.LIZJ(4.0f)));
                }
                if (calcMessageHeight() != this.mMsgContainerOriginHeight) {
                    this.mKtvTargetY = C1621630sBy.LIZJ(186.0f);
                }
                ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), null);
                return;
            }
            if (i != 1) {
                return;
            }
            this.mPkShow = false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onVideoTalkRoomStateChanged(VideoTalkRoomEvent videoTalkRoomEvent) {
        super.onVideoTalkRoomStateChanged(videoTalkRoomEvent);
        View view = this.mKtvContainer;
        if (view == null) {
            return;
        }
        int i = videoTalkRoomEvent.what;
        if (i != 0 && i != 3) {
            if (i == 1) {
                if (view.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mKtvContainer.getLayoutParams();
                    layoutParams.rightMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mKtvContainer, layoutParams);
                }
                this.mInTalkRoom = false;
                return;
            }
            if (i != 6) {
                return;
            }
            if (view.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mKtvContainer.getLayoutParams();
                layoutParams2.rightMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mKtvContainer, layoutParams2);
            }
            this.mKtvTargetY = this.mRootView.getHeight() - videoTalkRoomEvent.ktvBottomMargin;
            this.mInTalkRoom = true;
            ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), 0);
            return;
        }
        int i2 = videoTalkRoomEvent.ktvBottomMargin;
        int i3 = videoTalkRoomEvent.ktvRightMargin;
        int i4 = videoTalkRoomEvent.LIZ;
        if (view.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.mKtvContainer.getLayoutParams();
            layoutParams3.rightMargin = C1621630sBy.LIZJ(i3);
            layoutParams3.leftMargin = C1621630sBy.LIZJ(i4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mKtvContainer, layoutParams3);
        }
        this.mKtvTargetY = this.mRootView.getHeight() - C1621630sBy.LIZJ(i2);
        ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), Integer.valueOf(i3));
        this.mInTalkRoom = true;
    }

    public void reportInteractionData(C066C c066c) {
        InterfaceC15853062m interfaceC15853062m;
        DataCenter dataCenter = this.dataCenter;
        C04YF c04yf = MiddlewareRoomContext.y8;
        c04yf.getClass();
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        if (middlewareRoomContextLIZ != null && middlewareRoomContextLIZ.cl1() != null && middlewareRoomContextLIZ.cl1().getValue() != null && (interfaceC15853062m = (InterfaceC15853062m) middlewareRoomContextLIZ.cl1().getValue().L41(InterfaceC15853062m.class)) != null && c066c != null) {
            interfaceC15853062m.LIZ(new AnchorInteractionData("", Long.valueOf(c066c.LIZ), 20L, ""), C066Q.LIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        String idString;
        String strChangeMode2String;
        ALogger.i("dzy_test", "AnchorPortraitInteractionFragment.onActivityCreated");
        super.onActivityCreated(bundle);
        if (ServiceManager.getService(IUserService.class) != null) {
            idString = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getIdString();
        } else {
            idString = "0";
        }
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        C1479200oUF.LIZIZ = checkContinueLiveRoomLinkMic();
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_INTERACTION_CREATE);
        if (C1571005yj.LIZ.getValue().LIZ()) {
            this.compositeSubscription.add(((InterfaceC918970Zue) Observable.interval(r4.getValue().LIZIZ(), r4.getValue().LIZJ(), TimeUnit.SECONDS).take(r4.getValue().LJ()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3(this, 98)));
        }
        if (!this.mLiveMode.isStreamingBackground) {
            if (!isStartBroadcastAfterP0Load()) {
                if (getArguments() != null && getArguments().getBoolean("extra_start_live_optimization", false)) {
                    this.currentStartPushState = 0;
                    TimonTransmit.android_view_View_postDelayed(this.mRootView, new ARunnableS342S0100000_3(this, 7), PageSessionHandleDelay.DEFAULT);
                } else {
                    if (!needShowInviteDialog()) {
                        this.mCountDownView.setVisibility(0);
                    }
                    this.mCountDownView.setNeedAccessibility(true);
                    this.mCountDownView.setCountDownListener(new C15850062j(this));
                    this.mCountDownView.LIZLLL();
                    if (getRoom() != null && getRoom().visibilityRange == 11) {
                        String[] strArrLJJIIJZLJL = C1621630sBy.LJJIIJZLJL();
                        if (strArrLJJIIJZLJL != null && strArrLJJIIJZLJL.length > 0) {
                            String str = strArrLJJIIJZLJL[new SecureRandom().nextInt(strArrLJJIIJZLJL.length)];
                            TextView textView = this.mAnchorHintTextView;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("小贴士：");
                            sb.append(str);
                            textView.setText(StringBuilderCache.release(sb));
                        }
                        this.mAnchorHintTextView.setVisibility(0);
                    }
                }
            }
        } else {
            InRoomBannerManager inRoomBannerManager = this.inRoomBannerManager;
            if (inRoomBannerManager != null) {
                InRoomBannerManager.LIZJ(inRoomBannerManager, this.mRoom.getId(), true);
            }
        }
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_LAST_START_LIVE_UID;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, idString);
        checkAndObserverRoomContinueLinkMic();
        observePlatformHeight();
        initUnionLive();
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            ((IHostGameCP) ServiceManager.getService(IHostGameCP.class)).onAnchorRoomContextCreated(this.mRoom);
        }
        if (ServiceManager.getService(IInteractGameService.class) != null) {
            ((IInteractGameService) ServiceManager.getService(IInteractGameService.class)).setAnchorInteractPlayContainer(this.mInteractPlayContainer);
        }
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        HashMap map = new HashMap();
        map.put("stage", "anchor_first_ui_load_perf");
        map.put("step", "first_frame_did_start_load");
        if (iPerformanceManager != null) {
            map.put("fps", String.valueOf(iPerformanceManager.getFps()));
            map.put("mem_pss_total", String.valueOf(iPerformanceManager.getPssTotal()));
            map.put("cpu_rate", String.valueOf(iPerformanceManager.getCpuRate()));
            map.put("gpu_usage", String.valueOf(iPerformanceManager.getGpuUsed()));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_perf_monitor", map, new Object[0]);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            int iIntValue = ((Integer) dataCenter.get("data_link_state", (String) 0)).intValue();
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                strChangeMode2String = iInteractService.changeMode2String(iIntValue);
            } else {
                strChangeMode2String = "";
            }
            PluginProperty<String> pluginProperty2 = LivePluginProperties.LIVE_LAST_START_LIVE_SCENE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, strChangeMode2String);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onActivityCreated$0(Long l) {
        int i;
        final RoomContext roomContextLIZLLL;
        int iIntValue;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        boolean z;
        WeakReference<SurfaceView> value;
        InterfaceC639450Ovs pushLiveStream;
        InterfaceC639450Ovs pushLiveStream2;
        LiveCore liveCore;
        C15873063g status;
        C15863062w c15863062wP0;
        boolean z2;
        C15863062w c15863062wP02;
        boolean z3;
        C15873063g status2;
        boolean z4;
        LiveCore liveCore2;
        long jLongValue;
        int i2;
        try {
            jLongValue = l.longValue();
            i2 = (int) jLongValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.int3.anc24", "lamaccre15", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("AbsInteractionFragment", e);
            i = 0;
        }
        if (jLongValue != i2) {
            throw new ArithmeticException();
        }
        i = i2 + 1;
        DataCenter dataCenter = this.dataCenter;
        final Room room = this.mRoom;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(room, "room");
        final IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
        BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) dataCenter.get("data_broadcast_pause_state");
        C15873063g status3 = null;
        if (iPushStreamService != null && iPushStreamService.getPushLiveStream() != null) {
            if ((broadcastPauseEvent != null && broadcastPauseEvent.LIZ == 1) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2)) == null) {
                return;
            }
            final HashMap map = new HashMap();
            final Ref.IntRef intRef = new Ref.IntRef();
            HashMap<Long, Integer> map2 = C15877063k.LIZIZ;
            Integer num = map2.get(Long.valueOf(room.getId()));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            intRef.element = iIntValue;
            map.put("live_mode", roomContextLIZLLL.Yl1().getValue().sceneName);
            map.put("room_id", String.valueOf(room.getId()));
            InterfaceC639450Ovs pushLiveStream3 = iPushStreamService.getPushLiveStream();
            if (pushLiveStream3 != null && (liveCore2 = pushLiveStream3.getLiveCore()) != null) {
                boolValueOf = Boolean.valueOf(liveCore2.isCameraRunning());
            } else {
                boolValueOf = null;
            }
            map.put("is_camera_running", String.valueOf(boolValueOf));
            InterfaceC639450Ovs pushLiveStream4 = iPushStreamService.getPushLiveStream();
            if (pushLiveStream4 != null && (status2 = pushLiveStream4.getStatus()) != null) {
                if (status2.LIZ != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf2 = Boolean.valueOf(z4);
            } else {
                boolValueOf2 = null;
            }
            map.put("local_status", String.valueOf(boolValueOf2));
            map.put("livecore_status", String.valueOf(roomContextLIZLLL.n7));
            InterfaceC639450Ovs pushLiveStream5 = iPushStreamService.getPushLiveStream();
            if (pushLiveStream5 != null && (c15863062wP02 = pushLiveStream5.p0()) != null) {
                if (c15863062wP02.LIZ == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            } else {
                boolValueOf3 = null;
            }
            map.put("local_capture_status", String.valueOf(boolValueOf3));
            InterfaceC639450Ovs pushLiveStream6 = iPushStreamService.getPushLiveStream();
            if (pushLiveStream6 != null && (c15863062wP0 = pushLiveStream6.p0()) != null) {
                if (c15863062wP0.LIZIZ == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf4 = Boolean.valueOf(z2);
            } else {
                boolValueOf4 = null;
            }
            map.put("real_capture_status", String.valueOf(boolValueOf4));
            map.put("times", String.valueOf(i));
            InterfaceC639450Ovs pushLiveStream7 = iPushStreamService.getPushLiveStream();
            if (pushLiveStream7 != null) {
                status3 = pushLiveStream7.getStatus();
            }
            map.put("local_status_value", String.valueOf(status3));
            map.put("history_log", String.valueOf(C15877063k.LIZ.get(Long.valueOf(room.getId()))));
            try {
                if (iPushStreamService.getPushLiveStream() != null && (((pushLiveStream = iPushStreamService.getPushLiveStream()) != null && (status = pushLiveStream.getStatus()) != null && !status.LIZ()) || ((pushLiveStream2 = iPushStreamService.getPushLiveStream()) != null && (liveCore = pushLiveStream2.getLiveCore()) != null && !liveCore.isCameraRunning()))) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (Build.VERSION.SDK_INT >= 24 && (value = roomContextLIZLLL.Um1().getValue()) != null && value.get() != null) {
                        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.broadcast.utils.BlackFrameDetectionUtil$blackFrameDetection$1$1
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Type inference failed for: r2v2, types: [X.063m] */
                            @Override // java.lang.Runnable
                            public final void run() {
                                SurfaceView surfaceView;
                                SurfaceControl surfaceControl;
                                WeakReference<SurfaceView> value2 = roomContextLIZLLL.Um1().getValue();
                                if (value2 != null) {
                                    surfaceView = value2.get();
                                } else {
                                    surfaceView = null;
                                }
                                InterfaceC639450Ovs pushLiveStream8 = iPushStreamService.getPushLiveStream();
                                Intrinsics.checkNotNull(pushLiveStream8);
                                int iY = pushLiveStream8.y();
                                InterfaceC639450Ovs pushLiveStream9 = iPushStreamService.getPushLiveStream();
                                Intrinsics.checkNotNull(pushLiveStream9);
                                int iD0 = pushLiveStream9.d0();
                                final ALambdaS226S0300000_3 aLambdaS226S0300000_3 = new ALambdaS226S0300000_3(intRef, (Ref.IntRef) room, (Room) map, (HashMap<String, String>) 6);
                                if (surfaceView == null) {
                                    aLambdaS226S0300000_3.invoke(null);
                                    return;
                                }
                                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iY, iD0, Bitmap.Config.RGB_565);
                                try {
                                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PixelCopier");
                                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                                        return;
                                    }
                                    if (Build.VERSION.SDK_INT >= 29 && (surfaceControl = surfaceView.getSurfaceControl()) != null && !surfaceControl.isValid()) {
                                        aLambdaS226S0300000_3.invoke(null);
                                        return;
                                    }
                                    ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.063m
                                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                        public final void onPixelCopyFinished(int i3) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("onPixelCopyFinished:");
                                            sb.append(i3);
                                            ALogger.e("BlackFrameDetectionUtil", StringBuilderCache.release(sb));
                                            if (i3 == 0) {
                                                Function1<Bitmap, Unit> function1 = aLambdaS226S0300000_3;
                                                if (function1 != null) {
                                                    function1.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                                    return;
                                                }
                                                return;
                                            }
                                            Function1<Bitmap, Unit> function12 = aLambdaS226S0300000_3;
                                            if (function12 == null) {
                                                return;
                                            }
                                            function12.invoke(null);
                                        }
                                    };
                                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                                    QmiHandler.setName2(transmitHandler, "BlackFrameDetectionUtil_getBitmapFromSurfaceView");
                                    C15877063k.LIZIZ(surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, r2, transmitHandler);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.bro.ut.bla4", "gbitfsurv", "java/lang/Exception", ProfileManager.VERSION);
                                    aLambdaS226S0300000_3.invoke(null);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("getBitmapFromSurfaceView Exception: ");
                                    sb.append(e2);
                                    ALogger.e("BlackFrameDetectionUtil", StringBuilderCache.release(sb));
                                }
                            }
                        });
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("livesdk_live_broadcast_livecore_black_frame: ");
                        sb.append(map);
                        ALogger.e("BlackFrameDetectionUtil", StringBuilderCache.release(sb));
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_broadcast_livecore_black_frame", map, Room.class);
                    }
                } else {
                    int i3 = intRef.element << 1;
                    map2.put(Long.valueOf(room.getId()), Integer.valueOf(i3));
                    map.put("black_frame_flag", String.valueOf(i3));
                    map.put("is_black_frame", FreeSpaceBox.TYPE);
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_broadcast_livecore_black_frame", map, Room.class);
                }
                C15877063k.LIZ(room, i, map);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.bro.ut.bla4", "blafradet6", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("blackFrame Exception: ");
                sb2.append(e2);
                ALogger.e("BlackFrameDetectionUtil", StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isBitmapMostlyBlack: ");
            sb3.append(map);
            ALogger.e("BlackFrameDetectionUtil", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void updateVideoDirection(boolean z, int i) {
        super.updateVideoDirection(z, i);
        updatePublicScreenHeight("updateVideoDirection");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$holdCommonWidgetStyle$21(IMicRoomService iMicRoomService, CallScope callScope) {
        callScope.on(2, new ARunnableS145S0000000_3(1));
        return callScope.onDefault(new ARunnableS145S0200000_3(this, iMicRoomService, 0));
    }

    @Override // X.InterfaceC15859062s
    public void onPushStreamQuality(long j, long j2) {
        if (getRoom() != null && getRoom().getStreamType() == LiveMode.AUDIO) {
            onLiveStreamPushKbps(j2);
        } else {
            onLiveStreamPushKbps(j);
        }
    }

    private void adjustAudioKtvMessageHeight(boolean z, boolean z2) {
        if (this.isKtvLoaded && this.mKtvContainer != null && isAudioLiveMode() && this.mPkShow) {
            this.dataCenter.lambda$put$1("data_is_score_open_targety", Float.valueOf(this.mKtvTargetY));
            updatePublicScreenHeight("AudioKtv");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void holdCommonWidgetStyle(View view, IMicRoomService iMicRoomService) {
        super.holdCommonWidgetStyle(view, iMicRoomService);
        if (iMicRoomService != null) {
            this.mWidgetManager.EV(iMicRoomService.getMicRoomAnchorTimeControlWidget(), false, false);
            this.mWidgetManager.vV(R.id.qyl, iMicRoomService.getMicRoomCountDownWidget());
            AwemePaasTargetUtilsKt.call(new AObjectS183S0200000_3(this, iMicRoomService, 2));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP1Widgets(Room room, final Function0<Unit> function0) {
        super.loadChildP1Widgets(room, function0);
        if (this.enableFragmentReset.booleanValue()) {
            this.descriptorLoadOperator.LIZJ(new Runnable() { // from class: X.062g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
            return;
        }
        C1544105uO c1544105uO = this.descriptorLoadOperator;
        if (c1544105uO == null) {
            return;
        }
        c1544105uO.LIZJ(new Runnable() { // from class: X.05vf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.b.enableComponentXFragmentTaskFix.booleanValue()) {
                    this.b.afterP1Task();
                }
                function0.invoke();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP2Widgets(Room room, final Function0<Unit> function0) {
        super.loadChildP2Widgets(room, function0);
        if (this.enableFragmentReset.booleanValue()) {
            this.descriptorLoadOperator.LIZLLL(new Runnable() { // from class: X.062f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            C1544105uO c1544105uO = this.descriptorLoadOperator;
            if (c1544105uO != null) {
                c1544105uO.LIZLLL(new Runnable() { // from class: X.05ve
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.b.enableComponentXFragmentTaskFix.booleanValue()) {
                            this.b.afterP2Task();
                        }
                        function0.invoke();
                    }
                });
            }
        }
        bindBackupSeiAnchorManager(room);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean onSingleTapConfirmed(MotionEvent motionEvent, Boolean bool) {
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null) {
            IFocusContext value = roomContextXo1.go1().getValue();
            if (value != null && bool.booleanValue()) {
                return value.fe(motionEvent);
            }
            return super.onSingleTapConfirmed(motionEvent, bool);
        }
        return super.onSingleTapConfirmed(motionEvent, bool);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
        try {
            super.showNow(fragmentManager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.int3.anc24", "snow", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("AbsInteractionFragment", e);
            if (fragmentManager.findFragmentByTag(str) == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(this, str);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            }
            ALogger.e("AbsInteractionFragment", "fragment AbsInteractionFragment is already added");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildOtherWidgets(Room room, final Function0<Unit> function0) {
        super.loadChildOtherWidgets(room, function0);
        if (C1626690sK8.LIZ.getValue().LIZ()) {
            this.mWidgetManager.load(R.id._0vn_res_0x7f0aaede, ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getTopAtmosphereEffectWidget());
        }
        if (this.enableFragmentReset.booleanValue()) {
            this.descriptorLoadOperator.LIZ(new AnonymousClass0624(this, function0));
            return;
        }
        C1544105uO c1544105uO = this.descriptorLoadOperator;
        if (c1544105uO == null) {
            return;
        }
        c1544105uO.LIZ(new Runnable() { // from class: X.05vg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.b.enableComponentXFragmentTaskFix.booleanValue()) {
                    this.b.afterPOtherTask();
                }
                function0.invoke();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onTalkRoomCaptureAudioStateChanged(boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_show", Boolean.valueOf(z));
        C0CB7.LJLJJL("audio_capture_notification_show_status_changed", linkedHashMap);
        if (LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR.INSTANCE.getValue().booleanValue()) {
            if (z2) {
                if (z) {
                    Lazy<AudioLiveNotificationManager> lazy = AudioLiveNotificationManager.LJFF;
                    C1567405y9.LIZ().LJII();
                    return;
                } else {
                    Lazy<AudioLiveNotificationManager> lazy2 = AudioLiveNotificationManager.LJFF;
                    C1567405y9.LIZ().getClass();
                    AudioLiveNotificationManager.LIZIZ();
                    return;
                }
            }
            if (z) {
                Lazy<AudioLiveNotificationManager> lazy3 = AudioLiveNotificationManager.LJFF;
                C1567405y9.LIZ().LJI();
            } else {
                Lazy<AudioLiveNotificationManager> lazy4 = AudioLiveNotificationManager.LJFF;
                C1567405y9.LIZ().LIZ();
            }
        }
    }

    @Override // X.InterfaceC1439650nSS
    public void showFilterName(String str, boolean z) {
        if (isViewValid() && !TextUtils.isEmpty(str)) {
            this.mFilterText.setText(str);
            if (z) {
                if (this.l2RAnimationSet == null) {
                    this.l2RAnimationSet = generateAnimationSet(true);
                } else {
                    this.mFilterLayout.clearAnimation();
                }
                this.mFilterLayout.startAnimation(this.l2RAnimationSet);
                return;
            }
            if (this.r2LAnimationSet == null) {
                this.r2LAnimationSet = generateAnimationSet(false);
            } else {
                this.mFilterLayout.clearAnimation();
            }
            this.mFilterLayout.startAnimation(this.r2LAnimationSet);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void flingView(boolean z, boolean z2) {
        if (z) {
            ((C15874063h) ViewModelProviders.of(this).get(C15874063h.class)).a.setValue(new AnonymousClass0639(this.mInteractLayout.getWidth(), false, z2));
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.decorationView.animate();
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = this.mFilterLayout.animate();
            if (z2) {
                viewPropertyAnimatorAnimate.alpha(0.0f);
                viewPropertyAnimatorAnimate2.alpha(0.0f);
            } else {
                viewPropertyAnimatorAnimate.x(this.mInteractLayout.getWidth());
                viewPropertyAnimatorAnimate2.x(this.mInteractLayout.getWidth());
            }
            viewPropertyAnimatorAnimate.setDuration(200L).setInterpolator(new C1576205zZ()).start();
            viewPropertyAnimatorAnimate2.setDuration(200L).setInterpolator(new C1576205zZ()).start();
            return;
        }
        ((C15874063h) ViewModelProviders.of(this).get(C15874063h.class)).a.setValue(new AnonymousClass0639(0.0f, true, z2));
        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = this.decorationView.animate();
        ViewPropertyAnimator viewPropertyAnimatorAnimate4 = this.mFilterLayout.animate();
        if (z2) {
            viewPropertyAnimatorAnimate3.alpha(1.0f);
            viewPropertyAnimatorAnimate4.alpha(1.0f);
        } else {
            viewPropertyAnimatorAnimate3.x(0.0f);
            viewPropertyAnimatorAnimate4.x(0.0f);
        }
        viewPropertyAnimatorAnimate3.setDuration(200L).setInterpolator(new C1576205zZ()).start();
        viewPropertyAnimatorAnimate4.setDuration(200L).setInterpolator(new C1576205zZ()).start();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void parseStreamControlMessage(String str, C062L c062l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStreamControlMessage type: ");
        sb.append(c062l.LIZ);
        sb.append(", mIsAnchor: true");
        ALogger.d("AbsInteractionFragment", StringBuilderCache.release(sb));
        if (isAnchorMessage(c062l.LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleStreamControlMessage onLiveSdkParamsIssue mLiveStream: ");
            sb2.append(this.mLiveStream);
            ALogger.d("AbsInteractionFragment", StringBuilderCache.release(sb2));
            if (this.mLiveStream != null) {
                if (C062R.LIZ.getValue().booleanValue()) {
                    if ("push_changeUrl".equals(c062l.LIZIZ)) {
                        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), c062l.LIZJ).getAsJsonObject();
                        if (asJsonObject.has("sdk_params")) {
                            JsonObject asJsonObject2 = GsonProtectorUtils.parse(new JsonParser(), asJsonObject.get("sdk_params").getAsString()).getAsJsonObject();
                            if (asJsonObject2.has("changeUrl")) {
                                JsonObject asJsonObject3 = asJsonObject2.get("changeUrl").getAsJsonObject();
                                if (asJsonObject3.has("url")) {
                                    String asString = asJsonObject3.get("url").getAsString();
                                    com_bytedance_android_livesdk_chatroom_broadcast_interact_AnchorPortraitInteractionFragment_203363610_com_bytedance_android_live_pushstream_ILiveStream_stop(this.mLiveStream);
                                    this.mLiveStream.start(asString);
                                }
                            }
                        }
                    } else if ("push_changeClarity".equals(c062l.LIZIZ)) {
                        JsonObject asJsonObject4 = GsonProtectorUtils.parse(new JsonParser(), c062l.LIZJ).getAsJsonObject();
                        if (asJsonObject4.has("sdk_params")) {
                            JsonObject asJsonObject5 = GsonProtectorUtils.parse(new JsonParser(), asJsonObject4.get("sdk_params").getAsString()).getAsJsonObject();
                            if (asJsonObject5.has("changeClarity")) {
                                JsonObject asJsonObject6 = asJsonObject5.get("changeClarity").getAsJsonObject();
                                TEBundle tEBundle = new TEBundle();
                                setChangeClarityToTeBundle(tEBundle, asJsonObject6, "defaultBitrate");
                                setChangeClarityToTeBundle(tEBundle, asJsonObject6, "maxBitrate");
                                setChangeClarityToTeBundle(tEBundle, asJsonObject6, "minBitrate");
                                setChangeClarityToTeBundle(tEBundle, asJsonObject6, "height");
                                setChangeClarityToTeBundle(tEBundle, asJsonObject6, "width");
                                setChangeClarityToTeBundle(tEBundle, asJsonObject6, "fps");
                                this.mLiveStream.getLiveCore().updateSdkParams(tEBundle);
                            }
                        }
                    } else {
                        this.mLiveStream.K(str);
                    }
                } else {
                    this.mLiveStream.K(str);
                }
            }
            this.dataCenter.lambda$put$1("data_interact_anchor_param_change", str);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updateInteractAnchorParam(str);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleStreamControlMessage type is error: ");
        sb3.append(c062l.LIZ);
        ALogger.e("AbsInteractionFragment", StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareOtherChildWidgets(View view, Bundle bundle) {
        boolean z;
        boolean z2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.l34);
        InterfaceC639450Ovs interfaceC639450Ovs = this.mLiveStream;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.getLiveCore() != null) {
            C1555905wI c1555905wI = C1641106Ny.f;
            DataCenter dataCenter = this.dataCenter;
            c1555905wI.getClass();
            C1641106Ny c1641106NyLIZ = C1555905wI.LIZ(dataCenter);
            ((InterfaceC1702506eq) c1641106NyLIZ.b.LIZ(c1641106NyLIZ, C1641106Ny.g[0])).LIZLLL(this.mLiveStream.getLiveCore());
            this.dataContext.getLiveStream().LIZLLL(this.mLiveStream);
            C1564005xb c1564005xb = new C1564005xb();
            if ((C668970Q5s.LJJL().getType() & 2) > 0) {
                z = true;
            } else {
                z = false;
            }
            c1564005xb.LIZIZ(z);
            if ((C668970Q5s.LJJL().getType() & 1) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1564005xb.LIZJ(this.mLiveStream, z2);
            this.dataCenter.lambda$put$1("live_stream_info_sender_manager", c1564005xb.LIZ());
        }
        this.dataContext.getInteractionDataPrepared().setValue(this.mRoom);
        DescriptorList descriptorList = new DescriptorList();
        descriptorList.LJ().addAll(descriptorList.LJII());
        descriptorList.LIZLLL().addAll(descriptorList.LJIIIIZZ());
        descriptorList.LIZLLL().addAll(descriptorList.LJFF());
        descriptorList.LIZLLL().addAll(descriptorList.LJI());
        InterfaceC1561705xE interfaceC1561705xE = this.mComponentManager;
        LayerType layerType = C15821061g.LIZJ;
        interfaceC1561705xE.pj(layerType, descriptorList.LIZLLL(), false);
        this.mComponentManager.pj(C15821061g.LJ, descriptorList.LJ(), false);
        loadAnchorBizPanel();
        this.mPortrait2ndDelegate = (ViewLayerDelegate) this.mComponentManager.kj(layerType, LayerIndex.INDEX_2);
        Lazy<AudioLiveNotificationManager> lazy = AudioLiveNotificationManager.LJFF;
        C1567405y9.LIZ();
        bindBackupSeiAnchorManager(this.mRoom);
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).loadAnchorLinkContextWidget(this.mWidgetManager);
        loadDynamicWidget(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), false, false);
        boolean zCheckContinueLiveRoomLinkMic = checkContinueLiveRoomLinkMic();
        LiveMode liveMode = getLiveMode();
        LiveMode liveMode2 = LiveMode.VIDEO;
        if (liveMode == liveMode2 || getLiveMode() == LiveMode.AUDIO || (getLiveMode() == LiveMode.SCREEN_RECORD && C05GZ.LIZ.getValue().booleanValue())) {
            if (getLiveMode() != LiveMode.SCREEN_RECORD) {
                this.mLinkMultiControlWidget = ((IInteractService) ServiceManager.getService(IInteractService.class)).createLinkMultiControlWidget(new C0C5X() { // from class: X.0661
                    @Override // X.C0C5X
                    public final View LJJIJIIJIL() {
                        InterfaceC1574005zD interfaceC1574005zD = this.LIZ.mRadioWidget;
                        if (interfaceC1574005zD != null) {
                            return interfaceC1574005zD.LJJIJIIJIL();
                        }
                        return null;
                    }

                    @Override // X.C0C5X
                    public final View LLILL() {
                        InterfaceC1574005zD interfaceC1574005zD = this.LIZ.mRadioWidget;
                        if (interfaceC1574005zD != null) {
                            return interfaceC1574005zD.LLILL();
                        }
                        return null;
                    }

                    @Override // X.C0C5X
                    public final BaseLiveBackground m() {
                        InterfaceC1574005zD interfaceC1574005zD = this.LIZ.mRadioWidget;
                        if (interfaceC1574005zD != null) {
                            return interfaceC1574005zD.fi();
                        }
                        return null;
                    }

                    @Override // X.C0C5X
                    public final void LLILLIZIL(Widget widget) {
                        this.LIZ.mWidgetManager.unload(widget);
                    }

                    @Override // X.C0C5X
                    public final Widget n(int i, String str) {
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 3) {
                                    if (i != 5) {
                                        if (i != 9) {
                                            return null;
                                        }
                                        ((IInteractService) ServiceManager.getService(IInteractService.class)).getProfileCardOutService().getClass();
                                        C293010BTs c293010BTs = new C293010BTs();
                                        this.LIZ.mWidgetManager.load(R.id.s0e, (Widget) c293010BTs, false);
                                        return c293010BTs;
                                    }
                                    this.LIZ.reportInteractionData(new C066C() { // from class: X.066D
                                    });
                                    C0C3F videoTalkService = ((IInteractService) ServiceManager.getService(IInteractService.class)).getVideoTalkService();
                                    AnchorPortraitInteractionFragment anchorPortraitInteractionFragment = this.LIZ;
                                    MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidgetLJJ = videoTalkService.LJJ(anchorPortraitInteractionFragment.mVideoClientFactory, anchorPortraitInteractionFragment.mLiveStream);
                                    this.LIZ.mWidgetManager.load(R.id._4j1_res_0x7f0ac63c, (Widget) multiLinkVideoTalkRoomAnchorWidgetLJJ, false);
                                    return multiLinkVideoTalkRoomAnchorWidgetLJJ;
                                }
                                C0C3I audioTalkService = ((IInteractService) ServiceManager.getService(IInteractService.class)).getAudioTalkService();
                                FragmentManager childFragmentManager = this.LIZ.getChildFragmentManager();
                                AnchorPortraitInteractionFragment anchorPortraitInteractionFragment2 = this.LIZ;
                                C0C8F c0c8fA0 = audioTalkService.a0(childFragmentManager, anchorPortraitInteractionFragment2.mLiveStream, anchorPortraitInteractionFragment2.getRadioStateCallback());
                                this.LIZ.mWidgetManager.load(R.id.r_w_res_0x7f0a78ea, (Widget) c0c8fA0, false);
                                return c0c8fA0;
                            }
                            ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService().getClass();
                            InteractAudienceGuestWidget interactAudienceGuestWidget = new InteractAudienceGuestWidget();
                            this.LIZ.mWidgetManager.load(R.id.r_w_res_0x7f0a78ea, (Widget) interactAudienceGuestWidget, false);
                            return interactAudienceGuestWidget;
                        }
                        InterfaceC271210AdI interactAudienceService = ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService();
                        InterfaceC316240CLb interfaceC316240CLb = this.LIZ.mVideoClientFactory;
                        interactAudienceService.getClass();
                        InteractAudienceAnchorWidget interactAudienceAnchorWidget = new InteractAudienceAnchorWidget(interfaceC316240CLb, C0C58.LJIIL());
                        this.LIZ.mWidgetManager.load(R.id.r_w_res_0x7f0a78ea, (Widget) interactAudienceAnchorWidget, false);
                        return interactAudienceAnchorWidget;
                    }
                }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), Boolean.valueOf(zCheckContinueLiveRoomLinkMic));
            }
            this.mLinkWidgetDelegate.LIZ = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.062H
                @Override // X.InterfaceC20865516eA
                public final C20993716yq getLiveVideoClientFactory() {
                    return new C20993716yq(this.LIZ.mVideoClientFactory);
                }

                @Override // X.InterfaceC20865516eA
                public final void LIZ(LiveWidget liveWidget) {
                    this.LIZ.mWidgetManager.unload(liveWidget);
                }

                @Override // X.InterfaceC20865516eA
                public final void LIZIZ(Widget widget) {
                    if (widget == null) {
                        return;
                    }
                    this.LIZ.mWidgetManager.load(R.id.rnj, widget, false);
                }
            }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), Boolean.valueOf(zCheckContinueLiveRoomLinkMic), false);
        }
        this.mPkInteractControlWidget = ((IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)).createRevPkAudienceControlWidget(this.mVideoClientFactory, R.id.tfa);
        LiveMode liveModeMo325getStreamType = getRoom().getStreamType();
        LiveMode liveMode3 = LiveMode.SCREEN_RECORD;
        if (liveModeMo325getStreamType == liveMode3 && C15843062c.LIZ.getValue().LIZIZ() && !C05GZ.LIZ.getValue().booleanValue()) {
            this.mScreenLinkControlWidget = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createScreenControlWidget(new InterfaceC1448780nhB() { // from class: X.062E
                @Override // X.InterfaceC1448780nhB
                public final InterfaceC316240CLb getLiveVideoClientFactory() {
                    return this.LIZ.mVideoClientFactory;
                }

                @Override // X.InterfaceC1448780nhB
                public final Widget LIZ() {
                    if (this.LIZ.mVideoClientFactory == null) {
                        C0CF8.LJIJ("load_screen_live_widget_error", null);
                        return null;
                    }
                    Widget widgetCreateScreenLiveWidget = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createScreenLiveWidget(this.LIZ.mVideoClientFactory);
                    this.LIZ.mWidgetManager.load(R.id.wx7, widgetCreateScreenLiveWidget);
                    return widgetCreateScreenLiveWidget;
                }

                @Override // X.InterfaceC1448780nhB
                public final void LIZIZ(ScreenLiveLinkWidget screenLiveLinkWidget) {
                    this.LIZ.mWidgetManager.unload(screenLiveLinkWidget);
                }
            }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), null);
        }
        C1537505tK c1537505tK = C1537505tK.LIZ;
        if (c1537505tK.getValue().booleanValue()) {
            this.mMediaLinkControlWidget = ((IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class)).createRevMediaControlWidget(getRoom(), new C06AS() { // from class: X.062C
                @Override // X.C06AS
                public final void LIZ(LiveWidget liveWidget) {
                    this.LIZ.mWidgetManager.unload(liveWidget);
                }

                @Override // X.C06AS
                public final Widget LIZIZ(InterfaceC21054317Ko interfaceC21054317Ko) {
                    Widget widgetCreateMediaMultiAnchorWidget = ((IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class)).createMediaMultiAnchorWidget(this.LIZ.mVideoClientFactory, interfaceC21054317Ko);
                    this.LIZ.mWidgetManager.load(R.id.qof, widgetCreateMediaMultiAnchorWidget);
                    return widgetCreateMediaMultiAnchorWidget;
                }
            }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s32));
        }
        InterfaceC1588630rKk interfaceC1588630rKk = (InterfaceC1588630rKk) this.dataContext.Zm1().getValue();
        if (interfaceC1588630rKk != null) {
            interfaceC1588630rKk.wg0(new InterfaceC2350821GtR() { // from class: X.063E
                @Override // X.InterfaceC2350821GtR
                public final void LIZ() {
                    this.LIZ.mLiveStream.getLiveCore().startAudioPlayer();
                }

                @Override // X.InterfaceC2350821GtR
                public final C0P8U createPlayer() {
                    IAVPlayer iAVPlayerCreatePlayer;
                    InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ.mLiveStream;
                    if (interfaceC639450Ovs2 != null && (iAVPlayerCreatePlayer = interfaceC639450Ovs2.getLiveCore().createPlayer()) != null) {
                        return new C0P8U(iAVPlayerCreatePlayer);
                    }
                    return null;
                }
            });
        }
        RecyclableWidgetManager recyclableWidgetManager = this.mWidgetManager;
        C0WAJ c0waj = C1566205xx.LIZ;
        recyclableWidgetManager.vV(R.id.jx3, ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).getWidgetClass(1));
        if (isDylite() && !this.mRoom.isStar()) {
            this.stiFramework.tB(PopularCardIconModel.class);
        }
        this.mWidgetManager.load(new C1773106qE());
        this.mWidgetManager.load(new C063K());
        this.mWidgetManager.load(new C15976067f());
        if (LivePluginProperties.LIVE_FANS_GROUP.LIZ().booleanValue()) {
            this.mWidgetManager.EV(((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).getWidgetClass(4), false, false);
        }
        if (this.mLiveMode == LiveMode.THIRD_PARTY) {
            loadLiveRecordToolbarButton();
        }
        LiveMode liveMode4 = getLiveMode();
        LiveMode liveMode5 = LiveMode.MEDIA;
        if (liveMode4 != liveMode5) {
            this.mWidgetManager.load(R.id.l29, this.mLinkMultiControlWidget);
            this.mLinkWidgetDelegate.LIZJ(this.mWidgetManager, true);
        }
        if (getRoom().getStreamType() == liveMode3 && !C05GZ.LIZ.getValue().booleanValue()) {
            this.mWidgetManager.load(R.id.l3i, this.mScreenLinkControlWidget);
        }
        if (c1537505tK.getValue().booleanValue()) {
            this.mWidgetManager.load(R.id.l1t, this.mMediaLinkControlWidget);
        }
        this.mWidgetManager.load(R.id.l2__res_0x7f0a5167, this.mPkInteractControlWidget);
        boolean zLIZLLL = C277990AoE.LIZLLL(this.dataCenter);
        Room room = this.mRoom;
        if (room != null && !room.isMediaRoom() && zLIZLLL) {
            liveOptimizeStyleAdapterForDyOuter(view);
        }
        clearKtvContainerMargins();
        if (!C062A.LIZ("broadcast_has_used_long_press") && C062A.LIZIZ() < 3 && C1952607e5.LJFF(this.mRoom, true) && C061H.LIZ.getValue().booleanValue()) {
            ((InterfaceC1419010mvA) Single.timer(C15841062a.LIZ.getValue().LIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3(this, 106));
        }
        AdminRecordManager.LIZ(getActivity(), this.dataCenter);
        Gson gson = C937190aO2.LIZ;
        if (C063H.LIZJ(this.dataCenter)) {
            this.mWidgetManager.load(new LiveCommerceTipsWidget());
        }
        if (!C062U.LIZ.getValue().booleanValue() && getLiveMode() == liveMode2) {
            IFocusContext value = RoomContext.xo1(this.dataCenter).go1().getValue();
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.mLiveStream;
            if (interfaceC639450Ovs2 != null && value != null) {
                InterfaceC637670Ot0 interfaceC637670Ot0LJFF = interfaceC639450Ovs2.LJFF();
                if (value instanceof C639420Ovp) {
                    ((C639420Ovp) value).Zk1(interfaceC637670Ot0LJFF);
                }
            }
        }
        if ((getLiveMode() == liveMode2 || getLiveMode() == liveMode5) && C062W.LIZ.getValue().booleanValue()) {
            LiveAnchorPerformanceStrategyTask liveAnchorPerformanceStrategyTask = new LiveAnchorPerformanceStrategyTask(this.compositeSubscription, this.dataCenter);
            liveAnchorPerformanceStrategyTask.LIZIZ = new InterfaceC15858062r() { // from class: X.062N
                @Override // X.InterfaceC15858062r
                public final void LIZ(int i, String str) {
                    InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ.mLiveStream;
                    if (interfaceC639450Ovs3 != null) {
                        interfaceC639450Ovs3.a0(i, str);
                    }
                }
            };
            IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
            if (iPerformanceStrategyManager != null) {
                iPerformanceStrategyManager.registerPerformanceStrategyTask(100, liveAnchorPerformanceStrategyTask);
            }
        }
        getLiveMode();
        this.mWidgetManager.load(((IInteractService) ServiceManager.getService(IInteractService.class)).createLiveAwemePlayControlWidghet(getChildFragmentManager(), this.mLiveStream));
        IRoomEnterDegradeHelper iRoomEnterDegradeHelperNewRoomEnterDegradeHelper = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newRoomEnterDegradeHelper(this.dataCenter, this.mRoom.getRoomId());
        if (iRoomEnterDegradeHelperNewRoomEnterDegradeHelper != null) {
            iRoomEnterDegradeHelperNewRoomEnterDegradeHelper.trigger();
        }
        loadZoom();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP0Widgets(Room room, boolean z, Function0<Unit> function0) {
        realLoadP0Widget(room, z, function0);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void reportLiveEndMonitor(String str, int i, String str2) {
        C061U c061u = this.mLiveBroadcastFragment;
        if (c061u != null) {
            c061u.reportLiveEndMonitor(str, i, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTips$25(View view, View view2, View view3) {
        this.mFilterLayout.setVisibility(8);
        if (view != null) {
            view.setVisibility(8);
        }
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.mFilterLayout.setClickable(false);
    }

    private void setChangeClarityToTeBundle(TEBundle tEBundle, JsonObject jsonObject, String str) {
        if (jsonObject.has(str)) {
            tEBundle.setInt(str, jsonObject.get(str).getAsInt());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void hideInteractLayout(boolean z, boolean z2, boolean z3) {
        boolean z4;
        super.hideInteractLayout(z, z2, z3);
        if (!isScreenPortrait() && !z2) {
            return;
        }
        if (z3 && isScreenPortrait()) {
            z4 = true;
        } else {
            z4 = false;
        }
        flingView(z, z4);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        addOnTouchEventListener(this.rootViewTouchListener);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bb0, viewGroup, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
        C1567305y8 c1567305y8;
        InterfaceC1526005rT interfaceC1526005rT;
        ViewLayerDelegate<C1567305y8> viewLayerDelegate = this.mPortrait2ndDelegate;
        if (viewLayerDelegate != null && (c1567305y8 = this.mLiveLayerContext) != null && (interfaceC1526005rT = (InterfaceC1526005rT) viewLayerDelegate.LJ(c1567305y8.getElementList().getPortraitRightBottomBanner(), InterfaceC1526005rT.class)) != null) {
            interfaceC1526005rT.updateSmallIllegalDialog(z, charSequence, charSequence2);
        }
    }

    private void realLoadP0Widget(Room room, boolean z, final Function0<Unit> function0) {
        super.loadChildP0Widgets(room, z, function0);
        loadLiveStreamData();
        this.dataContext.getInteractionDataPrepared().setValue(this.mRoom);
        if (this.enableFragmentReset.booleanValue()) {
            this.descriptorLoadOperator.LIZIZ(new Runnable() { // from class: X.062S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                    this.b.doOnP0Loaded();
                }
            });
            return;
        }
        C1544105uO c1544105uO = this.descriptorLoadOperator;
        if (c1544105uO == null) {
            return;
        }
        c1544105uO.LIZIZ(new Runnable() { // from class: X.05yL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
                this.b.afterP0Task();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        IFocusContext value = RoomContext.xo1(this.dataCenter).go1().getValue();
        if (value != null && Math.abs(f) < Math.abs(f2)) {
            return value.onScroll(motionEvent, motionEvent2, f, f2);
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (motionEvent == null || motionEvent2 == null || this.mLiveMode.isStreamingBackground) {
            return false;
        }
        float x = motionEvent2.getX() - motionEvent.getX();
        float y = motionEvent2.getY() - motionEvent.getY();
        if (Math.abs(x) >= Math.abs(y) && Math.abs(f) >= 100.0f) {
            z = true;
        } else {
            z = false;
        }
        if (Math.abs(y) >= 100.0f) {
            Math.abs(f2);
        }
        if (z) {
            if (LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLZL(C1431860nFt.LIZ) > 0) {
                ToastUtil.centerToast(R.string.__res_0x7f1195db);
                return false;
            }
            return onAnchorFling(x);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public RoomState buildRoomState(Bundle bundle, Room room, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, boolean z) {
        return ConvertorKt.LIZLLL(true, isScreenPortrait(), bundle, room, map, map2, map3, z);
    }
}
