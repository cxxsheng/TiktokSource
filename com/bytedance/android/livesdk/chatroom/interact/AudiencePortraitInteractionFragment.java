package com.bytedance.android.livesdk.chatroom.interact;

import X.AbstractC1554105w0;
import X.AbstractC1579410r5s;
import X.AnonymousClass0600;
import X.AnonymousClass0602;
import X.AnonymousClass0606;
import X.AnonymousClass0608;
import X.AnonymousClass0609;
import X.AnonymousClass0610;
import X.AnonymousClass0639;
import X.AnonymousClass0665;
import X.AnonymousClass0798;
import X.C04NB;
import X.C04SA;
import X.C04YG;
import X.C060A;
import X.C060B;
import X.C060C;
import X.C060E;
import X.C060X;
import X.C061K;
import X.C061L;
import X.C061M;
import X.C061Q;
import X.C06AS;
import X.C06EZ;
import X.C06M4;
import X.C06N2;
import X.C06OH;
import X.C06VI;
import X.C06WE;
import X.C07NN;
import X.C07PA;
import X.C07U5;
import X.C0C5J;
import X.C0C5X;
import X.C0CB7;
import X.C0Q4F;
import X.C0ZL5;
import X.C1116204Ib;
import X.C1127404Mj;
import X.C1143804Sr;
import X.C1415705Zg;
import X.C1486070ofK;
import X.C14NB;
import X.C1503405np;
import X.C1534205sn;
import X.C1537505tK;
import X.C1544105uO;
import X.C1550005vL;
import X.C1552805vn;
import X.C1553405vt;
import X.C1558305wg;
import X.C1560805x5;
import X.C1564205xd;
import X.C1566205xx;
import X.C1567205y7;
import X.C1567305y8;
import X.C1567405y9;
import X.C1570005yZ;
import X.C1573505z8;
import X.C1575905zW;
import X.C1576205zZ;
import X.C1576505zc;
import X.C1577205zj;
import X.C1578405zv;
import X.C1578505zw;
import X.C1578605zx;
import X.C1578705zy;
import X.C15821061g;
import X.C1587250rIW;
import X.C15874063h;
import X.C16027069e;
import X.C1621630sBy;
import X.C1624800sH5;
import X.C1626690sK8;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1634230sWI;
import X.C1641006Nx;
import X.C1697606e3;
import X.C1713006gX;
import X.C1732906jk;
import X.C1756906nc;
import X.C1774606qT;
import X.C1808606vx;
import X.C18510076r;
import X.C1EL5;
import X.C2359291HGy;
import X.C270180Abd;
import X.C274780Aj3;
import X.C276610Am0;
import X.C277990AoE;
import X.C278020AoH;
import X.C285200Azr;
import X.C307960BvT;
import X.C668970Q5s;
import X.C670270QAs;
import X.C672110QHu;
import X.C903530ZPw;
import X.C920810Zxc;
import X.C937190aO2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1448780nhB;
import X.InterfaceC1546405ul;
import X.InterfaceC1548905vA;
import X.InterfaceC1560205wz;
import X.InterfaceC1561705xE;
import X.InterfaceC1578305zu;
import X.InterfaceC1579420r5t;
import X.InterfaceC15859062s;
import X.InterfaceC1616790s4A;
import X.InterfaceC20865516eA;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import X.RunnableC1578205zt;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.ARunnableS342S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveLinkWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.setting.LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_GUEST;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget;
import com.bytedance.android.livesdk.castscreen.api.CastScreenDependence;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.LinkWidgetDelegate;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$GuideType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.VideoTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.config.LINK_INTERCEPT_DISPOSED_ROOMS;
import com.bytedance.android.livesdk.config.LIVE_FANS_GROUP_GUIDE_SHARE;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_ENABLE_LINKMIC;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_SMOOTH_ENTER_ROOM;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.drawer.LiveDrawerContainerDialog;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdk.widget.MagicGestureActivityAudienceWidget;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class AudiencePortraitInteractionFragment extends AbsAudienceInteractionFragment implements InterfaceC15859062s {
    public static final List<String> FOLLOW_SCENES = Arrays.asList("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public Disposable cd;
    public View decorationView;
    public InterfaceC1578305zu drawerDialogFragment;
    public C1553405vt gamePortraitDelegate;
    public Disposable gestureBehaviorDisposable;
    public boolean hasSendLeaveMsg;
    public View highlightView;
    public boolean isNestedOutside;
    public boolean isPreLoadedLinkWidget;
    public boolean isScreenCastLoaded;
    public View mAudioKtvContainer;
    public int mBottomShadowVisibility;
    public FrameLayout mCleanScreenContainer;
    public ViewGroup mContainer;
    public View mKtvContainer;
    public boolean mKtvLyricsShow;
    public PaidSceneState mLastPaidSceneState;
    public View mNormalInteractWindowContainer;
    public View mPaidProfileCardContainer;
    public View mRadioViewContainer;
    public View mRootView;
    public Runnable mShowModeCheckTipTask;
    public C06N2 mSlideGuideView;
    public View mTopCloseView;
    public int mTopShadowVisibility;
    public View mVideoTalkRoomContainer;
    public Runnable mZoomTask;
    public Integer playerOriginGravity;
    public boolean scrollOptOpen;
    public InterfaceC1548905vA settingDialog;
    public View shadowLayoutOfBottomView;
    public View shadowLayoutOfTopView;
    public AbstractC1579410r5s<AnonymousClass0609> shadowViewVisibilityHelper;
    public LiveVerticalViewPager viewPager;
    public double scrollableAngle = -1.0d;
    public double tanValue = 1.0d;
    public View.OnTouchListener rootViewTouchListener = new ATListenerS614S0100000_3((Object) this, 5);
    public CompositeDisposable compositeDisposable = new CompositeDisposable();
    public boolean loadRevControlWidgetInP0 = false;
    public int duration = CameraPositionSearchWaitTime.DEFAULT;
    public boolean isPreloadedMultiLink = false;
    public InterfaceC1546405ul gameDelegateCallback = new InterfaceC1546405ul() { // from class: X.0607
    };

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void adjustTextMarginForReplayRoom() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public View getOrientationSwitch() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/interact/AudiencePortraitInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AudiencePortraitInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public boolean isAudiencePortrait() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isEnableTextMessageWidgetSlide() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public boolean isPortraitView() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public boolean isScreenPortrait() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public /* bridge */ /* synthetic */ void loadLiveStreamData() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void hideFloatFragment() {
        super.hideFloatFragment();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onPaidLiveDeliveryStateChanged() {
        checkAndUpdateCastScreenEntry();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void reloadOtherWidget() {
        super.reloadOtherWidget();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP1Task() {
        ALogger.i("COMPONENTX_AFTER", "afterP1Task AudiencePortraitInteractionFragment");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP2Task() {
        ALogger.i("COMPONENTX_AFTER", "afterP2Task AudiencePortraitInteractionFragment");
    }

    private void hideInteractViewForPaidLive() {
        if (this.mRoom.isLiveTypeAudio()) {
            setAudioContainerGone();
        } else {
            setLinkMultiContainerGone();
        }
    }

    private boolean isMobileGameLive() {
        if (getLiveMode() == LiveMode.SCREEN_RECORD) {
            return true;
        }
        return false;
    }

    private void showInteractViewForPaidLive() {
        if (this.mRoom.isLiveTypeAudio()) {
            setAudioContainerVisible();
        } else {
            setLinkMultiContainerVisible();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void endOtherLoad() {
        ALogger.i("COMPONENTX_END", "endOtherLoad AudiencePortraitInteractionFragment");
        afterPOtherTask();
        super.endOtherLoad();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public int getExtraGiftBottomMargin() {
        if (PadConfigUtils.LIZJ()) {
            return getExtraGiftBottomMarginForPad();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isNeedStatusBarAdapt() {
        return DigHoleScreenUtil.LIZIZ(getContext(), true, false);
    }

    private void registerEvent() {
        registerRxBus(C1415705Zg.class, new AConsumerS91S0100000_3((Object) this, 118));
        if (LIVE_PAID_LIVE_ENABLE_LINKMIC.INSTANCE.getValue().booleanValue()) {
            registerPaidLiveEvent();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public GameAbsInteractionDelegate createGameInteractionDelegate() {
        C1553405vt c1553405vt = this.gamePortraitDelegate;
        if (c1553405vt != null) {
            c1553405vt.LIZJ();
        }
        C1553405vt c1553405vt2 = new C1553405vt(this.dataContext, this.dataCenter, this.gameDelegateCallback);
        this.gamePortraitDelegate = c1553405vt2;
        return c1553405vt2;
    }

    /* renamed from: hideClearScreenModeCheckTips, reason: merged with bridge method [inline-methods] */
    public void lambda$autoDismissTips$3() {
        C06N2 c06n2 = this.mSlideGuideView;
        if (c06n2 != null) {
            c06n2.LJ();
            TimonTransmit.android_view_View_postDelayed(this.mContainer, new Runnable() { // from class: X.05zp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AudiencePortraitInteractionFragment audiencePortraitInteractionFragment;
                    C06N2 c06n22;
                    if (this.a.isViewValid() && (c06n22 = (audiencePortraitInteractionFragment = this.a).mSlideGuideView) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(audiencePortraitInteractionFragment.mContainer, c06n22);
                        this.a.mSlideGuideView.LIZIZ();
                        this.a.mSlideGuideView = null;
                    }
                }
            }, 320L);
        }
        C1774606qT.LIZIZ().LIZLLL();
        CleanScreenABUtils.onSlideTipHide();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void hideInteractionView() {
        if (LiveComponentStrategySwitch.enable()) {
            super.hideInteractionView();
        }
        InterfaceC1561705xE interfaceC1561705xE = this.mComponentManager;
        if (interfaceC1561705xE != null) {
            interfaceC1561705xE.release();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        super.onResume();
        if (PadConfigUtils.LIZJ() && getActivity() != null && (window = getActivity().getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setInteractionVisibility() {
        ViewGroup viewGroup = this.mContainer;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            this.mContainer.setVisibility(8);
        }
    }

    private void handleLastKeyFrameSei() {
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null) {
            return;
        }
        String value = currentClient.getEventHub().getLastKeyFrameSei().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call handleLastKeyFrameSei with lastKeyFrameSei = ");
        sb.append(value);
        C0Q4F.LJ("SEI", StringBuilderCache.release(sb));
        C061L c061l = this.mLinkMultiControlWidget;
        if (c061l != null && value != null) {
            ((C0C5J) c061l).onSei(value);
        }
    }

    private void resetKtvContainerPosition() {
        if (isAudioLiveMode()) {
            this.mKtvTargetY = C1621630sBy.LIZJ(316.0f);
        } else {
            this.mKtvTargetY = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c39);
        }
        this.mKtvContainer.setY(this.mKtvTargetY);
        ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), null);
    }

    private void setAudioContainerGone() {
        View view = this.mNormalInteractWindowContainer;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.mRadioViewContainer;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.mAudioKtvContainer;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.mKtvContainer;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("paid_live_hidden_link_multi_view", Boolean.TRUE);
        }
    }

    private void setAudioContainerVisible() {
        View view = this.mNormalInteractWindowContainer;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.mRadioViewContainer;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.mAudioKtvContainer;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.mKtvContainer;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("paid_live_hidden_link_multi_view", Boolean.FALSE);
        }
    }

    private void setLinkMultiContainerGone() {
        View view = this.mNormalInteractWindowContainer;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.mVideoTalkRoomContainer;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.mPaidProfileCardContainer;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("paid_live_hidden_link_multi_view", Boolean.TRUE);
        }
    }

    private void setLinkMultiContainerVisible() {
        View view = this.mNormalInteractWindowContainer;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.mVideoTalkRoomContainer;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.mPaidProfileCardContainer;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("paid_live_hidden_link_multi_view", Boolean.FALSE);
        }
    }

    public void clearKtvContainerMargins() {
        View view = this.mKtvContainer;
        if (view == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.addRule(3, 0);
        layoutParams.setMargins(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mKtvContainer, layoutParams);
        this.mKtvContainer.setTop(0);
        resetKtvContainerPosition();
        this.mKtvContainer.bringToFront();
    }

    public void initFansGroupShareGuide() {
        IShareGuideService iShareGuideService;
        if (LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue() && C1713006gX.LIZLLL().LIZIZ() != null && (iShareGuideService = (IShareGuideService) C1713006gX.LIZLLL().LIZIZ().LIZ(IShareGuideService.class)) != null) {
            this.mWidgetManager.load(iShareGuideService.getShareGuideWidget());
        }
    }

    public void initFeedbackWidget() {
        try {
            Widget widgetCreateLiveAwemePlayControlWidghet = ((IInteractService) ServiceManager.getService(IInteractService.class)).createLiveAwemePlayControlWidghet(getChildFragmentManager(), this.mLiveStream);
            if (this.mWidgetManager != null) {
                this.mWidgetManager.load(widgetCreateLiveAwemePlayControlWidghet);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.int3.aud9", "infeewid", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC1578305zu interfaceC1578305zu = this.drawerDialogFragment;
        if (interfaceC1578305zu != null) {
            interfaceC1578305zu.closeContainer();
        }
        Disposable disposable = this.gestureBehaviorDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.gestureBehaviorDisposable.dispose();
        }
        InterfaceC1548905vA interfaceC1548905vA = this.settingDialog;
        if (interfaceC1548905vA != null) {
            interfaceC1548905vA.dismissDialog();
            this.settingDialog = null;
        }
        this.compositeDisposable.clear();
    }

    private boolean calcMessageHeight() {
        View view;
        int i;
        C1558305wg c1558305wg = (C1558305wg) this.dataCenter.get("cmd_data_interact_public_screen_height_change", (String) null);
        if (c1558305wg == null || (view = this.mRootView) == null || this.mKtvContainer == null) {
            return false;
        }
        int height = view.getHeight();
        if (((Boolean) this.dataCenter.get("data_is_score_open", (String) Boolean.FALSE)).booleanValue()) {
            i = R.dimen.__res_0x7f070c51;
        } else {
            i = R.dimen.__res_0x7f070c50;
        }
        if (height >= ((int) this.mKtvTargetY) + C1621630sBy.LJIIIIZZ(i) + c1558305wg.LIZ + C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(this.mIsAnchor))) {
            return false;
        }
        return true;
    }

    private boolean checkAllInteractViewGone() {
        if (this.mRoom.isLiveTypeAudio()) {
            View view = this.mNormalInteractWindowContainer;
            if (view != null && view.getVisibility() == 0) {
                return false;
            }
            View view2 = this.mRadioViewContainer;
            if (view2 != null && view2.getVisibility() == 0) {
                return false;
            }
            View view3 = this.mAudioKtvContainer;
            if (view3 != null && view3.getVisibility() == 0) {
                return false;
            }
            View view4 = this.mKtvContainer;
            if (view4 != null && view4.getVisibility() == 0) {
                return false;
            }
            return true;
        }
        View view5 = this.mNormalInteractWindowContainer;
        if (view5 != null && view5.getVisibility() == 0) {
            return false;
        }
        View view6 = this.mVideoTalkRoomContainer;
        if (view6 != null && view6.getVisibility() == 0) {
            return false;
        }
        View view7 = this.mPaidProfileCardContainer;
        if (view7 != null && view7.getVisibility() == 0) {
            return false;
        }
        return true;
    }

    private boolean enableActivityBanner() {
        boolean z;
        Room room;
        RoomAuthStatus roomAuthStatus;
        Room room2 = this.mRoom;
        if (room2 != null && (roomAuthStatus = room2.mRoomAuthStatus) != null && roomAuthStatus.enableBanner()) {
            z = true;
        } else {
            z = false;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            if (!z || ((Integer) dataCenter.get("data_activity_banner_number", (String) 0)).intValue() <= 0) {
                return false;
            }
        } else if (!z) {
            return false;
        }
        if (C277990AoE.LIZLLL(this.dataCenter) || ((room = this.mRoom) != null && room.isMediaRoom())) {
            return true;
        }
        return false;
    }

    private int getExtraGiftBottomMarginForPad() {
        DataCenter dataCenter;
        C672110QHu c672110QHu;
        if (OrientationUtils.LJIIL() || (dataCenter = this.dataCenter) == null || (c672110QHu = (C672110QHu) dataCenter.get("cmd_multi_state_change", (String) null)) == null) {
            return 0;
        }
        boolean z = true;
        if (c672110QHu.LJ != 1) {
            z = false;
        }
        int i = c672110QHu.LJII;
        boolean zBooleanValue = ((Boolean) this.dataCenter.get("cmd_multi_room_pk_state_change", (String) Boolean.FALSE)).booleanValue();
        if (z) {
            if (!zBooleanValue && i == 4) {
                return C1621630sBy.LIZJ(56.0f);
            }
            if (z) {
                if (!zBooleanValue) {
                    if (i == 3) {
                        return C1621630sBy.LIZJ(12.0f);
                    }
                } else if (i >= 3) {
                    return C1621630sBy.LIZJ(56.0f);
                }
            }
        }
        return 0;
    }

    private void registerGestureLayoutListener() {
        RoomContext roomContext = this.dataContext;
        if (roomContext != null && this.mGestureDetectLayout != null) {
            InterfaceC1616790s4A<C1575905zW> interfaceC1616790s4AIo1 = roomContext.io1();
            if (interfaceC1616790s4AIo1 != null) {
                this.gestureBehaviorDisposable = interfaceC1616790s4AIo1.onEvent().subscribe(new AConsumerS91S0100000_3((Object) this, 119), new AConsumerS174S0000000_3(7));
            }
            RoomContext roomContext2 = this.dataContext;
            List<C1575905zW> list = roomContext2.z9;
            roomContext2.z9 = null;
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    lambda$registerGestureLayoutListener$1(list.get(i));
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP0Task() {
        ALogger.i("COMPONENTX_AFTER", "afterP0Task AudiencePortraitInteractionFragment");
        C0Q4F.LIZLLL("AbsInteractionFragment", "step =  afterP0Task");
        InterfaceC1561705xE interfaceC1561705xE = this.mComponentManager;
        LayerType layerType = C15821061g.LIZJ;
        this.mPortrait2ndDelegate = (ViewLayerDelegate) interfaceC1561705xE.kj(layerType, LayerIndex.INDEX_2);
        if (this.loadRevControlWidgetInP0) {
            ALogger.i("MultiLinkPreloadWidget", "load revControlWidget in P0");
            loadLinkRevControlWidget(this.rootView, true, true);
        }
        preloadMultiComp(this.mRoom, "afterP0Task");
        RoomContext roomContext = this.dataContext;
        if (roomContext != null && roomContext.LLFZ() && isPortraitView() && LiveComponentStrategySwitch.enableVSStrategy() && !this.isScreenCastLoaded) {
            CastScreenDependence castScreenDependence = new CastScreenDependence();
            this.isScreenCastLoaded = true;
            this.mComponentManager.rj(layerType, castScreenDependence.LIZJ());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Disposable disposable = this.cd;
        if (disposable != null) {
            disposable.dispose();
        }
        removeOnTouchEventListener(this.rootViewTouchListener);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("DATA_IS_HIDE_INTERACTION", Boolean.FALSE);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updateInteractLayoutShow(false);
        }
        if (CleanScreenABUtils.useNewReset() && CleanScreenABUtils.enableNewClear(this.mIsAnchor)) {
            C06WE.LJIIJ();
        }
        ViewGroup viewGroup = this.mContainer;
        if (viewGroup != null) {
            Runnable runnable = this.mShowModeCheckTipTask;
            if (runnable != null) {
                TimonTransmit.android_view_View_removeCallbacks(viewGroup, runnable);
            }
            Runnable runnable2 = this.mZoomTask;
            if (runnable2 != null) {
                TimonTransmit.android_view_View_removeCallbacks(this.mContainer, runnable2);
            }
        }
        super.onDestroyView();
    }

    private void registerPaidLiveEvent() {
        C07PA c07paLIZLLL = C07NN.LIZLLL(this.dataCenter);
        C07U5 c07u5Rg = c07paLIZLLL.rg(PaidSceneEnum.PAID_ROOM);
        if (c07u5Rg != null && c07u5Rg.al1() != null) {
            if (c07u5Rg.al1().getValue() != null) {
                onPaidSceneStateChange(c07u5Rg.al1().getValue());
            }
            ((InterfaceC918970Zue) c07u5Rg.al1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3((Object) this, 116));
        }
        C07U5 c07u5Rg2 = c07paLIZLLL.rg(PaidSceneEnum.SUBSCRIBE_ROOM);
        if (c07u5Rg2 != null && c07u5Rg2.al1() != null) {
            if (c07u5Rg2.al1().getValue() != null) {
                onPaidSceneStateChange(c07u5Rg2.al1().getValue());
            }
            ((InterfaceC918970Zue) c07u5Rg2.al1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3((Object) this, 116));
        }
    }

    private Boolean shouldDisableGestureForVrLive() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 == null) {
            return Boolean.FALSE;
        }
        boolean z5 = false;
        if (roomContextXo1.getRoom().getValue().isVrRoom() || isInVrSubCamera(this.dataCenter).booleanValue() || (C1756906nc.LJIIJJI() != null && C1756906nc.LJIIJJI().LJIILL(this.dataCenter))) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!boolValueOf.booleanValue()) {
            return Boolean.FALSE;
        }
        LiveVrContext.z.getClass();
        C06VI c06viLIZ = C1560805x5.LIZ();
        if (c06viLIZ == null) {
            return Boolean.FALSE;
        }
        Boolean value = c06viLIZ.aw0().getValue();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && ((Boolean) dataCenter.get("data_hide_screen", (String) Boolean.FALSE)).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) {
            z3 = true;
            if (!z2) {
                z4 = true;
            }
            if (boolValueOf.booleanValue() && ((!value.booleanValue() || z3) && !z4)) {
                z5 = true;
            }
            return Boolean.valueOf(z5);
        }
        z3 = false;
        z4 = false;
        if (boolValueOf.booleanValue()) {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterPOtherTask() {
        ALogger.i("COMPONENTX_AFTER", "afterPOtherTask AudiencePortraitInteractionFragment");
        this.mPortrait2ndDelegate = (ViewLayerDelegate) this.mComponentManager.kj(C15821061g.LIZJ, LayerIndex.INDEX_2);
        loadLiveRecordToolbarButton();
        if (!C668970Q5s.LJJII()) {
            clearKtvContainerMargins();
        }
        initFansGroupShareGuide();
        Gson gson = C937190aO2.LIZ;
        if (!this.mRoom.isMediaRoom() && !this.mRoom.isScreenshot && AnonymousClass0600.LIZ.getValue().booleanValue() && !C06EZ.LIZ()) {
            this.mWidgetManager.vV(R.id.knm, AnnouncementHighlightAudienceWidget.class);
        }
        this.mMagicGestureActivityAudienceWidget = new MagicGestureActivityAudienceWidget();
        this.mWidgetManager.load(this.mMagicGestureActivityAudienceWidget);
        checkAndUpdateCastScreenEntry();
        initFeedbackWidget();
        if (C1578705zy.LIZ.getValue().booleanValue()) {
            this.mWidgetManager.vV(R.id.v2__res_0x7f0a9067, C1624800sH5.class);
        }
        this.dataContext.Ml1().setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.mLiveStream = interfaceC639450Ovs;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setNestedOutside(boolean z) {
        this.isNestedOutside = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setKtvContainerAlpha$0(Long l) {
        this.mKtvContainer.setAlpha(1.0f);
    }

    private void multiLinkWidgetUpdateRoom(IRoom iRoom) {
        C061L c061l = this.mLinkMultiControlWidget;
        if (c061l != null) {
            c061l.LLL(iRoom);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onNewPkProcessChanged(RevPkState revPkState) {
        super.onNewPkProcessChanged(revPkState);
        performanceMonitor(revPkState);
    }

    private void autoDismissTips(long j) {
        ((AbsInteractionFragment) this).mHandler.postDelayed(new ARunnableS342S0100000_3(this, 15), j);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void beforeP1Load(IRoom iRoom) {
        super.beforeP1Load(iRoom);
        C0Q4F.LJ("loadChildImmediatelyP1Widget", "call");
        normalLoadOrUpdateMultiComp(iRoom, "beforeP1Load");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void endP0Load(IRoom iRoom) {
        ALogger.i("COMPONENTX_END", "endP0Load AudiencePortraitInteractionFragment");
        afterP0Task();
        super.endP0Load(iRoom);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        registerGestureLayoutListener();
        super.onActivityCreated(bundle);
        registerEvent();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onEvent(ToolbarClearScreenEvent toolbarClearScreenEvent) {
        super.onEvent(toolbarClearScreenEvent);
        flingView(toolbarClearScreenEvent.LIZ, toolbarClearScreenEvent.LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onMultiRoomModeSysnc(int i) {
        if (!C270180Abd.LIZ(i, 32)) {
            setKtvContainerAlpha(true);
        }
    }

    private C061L createThirdPartyLinkMultiControlWidget(View view) {
        return ((IInteractService) ServiceManager.getService(IInteractService.class)).createLinkMultiControlWidget(new C0C5X() { // from class: X.0664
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
                C0Q4F.LJ("unloadWidget", String.valueOf(widget));
            }

            @Override // X.C0C5X
            public final Widget n(int i, String str) {
                boolean zLIZ = WidgetFrameworkOptHelper.LIZ();
                if (i != 1) {
                    if (i != 5) {
                        if (i != 9) {
                            return null;
                        }
                        ((IInteractService) ServiceManager.getService(IInteractService.class)).getProfileCardOutService().getClass();
                        C293010BTs c293010BTs = new C293010BTs();
                        this.LIZ.mWidgetManager.load(R.id.s0e, (Widget) c293010BTs, false);
                        return c293010BTs;
                    }
                    MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidgetLJI = ((IInteractService) ServiceManager.getService(IInteractService.class)).getVideoTalkService().LJI(new C066E());
                    if (C066B.LIZ.getValue().booleanValue()) {
                        this.LIZ.mWidgetManager.AV(R.id._4j1_res_0x7f0ac63c, multiLinkVideoTalkRoomGuestWidgetLJI, false, zLIZ);
                        return multiLinkVideoTalkRoomGuestWidgetLJI;
                    }
                    this.LIZ.mWidgetManager.AV(R.id._4j1_res_0x7f0ac63c, multiLinkVideoTalkRoomGuestWidgetLJI, zLIZ, zLIZ);
                    return multiLinkVideoTalkRoomGuestWidgetLJI;
                }
                ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService().getClass();
                InteractAudienceGuestWidget interactAudienceGuestWidget = new InteractAudienceGuestWidget();
                this.LIZ.mWidgetManager.AV(R.id.r_w_res_0x7f0a78ea, interactAudienceGuestWidget, zLIZ, zLIZ);
                return interactAudienceGuestWidget;
            }
        }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), Boolean.FALSE);
    }

    private LiveVerticalViewPager ensureViewpager(ViewGroup viewGroup) {
        if (viewGroup instanceof LiveVerticalViewPager) {
            return (LiveVerticalViewPager) viewGroup;
        }
        ViewParent parent = viewGroup.getParent();
        if (parent != null && (parent instanceof View)) {
            return ensureViewpager((ViewGroup) parent);
        }
        return null;
    }

    private void performanceMonitor(RevPkState revPkState) {
        if (revPkState == RevPkState.PK) {
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("live_pk");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: registerBehaviorEvents, reason: merged with bridge method [inline-methods] */
    public void lambda$registerGestureLayoutListener$1(C1575905zW c1575905zW) {
        C06OH c06oh;
        GestureDetectLayout gestureDetectLayout;
        if (c1575905zW != null && (c06oh = c1575905zW.LIZIZ) != null && (gestureDetectLayout = this.mGestureDetectLayout) != null) {
            int i = c1575905zW.LIZ;
            if (i == 1) {
                gestureDetectLayout.LIZ(c06oh);
            } else {
                if (i != 2) {
                    return;
                }
                gestureDetectLayout.LIZLLL(c06oh);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void adjustMatchRoomForPad(PadOrientation padOrientation) {
        RoomContext roomContext = this.dataContext;
        if (roomContext != null && roomContext.mm1() != null) {
            this.dataContext.mm1().setValue(padOrientation);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void afterLoadFirstScreen(IRoom iRoom) {
        C0Q4F.LIZLLL("AbsInteractionFragment", "step =  afterLoadFirstScreen");
        if (AnonymousClass0602.LIZ.getValue().LIZIZ()) {
            preloadMultiComp(iRoom, "afterLoadFirstScreen");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void beforeLoadFirstScreen(IRoom iRoom) {
        C0Q4F.LIZLLL("AbsInteractionFragment", "step =  beforeLoadFirstScreen");
        if (AnonymousClass0602.LIZ.getValue().LIZJ()) {
            preloadMultiComp(iRoom, "beforeLoadFirstScreen");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void beforeLoadP0Task(IRoom iRoom) {
        super.beforeLoadP0Task(iRoom);
        C0Q4F.LIZLLL("AbsInteractionFragment", "step =  beforeLoadP0Task");
        if (AnonymousClass0602.LIZ.getValue().LIZJ()) {
            preloadMultiComp(iRoom, "beforeLoadP0Task");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isRightTopBannerVisible(boolean z) {
        if (z) {
            if (!C277990AoE.LIZLLL(this.dataCenter)) {
                Room room = this.mRoom;
                if (room != null && room.isMediaRoom()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP2WidgetWithEnterRoom(Room room) {
        super.prepareChildP2WidgetWithEnterRoom(room);
        this.mComponentManager.rj(C15821061g.LIZJ, new DescriptorList().LJI());
    }

    public AudiencePortraitInteractionFragment(C1116204Ib c1116204Ib) {
        this.mLiveRoomContext = c1116204Ib;
    }

    private void adjustAudioKtvMessageHeight(boolean z) {
        if (this.isKtvLoaded && this.mKtvContainer != null && isAudioLiveMode() && this.mPkShow) {
            if (z) {
                this.dataCenter.lambda$put$1("data_is_score_open_targety", Float.valueOf(this.mKtvTargetY));
            }
            updatePublicScreenHeight("AudioKtv");
        }
    }

    private void flyingHideView(View view) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (ClearScreenHelper.LIZLLL()) {
            viewPropertyAnimatorAnimate.alpha(0.0f);
        } else {
            viewPropertyAnimatorAnimate.x(this.mInteractLayout.getWidth());
        }
        viewPropertyAnimatorAnimate.setDuration(this.duration).setInterpolator(new C1576205zZ()).start();
    }

    private void flyingShowView(View view) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (ClearScreenHelper.LIZLLL()) {
            viewPropertyAnimatorAnimate.alpha(1.0f);
        } else {
            viewPropertyAnimatorAnimate.x(0.0f);
        }
        viewPropertyAnimatorAnimate.setDuration(this.duration).setInterpolator(new C1576205zZ()).start();
    }

    private Boolean isInVrSubCamera(DataCenter dataCenter) {
        boolean z;
        if (dataCenter == null) {
            return Boolean.FALSE;
        }
        CameraInfo cameraInfo = (CameraInfo) dataCenter.get("cmd_current_camera_info", (String) null);
        if (cameraInfo == null) {
            return Boolean.FALSE;
        }
        boolean z2 = false;
        if (cameraInfo.getCameraScene() == 1) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (cameraInfo.getCameraType() == 1) {
            z2 = true;
        }
        if (!Boolean.valueOf(z2).booleanValue() && boolValueOf.booleanValue()) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPaidSceneStateChange(PaidSceneState paidSceneState) {
        PaidSceneState paidSceneState2;
        if (paidSceneState.isTempWatchEnd() && ((paidSceneState2 = this.mLastPaidSceneState) == null || !paidSceneState2.getName().equals(paidSceneState.getName()) || !checkAllInteractViewGone())) {
            hideInteractViewForPaidLive();
            this.mLastPaidSceneState = paidSceneState;
        } else {
            if (!paidSceneState.hasFullRight()) {
                return;
            }
            showInteractViewForPaidLive();
            this.mLastPaidSceneState = paidSceneState;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onKtvLyricsStateChanged(boolean z) {
        super.onKtvLyricsStateChanged(z);
        if (z == this.mKtvLyricsShow) {
            return;
        }
        if (!z) {
            adjustAudioKtvMessageHeight(false);
        } else {
            DataCenter dataCenter = this.dataCenter;
            Boolean bool = Boolean.FALSE;
            dataCenter.lambda$put$1("data_is_ktv_move", bool);
            this.mKtvContainer.getY();
            if (!((Boolean) this.dataCenter.get("data_is_ktv_move", (String) bool)).booleanValue()) {
                adjustAudioKtvMessageHeight(true);
            }
        }
        this.mKtvLyricsShow = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onKtvScoreChanged(boolean z) {
        super.onKtvScoreChanged(z);
        if (!((Boolean) this.dataCenter.get("data_is_ktv_move", (String) Boolean.FALSE)).booleanValue()) {
            adjustAudioKtvMessageHeight(true);
            if (this.mMultiAnchor) {
                C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c51);
                C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c50);
            }
        }
        if (this.mPkShow && z && calcMessageHeight()) {
            this.mKtvTargetY = C1621630sBy.LIZJ(186.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C069X
    public void updateP0Widget(IRoom iRoom) {
        Room room = (Room) iRoom;
        super.updateP0Widget(room);
        LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
        if (room == null) {
            linkWidgetDelegate.getClass();
            return;
        }
        if (!linkWidgetDelegate.LIZIZ) {
            linkWidgetDelegate.LJII = new RunnableC1578205zt(linkWidgetDelegate, room);
            return;
        }
        AnonymousClass0610 anonymousClass0610 = linkWidgetDelegate.LIZ;
        if (anonymousClass0610 == null) {
            return;
        }
        anonymousClass0610.LLL(room);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.InterfaceC2336331GQq
    public void updateP0WidgetWithEnterRoom(Room room) {
        super.updateP0WidgetWithEnterRoom(room);
        LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
        if (room == null) {
            linkWidgetDelegate.getClass();
        } else if (!linkWidgetDelegate.LIZIZ) {
            linkWidgetDelegate.LJII = new RunnableC1578205zt(linkWidgetDelegate, room);
        } else {
            AnonymousClass0610 anonymousClass0610 = linkWidgetDelegate.LIZ;
            if (anonymousClass0610 != null) {
                anonymousClass0610.LLL(room);
            }
        }
        C060X c060x = this.mPkInteractControlWidget;
        if (c060x != null) {
            c060x.LLL(room);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEvent(C1415705Zg c1415705Zg) {
        IPublicScreenService iPublicScreenService;
        final View view = getView();
        if (view != null && (iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class)) != null) {
            C06WE.LIZ.LIZIZ(C061K.LIZ);
            RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(true, false));
            UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfa), 8);
            InterfaceC1548905vA interfaceC1548905vACreatePublicScreenStyleSettingDialog = iPublicScreenService.createPublicScreenStyleSettingDialog(this.dataCenter, c1415705Zg.LIZ);
            this.settingDialog = interfaceC1548905vACreatePublicScreenStyleSettingDialog;
            interfaceC1548905vACreatePublicScreenStyleSettingDialog.setCallback(new C061M() { // from class: X.05x7
                @Override // X.C061M
                public final void onCancel() {
                    LIZ();
                }

                @Override // X.C061M
                public final void onFinish() {
                    LIZ();
                }

                public final void LIZ() {
                    RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(false, false));
                    C06WE.LIZ.LIZ(ClearScreenConst$InteractType.AUDIENCE_PS_CONFIG_DIALOG_SHOW);
                    UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfa), 0);
                    this.LIZIZ.settingDialog = null;
                }
            });
            this.settingDialog.openDialog(getParentFragmentManager());
        }
    }

    private void onScreenSizeChange(Configuration configuration) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 1024);
        }
        if (ClearScreenHelper.LIZLLL()) {
            onEvent(new ToolbarClearScreenEvent(false, true));
        } else {
            onEvent(new ToolbarClearScreenEvent(false, false));
        }
        LiveVrContext.z.getClass();
        C06VI c06viLIZ = C1560805x5.LIZ();
        if (c06viLIZ != null) {
            c06viLIZ.exitVrMode();
        }
        updatePublicScreenWH("on Configuration changed");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && RoomContext.xo1(dataCenter) != null && VSMediaUIConfigHelper.LIZJ(this.dataCenter) && this.mLiveLayerContext != null && C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode())) != null) {
            C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode())).LIZIZ(new C1550005vL());
        }
    }

    private void setKtvContainerAlpha(boolean z) {
        if (C670270QAs.LIZ()) {
            if (z) {
                this.mKtvContainer.setAlpha(1.0f);
                return;
            }
            this.mKtvContainer.setAlpha(0.0f);
            this.compositeDisposable.add(Observable.interval(LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE.getValue().LIZJ(), TimeUnit.SECONDS).take(1L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Object) this, 117)));
        }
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
                adjustAudioKtvMessageHeight(true);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PadConfigUtils.LIZJ()) {
            onScreenSizeChange(configuration);
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && RoomContext.xo1(dataCenter) != null && !RoomContext.xo1(this.dataCenter).LLFZ() && configuration.orientation == 2) {
                RxBus.LIZJ().LIZ(new C1564205xd(true));
            }
        }
        if (FoldScreenUtils.LJFF() && C1552805vn.LIZ.getValue().booleanValue()) {
            onScreenSizeChange(configuration);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void onUpdateEnterRoomInfo(EnterRoomInfoResult enterRoomInfoResult) {
        if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicService() != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("play_mode_info_v2", GsonUtil.LIZ.toJsonTree(enterRoomInfoResult.getLinkmicPlayModeInfo()).getAsJsonObject());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateEnterRoomInfo roomInfo: end");
            sb.append(jsonObject);
            ALogger.d("livesdk_audience_loading_statistics", StringBuilderCache.release(sb));
            ((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicService().X3("root", jsonObject, "preload_enter_info", false);
        }
        this.dataCenter.lambda$put$1("data_room_enter_info", enterRoomInfoResult);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP1WidgetWithEnterRoom(Room room) {
        super.prepareChildP1WidgetWithEnterRoom(room);
        this.mComponentManager.rj(C15821061g.LIZJ, new DescriptorList().LJFF());
        if (C1537505tK.LIZ.getValue().booleanValue()) {
            loadMediaLinkControlWidget(this.rootView, true);
        }
        if (!this.loadRevControlWidgetInP0) {
            ALogger.i("MultiLinkPreloadWidget", "load revControlWidget in P1");
            loadLinkRevControlWidget(this.rootView, true, false);
        }
        normalLoadOrUpdateMultiComp(room, "prepareChildP1WidgetWithEnterRoom");
        if (isMobileGameLive() || getLiveMode() == LiveMode.THIRD_PARTY) {
            loadScreenControlWidget(this.rootView, true);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildImmediatelyP1Widget(Room room) {
        C1641006Nx c1641006NxDl1;
        LinkerDetail linkerDetail;
        int i;
        super.loadChildImmediatelyP1Widget(room);
        if (C1537505tK.LIZ.getValue().booleanValue()) {
            loadMediaLinkControlWidget(this.rootView, true);
        }
        if (!this.loadRevControlWidgetInP0) {
            ALogger.i("MultiLinkPreloadWidget", "load revControlWidget in P1");
            loadLinkRevControlWidget(this.rootView, true, false);
        }
        if (isMobileGameLive() || getLiveMode() == LiveMode.THIRD_PARTY) {
            loadScreenControlWidget(this.rootView, true);
        }
        if (C668970Q5s.LJJII() && (room == null || (linkerDetail = room.linkerDetail) == null || ((i = linkerDetail.uiLayout) != 28 && i != 29))) {
            clearKtvContainerMargins();
        }
        if (C1570005yZ.LIZ.getValue().booleanValue() && !this.isScreenCastLoaded && (c1641006NxDl1 = C1641006Nx.dl1()) != null && c1641006NxDl1.Zk1().getValue().booleanValue()) {
            CastScreenDependence castScreenDependence = new CastScreenDependence();
            this.isScreenCastLoaded = true;
            this.mComponentManager.rj(C15821061g.LIZJ, castScreenDependence.LIZJ());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onChanged(KVData kVData) {
        super.onChanged(kVData);
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            key.getClass();
            if (!key.equals("cmd_current_sub_camera_exit_online")) {
                if (key.equals("cmd_current_sub_camera_state") && (kVData.getData() instanceof SubStreamState)) {
                    SubStreamState subStreamState = (SubStreamState) kVData.getData();
                    if (subStreamState instanceof SubStreamState.SubStreamShowing) {
                        UIUtils.setViewVisibility(this.mVideoTalkRoomContainer, 4);
                        UIUtils.setViewVisibility(this.mKtvContainer, 4);
                        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
                        Room room = getRoom();
                        long streamId = subStreamState.getStreamId();
                        audienceVideoResolutionManager.getClass();
                        AudienceVideoResolutionManager.LJJIIZI(streamId, room);
                        return;
                    }
                    if (!(subStreamState instanceof SubStreamState.SubStreamOut)) {
                        return;
                    }
                    UIUtils.setViewVisibility(this.mVideoTalkRoomContainer, 0);
                    UIUtils.setViewVisibility(this.mKtvContainer, 0);
                    AudienceVideoResolutionManager audienceVideoResolutionManager2 = AudienceVideoResolutionManager.LIZ;
                    Room room2 = getRoom();
                    audienceVideoResolutionManager2.getClass();
                    AudienceVideoResolutionManager.LJJIIJZLJL(room2);
                    return;
                }
                return;
            }
            UIUtils.setViewVisibility(this.mVideoTalkRoomContainer, 0);
            UIUtils.setViewVisibility(this.mKtvContainer, 0);
        }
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
            this.mTopShadowVisibility = this.shadowLayoutOfTopView.getVisibility();
            this.mBottomShadowVisibility = this.shadowLayoutOfBottomView.getVisibility();
            if (C0ZL5.LIZ()) {
                AbstractC1579410r5s<AnonymousClass0609> abstractC1579410r5s = this.shadowViewVisibilityHelper;
                if (abstractC1579410r5s != null) {
                    abstractC1579410r5s.LJ(AnonymousClass0608.LIZIZ, true);
                } else {
                    this.shadowLayoutOfTopView.setVisibility(4);
                    this.shadowLayoutOfBottomView.setVisibility(4);
                }
            }
            ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), null);
            return;
        }
        if (i != 2) {
            return;
        }
        this.mMultiAnchor = false;
        if (!C0ZL5.LIZ()) {
            return;
        }
        AbstractC1579410r5s<AnonymousClass0609> abstractC1579410r5s2 = this.shadowViewVisibilityHelper;
        if (abstractC1579410r5s2 != null) {
            abstractC1579410r5s2.LJ(AnonymousClass0608.LIZIZ, false);
        } else {
            this.shadowLayoutOfTopView.setVisibility(this.mTopShadowVisibility);
            this.shadowLayoutOfBottomView.setVisibility(this.mBottomShadowVisibility);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onPkStateChanged(LinkCrossRoomEvent linkCrossRoomEvent) {
        super.onPkStateChanged(linkCrossRoomEvent);
        if (this.mKtvContainer == null) {
            return;
        }
        int i = linkCrossRoomEvent.LIZ;
        if (i == 0) {
            this.mPkShow = true;
            this.mTopShadowVisibility = this.shadowLayoutOfTopView.getVisibility();
            this.mBottomShadowVisibility = this.shadowLayoutOfBottomView.getVisibility();
            if (C0ZL5.LIZ()) {
                AbstractC1579410r5s<AnonymousClass0609> abstractC1579410r5s = this.shadowViewVisibilityHelper;
                if (abstractC1579410r5s != null) {
                    abstractC1579410r5s.LJ(C060B.LIZIZ, true);
                } else {
                    this.shadowLayoutOfTopView.setVisibility(4);
                    this.shadowLayoutOfBottomView.setVisibility(4);
                }
            }
            if (!isNeedStatusBarAdapt()) {
                this.mKtvTargetY = C1621630sBy.LIZJ(186.0f);
            } else if (linkCrossRoomEvent.LIZIZ instanceof Integer) {
                this.mKtvTargetY = ((Integer) linkCrossRoomEvent.LIZIZ).intValue() - (C1621630sBy.LIZJ(10.0f) + (-C1621630sBy.LIZJ(4.0f)));
            }
            if (calcMessageHeight()) {
                this.mKtvTargetY = C1621630sBy.LIZJ(186.0f);
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        this.mPkShow = false;
        if (!C0ZL5.LIZ()) {
            return;
        }
        AbstractC1579410r5s<AnonymousClass0609> abstractC1579410r5s2 = this.shadowViewVisibilityHelper;
        if (abstractC1579410r5s2 != null) {
            abstractC1579410r5s2.LJ(C060B.LIZIZ, false);
        } else {
            this.shadowLayoutOfTopView.setVisibility(this.mTopShadowVisibility);
            this.shadowLayoutOfBottomView.setVisibility(this.mBottomShadowVisibility);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.live.platformplayer.widget.SeiCallback
    public void onSei(String str) {
        JSONObject jSONObject;
        IRenderView renderView;
        boolean z;
        int iIntValue;
        C903530ZPw c903530ZPwContext;
        C1573505z8 c1573505z8;
        super.onSei(str);
        AbsKtvControlWidget absKtvControlWidget = this.mKtvControlWidget;
        if (absKtvControlWidget != null) {
            absKtvControlWidget.onSei(str);
        }
        C920810Zxc.a.LIZIZ(str);
        if (str.contains("anchor_video_play")) {
            ALogger.d("VideoPlay", str);
            try {
                ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient == null || (c903530ZPwContext = currentClient.context()) == null || (c1573505z8 = c903530ZPwContext.LJII) == null || (jSONObject = c1573505z8.LIZ) == null) {
                    jSONObject = new JSONObject(str);
                }
                int iOptInt = jSONObject.optJSONObject("anchor_video_play").optInt("status");
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenter = this.dataCenter;
                long id = getRoom().getId();
                c04yg.getClass();
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1 = C04YG.LIZ(id, dataCenter).bl1();
                ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient2 == null || (renderView = currentClient2.getRenderView()) == null) {
                    return;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) renderView.getLayoutParams();
                if (iOptInt != 1) {
                    z = false;
                    if (this.playerOriginGravity == null) {
                        return;
                    }
                } else {
                    z = true;
                }
                if (z) {
                    iIntValue = 8388693;
                } else {
                    iIntValue = this.playerOriginGravity.intValue();
                }
                int i = layoutParams.gravity;
                if (iIntValue != i) {
                    if (i != 8388693) {
                        this.playerOriginGravity = Integer.valueOf(i);
                    }
                    layoutParams.gravity = iIntValue;
                    renderView.setLayoutParams(layoutParams);
                    interfaceC1162204ZtBl1.setValue(Boolean.valueOf(z));
                    C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode()));
                    C1587250rIW c1587250rIW = new C1587250rIW(true, false, "VideoPlay");
                    if (c1631206KdLIZ != null) {
                        c1631206KdLIZ.LIZIZ(c1587250rIW);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.int3.aud9", "osei", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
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
                ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(null, 0);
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
            this.mKtvTargetY = this.mRootView.getHeight() - C1621630sBy.LIZJ(videoTalkRoomEvent.ktvBottomMargin);
            this.mInTalkRoom = true;
            ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), 0);
            setKtvContainerAlpha(true);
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
        this.mInTalkRoom = true;
        ((IKtvService) ServiceManager.getService(IKtvService.class)).ktvContainerPositionUpdate(Float.valueOf(this.mKtvTargetY), Integer.valueOf(i3));
        setKtvContainerAlpha(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setBottomViewVisibility(int r6) {
        /*
            r5 = this;
            super.setBottomViewVisibility(r6)
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            r4 = 0
            r3 = 8
            if (r0 == 0) goto L21
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.06Kd r2 = X.C1630906Ka.LIZ(r0)
            com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent r1 = new com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent
            if (r6 != r3) goto La8
            r0 = 1
        L1b:
            r1.<init>(r0)
            r2.LIZIZ(r1)
        L21:
            if (r6 != r3) goto L8e
            kotlin.Lazy r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LIZ
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJIIIIZZ(r0)
            if (r0 == 0) goto L8e
            android.content.Context r0 = r5.getContext()
            com.bytedance.ies.utility.SharedPrefHelper r1 = com.bytedance.ies.utility.SharedPrefHelper.LIZIZ(r0)
            java.lang.String r0 = "live.pref.PREF_CLEARSCREEN_ZOOM_GUIDE"
            int r0 = r1.LJFF(r0, r4)
            if (r0 != 0) goto L56
            android.view.ViewGroup r1 = r5.mContainer
            if (r1 == 0) goto L48
            java.lang.Runnable r0 = r5.mZoomTask
            if (r0 == 0) goto L48
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L48:
            X.066b r3 = new X.066b
            r3.<init>()
            r5.mZoomTask = r3
            android.view.ViewGroup r2 = r5.mContainer
            r0 = 30000(0x7530, double:1.4822E-319)
            t.TimonTransmit.android_view_View_postDelayed(r2, r3, r0)
        L56:
            java.lang.Boolean r0 = r5.mIsAnchor
            boolean r0 = com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils.enableNewClear(r0)
            if (r0 == 0) goto L9c
            boolean r0 = com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils.enableClearModeCheck()
            if (r0 == 0) goto L9c
            android.content.Context r0 = r5.getContext()
            com.bytedance.ies.utility.SharedPrefHelper r2 = com.bytedance.ies.utility.SharedPrefHelper.LIZIZ(r0)
            java.lang.String r0 = "live.pref.SHOW_CLEARSCREEN_MODE_CHECK_TIPS"
            int r0 = r2.LJFF(r0, r4)
            if (r0 != 0) goto L8d
            android.view.ViewGroup r1 = r5.mContainer
            if (r1 == 0) goto L7f
            java.lang.Runnable r0 = r5.mShowModeCheckTipTask
            if (r0 == 0) goto L7f
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L7f:
            X.05zs r3 = new X.05zs
            r3.<init>(r5, r2)
            r5.mShowModeCheckTipTask = r3
            android.view.ViewGroup r2 = r5.mContainer
            r0 = 6000(0x1770, double:2.9644E-320)
            t.TimonTransmit.android_view_View_postDelayed(r2, r3, r0)
        L8d:
            return
        L8e:
            android.view.ViewGroup r1 = r5.mContainer
            if (r1 == 0) goto L99
            java.lang.Runnable r0 = r5.mZoomTask
            if (r0 == 0) goto L99
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L99:
            if (r6 != r3) goto L9c
            goto L56
        L9c:
            android.view.ViewGroup r1 = r5.mContainer
            if (r1 == 0) goto L8d
            java.lang.Runnable r0 = r5.mShowModeCheckTipTask
            if (r0 == 0) goto L8d
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
            return
        La8:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment.setBottomViewVisibility(int):void");
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [X.0601] */
    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void initViews(View view) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        super.initViews(view);
        this.mRootView = view;
        this.mContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s32);
        this.mNormalInteractWindowContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_w_res_0x7f0a78ea);
        this.mVideoTalkRoomContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4j1_res_0x7f0ac63c);
        this.mRadioViewContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vce);
        this.mAudioKtvContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a8m);
        this.mKtvContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nzi);
        this.mCleanScreenContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dup);
        setKtvContainerAlpha(false);
        this.mPaidProfileCardContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0e);
        this.shadowLayoutOfTopView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0e);
        this.shadowLayoutOfBottomView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5m);
        this.decorationView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o32);
        this.highlightView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.knm);
        if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            UIUtils.updateLayoutMargin(this.shadowLayoutOfTopView, -3, -C1503405np.LIZ(getContext()), -3, -3);
        }
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null && !roomContextXo1.LLFZ()) {
            this.shadowLayoutOfTopView.setVisibility(0);
            this.shadowLayoutOfBottomView.setVisibility(0);
        }
        if (new SSettingKey<Boolean>() { // from class: X.05zz
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            final View view2 = this.shadowLayoutOfTopView;
            final View view3 = this.shadowLayoutOfBottomView;
            final ?? r1 = new InterfaceC1579420r5t<AnonymousClass0609>() { // from class: X.0601
                @Override // X.InterfaceC1579420r5t
                public final void LIZ(Boolean bool, Object obj) {
                    View view4 = view2;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    View view5 = view3;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                }

                @Override // X.InterfaceC1579420r5t
                public final void LIZIZ(Boolean bool, Object obj) {
                    View view4 = view2;
                    if (view4 != null) {
                        view4.setVisibility(4);
                    }
                    View view5 = view3;
                    if (view5 != null) {
                        view5.setVisibility(4);
                    }
                }
            };
            this.shadowViewVisibilityHelper = new AbstractC1579410r5s<AnonymousClass0609>(r1) { // from class: X.05zm
                public final Set<AnonymousClass0609> LJFF = SetsKt__SetsKt.emptySet();
                public final Set<AnonymousClass0609> LJI = SetsKt__SetsKt.setOf((Object[]) new AnonymousClass0609[]{C060B.LIZIZ, AnonymousClass0608.LIZIZ, C060A.LIZIZ});

                @Override // X.AbstractC1579410r5s
                public final Set<AnonymousClass0609> LIZIZ() {
                    return this.LJI;
                }

                @Override // X.AbstractC1579410r5s
                public final Set<AnonymousClass0609> LIZJ() {
                    return this.LJFF;
                }
            };
        }
        if (C1578605zx.LIZ.getValue().booleanValue()) {
            View topShadow = this.shadowLayoutOfTopView;
            View bottomShadow = this.shadowLayoutOfBottomView;
            Intrinsics.checkNotNullParameter(topShadow, "topShadow");
            Intrinsics.checkNotNullParameter(bottomShadow, "bottomShadow");
            Drawable background = topShadow.getBackground();
            if (background instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) background;
            } else {
                gradientDrawable = null;
            }
            if (gradientDrawable != null) {
                gradientDrawable.setColors(new int[]{Color.argb(MathKt__MathJVMKt.roundToInt(C1578405zv.LIZ.getValue().floatValue() * 255), 0, 0, 0), Color.argb(0, 0, 0, 0)});
            }
            Drawable background2 = bottomShadow.getBackground();
            if ((background2 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background2) != null) {
                gradientDrawable2.setColors(new int[]{Color.argb(0, 0, 0, 0), Color.argb(MathKt__MathJVMKt.roundToInt(C1578505zw.LIZ.getValue().floatValue() * 255), 0, 0, 0)});
            }
        }
        double dDoubleValue = C1577205zj.LIZ.getValue().doubleValue();
        if (dDoubleValue > 0.0d && dDoubleValue < 180.0d) {
            this.scrollableAngle = dDoubleValue;
            this.tanValue = Math.tan(Math.toRadians(90.0d - (dDoubleValue / 2.0d)));
            this.scrollOptOpen = true;
            this.viewPager = ensureViewpager(this.mGestureDetectLayout);
        }
        this.dataCenter.observe("cmd_current_sub_camera_state", this);
        this.dataCenter.observe("cmd_current_sub_camera_exit_online", this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void updateVideoDirection(boolean z, int i) {
        super.updateVideoDirection(z, i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void clearScreen(boolean z, boolean z2) {
        super.clearScreen(z, z2);
        flingView(z, z2);
    }

    private boolean noNeedClearScreen(View view, int i) {
        if (view.getX() == i) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP1Widgets(Room room, final Function0<Unit> function0) {
        super.loadChildP1Widgets(room, function0);
        C1544105uO c1544105uO = this.descriptorLoadOperator;
        if (c1544105uO != null) {
            c1544105uO.LIZJ(new Runnable() { // from class: X.0603
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP2Widgets(Room room, final Function0<Unit> function0) {
        super.loadChildP2Widgets(room, function0);
        C1544105uO c1544105uO = this.descriptorLoadOperator;
        if (c1544105uO != null) {
            c1544105uO.LIZLLL(new Runnable() { // from class: X.0604
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    @Override // X.InterfaceC15859062s
    public void onPushStreamQuality(long j, long j2) {
        if (getRoom() != null && getRoom().getStreamType() == LiveMode.AUDIO) {
            onLiveStreamPushKbps(j2);
        } else {
            onLiveStreamPushKbps(j);
        }
    }

    private AnonymousClass0610 createThirdPartyLinkRevControlWidget(View view, Boolean bool) {
        return ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.060f
            @Override // X.InterfaceC20865516eA
            public final C20993716yq getLiveVideoClientFactory() {
                InterfaceC316240CLb interfaceC316240CLb = this.LIZ.mVideoClientFactory;
                if (interfaceC316240CLb != null) {
                    return new C20993716yq(interfaceC316240CLb);
                }
                return null;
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
        }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), Boolean.FALSE, bool.booleanValue());
    }

    private void loadMediaLinkControlWidget(View view, boolean z) {
        if (C1732906jk.LIZ(this.mRoom, "RevMediaLinkControl")) {
            return;
        }
        if (C1537505tK.LIZ.getValue().booleanValue()) {
            this.mMediaLinkControlWidget = ((IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class)).createRevMediaControlWidget(getRoom(), new C06AS() { // from class: X.05zn
                @Override // X.C06AS
                public final void LIZ(LiveWidget liveWidget) {
                    this.LIZ.mWidgetManager.unload(liveWidget);
                }

                @Override // X.C06AS
                public final Widget LIZIZ(InterfaceC21054317Ko interfaceC21054317Ko) {
                    Widget widgetCreateMediaMultiAudienceWidget = ((IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class)).createMediaMultiAudienceWidget(interfaceC21054317Ko);
                    this.LIZ.mWidgetManager.load(R.id.qof, widgetCreateMediaMultiAudienceWidget);
                    return widgetCreateMediaMultiAudienceWidget;
                }
            }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s32));
        }
        this.mWidgetManager.load(R.id.l1t, this.mMediaLinkControlWidget, z);
    }

    private void loadScreenControlWidget(final View view, final boolean z) {
        LivePluginSPIManager.LJFF.getClass();
        if (LivePluginSPIManager.LIZIZ()) {
            if (!LivePluginSPIManager.LIZJ()) {
                final IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
                final C061Q c061q = new C061Q();
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), c061q);
                }
                LivePluginSPIManager.LJ(new C14NB() { // from class: X.05zo
                    @Override // X.C14NB
                    public final void LIZ() {
                        this.LJ.realLoadScreenControlWidget((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class), view, z, c061q.a);
                        IMessageManager iMessageManager2 = iMessageManager;
                        if (iMessageManager2 != null) {
                            iMessageManager2.removeMessageListener(c061q);
                        }
                    }
                });
                return;
            }
            realLoadScreenControlWidget((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class), view, z, null);
            return;
        }
        realLoadScreenControlWidget((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class), view, z, null);
    }

    private void normalLoadOrUpdateMultiComp(IRoom iRoom, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("step =  ");
        sb.append(str);
        sb.append(", isPreloadedMultiLink = ");
        sb.append(this.isPreloadedMultiLink);
        C0Q4F.LIZLLL("normalLoadOrUpdateMultiComp", StringBuilderCache.release(sb));
        if (C0Q4F.LIZIZ() && this.isPreloadedMultiLink) {
            multiLinkWidgetUpdateRoom(iRoom);
            updateRadioWidget(iRoom);
            return;
        }
        loadRadioWidget(true);
        if (getLiveMode() != LiveMode.MEDIA) {
            loadKtvControlWidget();
            loadDynamicWidget(this.rootView, true, false);
            loadLinkMultiControlWidget(iRoom, this.rootView, true, false);
        }
        bindBackupSeiGuestManager(iRoom);
    }

    private void preloadMultiComp(IRoom iRoom, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("step =  ");
        sb.append(str);
        sb.append(", isPreloadedMultiLink = ");
        sb.append(this.isPreloadedMultiLink);
        C0Q4F.LIZLLL("preloadMultiComp", StringBuilderCache.release(sb));
        if (C0Q4F.LIZIZ() && !this.isPreloadedMultiLink) {
            loadKtvControlWidget();
            loadRadioWidget(false);
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                long jLJFF = multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("multiControlWidget开始加载耗时 use: ");
                sb2.append(System.currentTimeMillis() - jLJFF);
                ALogger.e("livesdk_audience_loading_detail", StringBuilderCache.release(sb2));
            }
            loadDynamicWidget(this.rootView, false, true);
            loadLinkMultiControlWidget(iRoom, this.rootView, false, true);
            bindBackupSeiGuestManager(iRoom);
            handleLastKeyFrameSei();
            if (this.mLinkMultiControlWidget != null) {
                this.isPreLoadedLinkWidget = true;
            }
            this.isPreloadedMultiLink = true;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onTalkRoomCaptureAudioStateChanged(boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_show", Boolean.valueOf(z));
        C0CB7.LJLJJL("audio_capture_notification_show_status_changed", linkedHashMap);
        if (LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_GUEST.INSTANCE.getValue().booleanValue()) {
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

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP0WidgetWithRoom(Room room, boolean z) {
        super.prepareChildP0WidgetWithRoom(room, z);
        boolean zLIZ = C04SA.LIZ(this.mRoom, this.dataCenter);
        this.loadRevControlWidgetInP0 = zLIZ;
        if (zLIZ) {
            ALogger.i("MultiLinkPreloadWidget", "load revControlWidget in P0");
            loadLinkRevControlWidget(this.rootView, true, true);
        }
        preloadMultiComp(room, "prepareChildP0WidgetWithRoom");
        DescriptorList descriptorList = new DescriptorList();
        InterfaceC1561705xE interfaceC1561705xE = this.mComponentManager;
        LayerType layerType = C15821061g.LIZJ;
        interfaceC1561705xE.rj(layerType, descriptorList.LJIIIIZZ());
        this.mComponentManager.rj(C15821061g.LJ, descriptorList.LJII());
        this.mPortrait2ndDelegate = (ViewLayerDelegate) this.mComponentManager.kj(layerType, LayerIndex.INDEX_2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void flingView(boolean z, boolean z2) {
        C1567305y8 c1567305y8;
        if (z) {
            if (CleanScreenABUtils.enableNewClear(this.mIsAnchor) && !C06WE.LJI() && (c1567305y8 = this.mLiveLayerContext) != null && c1567305y8.getElementList() != null && getFifthDelegate() != null) {
                InterfaceC1560205wz interfaceC1560205wz = (InterfaceC1560205wz) getFifthDelegate().LJ(this.mLiveLayerContext.getElementList().getClearScreenWater(), InterfaceC1560205wz.class);
                if (interfaceC1560205wz != null) {
                    interfaceC1560205wz.LJIJI();
                }
                C06WE.LJFF(this.mLiveLayerContext);
            }
            ((C15874063h) ViewModelProviders.of(this).get(C15874063h.class)).a.setValue(new AnonymousClass0639(this.mInteractLayout.getWidth(), false, z2));
            flyingHideView(this.decorationView);
            flyingHideView(this.highlightView);
        } else {
            ((C15874063h) ViewModelProviders.of(this).get(C15874063h.class)).a.setValue(new AnonymousClass0639(0.0f, true, z2));
            flyingShowView(this.decorationView);
            flyingShowView(this.highlightView);
        }
        AbstractC1579410r5s<AnonymousClass0609> abstractC1579410r5s = this.shadowViewVisibilityHelper;
        if (abstractC1579410r5s != null) {
            abstractC1579410r5s.LJ(C060A.LIZIZ, z);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildOtherWidgets(Room room, final Function0<Unit> function0) {
        super.loadChildOtherWidgets(room, function0);
        Bundle arguments = getArguments();
        if (C1626690sK8.LIZ.getValue().LIZ()) {
            this.mWidgetManager.load(R.id._0vn_res_0x7f0aaede, ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getTopAtmosphereEffectWidget());
        }
        if (arguments != null && !arguments.getBoolean("live.intent.extra.EXTRA_NO_FULL_VIDEO_BTN", false) && !PadConfigUtils.LIZJ() && (ServiceManager.getService(IMediaReplayService.class) == null || !((IMediaReplayService) ServiceManager.getService(IMediaReplayService.class)).isShowGenerating())) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.dataCenter;
            long id = getRoom().getId();
            c04yg.getClass();
            if (C04YG.LIZ(id, dataCenter) != null) {
                C04YG.LIZ(getRoom().getId(), this.dataCenter).Pm1().setValue(Boolean.TRUE);
            }
        }
        if (!this.isScreenCastLoaded) {
            CastScreenDependence castScreenDependence = new CastScreenDependence();
            this.isScreenCastLoaded = true;
            this.mComponentManager.rj(C15821061g.LIZJ, castScreenDependence.LIZJ());
        }
        if (this.enableFragmentReset.booleanValue()) {
            C1544105uO c1544105uO = this.descriptorLoadOperator;
            if (c1544105uO != null) {
                c1544105uO.LIZ(new Runnable() { // from class: X.05zl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AudiencePortraitInteractionFragment audiencePortraitInteractionFragment = this.b;
                        audiencePortraitInteractionFragment.mPortrait2ndDelegate = (ViewLayerDelegate) audiencePortraitInteractionFragment.mComponentManager.kj(C15821061g.LIZJ, LayerIndex.INDEX_2);
                        this.b.loadLiveRecordToolbarButton();
                        if (!C668970Q5s.LJJII()) {
                            this.b.clearKtvContainerMargins();
                        }
                        this.b.initFansGroupShareGuide();
                        Gson gson = C937190aO2.LIZ;
                        if (!this.b.mRoom.isMediaRoom() && !this.b.mRoom.isScreenshot && AnonymousClass0600.LIZ.getValue().booleanValue() && !C06EZ.LIZ()) {
                            this.b.mWidgetManager.vV(R.id.knm, AnnouncementHighlightAudienceWidget.class);
                        }
                        this.b.mMagicGestureActivityAudienceWidget = new MagicGestureActivityAudienceWidget();
                        AudiencePortraitInteractionFragment audiencePortraitInteractionFragment2 = this.b;
                        audiencePortraitInteractionFragment2.mWidgetManager.load(audiencePortraitInteractionFragment2.mMagicGestureActivityAudienceWidget);
                        this.b.checkAndUpdateCastScreenEntry();
                        this.b.initFeedbackWidget();
                        if (C1578705zy.LIZ.getValue().booleanValue()) {
                            this.b.mWidgetManager.vV(R.id.v2__res_0x7f0a9067, C1624800sH5.class);
                        }
                        this.b.dataContext.Ml1().setValue(Boolean.TRUE);
                        function0.invoke();
                    }
                });
                return;
            }
            return;
        }
        C1544105uO c1544105uO2 = this.descriptorLoadOperator;
        if (c1544105uO2 == null) {
            return;
        }
        c1544105uO2.LIZ(new Runnable() { // from class: X.05x8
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

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareOtherChildWidgets(View view, Bundle bundle) {
        super.prepareOtherChildWidgets(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.getBoolean("live.intent.extra.EXTRA_NO_FULL_VIDEO_BTN", false) && !PadConfigUtils.LIZJ() && (ServiceManager.getService(IMediaReplayService.class) == null || !((IMediaReplayService) ServiceManager.getService(IMediaReplayService.class)).isShowGenerating())) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.dataCenter;
            long id = getRoom().getId();
            c04yg.getClass();
            if (C04YG.LIZ(id, dataCenter) != null) {
                C04YG.LIZ(getRoom().getId(), this.dataCenter).Pm1().setValue(Boolean.TRUE);
            }
        }
        DescriptorList descriptorList = new DescriptorList();
        LayerDescriptorList layerDescriptorListLIZLLL = descriptorList.LIZLLL();
        LayerDescriptorList layerDescriptorListLJ = descriptorList.LJ();
        layerDescriptorListLIZLLL.addAll(new CastScreenDependence().LIZJ());
        if (!this.isPreLoadedP0Widget) {
            layerDescriptorListLIZLLL.addAll(descriptorList.LJIIIIZZ());
            layerDescriptorListLIZLLL.addAll(descriptorList.LIZJ());
            layerDescriptorListLJ.addAll(descriptorList.LJII());
            layerDescriptorListLJ.addAll(descriptorList.LIZIZ());
        }
        InterfaceC1561705xE interfaceC1561705xE = this.mComponentManager;
        LayerType layerType = C15821061g.LIZJ;
        interfaceC1561705xE.rj(layerType, layerDescriptorListLIZLLL);
        this.mComponentManager.rj(C15821061g.LJ, layerDescriptorListLJ);
        this.mPortrait2ndDelegate = (ViewLayerDelegate) this.mComponentManager.kj(layerType, LayerIndex.INDEX_2);
        loadLiveRecordToolbarButton();
        if (!C668970Q5s.LJJII()) {
            clearKtvContainerMargins();
        }
        initFansGroupShareGuide();
        Gson gson = C937190aO2.LIZ;
        if (!this.mRoom.isMediaRoom() && !this.mRoom.isScreenshot && AnonymousClass0600.LIZ.getValue().booleanValue() && !C06EZ.LIZ()) {
            this.mWidgetManager.vV(R.id.knm, AnnouncementHighlightAudienceWidget.class);
        }
        this.mMagicGestureActivityAudienceWidget = new MagicGestureActivityAudienceWidget();
        this.mWidgetManager.load(this.mMagicGestureActivityAudienceWidget);
        checkAndUpdateCastScreenEntry();
        initFeedbackWidget();
        if (C1578705zy.LIZ.getValue().booleanValue()) {
            this.mWidgetManager.vV(R.id.v2__res_0x7f0a9067, C1624800sH5.class);
        }
        this.dataContext.Ml1().setValue(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0 A[PHI: r14
      0x00b0: PHI (r14v1 boolean) = (r14v0 boolean), (r14v3 boolean) binds: [B:43:0x00ad, B:34:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba  */
    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onAudienceFling(float r16, float r17) {
        /*
            Method dump skipped, instructions count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment.onAudienceFling(float, float):boolean");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        addOnTouchEventListener(this.rootViewTouchListener);
        return AnonymousClass0798.LIZJ(getContext(), viewGroup);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void hideInteractLayout(boolean z, boolean z2, boolean z3) {
        super.hideInteractLayout(z, z2, z3);
        if (!isScreenPortrait() && !z2) {
            return;
        }
        flingView(z, ClearScreenHelper.LIZLLL());
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP0Widgets(Room room, boolean z, final Function0<Unit> function0) {
        super.loadChildP0Widgets(room, z, function0);
        C0Q4F.LJ("loadChildP0Widgets", "call");
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
            multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("p0_widget", System.currentTimeMillis());
        }
        this.loadRevControlWidgetInP0 = C04SA.LIZ(this.mRoom, this.dataCenter);
        if (this.enableFragmentReset.booleanValue()) {
            C1544105uO c1544105uO = this.descriptorLoadOperator;
            if (c1544105uO != null) {
                c1544105uO.LIZIZ(new Runnable() { // from class: X.05x9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0Q4F.LJ("loadChildP0Widgets", "descriptorLoadOperator.loadP0Group");
                        AudiencePortraitInteractionFragment audiencePortraitInteractionFragment = this.b;
                        InterfaceC1561705xE interfaceC1561705xE = audiencePortraitInteractionFragment.mComponentManager;
                        LayerType layerType = C15821061g.LIZJ;
                        audiencePortraitInteractionFragment.mPortrait2ndDelegate = (ViewLayerDelegate) interfaceC1561705xE.kj(layerType, LayerIndex.INDEX_2);
                        if (this.b.loadRevControlWidgetInP0) {
                            ALogger.i("MultiLinkPreloadWidget", "load revControlWidget in P0");
                            AudiencePortraitInteractionFragment audiencePortraitInteractionFragment2 = this.b;
                            audiencePortraitInteractionFragment2.loadLinkRevControlWidget(audiencePortraitInteractionFragment2.rootView, true, true);
                        }
                        RoomContext roomContext = this.b.dataContext;
                        if (roomContext != null && roomContext.LLFZ() && this.b.isPortraitView() && LiveComponentStrategySwitch.enableVSStrategy()) {
                            AudiencePortraitInteractionFragment audiencePortraitInteractionFragment3 = this.b;
                            if (!audiencePortraitInteractionFragment3.isScreenCastLoaded) {
                                CastScreenDependence castScreenDependence = new CastScreenDependence();
                                audiencePortraitInteractionFragment3.isScreenCastLoaded = true;
                                audiencePortraitInteractionFragment3.mComponentManager.rj(layerType, castScreenDependence.LIZJ());
                            }
                        }
                        function0.invoke();
                    }
                });
                return;
            }
            return;
        }
        C1544105uO c1544105uO2 = this.descriptorLoadOperator;
        if (c1544105uO2 == null) {
            return;
        }
        c1544105uO2.LIZIZ(new Runnable() { // from class: X.05yM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.afterP0Task();
                function0.invoke();
            }
        });
    }

    public void loadLinkRevControlWidget(View view, boolean z, boolean z2) {
        if (isMobileGameLive() && C1732906jk.LIZ(this.mRoom, "LinkRevControl")) {
            return;
        }
        C060X c060xCreateRevPkAudienceControlWidget = ((IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)).createRevPkAudienceControlWidget(null, R.id.te_);
        this.mPkInteractControlWidget = c060xCreateRevPkAudienceControlWidget;
        this.mWidgetManager.load(R.id.l2__res_0x7f0a5167, c060xCreateRevPkAudienceControlWidget, z);
        if (getLiveMode() != LiveMode.VIDEO && getLiveMode() != LiveMode.AUDIO && !isMobileGameLive()) {
            if (getLiveMode() == LiveMode.THIRD_PARTY) {
                this.mLinkWidgetDelegate.LIZ = createThirdPartyLinkRevControlWidget(view, Boolean.valueOf(z2));
            }
        } else {
            this.mLinkWidgetDelegate.LIZ = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.060g
                @Override // X.InterfaceC20865516eA
                public final C20993716yq getLiveVideoClientFactory() {
                    InterfaceC316240CLb interfaceC316240CLb = this.LIZ.mVideoClientFactory;
                    if (interfaceC316240CLb != null) {
                        return new C20993716yq(interfaceC316240CLb);
                    }
                    return null;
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
            }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), Boolean.FALSE, z2);
        }
        this.mLinkWidgetDelegate.LIZJ(this.mWidgetManager, z);
    }

    public void showClearGuideView(ClearScreenConst$GuideType clearScreenConst$GuideType, String str, C06M4 c06m4) {
        C06N2 c06n2 = this.mSlideGuideView;
        if (c06n2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mContainer, c06n2);
        }
        Context context = getContext();
        if (context != null) {
            CleanScreenABUtils.onSlideTipHide();
            C06N2 c06n22 = new C06N2(context);
            this.mSlideGuideView = c06n22;
            c06n22.LIZ(clearScreenConst$GuideType);
            int i = C060C.LIZ[clearScreenConst$GuideType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ALogger.d("CLEAR_GUIDE_TAG", "展示清屏引导");
                    this.mSlideGuideView.setAnimResourceGecko("swipe_right.zip");
                    this.mSlideGuideView.setDestText(str);
                }
            } else {
                this.mSlideGuideView.setMultiLine(true);
                this.mSlideGuideView.setAnimResourceGecko("tap_check_mode.zip");
                if (RoomContext.vo1() != null && RoomContext.vo1().getCleanMode().getValue().intValue() == ClearScreenConst$InteractType.PURE_CLEAR.getId()) {
                    this.mSlideGuideView.setDestText(C1621630sBy.LJJIII(R.string.__res_0x7f119397));
                } else {
                    this.mSlideGuideView.setDestText(C1621630sBy.LJJIII(R.string.__res_0x7f119398));
                }
            }
            this.mSlideGuideView.LIZLLL();
            this.mSlideGuideView.setClickListener(c06m4);
            this.mContainer.addView(this.mSlideGuideView);
        }
        autoDismissTips(5000L);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setData(DataCenter dataCenter, boolean z, AbstractC1554105w0 abstractC1554105w0, EnterRoomExtra enterRoomExtra) {
        super.setData(dataCenter, z, abstractC1554105w0, enterRoomExtra);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (((Boolean) this.dataCenter.get("live_zoom_and_lock_notify", (String) Boolean.FALSE)).booleanValue()) {
            return false;
        }
        return super.onFling(motionEvent, motionEvent2, f, f2);
    }

    public void realLoadScreenControlWidget(final IBroadcastService iBroadcastService, View view, boolean z, IMessage iMessage) {
        this.mScreenLinkControlWidget = iBroadcastService.createScreenControlWidget(new InterfaceC1448780nhB() { // from class: X.060h
            @Override // X.InterfaceC1448780nhB
            public final InterfaceC316240CLb getLiveVideoClientFactory() {
                return this.LIZIZ.mVideoClientFactory;
            }

            @Override // X.InterfaceC1448780nhB
            public final Widget LIZ() {
                Widget widgetCreateScreenLiveWidget = iBroadcastService.createScreenLiveWidget(this.LIZIZ.mVideoClientFactory);
                this.LIZIZ.mWidgetManager.load(R.id.wx7, widgetCreateScreenLiveWidget);
                return widgetCreateScreenLiveWidget;
            }

            @Override // X.InterfaceC1448780nhB
            public final void LIZIZ(ScreenLiveLinkWidget screenLiveLinkWidget) {
                this.LIZIZ.mWidgetManager.unload(screenLiveLinkWidget);
            }
        }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), iMessage);
        this.mWidgetManager.load(R.id.l3i, this.mScreenLinkControlWidget);
    }

    private void loadLinkMultiControlWidget(IRoom iRoom, View view, boolean z, boolean z2) {
        RoomContext roomContext = this.dataContext;
        int iHashCode = 0;
        if ((roomContext == null || roomContext.isCleared()) && LINK_INTERCEPT_DISPOSED_ROOMS.INSTANCE.getValue().booleanValue()) {
            RoomContext roomContext2 = this.dataContext;
            if (roomContext2 != null) {
                iHashCode = roomContext2.hashCode();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RoomContext is not valid, this = ");
            sb.append(hashCode());
            sb.append(" context = ");
            sb.append(iHashCode);
            ALogger.w("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        System.currentTimeMillis();
        if (getLiveMode() == LiveMode.VIDEO || getLiveMode() == LiveMode.AUDIO || (isMobileGameLive() && !C1732906jk.LIZ(iRoom, "LinkMultiControl"))) {
            this.mLinkMultiControlWidget = ((IInteractService) ServiceManager.getService(IInteractService.class)).createLinkMultiControlWidget(new AnonymousClass0665(this, z, iRoom), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), Boolean.FALSE);
        } else if (getLiveMode() == LiveMode.THIRD_PARTY) {
            this.mLinkMultiControlWidget = createThirdPartyLinkMultiControlWidget(view);
        }
        ALogger.e("LinkMultiControlHelper", "加载mLinkMultiControlWidget");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isAsyncLoad = ");
        sb2.append(z);
        C0Q4F.LJ("loadLinkMultiControlWidget", StringBuilderCache.release(sb2));
        this.mWidgetManager.load(R.id.l29, this.mLinkMultiControlWidget, z);
        if (this.mLinkMultiControlWidget != null && iRoom != null && z2) {
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
            }
            this.mLinkMultiControlWidget.LJLJJI(iRoom);
        }
        if (this.mLinkMultiControlWidget != null && !getCloseRoomInterceptorList().contains(this.mLinkMultiControlWidget)) {
            getCloseRoomInterceptorList().add(0, this.mLinkMultiControlWidget);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onAudienceScroll(float f, float f2, float f3, float f4, float f5, float f6) {
        boolean z;
        boolean z2;
        boolean z3;
        ViewProxy viewProxyLJIIJJI;
        InterfaceC1560205wz interfaceC1560205wz;
        if (((Boolean) this.dataCenter.get("live_zoom_and_lock_notify", (String) Boolean.FALSE)).booleanValue()) {
            return;
        }
        float f7 = f3 - f;
        float f8 = f5 - f;
        float f9 = f6 - f2;
        LiveVerticalViewPager liveVerticalViewPager = this.viewPager;
        if (liveVerticalViewPager != null && liveVerticalViewPager.P) {
            z = true;
        } else {
            z = false;
        }
        C060E c060e = C1576505zc.LIZ;
        if (c060e.LIZIZ() && c060e.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && this.viewPager != null) {
            if (this.scrollOptOpen && !this.isNestedOutside && !z && f7 < 0.0f && Math.abs(f9) >= Math.abs(f8) * this.viewPager.getTanValue()) {
                return;
            }
        } else if (this.scrollOptOpen && !this.isNestedOutside && !z && f7 < 0.0f && Math.abs(f9) >= Math.abs(f8) * this.tanValue) {
            return;
        }
        if (isVsRoom() && isPortraitView() && LiveComponentStrategySwitch.enableVSStrategy() && !this.widgetLoadedProperty.LIZLLL.LIZIZ.c.booleanValue()) {
            return;
        }
        if (C18510076r.LJ(getRoom(), this.dataCenter)) {
            ALogger.i("AudiencePortraitInteractionFragment", "onAudienceScroll return by slide clean mode");
            return;
        }
        Boolean boolShouldDisableGestureForVrLive = shouldDisableGestureForVrLive();
        if (ClearScreenHelper.LJII() && RoomContext.vo1() != null && !RoomContext.vo1().In1().getValue().booleanValue() && C04NB.LIZ.getValue().booleanValue()) {
            z3 = true;
        } else {
            z3 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z3);
        if (CleanScreenABUtils.enableFlingExit() && !boolShouldDisableGestureForVrLive.booleanValue() && RoomContext.vo1() != null && ((RoomContext.vo1().getCleanMode().getValue().intValue() == 2 || boolValueOf.booleanValue()) && !RoomContext.vo1().Dn1().getValue().booleanValue())) {
            float f10 = f - f5;
            float f11 = f2 - f6;
            if (f10 > this.mInteractLayout.getWidth() / 2.0d && Math.abs(f10) > Math.abs(f11) && !this.hasSendLeaveMsg) {
                if (C1697606e3.LIZLLL(6, this.dataCenter)) {
                    return;
                }
                C1143804Sr.LIZIZ = true;
                RxBus.LIZJ().LIZ(new LiveEvent(6));
                HashMap map = new HashMap();
                map.put("leave_type", "draw");
                map.put("is_clear_mode", ProfileManager.VERSION);
                C16027069e.LIZLLL(map);
                C2359291HGy.LIZLLL().sendLog("live_leave", map, C274780Aj3.class, Room.class);
                this.hasSendLeaveMsg = true;
            }
        }
        if (C1EL5.LIZIZ() && this.mInteractLayout.getX() == 0.0f) {
            InterfaceC1578305zu interfaceC1578305zu = this.drawerDialogFragment;
            if (interfaceC1578305zu != null && interfaceC1578305zu.isDialogShowing()) {
                if (this.drawerDialogFragment.isDialogShowing()) {
                    this.drawerDialogFragment.translate(f7);
                    return;
                }
            } else if (f8 > 10.0f && Math.abs(f8) > Math.abs(f9) && C1EL5.LIZIZ()) {
                getArguments();
                if (C285200Azr.LIZIZ(getRoom()) && (!FOLLOW_SCENES.contains(C278020AoH.LJIILL().getReqFrom()) || ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin())) {
                    InterfaceC1578305zu interfaceC1578305zu2 = this.drawerDialogFragment;
                    if (interfaceC1578305zu2 == null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("pull_type", "draw");
                        RxBus.LIZJ().LIZ(new C1127404Mj("draw", null));
                        C1EL5.LIZJ(getActivity(), true, bundle, this.dataCenter);
                        C276610Am0.LIZIZ();
                        this.drawerDialogFragment = (LiveDrawerContainerDialog) getActivity().getSupportFragmentManager().findFragmentByTag("LiveDrawerContainerDialog");
                        return;
                    }
                    interfaceC1578305zu2.show(getActivity());
                    return;
                }
            }
        }
        if (isRecording()) {
            return;
        }
        if (isLinkModeGuest() && f7 <= 0.0f && CleanScreenABUtils.enableLinkGuestOptimize(this.mIsAnchor)) {
            return;
        }
        RoomContext roomContext = this.dataContext;
        if (roomContext != null && roomContext.Il1().getValue() != null && this.dataContext.Il1().getValue().f6(EXTERNAL_CONFIG_TYPE.Gesture, "rightScroll")) {
            return;
        }
        Boolean boolShouldDisableGestureForVrLive2 = shouldDisableGestureForVrLive();
        if (CleanScreenABUtils.enableCleanScreen(this.mIsAnchor) && !boolShouldDisableGestureForVrLive2.booleanValue()) {
            if (f7 <= 0.0f && ClearScreenHelper.LIZ()) {
                return;
            }
            int width = this.mInteractLayout.getWidth();
            if (this.mInteractLayout.getX() != 0.0f || f7 <= 0.0f) {
                if (this.mInteractLayout.getX() == this.mInteractLayout.getWidth() && f7 < 0.0f) {
                    return;
                }
                if (shouldTransHideInteract()) {
                    float f12 = width;
                    if (this.mInteractLayout.getX() != f12) {
                        flingView(true, false);
                        this.mInteractLayout.setX(f12);
                        return;
                    }
                    return;
                }
                float fMin = Math.min(Math.max(0.0f, this.mInteractLayout.getX() - f7), this.mInteractLayout.getWidth());
                if (isHideInteractLayout()) {
                    if (getView() == null) {
                        return;
                    }
                    float f13 = width;
                    float fMin2 = Math.min(1.0f, Math.max(0.0f, (fMin - (f13 / 2.0f)) / (f13 * 0.5f)));
                    if (getFifthDelegate() != null && (interfaceC1560205wz = (InterfaceC1560205wz) getFifthDelegate().LJ(this.mLiveLayerContext.getElementList().getClearScreenWater(), InterfaceC1560205wz.class)) != null && CleanScreenABUtils.enterWithSimpleMode()) {
                        interfaceC1560205wz.LJIIJ(fMin2);
                    }
                }
                this.mInteractLayout.setX(fMin);
                if (!CleanScreenABUtils.enterWithPureMode() && !CleanScreenABUtils.enterWithOriginMode() && !CleanScreenABUtils.enterWithSimpleMode()) {
                    ViewLayerDelegate<C1567305y8> viewLayerDelegate = this.mPortrait2ndDelegate;
                    if (viewLayerDelegate != null && (viewProxyLJIIJJI = viewLayerDelegate.LJIIJJI()) != null) {
                        viewProxyLJIIJJI.setX(fMin);
                    }
                    ViewLayerDelegate<C1567205y7> viewLayerDelegate2 = this.mPortrait6thDelegate;
                    if (viewLayerDelegate2 != null) {
                        viewLayerDelegate2.LJIIJJI().setX(fMin);
                    }
                } else {
                    if (AnonymousClass0606.LIZIZ) {
                        Iterator<ViewProxy> it = AnonymousClass0606.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().setX(fMin);
                        }
                    }
                    if (!this.mIsAnchor.booleanValue()) {
                        ClearScreenUtils.LJIILL(fMin);
                    }
                    String str = C1534205sn.LIZ;
                }
                if (this.mPortrait3rdDelegate != null && !CleanScreenABUtils.enableNewClear(this.mIsAnchor)) {
                    this.mPortrait3rdDelegate.LJIIJJI().setX(fMin);
                }
                this.decorationView.setX(fMin);
                this.highlightView.setX(fMin);
            }
        }
    }
}
