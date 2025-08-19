package com.bytedance.android.livesdk.chatroom.interact;

import X.AbstractC212611182c;
import X.AnonymousClass0610;
import X.AnonymousClass0681;
import X.C04OR;
import X.C04YG;
import X.C060X;
import X.C061X;
import X.C06H6;
import X.C06OH;
import X.C06OO;
import X.C06P2;
import X.C06RT;
import X.C06VI;
import X.C06XK;
import X.C076D;
import X.C078W;
import X.C07F3;
import X.C07GC;
import X.C07GL;
import X.C07NN;
import X.C0C5X;
import X.C1116204Ib;
import X.C1463105hK;
import X.C1528105ro;
import X.C1544105uO;
import X.C1553305vs;
import X.C1560805x5;
import X.C1563605xX;
import X.C1567305y8;
import X.C1572105yu;
import X.C1572305yw;
import X.C1574505zI;
import X.C1574605zJ;
import X.C1574705zK;
import X.C1575005zN;
import X.C1575905zW;
import X.C15815061a;
import X.C15821061g;
import X.C15822061h;
import X.C15823061i;
import X.C15825061k;
import X.C15834061t;
import X.C15836061v;
import X.C1611150rv4;
import X.C1616406El;
import X.C1625106Hu;
import X.C1627540sLV;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1633406Kz;
import X.C1634230sWI;
import X.C1641006Nx;
import X.C1646530sq8;
import X.C1673506aA;
import X.C1713006gX;
import X.C1722006hz;
import X.C1756906nc;
import X.C1804406vH;
import X.C1862107Ay;
import X.C1873007Fd;
import X.C1875507Gc;
import X.C2320471Fla;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C284470Ayg;
import X.C286110B3e;
import X.C937190aO2;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1546405ul;
import X.InterfaceC1561705xE;
import X.InterfaceC15833061s;
import X.InterfaceC1584170rDY;
import X.InterfaceC1589810rMe;
import X.InterfaceC15960066p;
import X.InterfaceC1608806Bn;
import X.InterfaceC1616790s4A;
import X.InterfaceC1625206Hv;
import X.InterfaceC1673906aE;
import X.InterfaceC20865516eA;
import X.InterfaceC275220Ajl;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS269S0200000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS65S0200000_3;
import Y.ARunnableS342S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG_V2;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.performance.layer.LayerFrameworkOptHelper;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.IAudienceRankService;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.room.api.rank.IAudienceRankType;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.castscreen.api.CastScreenDependence;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.views.bytecast.LiveCastControlLayout;
import com.bytedance.android.livesdk.castscreen.views.bytecast.ToolbarGameCastBehaviorForByteCast;
import com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.LinkWidgetDelegate;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.interact.AudienceLandscapeInteractionFragment;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.ui.behavior.LandscapePictureTypeBehavior;
import com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarLandscapeShareBehavior;
import com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarVideoQualityBehavior;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarBlockBehavior;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapePreviewControlWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltControllerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_VS_PLAYER_SCALE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.preinflate.LiveNitaViewInfo;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveInflateUtil;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdk.widgetdescriptor.template.LiveTemplateContext;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class AudienceLandscapeInteractionFragment extends AbsAudienceInteractionFragment implements View.OnTouchListener, AnonymousClass0681 {
    public static final List<String> FOLLOW_SCENES = Arrays.asList("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public LiveCastControlLayout castScreenLandscapeControlBg;
    public C1553305vs gameLandscapeDelegate;
    public Disposable gestureBehaviorDisposable;
    public Widget landscapeBarrageWidget;
    public C1463105hK landscapePositionSizeControllerWidget;
    public LandscapePreviewControlWidget mLandscapePreviewControlWidget;
    public LandscapeRootViewChangeManager mLandscapeRootViewChangeManager;
    public ToolbarLandscapeShareBehavior mLandscapeShareBehavior;
    public long mLostHideViewTouchTime;
    public View mRootView;
    public LiveRecyclableWidget mTextMessageWidget;
    public LandscapeVisibilityControllerWidget mVisibilityControllerWidget;
    public long start;
    public Optional<C06OO> landscapeSpiltManager = Optional.LIZIZ;
    public boolean mIsWidgetLoaded = false;
    public long interactionDuration = 0;
    public boolean isAhphaLandscape = false;
    public LinearLayout mGestureGuideArea = null;
    public LottieAnimationView mGestureGuideAnim = null;
    public InterfaceC1546405ul gameDelegateCallback = new InterfaceC1546405ul() { // from class: X.061p
    };

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void adjustMatchRoomForPad(PadOrientation padOrientation) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/interact/AudienceLandscapeInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AudienceLandscapeInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public boolean isAudienceLandscape() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public boolean isScreenPortrait() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public /* bridge */ /* synthetic */ void loadLiveStreamData() {
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LandscapeRootViewChangeManager lambda$prepareLandscapeWidget$10() {
        return this.mLandscapeRootViewChangeManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LandscapeRootViewChangeManager lambda$prepareLandscapeWidget$11() {
        return this.mLandscapeRootViewChangeManager;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public Optional<C06OO> getLandscapeSpiltManager() {
        return this.landscapeSpiltManager;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void reloadOtherWidget() {
        super.reloadOtherWidget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadChildImmediatelyP1Widget$14() {
        this.mWidgetManager.load(this.mLandscapePreviewControlWidget);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP2Task() {
        ALogger.i("COMPONENTX_AFTER", "afterP2Task AudienceLandscapeInteractionFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareLandscapeWidget$12() {
        this.mWidgetManager.load(this.mVisibilityControllerWidget);
        prepareShortTermIndicator();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void endOtherLoad() {
        ALogger.i("COMPONENTX_END", "endOtherLoad AudienceLandscapeInteractionFragment");
        afterPOtherTask();
        super.endOtherLoad();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void endP1Load() {
        ALogger.i("COMPONENTX_END", "endP1Load AudienceLandscapeInteractionFragment");
        afterP1Task();
        super.endP1Load();
    }

    public boolean isMobileGameLive() {
        if (getLiveMode() == LiveMode.SCREEN_RECORD) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isNeedStatusBarAdapt() {
        return DigHoleScreenUtil.LIZIZ(getContext(), false, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C076D.LIZ = System.currentTimeMillis();
    }

    private void clearDanmuByCamera() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        RoomContext roomContext = this.dataContext;
        if (roomContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContext.G.LIZ(roomContext, MiddlewareRoomContext.z8[24])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
    }

    private boolean isInteractionLayeredLoading() {
        LIVE_LANDSCAPE_OPT_CONFIG_V2 live_landscape_opt_config_v2 = LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE;
        if (live_landscape_opt_config_v2.getValue() != null && live_landscape_opt_config_v2.getValue().LIZLLL()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkNullOrCreateChangeManager$16() {
        if (getParentFragment() instanceof InterfaceC275220Ajl) {
            ((InterfaceC275220Ajl) getParentFragment()).getRealAction().preInitLandscapeRoomUIContext();
        }
    }

    private void subscribeLandscapeLockForVrLandscape() {
        ((InterfaceC918970Zue) this.dataContext.En1().onValueChanged().as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3((Object) this, 113));
    }

    private void tryClipChildren() {
        if (C15822061h.LIZ.getValue().booleanValue()) {
            FrameLayout frameLayout = this.mFontLayerMasterView;
            if (frameLayout != null) {
                frameLayout.setClipChildren(false);
            }
            FrameLayout frameLayout2 = this.mLayerMasterView;
            if (frameLayout2 != null) {
                frameLayout2.setClipChildren(false);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP0Task() {
        ALogger.i("COMPONENTX_AFTER", "afterP0Task AudienceLandscapeInteractionFragment");
        if (this.widgetLoadInterceptor != null) {
            initPermissionCheckWidget();
        }
        bindBackupSeiGuestManager(this.mRoom);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public GameAbsInteractionDelegate createGameInteractionDelegate() {
        C1553305vs c1553305vs = this.gameLandscapeDelegate;
        if (c1553305vs != null) {
            c1553305vs.LIZJ();
        }
        C1553305vs c1553305vs2 = new C1553305vs(this.dataContext, this.dataCenter, this.gameDelegateCallback);
        this.gameLandscapeDelegate = c1553305vs2;
        return c1553305vs2;
    }

    public void endVrGestureAnim() {
        LottieAnimationView lottieAnimationView = this.mGestureGuideAnim;
        if (lottieAnimationView != null && this.mGestureGuideArea != null) {
            lottieAnimationView.removeAllAnimatorListeners();
            this.mGestureGuideArea.setVisibility(8);
        }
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

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void hideOtherWidget() {
        super.hideOtherWidget();
        RoomContext roomContext = this.dataContext;
        if (roomContext != null && !roomContext.jl1().getValue().booleanValue()) {
            clearDanmuByCamera();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C076D.LIZ(this.dataCenter, this.mRoom);
        C1713006gX.LIZLLL().LJ().removeRecordStatsChangeListener(this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void reportInteractionLoadDuration() {
        if (!LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE.getValue().LJFF()) {
            super.reportInteractionLoadDuration();
        } else {
            this.interactionDuration = System.currentTimeMillis();
        }
    }

    private boolean canLoadOldMoreLive() {
        LiveTemplateContext liveTemplateContext;
        if (this.mLiveLayerContext == null || (liveTemplateContext = this.liveTemplateContext) == null || !liveTemplateContext.LIZ()) {
            return true;
        }
        return !this.liveTemplateContext.needHideOldElement(this.mLiveLayerContext.getElementList().getLandscapeMoreLive());
    }

    private boolean canLoadOldRankInfo() {
        LiveTemplateContext liveTemplateContext;
        if (this.mLiveLayerContext == null || (liveTemplateContext = this.liveTemplateContext) == null || !liveTemplateContext.LIZ()) {
            return true;
        }
        return !this.liveTemplateContext.needHideOldElement(this.mLiveLayerContext.getElementList().getLandscapeUserRank());
    }

    private boolean canLoadOldShortTouch() {
        LiveTemplateContext liveTemplateContext;
        if (this.mLiveLayerContext == null || (liveTemplateContext = this.liveTemplateContext) == null || !liveTemplateContext.LIZ()) {
            return true;
        }
        return !this.liveTemplateContext.needHideOldElement(this.mLiveLayerContext.getElementList().getLandscapeTopRightBanner());
    }

    private void changeWidgetLayout() {
        C1528105ro c1528105ro = new C1528105ro();
        if (LandscapePublicScreenUtils.isSpiltMode(false, this.mRoom)) {
            c1528105ro.LIZ = 0;
        } else {
            c1528105ro.LIZ = (int) getResources().getDimension(R.dimen.__res_0x7f070cb3);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_normal_gift_layout_bottom_margin_update", c1528105ro);
        }
    }

    private boolean checkNullOrCreateChangeManager() {
        DataCenter dataCenter;
        RoomContext roomContext;
        Room room = this.mRoom;
        if (room != null && room.isMergeVSRoom()) {
            return false;
        }
        if (this.mLandscapeRootViewChangeManager != null) {
            return true;
        }
        View view = this.mRootView;
        if (view == null || (dataCenter = this.dataCenter) == null || (roomContext = this.dataContext) == null) {
            return false;
        }
        this.mLandscapeRootViewChangeManager = new LandscapeRootViewChangeManager(view, dataCenter, roomContext, this.isFromLongerVideoHorizontal, new ARunnableS342S0100000_3(this, 16));
        return true;
    }

    private boolean disableOpenDrawer() {
        RoomContext roomContext = this.dataContext;
        if (roomContext != null && roomContext.Il1().getValue() != null && this.dataContext.Il1().getValue().f6(EXTERNAL_CONFIG_TYPE.Gesture, "leftScroll")) {
            return true;
        }
        return false;
    }

    private void loadShorttouchWidget() {
        RoomAuthStatus roomAuthStatus;
        Room room = this.mRoom;
        if (room != null && (roomAuthStatus = room.mRoomAuthStatus) != null) {
            if (!roomAuthStatus.enableShortTouch() && !this.mRoom.mRoomAuthStatus.enableEnhancedTouch()) {
                return;
            }
            this.mWidgetManager.BV(R.id.x_2_res_0x7f0a9e9e, C1627540sLV.class);
        }
    }

    private void logLandScape() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceLandscapeInteractionFragment = ");
        sb.append(System.currentTimeMillis());
        ALogger.d("AbsInteractionFragment", StringBuilderCache.release(sb));
        View view = this.mRootView;
        if (view != null && this.mRoom != null && this.dataCenter != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04Oe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PostRunnable AudienceLandscapeInteractionFragment = ");
                    sb2.append(System.currentTimeMillis());
                    ALogger.d("AbsInteractionFragment", StringBuilderCache.release(sb2));
                }
            });
            C076D.LIZIZ("landscape_interaction_show", this.dataCenter, this.mRoom, null);
        }
    }

    private void prepareShortTermIndicator() {
        try {
            Gson gson = C937190aO2.LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.int3.aud48", "pre2sho2ter3ind1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!LandscapeNewStyleUtils.LIZIZ() && canLoadOldShortTouch()) {
            loadShorttouchWidget();
        }
    }

    private void updateRootView() {
        if (checkNullOrCreateChangeManager()) {
            LandscapeRootViewChangeManager landscapeRootViewChangeManager = this.mLandscapeRootViewChangeManager;
            View view = this.mRootView;
            landscapeRootViewChangeManager.getClass();
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            landscapeRootViewChangeManager.LIZ = view;
            LandscapeRootViewChangeManager landscapeRootViewChangeManager2 = this.mLandscapeRootViewChangeManager;
            Message.obtain(landscapeRootViewChangeManager2.LJIIJJI, landscapeRootViewChangeManager2.LJI).sendToTarget();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void continueAfterWidgetLoaded() {
        super.continueAfterWidgetLoaded();
        this.mIsWidgetLoaded = true;
        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget;
        if (landscapeVisibilityControllerWidget != null && !isWidgetNull(landscapeVisibilityControllerWidget)) {
            this.mVisibilityControllerWidget.s01();
        }
        C1722006hz c1722006hz = new C1722006hz(InterfaceC1584170rDY.LJI.LIZ().booleanValue(), 0, "interaction_fragment");
        c1722006hz.LIZLLL = true;
        if (VrUtils.LJIIZILJ(this.dataCenter, true)) {
            c1722006hz.LIZ = true;
        }
        RxBus.LIZJ().LIZ(c1722006hz);
    }

    public void loadScreenControlWidget() {
        LivePluginSPIManager.LJFF.getClass();
        C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IBroadcastService.class);
        c2320471Fla.LJ(new C15815061a(this));
        c2320471Fla.LIZ.LIZ();
        c2320471Fla.LJI();
        c2320471Fla.LJFF("AudienceLandscapeInteractionFragment");
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onResume() {
        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget;
        if (isCanHideInteractionView() && !this.isAhphaLandscape) {
            this.mRootView.setAlpha(0.0f);
            this.isAhphaLandscape = true;
        }
        super.onResume();
        C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this);
        this.start = System.currentTimeMillis();
        if (this.mIsWidgetLoaded && (landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget) != null && !isWidgetNull(landscapeVisibilityControllerWidget)) {
            this.mVisibilityControllerWidget.s01();
        }
    }

    private void logEnableSwitchLandscape() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && RoomContext.xo1(dataCenter) != null) {
            if (!RoomContext.xo1(this.dataCenter).g9) {
                RoomContext.xo1(this.dataCenter).f9 = true;
                C2359291HGy.LIZLLL().sendLog("live_landscape_screen_enabled", null, new C274780Aj3(), Room.class);
                RoomContext.xo1(this.dataCenter).g9 = true;
                return;
            }
            return;
        }
        ALogger.i("LandscapeButtonWidget", "dataCenter || RoomContext is null");
    }

    private void registerGestureLayoutListener() {
        if (this.dataContext != null && this.mGestureDetectLayout != null) {
            if (!VrUtils.LJIILLIIL(this.dataCenter, true)) {
                ALogger.e("GestureDetectEvent", "registerGestureLayoutListener fail for not in vr landscape mode.");
                return;
            }
            InterfaceC1616790s4A<C1575905zW> interfaceC1616790s4AIo1 = this.dataContext.io1();
            if (interfaceC1616790s4AIo1 != null) {
                this.gestureBehaviorDisposable = interfaceC1616790s4AIo1.onEvent().subscribe(new AConsumerS91S0100000_3((Object) this, 122), new AConsumerS174S0000000_3(9));
            }
            RoomContext roomContext = this.dataContext;
            List<C1575905zW> list = roomContext.z9;
            roomContext.z9 = null;
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    lambda$registerGestureLayoutListener$8(list.get(i));
                }
                return;
            }
            return;
        }
        ALogger.e("GestureDetectEvent", "registerGestureLayoutListener fail for dataContext or mGestureDetectLayout is null.");
    }

    private void tryShowVrGestureGuide() {
        LinearLayout linearLayout;
        Room room = this.mRoom;
        if (room != null && room.isVrRoom()) {
            LiveVrContext.z.getClass();
            C06VI c06viLIZ = C1560805x5.LIZ();
            if (c06viLIZ == null || !VrUtils.LJIILLIIL(this.dataCenter, true) || c06viLIZ.JG() || !c06viLIZ.u01() || (linearLayout = this.mGestureGuideArea) == null || this.mGestureGuideAnim == null || this.dataContext == null) {
                return;
            }
            linearLayout.setVisibility(0);
            LottieAnimationView lottieAnimationView = this.mGestureGuideAnim;
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageAssetsFolder("swipe_leftRight/images");
                lottieAnimationView.setAnimation("swipe_leftRight/swipeLeftRight.json");
            }
            registerGestureGuideAnimatorListener(false);
            this.mGestureGuideAnim.playAnimation();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterP1Task() {
        Element<?> elementOj;
        GiftTrayWidget giftTrayWidgetZ2;
        ALogger.i("COMPONENTX_AFTER", "afterP1Task AudienceLandscapeInteractionFragment");
        if (shouldShowGiftAndGiftTrayWidget() && this.mLiveLayerContext != null && !C1572305yw.LIZ.getValue().booleanValue() && (elementOj = this.mComponentManager.oj(C15821061g.LIZJ, this.mLiveLayerContext.getElementList().getGift())) != null) {
            InterfaceC15960066p interfaceC15960066p = (InterfaceC15960066p) elementOj.LJFF(InterfaceC15960066p.class);
            if (!isScreenPortrait() && getLandscapeSpiltManager().LIZIZ() && interfaceC15960066p != null && (giftTrayWidgetZ2 = interfaceC15960066p.z2()) != null) {
                this.mWidgetManager.load(R.id.ysf, giftTrayWidgetZ2);
            }
        }
    }

    public boolean isCanHideInteractionView() {
        boolean z;
        if (((Integer) this.dataCenter.get("data_screen_change_status", (String) 0)).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean value = C1574605zJ.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue() || !z || C1574505zI.LIZ() || this.mIsAnchor.booleanValue() || this.mRoom.isMediaRoom() || this.mRoom.isMergeVSRoom()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadCommentWidget() {
        Room room;
        if (getLandscapeSpiltManager().LIZIZ() && (room = this.mRoom) != null) {
            if (room.isMediaRoom()) {
                this.mWidgetManager.xV(getLandscapeSpiltManager().LIZ().LJFF, ((ICommentService) ServiceManager.getService(ICommentService.class)).getMediaLandScapeCommentWidgetClass(), true, null);
            } else {
                if (!this.mRoom.isMergeVSRoom()) {
                    return;
                }
                this.mWidgetManager.xV(getLandscapeSpiltManager().LIZ().LJFF, ((ICommentService) ServiceManager.getService(ICommentService.class)).getVSSpiltLandscapeCommentWidgetClass(), true, null);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        String str;
        super.onStop();
        HashMap map = new HashMap();
        map.put("time", String.valueOf((System.currentTimeMillis() - this.start) / 1000));
        map.put("duration", String.valueOf((System.currentTimeMillis() - this.start) / 1000));
        if (isScreenPortrait()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("transverse_screen_duration", map, c274780Aj3, Room.class);
    }

    private void realLogInteractionDuration() {
        if (!C04OR.LIZ.getValue().LJIIIZ && getArguments() != null && !this.hasReportLoadDuration && getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME") > 0) {
            this.hasReportLoadDuration = true;
            long j = getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
            long j2 = this.interactionDuration;
            if (j2 > 0) {
                long j3 = j2 - j;
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(j3));
                map.put("room_type", LivePerformanceManager.convertRoomType(LiveMode.valueOf(getArguments().getInt("live.intent.extra.STREAM_TYPE", 0))));
                map.put("is_anchor", "0");
                C2359291HGy.LIZLLL().sendLog("livesdk_interaction_load_duration", map, Room.class, C274780Aj3.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_interaction_load_duration:  duration: ");
                sb.append(j3);
                C284470Ayg.LJI(StringBuilderCache.release(sb));
                this.interactionDuration = 0L;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if ((!this.mRoom.isMergeVSRoom() && C1646530sq8.LIZ.getValue().LJIIJ()) || (this.mRoom.isMergeVSRoom() && LIVE_ENABLE_VS_PLAYER_SCALE.INSTANCE.getValue().booleanValue())) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIILL(false);
            C07F3.LIZLLL().LIZ.removeObserver(MatchRoomLandScapeAnimUtil.LJIILLIIL);
        }
        if (getActivity() != null && getActivity().getWindow() != null && checkNullOrCreateChangeManager()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()).getViewTreeObserver(), this.mLandscapeRootViewChangeManager.LJIJJ);
        }
        realLogInteractionDuration();
        System.currentTimeMillis();
        C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        C076D.LIZ = 0L;
        this.dataContext.Ml1().setValue(Boolean.FALSE);
        Disposable disposable = this.gestureBehaviorDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.gestureBehaviorDisposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    @Deprecated(message = "兼容旧版本的耦合，不要使用，马上就删(Q1容器治理)")
    public void afterPOtherTask() {
        ALogger.i("COMPONENTX_AFTER", "afterPOtherTask AudienceLandscapeInteractionFragment");
        this.mPortrait2ndDelegate = (ViewLayerDelegate) this.mComponentManager.kj(C15821061g.LIZJ, LayerIndex.INDEX_2);
        if (!this.mRoom.isMediaRoom()) {
            loadLiveRecordToolbarButton();
            if (canLoadLandscapeDanmaku(this.mRoom) && this.widgetLoadInterceptor == null) {
                this.landscapeBarrageWidget = ((IBarrageService) ServiceManager.getService(IBarrageService.class)).provideLandscapeBarrageWidget();
                this.mWidgetManager.load(R.id.sgl, this.landscapeBarrageWidget);
            }
            if (!this.mRoom.isMediaRoom() && canLoadOldLandscapeDiscovery()) {
                this.mWidgetManager.BV(R.id.o_h_res_0x7f0a65d3, ((IDiscoveryService) ServiceManager.getService(IDiscoveryService.class)).getLiveSceneWidget());
            }
            loadDynamicWidget(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), false, false);
            if (getLiveMode() == LiveMode.THIRD_PARTY || isMobileGameLive() || isMobileHorizontal(this.mRoom)) {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                C0C5X c0c5x = new C0C5X() { // from class: X.0668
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
                            this.LIZ.mWidgetManager.AV(R.id._4j1_res_0x7f0ac63c, multiLinkVideoTalkRoomGuestWidgetLJI, zLIZ, zLIZ);
                            return multiLinkVideoTalkRoomGuestWidgetLJI;
                        }
                        ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService().getClass();
                        InteractAudienceGuestWidget interactAudienceGuestWidget = new InteractAudienceGuestWidget();
                        this.LIZ.mWidgetManager.AV(R.id.r_w_res_0x7f0a78ea, interactAudienceGuestWidget, zLIZ, zLIZ);
                        return interactAudienceGuestWidget;
                    }
                };
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32);
                Boolean bool = Boolean.FALSE;
                this.mLinkMultiControlWidget = iInteractService.createLinkMultiControlWidget(c0c5x, viewGroup, bool);
                this.mWidgetManager.load(R.id.l29, this.mLinkMultiControlWidget);
                C060X c060xCreateRevPkAudienceControlWidget = ((IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)).createRevPkAudienceControlWidget(null, R.id.te_);
                this.mPkInteractControlWidget = c060xCreateRevPkAudienceControlWidget;
                this.mWidgetManager.load(R.id.l2__res_0x7f0a5167, (Widget) c060xCreateRevPkAudienceControlWidget, true);
                AnonymousClass0610 anonymousClass0610CreateRevMultiControlWidget = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.060j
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
                }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), bool, false);
                LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
                linkWidgetDelegate.LIZ = anonymousClass0610CreateRevMultiControlWidget;
                linkWidgetDelegate.LIZJ(this.mWidgetManager, true);
                loadScreenControlWidget();
            }
        }
        this.landscapePositionSizeControllerWidget = new C1463105hK(getView());
        this.mWidgetManager.load(this.landscapePositionSizeControllerWidget);
        loadKtvControlWidget();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareLandscapeWidget() {
        Room room;
        Room room2;
        super.prepareLandscapeWidget();
        C06OO c06oo = null;
        if (this.mRoom != null && VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            if (LandscapePublicScreenUtils.isSpiltMode(false, this.mRoom)) {
                C06OO c06oo2 = this.landscapeSpiltManager.LIZ;
                if (c06oo2 != null) {
                    c06oo = c06oo2;
                }
                this.mWidgetManager.load(new LandscapeSpiltControllerWidget(c06oo, new InterfaceC1144304Sw() { // from class: X.061l
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return this.LIZ.lambda$prepareLandscapeWidget$10();
                    }
                }));
                return;
            }
            return;
        }
        LayerFrameworkOptHelper.LIZ.getClass();
        boolean zLIZIZ = LayerFrameworkOptHelper.LIZIZ();
        if (this.widgetLoadInterceptor == null && (room2 = this.mRoom) != null && !room2.isMediaRoom() && !this.mRoom.isMergeVSRoom() && canLoadOldRankInfo()) {
            this.mWidgetManager.vV(R.id.n87, ((IAudienceRankService) ServiceManager.getService(IAudienceRankService.class)).getAudienceRankWidget(IAudienceRankType.LIVE_LANDSCAPE_RANK_WIDGET));
            ALogger.i("AbsInteractionFragment", "new LandScapeRankInfoWidget load...");
        }
        View view = getView();
        C06OO c06oo3 = this.landscapeSpiltManager.LIZ;
        if (c06oo3 != null) {
            c06oo = c06oo3;
        }
        this.mVisibilityControllerWidget = new LandscapeVisibilityControllerWidget(view, c06oo, new InterfaceC1144304Sw() { // from class: X.061m
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return this.LIZ.lambda$prepareLandscapeWidget$11();
            }
        });
        if (zLIZIZ) {
            GlobalHandler.LJFF(new ARunnableS342S0100000_3(this, 17));
        } else {
            this.mWidgetManager.load(this.mVisibilityControllerWidget);
            prepareShortTermIndicator();
        }
        if (C286110B3e.LIZIZ() && (room = this.mRoom) != null && !room.isMediaRoom() && !this.mRoom.isMergeVSRoom() && !this.mIsAnchor.booleanValue() && ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).isDrawerEnable(this.mRoom) && !this.mRoom.withAggregateColumn && !C1574705zK.LIZ.getValue().booleanValue()) {
            if (canLoadOldMoreLive()) {
                this.mWidgetManager.vV(R.id.n7__res_0x7f0a5ed9, ((IDiscoveryService) ServiceManager.getService(IDiscoveryService.class)).getDrawerEntranceWidget());
            }
            this.dataCenter.observe("show_landscape_live_drawer_dialog", this);
            this.dataCenter.observe("cmd_landscape_interaction_hide", this);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void initViews(View view) {
        super.initViews(view);
        tryClipChildren();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        changeWidgetLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadChildOtherWidgets$15(Boolean bool) {
        if (bool.booleanValue()) {
            this.mRootView.setAlpha(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$5(Boolean bool) {
        if (bool.booleanValue()) {
            subscribeLandscapeLockForVrLandscape();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareOtherChildWidgets$13(Boolean bool) {
        if (bool.booleanValue()) {
            this.mRootView.setAlpha(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribeLandscapeLockForVrLandscape$7(Boolean bool) {
        if (bool.booleanValue()) {
            tryShowVrGestureGuide();
        } else {
            endVrGestureAnim();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void endP0Load(IRoom iRoom) {
        ALogger.i("COMPONENTX_END", "endP0Load AudienceLandscapeInteractionFragment");
        afterP0Task();
        super.endP0Load(iRoom);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
        }
        return dialogOnCreateDialog;
    }

    public void onEvent(C1625106Hu c1625106Hu) {
        if (!checkNullOrCreateChangeManager()) {
            return;
        }
        this.mLandscapeRootViewChangeManager.onEvent(c1625106Hu);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
        LandscapeRootViewChangeManager landscapeRootViewChangeManager = this.mLandscapeRootViewChangeManager;
        if (landscapeRootViewChangeManager != null) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            landscapeRootViewChangeManager.LJIIJ = z;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onSingleTapUp(MotionEvent motionEvent) {
        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget;
        if (landscapeVisibilityControllerWidget != null && !isWidgetNull(landscapeVisibilityControllerWidget)) {
            this.mVisibilityControllerWidget.s01();
        }
    }

    public AudienceLandscapeInteractionFragment(C1116204Ib c1116204Ib) {
        this.mLiveRoomContext = c1116204Ib;
    }

    private boolean isWidgetNull(LiveRecyclableWidget liveRecyclableWidget) {
        if (liveRecyclableWidget == null && new SSettingKey<Boolean>() { // from class: X.061j
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ALogger.i("LandscapeVisibilityControllerWidget", "widget is null");
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$0(View view) {
        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget;
        if (landscapeVisibilityControllerWidget != null && !isWidgetNull(landscapeVisibilityControllerWidget)) {
            this.mVisibilityControllerWidget.setVisibility(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$2(View view) {
        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget;
        if (landscapeVisibilityControllerWidget != null && !isWidgetNull(landscapeVisibilityControllerWidget)) {
            this.mVisibilityControllerWidget.setVisibility(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$3(View view) {
        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget;
        if (landscapeVisibilityControllerWidget != null && !isWidgetNull(landscapeVisibilityControllerWidget)) {
            this.mVisibilityControllerWidget.setVisibility(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$4(Boolean bool) {
        if (bool.booleanValue()) {
            LiveCastControlLayout liveCastControlLayout = this.castScreenLandscapeControlBg;
            if (liveCastControlLayout != null) {
                liveCastControlLayout.setVisibility(0);
                return;
            }
            return;
        }
        LiveCastControlLayout liveCastControlLayout2 = this.castScreenLandscapeControlBg;
        if (liveCastControlLayout2 == null) {
            return;
        }
        liveCastControlLayout2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$6(Boolean bool) {
        if (bool.booleanValue() && this.mRootView.getAlpha() == 0.0f && isCanHideInteractionView()) {
            this.mRootView.setAlpha(1.0f);
        }
    }

    public boolean canLoadLandscapeDanmaku(Room room) {
        if (room == null || room.isMediaRoom()) {
            return false;
        }
        if (room.isMergeVSRoom() && LandscapePublicScreenUtils.isSpiltMode(false, room)) {
            return false;
        }
        return true;
    }

    public boolean isMobileHorizontal(Room room) {
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        if (room == null || (sceneTypeInfo = room.getSceneTypeInfo()) == null || sceneTypeInfo.isLandscapeVerticalRoom() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void onOuterPageScrollStateChanged(int i) {
        super.onOuterPageScrollStateChanged(i);
        LandscapeRootViewChangeManager landscapeRootViewChangeManager = this.mLandscapeRootViewChangeManager;
        if (landscapeRootViewChangeManager != null) {
            landscapeRootViewChangeManager.getClass();
            boolean z = true;
            if (i != 1 && i != 2) {
                z = false;
            }
            landscapeRootViewChangeManager.LJIIJ = z;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP2WidgetWithEnterRoom(Room room) {
        super.prepareChildP2WidgetWithEnterRoom(room);
        if (isInteractionLayeredLoading()) {
            this.mComponentManager.rj(C15821061g.LIZJ, new DescriptorList().LJI());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: registerBehaviorEvents, reason: merged with bridge method [inline-methods] */
    public void lambda$registerGestureLayoutListener$8(C1575905zW c1575905zW) {
        GestureDetectLayout gestureDetectLayout;
        if (c1575905zW == null) {
            ALogger.e("GestureDetectEvent", "registerBehaviorEvents fail for null gestureDetectEvent.");
            return;
        }
        C06OH c06oh = c1575905zW.LIZIZ;
        if (c06oh != null && (gestureDetectLayout = this.mGestureDetectLayout) != null) {
            int i = c1575905zW.LIZ;
            if (i == 1) {
                gestureDetectLayout.LIZ(c06oh);
                return;
            } else {
                if (i != 2) {
                    return;
                }
                gestureDetectLayout.LIZLLL(c06oh);
                return;
            }
        }
        ALogger.e("GestureDetectEvent", "registerBehaviorEvents fail for null behavior or mGestureDetectLayout.");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void checkCommentVisibility(View view) {
        if (!canShowCommentWidget() && this.mIsAudienceMediaRoom) {
            if (getLandscapeSpiltManager().LIZIZ()) {
                UIUtils.setViewVisibility(getLandscapeSpiltManager().LIZ().LJFF, 8);
            }
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZ("ttlive_comment", "CommentWidget is not load, chat is disabled.");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void hideAudienceShare(boolean z) {
        super.hideAudienceShare(z);
        if (this.mLandscapeShareBehavior != null) {
            if (z) {
                C1673506aA.LIZLLL().LJ(ToolbarButton.SHARE.extended());
                C1673506aA.LIZLLL().LJFF(this.mLandscapeShareBehavior, ToolbarButton.SHARE);
                return;
            }
            C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
            ToolbarButton toolbarButton = ToolbarButton.SHARE;
            c06rtLIZLLL.LIZJ(this.mLandscapeShareBehavior, toolbarButton);
            C1673506aA.LIZLLL().LIZ(toolbarButton.extended());
        }
    }

    @Override // X.AnonymousClass0681
    public void onChange(ILiveRecordService.RecordStatus recordStatus) {
        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget;
        if (!isWidgetNull(this.mVisibilityControllerWidget) && (landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget) != null) {
            ILiveRecordService.RecordStatus recordStatus2 = ILiveRecordService.RecordStatus.READY;
            if (recordStatus == recordStatus2) {
                landscapeVisibilityControllerWidget.setVisibility(false);
            } else if (recordStatus == ILiveRecordService.RecordStatus.RECORDING) {
                landscapeVisibilityControllerWidget.setVisibility(true);
            }
            if (recordStatus != recordStatus2 && recordStatus != ILiveRecordService.RecordStatus.RECORDING) {
                LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget2 = this.mVisibilityControllerWidget;
                landscapeVisibilityControllerWidget2.E = true;
                landscapeVisibilityControllerWidget2.s01();
            } else {
                this.mVisibilityControllerWidget.zB();
                this.mVisibilityControllerWidget.E = false;
            }
        }
    }

    public void registerGestureGuideAnimatorListener(final boolean z) {
        if (this.mGestureGuideAnim != null && this.mGestureGuideArea != null) {
            LiveVrContext.z.getClass();
            final C06VI c06viLIZ = C1560805x5.LIZ();
            if (c06viLIZ == null) {
                return;
            }
            this.mGestureGuideAnim.removeAllAnimatorListeners();
            this.mGestureGuideAnim.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.061e
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    if (z) {
                        this.c.endVrGestureAnim();
                        c06viLIZ.EW();
                        return;
                    }
                    LottieAnimationView lottieAnimationView = this.c.mGestureGuideAnim;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setImageAssetsFolder("swipe_upDown/images");
                        lottieAnimationView.setAnimation("swipe_upDown/swipeUpDown.json");
                    }
                    this.c.registerGestureGuideAnimatorListener(true);
                    this.c.mGestureGuideAnim.playAnimation();
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void setBottomViewVisibility(int i) {
        super.setBottomViewVisibility(i);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            boolean z = true;
            if (VrUtils.LJIILLIIL(dataCenter, true)) {
                C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode()));
                if (i != 8) {
                    z = false;
                }
                c1631206KdLIZ.LIZIZ(new ClearScreenEvent(z));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP1WidgetWithEnterRoom(Room room) {
        Element<?> elementOj;
        GiftTrayWidget giftTrayWidgetZ2;
        super.prepareChildP1WidgetWithEnterRoom(room);
        if (isInteractionLayeredLoading()) {
            this.mComponentManager.rj(C15821061g.LIZJ, new DescriptorList().LJFF());
        }
        if (shouldShowGiftAndGiftTrayWidget() && this.mLiveLayerContext != null && !C1572305yw.LIZ.getValue().booleanValue() && (elementOj = this.mComponentManager.oj(C15821061g.LIZJ, this.mLiveLayerContext.getElementList().getGift())) != null) {
            InterfaceC15960066p interfaceC15960066p = (InterfaceC15960066p) elementOj.LJFF(InterfaceC15960066p.class);
            if (!isScreenPortrait() && getLandscapeSpiltManager().LIZIZ() && interfaceC15960066p != null && (giftTrayWidgetZ2 = interfaceC15960066p.z2()) != null) {
                this.mWidgetManager.load(R.id.ysf, giftTrayWidgetZ2);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildImmediatelyP1Widget(Room room) {
        C1572105yu.LIZIZ("load child immediately p1 widget start");
        if (this.widgetLoadInterceptor != null) {
            Room room2 = this.mRoom;
            if (room2 != null && !room2.isMediaRoom() && !this.mRoom.isMergeVSRoom() && canLoadOldRankInfo()) {
                try {
                    UIUtils.updateLayoutMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.pk5), -3, (int) UIUtils.dip2Px(getContext(), 53.0f), -3, -3);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.int3.aud48", "lochi1immp1wid", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.e("AbsInteractionFragment", "updateLayoutMargin error");
                }
                this.mWidgetManager.vV(R.id.n87, ((IAudienceRankService) ServiceManager.getService(IAudienceRankService.class)).getAudienceRankWidget(IAudienceRankType.LIVE_LANDSCAPE_RANK_WIDGET));
                ALogger.i("AbsInteractionFragment", "new LandScapeRankInfoWidget load...");
            }
            if (canLoadLandscapeDanmaku(this.mRoom)) {
                this.landscapeBarrageWidget = ((IBarrageService) ServiceManager.getService(IBarrageService.class)).provideLandscapeBarrageWidget();
                this.mWidgetManager.load(R.id.sgl, this.landscapeBarrageWidget);
            }
            LayerFrameworkOptHelper.LIZ.getClass();
            boolean zLIZIZ = LayerFrameworkOptHelper.LIZIZ();
            this.mLandscapePreviewControlWidget = new LandscapePreviewControlWidget(getView());
            if (zLIZIZ) {
                GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.dataCenter), new ARunnableS342S0100000_3(this, 18));
            } else {
                this.mWidgetManager.load(this.mLandscapePreviewControlWidget);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onChanged(KVData kVData) {
        Room room;
        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget;
        super.onChanged(kVData);
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            key.getClass();
            int i = 0;
            switch (key.hashCode()) {
                case 660308977:
                    if (key.equals("data_is_media_replay_playing") && !isWidgetNull(this.mVisibilityControllerWidget)) {
                        boolean zBooleanValue = ((Boolean) kVData.getData()).booleanValue();
                        LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget2 = this.mVisibilityControllerWidget;
                        if (landscapeVisibilityControllerWidget2 != null) {
                            landscapeVisibilityControllerWidget2.E = zBooleanValue;
                            if (zBooleanValue) {
                                landscapeVisibilityControllerWidget2.s01();
                                break;
                            } else {
                                landscapeVisibilityControllerWidget2.zB();
                                break;
                            }
                        }
                    }
                    break;
                case 973431416:
                    if (key.equals("cmd_landscape_interaction_hide") && (landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget) != null && !isWidgetNull(landscapeVisibilityControllerWidget)) {
                        this.mVisibilityControllerWidget.setVisibility(false);
                        break;
                    }
                    break;
                case 1271279689:
                    if (key.equals("show_landscape_live_drawer_dialog") && ((Boolean) kVData.getData()).booleanValue() && !isWidgetNull(this.mVisibilityControllerWidget)) {
                        this.mVisibilityControllerWidget.setVisibility(false);
                        break;
                    }
                    break;
                case 1871873441:
                    if (key.equals("data_room_comment_status") && getView() != null && (room = this.mRoom) != null && room.mRoomAuthStatus != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qs__res_0x7f0a6f60);
                        if (!this.mRoom.mRoomAuthStatus.enableChat) {
                            i = 8;
                        }
                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
                        InterfaceC1625206Hv interfaceC1625206Hv = this.mTextMessageWidget;
                        float f = C1563605xX.LIZ;
                        if (interfaceC1625206Hv != null && (interfaceC1625206Hv instanceof InterfaceC1589810rMe)) {
                            ((InterfaceC1589810rMe) interfaceC1625206Hv).GB("comment_status_event");
                            break;
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Room room;
        IMediaReplayService iMediaReplayService;
        Disposable disposableRegisterExpBizListener;
        Disposable disposableSubscribe;
        super.onActivityCreated(bundle);
        final C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
        C1567305y8 c1567305y8 = this.mLiveLayerContext;
        if (c1567305y8 == null || c1567305y8.getTemplateContext() == null || this.mLiveLayerContext.getElementList() == null || !this.mLiveLayerContext.getTemplateContext().needHideOldElement(this.mLiveLayerContext.getElementList().getLandscapeMediaView())) {
            c06rtLIZLLL.LIZJ(new C06P2(), ToolbarButton.SWITCH_SCREEN_ORIENTATION);
        }
        Context context = getContext();
        Room room2 = this.mRoom;
        FragmentActivity activity = getActivity();
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.mUserCenter;
        getRoomMemberCountStr();
        this.mLandscapeShareBehavior = new ToolbarLandscapeShareBehavior(context, room2, activity, interfaceC1485280oe3, this.dataCenter, this.dataContext);
        if (isEnableShare()) {
            c06rtLIZLLL.LIZJ(this.mLandscapeShareBehavior, ToolbarButton.SHARE);
        }
        c06rtLIZLLL.LIZJ(new C1804406vH(true), ToolbarButton.MANAGE);
        if (C1875507Gc.LIZLLL() && !this.isFromLongerVideoHorizontal) {
            c06rtLIZLLL.LIZJ(new LandscapePictureTypeBehavior(this.mRoom), ToolbarButton.LIVE_PICTURE_TYPE);
        }
        if (C1875507Gc.LIZ == 0) {
            C1875507Gc.LIZJ = true;
        } else {
            C1875507Gc.LIZJ = false;
        }
        CastScreenDependence castScreenDependence = new CastScreenDependence();
        Room room3 = this.mRoom;
        if ((room3 != null && ((room3.isThirdParty || room3.isScreenshot) && room3.getRoomAuthStatus() != null && this.mRoom.getRoomAuthStatus().castScreen == 1)) || (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.PAID_ROOM) && enableLiveCast())) {
            ACListenerS41S0100000_3 aCListenerS41S0100000_3 = new ACListenerS41S0100000_3(this, 109);
            if (!LiveByteCastManager.LIZIZ()) {
                final ToolbarGameCastBehaviorForByteCast toolbarGameCastBehaviorForByteCastLIZLLL = castScreenDependence.LIZLLL(this.mRoom, aCListenerS41S0100000_3, null);
                if (toolbarGameCastBehaviorForByteCastLIZLLL instanceof C078W) {
                    c06rtLIZLLL.LIZJ(toolbarGameCastBehaviorForByteCastLIZLLL, ToolbarButton.GAME_CAST_SCREEN);
                }
                DataCenter dataCenter = this.dataCenter;
                C07GC.B2.getClass();
                Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter).dB("room_auth_cast_screen");
                if (propertyDB != null && (disposableSubscribe = propertyDB.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS269S0200000_3(toolbarGameCastBehaviorForByteCastLIZLLL, c06rtLIZLLL, 2))) != null) {
                    this.compositeSubscription.add(disposableSubscribe);
                }
                ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
                if (iLiveExpMiddlewareService != null && (disposableRegisterExpBizListener = iLiveExpMiddlewareService.registerExpBizListener(C1611150rv4.LJ, new C06H6() { // from class: X.0621
                    @Override // X.C06H6, X.InterfaceC1620800sAd
                    public final boolean LIZJ() {
                        InterfaceC1673906aE interfaceC1673906aE = c06rtLIZLLL;
                        Object obj = toolbarGameCastBehaviorForByteCastLIZLLL;
                        if (interfaceC1673906aE != null && (obj instanceof C078W)) {
                            interfaceC1673906aE.LJFF((C078W) obj, ToolbarButton.GAME_CAST_SCREEN);
                        }
                        return super.LIZJ();
                    }
                })) != null) {
                    this.compositeSubscription.add(disposableRegisterExpBizListener);
                }
            }
        }
        Room room4 = this.mRoom;
        if (room4 != null) {
            if (!room4.isMediaRoom()) {
                c06rtLIZLLL.LIZJ(new ToolbarBlockBehavior(), ToolbarButton.BLOCK);
            } else if (!C15834061t.LIZ() && ((iMediaReplayService = (IMediaReplayService) ServiceManager.getService(IMediaReplayService.class)) == null || (!iMediaReplayService.isReplaySync(this.mRoom.getId()) && !iMediaReplayService.shouldStartReplay(this.mRoom)))) {
                c06rtLIZLLL.LIZJ(new ToolbarBlockBehavior(), ToolbarButton.BLOCK_MEDIA);
            }
            if ((!this.mRoom.isMergeVSRoom() && C1646530sq8.LIZ.getValue().LJIIJ()) || (this.mRoom.isMergeVSRoom() && LIVE_ENABLE_VS_PLAYER_SCALE.INSTANCE.getValue().booleanValue())) {
                MatchRoomLandScapeAnimUtil.LIZ.getClass();
                MatchRoomLandScapeAnimUtil.LJIILL(true);
                MatchRoomLandScapeAnimUtil.LJJIFFI = VSMediaUIConfigHelper.LIZJ(this.dataCenter);
            }
        }
        if (getContext() != null && this.mRoom != null) {
            ToolbarVideoQualityBehavior toolbarVideoQualityBehavior = new ToolbarVideoQualityBehavior(getContext(), this.mRoom, isScreenPortrait(), new ACListenerS41S0100000_3(this, 110));
            if (toolbarVideoQualityBehavior.LIZ(this.mRoom)) {
                if (!this.mRoom.isMergeVSRoom() && !VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
                    if (!C1646530sq8.LIZ.getValue().LIZ() || this.mRoom.isMediaRoom()) {
                        c06rtLIZLLL.LIZJ(toolbarVideoQualityBehavior, ToolbarButton.SWITCH_VIDEO_QUALITY);
                    }
                } else {
                    c06rtLIZLLL.LJFF(toolbarVideoQualityBehavior, ToolbarButton.SWITCH_VIDEO_QUALITY);
                }
            }
        }
        InterfaceC1608806Bn interfaceC1608806BnLJIILLIIL = C1756906nc.LJIILLIIL();
        if (getContext() != null && (room = this.mRoom) != null && interfaceC1608806BnLJIILLIIL != null && !room.isMergeVSRoom()) {
            c06rtLIZLLL.LIZJ(interfaceC1608806BnLJIILLIIL.LIZJ(this.mRoom, getContext(), isScreenPortrait()), ToolbarButton.QUICK_SCREEN_SHOT);
        }
        c06rtLIZLLL.LIZJ(new C1862107Ay(getContext(), this.dataCenter, new ACListenerS41S0100000_3(this, 111)), ToolbarButton.MORE);
        updateRootView();
        if (getActivity() != null && getActivity().getWindow() != null && checkNullOrCreateChangeManager()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()).getViewTreeObserver(), this.mLandscapeRootViewChangeManager.LJIJJ);
        }
        C1641006Nx c1641006NxDl1 = C1641006Nx.dl1();
        if (c1641006NxDl1 != null) {
            c1641006NxDl1.Zk1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Object) this, 123));
        }
        registerGestureLayoutListener();
        RoomContext roomContext = this.dataContext;
        if (roomContext != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1 = roomContext.nn1();
            if (interfaceC1162204ZtNn1.getValue().booleanValue()) {
                subscribeLandscapeLockForVrLandscape();
            } else {
                ((InterfaceC918970Zue) interfaceC1162204ZtNn1.onValueChanged().as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3((Object) this, 124));
            }
            RoomContext roomContext2 = this.dataContext;
            ((InterfaceC1616790s4A) roomContext2.V.LIZ(roomContext2, MiddlewareRoomContext.z8[37])).onEvent().subscribe(new AConsumerS91S0100000_3((Object) this, 112));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP0WidgetWithRoom(Room room, boolean z) {
        super.prepareChildP0WidgetWithRoom(room, z);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP2Widgets(Room room, final Function0<Unit> function0) {
        super.loadChildP2Widgets(room, function0);
        C1544105uO c1544105uO = this.descriptorLoadOperator;
        if (c1544105uO != null) {
            c1544105uO.LIZLLL(new Runnable() { // from class: X.061n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mGestureGuideArea = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._42r_res_0x7f0ac92e);
        this.mGestureGuideAnim = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._42q_res_0x7f0ac92d);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP1Widgets(Room room, final Function0<Unit> function0) {
        super.loadChildP1Widgets(room, function0);
        if (this.enableFragmentReset.booleanValue()) {
            C1544105uO c1544105uO = this.descriptorLoadOperator;
            if (c1544105uO != null) {
                c1544105uO.LIZJ(new Runnable() { // from class: X.05yv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GiftTrayWidget giftTrayWidgetZ2;
                        if (this.b.shouldShowGiftAndGiftTrayWidget() && this.b.mLiveLayerContext != null && !C1572305yw.LIZ.getValue().booleanValue()) {
                            AudienceLandscapeInteractionFragment audienceLandscapeInteractionFragment = this.b;
                            Element<?> elementOj = audienceLandscapeInteractionFragment.mComponentManager.oj(C15821061g.LIZJ, audienceLandscapeInteractionFragment.mLiveLayerContext.getElementList().getGift());
                            if (elementOj != null) {
                                InterfaceC15960066p interfaceC15960066p = (InterfaceC15960066p) elementOj.LJFF(InterfaceC15960066p.class);
                                if (!this.b.isScreenPortrait() && this.b.getLandscapeSpiltManager().LIZIZ() && interfaceC15960066p != null && (giftTrayWidgetZ2 = interfaceC15960066p.z2()) != null) {
                                    this.b.mWidgetManager.load(R.id.ysf, giftTrayWidgetZ2);
                                }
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
        c1544105uO2.LIZJ(new Runnable() { // from class: X.05yh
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
    public boolean onSingleTapConfirmed(MotionEvent motionEvent, Boolean bool) {
        InterfaceC15833061s interfaceC15833061s = this.widgetLoadInterceptor;
        boolean z = false;
        if (interfaceC15833061s != null && interfaceC15833061s.LIZ()) {
            LandscapePreviewControlWidget landscapePreviewControlWidget = this.mLandscapePreviewControlWidget;
            if (landscapePreviewControlWidget != null && landscapePreviewControlWidget.dataCenter != null) {
                if (landscapePreviewControlWidget.d) {
                    landscapePreviewControlWidget.d = false;
                    QmiHandler.removeCallbacksAndMessages2((Handler) landscapePreviewControlWidget.b.getValue(), null);
                    DataCenter dataCenter = landscapePreviewControlWidget.dataCenter;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("need_hide_landscape_in_live_widget", Boolean.TRUE);
                    }
                    if (landscapePreviewControlWidget.c) {
                        landscapePreviewControlWidget.Jg(false);
                        landscapePreviewControlWidget.c = false;
                    }
                }
                this.widgetLoadInterceptor.LIZIZ();
            }
        } else {
            LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget = this.mVisibilityControllerWidget;
            if (landscapeVisibilityControllerWidget != null && !isWidgetNull(landscapeVisibilityControllerWidget)) {
                ALogger.d("visibilityControlTag", "toggleInteractionVisibility");
                if (isCanHideInteractionView()) {
                    boolean z2 = this.isAhphaLandscape;
                    if (this.mRootView.getAlpha() == 0.0f) {
                        z = true;
                    }
                    if (z2 & z) {
                        this.mRootView.setAlpha(1.0f);
                        this.mVisibilityControllerWidget.UZ0();
                        return true;
                    }
                }
                this.mVisibilityControllerWidget.AA();
                this.mVisibilityControllerWidget.s01();
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onAudienceFling(float r8, float r9) {
        /*
            r7 = this;
            android.view.View r0 = r7.mInteractLayout
            r6 = 0
            if (r0 != 0) goto L6
            return r6
        L6:
            android.content.Context r0 = r7.getContext()
            boolean r0 = X.C1639130seC.LIZ(r0)
            r5 = 1
            r3 = 0
            if (r0 == 0) goto Lc4
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto Lc8
        L16:
            android.view.View r0 = r7.mInteractLayout
            float r0 = r0.getTranslationX()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto Lc8
            r1 = 1
        L21:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            com.bytedance.android.livesdk.chatroom.RoomContext r2 = com.bytedance.android.livesdk.chatroom.RoomContext.xo1(r0)
            if (r1 == 0) goto Lc3
            boolean r0 = X.C286110B3e.LIZIZ()
            if (r0 == 0) goto Lc3
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.mRoom
            if (r0 == 0) goto Lc3
            boolean r0 = r0.isMediaRoom()
            if (r0 != 0) goto Lc3
            java.lang.Boolean r0 = r7.mIsAnchor
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lc3
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.mRoom
            boolean r0 = r0.withAggregateColumn
            if (r0 != 0) goto Lc3
            r7.getArguments()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.getRoom()
            boolean r0 = X.C285200Azr.LIZIZ(r0)
            if (r0 == 0) goto Lc3
            java.util.List<java.lang.String> r1 = com.bytedance.android.livesdk.chatroom.interact.AudienceLandscapeInteractionFragment.FOLLOW_SCENES
            X.0AoH r0 = X.C278020AoH.LJIILL()
            java.lang.String r0 = r0.getReqFrom()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L74
            X.04QB r0 = com.bytedance.android.livesdk.TTLiveSDKContext.getHostService()
            X.0ofK r0 = (X.C1486070ofK) r0
            X.0oe3 r0 = r0.LJIIIIZZ()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto Lc3
        L74:
            android.view.View r0 = r7.mInteractLayout
            float r0 = r0.getTranslationX()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto Lc3
            float r1 = java.lang.Math.abs(r8)
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto Lc3
            X.04Zt r0 = r2.En1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lc3
            boolean r0 = r7.disableOpenDrawer()
            if (r0 != 0) goto Lc3
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r0 = "pull_type"
            java.lang.String r3 = "draw"
            r4.putString(r0, r3)
            com.bytedance.android.livesdk.rxbus.RxBus r2 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            X.04Mj r1 = new X.04Mj
            r0 = 0
            r1.<init>(r3, r0)
            r2.LIZ(r1)
            androidx.fragment.app.FragmentActivity r1 = r7.getActivity()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            X.C1EL5.LIZJ(r1, r5, r4, r0)
            X.C276610Am0.LIZIZ()
        Lc3:
            return r6
        Lc4:
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 <= 0) goto L16
        Lc8:
            r1 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.interact.AudienceLandscapeInteractionFragment.onAudienceFling(float, float):boolean");
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildOtherWidgets(Room room, final Function0<Unit> function0) {
        Room room2;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        C06XK c06xkProvideVSPlayerViewControlService;
        RoomContext roomContextXo1;
        super.loadChildOtherWidgets(room, function0);
        Room room3 = this.mRoom;
        if (room3 != null && room3.isMergeVSRoom() && (c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)).provideVSPlayerViewControlService(this.dataCenter)) != null && c06xkProvideVSPlayerViewControlService.provideContext() != null && !c06xkProvideVSPlayerViewControlService.provideContext().b && (roomContextXo1 = RoomContext.xo1(this.dataCenter)) != null) {
            this.mRootView.setAlpha(0.0f);
            this.compositeSubscription.add(roomContextXo1.bm1().onEvent().subscribe(new AConsumerS91S0100000_3((Object) this, 120)));
        }
        if (getLandscapeSpiltManager().LIZIZ()) {
            if (C1633406Kz.LIZIZ(this.mRoom)) {
                if (C1633406Kz.LIZ(this.mRoom)) {
                    RecyclableWidgetManager recyclableWidgetManager = this.mWidgetManager;
                    getLandscapeSpiltManager().LIZ().getClass();
                    this.mTextMessageWidget = recyclableWidgetManager.wV(R.id.ysh, ((IPublicScreenService) ServiceManager.getService(IPublicScreenService.class)).getTextWidget(this.dataCenter), false, null);
                }
            } else {
                RecyclableWidgetManager recyclableWidgetManager2 = this.mWidgetManager;
                getLandscapeSpiltManager().LIZ().getClass();
                this.mTextMessageWidget = recyclableWidgetManager2.wV(R.id.ysh, ((IPublicScreenService) ServiceManager.getService(IPublicScreenService.class)).getTextWidget(this.dataCenter), false, null);
            }
        }
        LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
        CastScreenDependence castScreenDependence = new CastScreenDependence();
        Room room4 = this.mRoom;
        if (!room4.isThirdParty && !room4.isScreenshot) {
            if (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.PAID_ROOM) && (C15823061i.LIZ.getValue().booleanValue() || enableLiveCast())) {
                if (C15825061k.LIZ.getValue().booleanValue()) {
                    layerDescriptorList.add(new C1616406El());
                } else {
                    Class clsLIZIZ = castScreenDependence.LIZIZ();
                    if (clsLIZIZ != null) {
                        this.mWidgetManager.BV(R.id.c7u, clsLIZIZ);
                    }
                }
            }
        } else {
            C15823061i c15823061i = C15823061i.LIZ;
            if (!c15823061i.getValue().booleanValue() && !enableLiveCast()) {
                if (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.PAID_ROOM) && (c15823061i.getValue().booleanValue() || enableLiveCast())) {
                    if (C15825061k.LIZ.getValue().booleanValue()) {
                        layerDescriptorList.add(new C1616406El());
                    } else {
                        Class clsLIZIZ2 = castScreenDependence.LIZIZ();
                        if (clsLIZIZ2 != null) {
                            this.mWidgetManager.BV(R.id.c7u, clsLIZIZ2);
                        }
                    }
                }
            } else if (C15825061k.LIZ.getValue().booleanValue()) {
                layerDescriptorList.add(new C1616406El());
            } else {
                Class clsLIZIZ3 = castScreenDependence.LIZIZ();
                if (clsLIZIZ3 != null) {
                    this.mWidgetManager.BV(R.id.c7u, clsLIZIZ3);
                }
            }
        }
        if (this.dataCenter != null && !C15825061k.LIZ.getValue().booleanValue() && (room2 = this.mRoom) != null && (roomSpecificSceneTypeInfo = room2.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom()) {
            new C15836061v(this.dataCenter).a.observe(this, new AObjectS65S0200000_3(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.c7u), 0));
        }
        this.mComponentManager.rj(C15821061g.LIZJ, layerDescriptorList);
        if (this.enableFragmentReset.booleanValue()) {
            C1544105uO c1544105uO = this.descriptorLoadOperator;
            if (c1544105uO != null) {
                c1544105uO.LIZ(new C061X(this, function0));
            }
            if (LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue()) {
                logEnableSwitchLandscape();
                return;
            }
            return;
        }
        C1544105uO c1544105uO2 = this.descriptorLoadOperator;
        if (c1544105uO2 != null) {
            c1544105uO2.LIZ(new Runnable() { // from class: X.05yi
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
        if (!LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue()) {
            return;
        }
        logEnableSwitchLandscape();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareOtherChildWidgets(View view, Bundle bundle) {
        Room room;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        C06XK c06xkProvideVSPlayerViewControlService;
        RoomContext roomContextXo1;
        super.prepareOtherChildWidgets(view, bundle);
        if (C284470Ayg.LIZLLL()) {
            loadKtvControlWidget();
        }
        Room room2 = this.mRoom;
        if (room2 != null && room2.isMergeVSRoom() && (c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)).provideVSPlayerViewControlService(this.dataCenter)) != null && c06xkProvideVSPlayerViewControlService.provideContext() != null && !c06xkProvideVSPlayerViewControlService.provideContext().b && (roomContextXo1 = RoomContext.xo1(this.dataCenter)) != null) {
            this.mRootView.setAlpha(0.0f);
            this.compositeSubscription.add(roomContextXo1.bm1().onEvent().subscribe(new AConsumerS91S0100000_3((Object) this, BuildConfig.VERSION_CODE)));
        }
        if (getLandscapeSpiltManager().LIZIZ()) {
            if (C1633406Kz.LIZIZ(this.mRoom)) {
                if (C1633406Kz.LIZ(this.mRoom)) {
                    RecyclableWidgetManager recyclableWidgetManager = this.mWidgetManager;
                    getLandscapeSpiltManager().LIZ().getClass();
                    this.mTextMessageWidget = recyclableWidgetManager.wV(R.id.ysh, ((IPublicScreenService) ServiceManager.getService(IPublicScreenService.class)).getTextWidget(this.dataCenter), false, null);
                }
            } else {
                RecyclableWidgetManager recyclableWidgetManager2 = this.mWidgetManager;
                getLandscapeSpiltManager().LIZ().getClass();
                this.mTextMessageWidget = recyclableWidgetManager2.wV(R.id.ysh, ((IPublicScreenService) ServiceManager.getService(IPublicScreenService.class)).getTextWidget(this.dataCenter), false, null);
            }
        }
        DescriptorList descriptorList = new DescriptorList();
        descriptorList.LIZLLL().addAll(descriptorList.LJIIIIZZ());
        if (!isInteractionLayeredLoading()) {
            descriptorList.LIZLLL().addAll(descriptorList.LJFF());
            descriptorList.LIZLLL().addAll(descriptorList.LJI());
        }
        CastScreenDependence castScreenDependence = new CastScreenDependence();
        Room room3 = this.mRoom;
        if (!room3.isThirdParty && !room3.isScreenshot) {
            if (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.PAID_ROOM) && (C15823061i.LIZ.getValue().booleanValue() || enableLiveCast())) {
                if (C15825061k.LIZ.getValue().booleanValue()) {
                    descriptorList.LIZLLL().add(new C1616406El());
                } else {
                    Class clsLIZIZ = castScreenDependence.LIZIZ();
                    if (clsLIZIZ != null) {
                        this.mWidgetManager.BV(R.id.c7u, clsLIZIZ);
                    }
                }
            }
        } else {
            C15823061i c15823061i = C15823061i.LIZ;
            if (!c15823061i.getValue().booleanValue() && !enableLiveCast()) {
                if (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.PAID_ROOM) && (c15823061i.getValue().booleanValue() || enableLiveCast())) {
                    if (C15825061k.LIZ.getValue().booleanValue()) {
                        descriptorList.LIZLLL().add(new C1616406El());
                    } else {
                        Class clsLIZIZ2 = castScreenDependence.LIZIZ();
                        if (clsLIZIZ2 != null) {
                            this.mWidgetManager.BV(R.id.c7u, clsLIZIZ2);
                        }
                    }
                }
            } else if (C15825061k.LIZ.getValue().booleanValue()) {
                descriptorList.LIZLLL().add(new C1616406El());
            } else {
                Class clsLIZIZ3 = castScreenDependence.LIZIZ();
                if (clsLIZIZ3 != null) {
                    this.mWidgetManager.BV(R.id.c7u, clsLIZIZ3);
                }
            }
        }
        if (this.dataCenter != null && !C15825061k.LIZ.getValue().booleanValue() && (room = this.mRoom) != null && (roomSpecificSceneTypeInfo = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom()) {
            new C15836061v(this.dataCenter).a.observe(this, new AObjectS65S0200000_3(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.c7u), 1));
        }
        InterfaceC1561705xE interfaceC1561705xE = this.mComponentManager;
        LayerType layerType = C15821061g.LIZJ;
        interfaceC1561705xE.rj(layerType, descriptorList.LIZLLL());
        descriptorList.LJ().addAll(descriptorList.LJII());
        this.mComponentManager.rj(C15821061g.LJ, descriptorList.LJ());
        this.mPortrait2ndDelegate = (ViewLayerDelegate) this.mComponentManager.kj(layerType, LayerIndex.INDEX_2);
        if (!this.mRoom.isMediaRoom()) {
            loadLiveRecordToolbarButton();
            if (canLoadLandscapeDanmaku(this.mRoom)) {
                this.landscapeBarrageWidget = ((IBarrageService) ServiceManager.getService(IBarrageService.class)).provideLandscapeBarrageWidget();
                this.mWidgetManager.load(R.id.sgl, this.landscapeBarrageWidget);
            }
            if (!this.mRoom.isMediaRoom() && canLoadOldLandscapeDiscovery()) {
                this.mWidgetManager.BV(R.id.o_h_res_0x7f0a65d3, ((IDiscoveryService) ServiceManager.getService(IDiscoveryService.class)).getLiveSceneWidget());
            }
            loadDynamicWidget(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), false, false);
            if (getLiveMode() == LiveMode.THIRD_PARTY || isMobileGameLive() || isMobileHorizontal(this.mRoom)) {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                C0C5X c0c5x = new C0C5X() { // from class: X.0669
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
                            this.LIZ.mWidgetManager.AV(R.id._4j1_res_0x7f0ac63c, multiLinkVideoTalkRoomGuestWidgetLJI, zLIZ, zLIZ);
                            return multiLinkVideoTalkRoomGuestWidgetLJI;
                        }
                        ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService().getClass();
                        InteractAudienceGuestWidget interactAudienceGuestWidget = new InteractAudienceGuestWidget();
                        this.LIZ.mWidgetManager.AV(R.id.r_w_res_0x7f0a78ea, interactAudienceGuestWidget, zLIZ, zLIZ);
                        return interactAudienceGuestWidget;
                    }
                };
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32);
                Boolean bool = Boolean.FALSE;
                this.mLinkMultiControlWidget = iInteractService.createLinkMultiControlWidget(c0c5x, viewGroup, bool);
                this.mWidgetManager.load(R.id.l29, this.mLinkMultiControlWidget);
                C060X c060xCreateRevPkAudienceControlWidget = ((IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)).createRevPkAudienceControlWidget(null, R.id.te_);
                this.mPkInteractControlWidget = c060xCreateRevPkAudienceControlWidget;
                this.mWidgetManager.load(R.id.l2__res_0x7f0a5167, (Widget) c060xCreateRevPkAudienceControlWidget, true);
                AnonymousClass0610 anonymousClass0610CreateRevMultiControlWidget = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.060k
                    @Override // X.InterfaceC20865516eA
                    public final void LIZIZ(Widget widget) {
                    }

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
                }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.s32), bool, false);
                LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
                linkWidgetDelegate.LIZ = anonymousClass0610CreateRevMultiControlWidget;
                linkWidgetDelegate.LIZJ(this.mWidgetManager, true);
                loadScreenControlWidget();
            }
        }
        this.landscapePositionSizeControllerWidget = new C1463105hK(getView());
        this.mWidgetManager.load(this.landscapePositionSizeControllerWidget);
    }

    public static /* synthetic */ void lambda$onActivityCreated$1(Object obj, InterfaceC1673906aE interfaceC1673906aE, C1873007Fd c1873007Fd) {
        if (c1873007Fd.LIZIZ() && (obj instanceof C078W)) {
            ALogger.e("liveRefinedDegrade", "auth castScreen update to hide castscreentoolbar");
            interfaceC1673906aE.LJFF((C078W) obj, ToolbarButton.GAME_CAST_SCREEN);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP0Widgets(Room room, boolean z, final Function0<Unit> function0) {
        super.loadChildP0Widgets(room, z, function0);
        if (this.enableFragmentReset.booleanValue()) {
            C1544105uO c1544105uO = this.descriptorLoadOperator;
            if (c1544105uO != null) {
                c1544105uO.LIZIZ(new Runnable() { // from class: X.060o
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AudienceLandscapeInteractionFragment audienceLandscapeInteractionFragment = this.b;
                        if (audienceLandscapeInteractionFragment.widgetLoadInterceptor != null) {
                            audienceLandscapeInteractionFragment.initPermissionCheckWidget();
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
        c1544105uO2.LIZIZ(new Runnable() { // from class: X.05yx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.afterP0Task();
                function0.invoke();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootView = LiveInflateUtil.LIZIZ("AudienceLandscapeInteractionFragment", LiveNitaViewInfo.TTLIVE_FRAGMENT_LANDSCAPE_INTERACTION, getActivity(), viewGroup);
        logLandScape();
        C1575005zN c1575005zN = C1575005zN.LIZ;
        if (c1575005zN.getValue().booleanValue()) {
            LiveCastControlLayout liveCastControlLayout = (LiveCastControlLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.c7p);
            this.castScreenLandscapeControlBg = liveCastControlLayout;
            liveCastControlLayout.setEnable(c1575005zN.getValue().booleanValue());
        }
        C1641006Nx c1641006NxDl1 = C1641006Nx.dl1();
        if (c1641006NxDl1 != null && c1641006NxDl1.Zk1().getValue().booleanValue()) {
            LiveCastControlLayout liveCastControlLayout2 = this.castScreenLandscapeControlBg;
            if (liveCastControlLayout2 != null) {
                liveCastControlLayout2.setVisibility(0);
            }
        } else {
            LiveCastControlLayout liveCastControlLayout3 = this.castScreenLandscapeControlBg;
            if (liveCastControlLayout3 != null) {
                liveCastControlLayout3.setVisibility(8);
            }
        }
        if (LandscapePublicScreenUtils.isSpiltMode(false, this.mRoom)) {
            C06OO c06oo = new C06OO(this.mRootView);
            c06oo.LJFF();
            this.landscapeSpiltManager = Optional.LIZJ(c06oo);
            return c06oo.LIZIZ;
        }
        return this.mRootView;
    }
}
