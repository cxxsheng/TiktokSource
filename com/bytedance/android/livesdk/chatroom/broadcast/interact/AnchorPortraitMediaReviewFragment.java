package com.bytedance.android.livesdk.chatroom.broadcast.interact;

import X.AbstractC1554105w0;
import X.AbstractC212611182c;
import X.C04QX;
import X.C04R9;
import X.C050E;
import X.C061O;
import X.C061U;
import X.C078W;
import X.C0C7H;
import X.C1408970mey;
import X.C1481430oXq;
import X.C1486070ofK;
import X.C1526605rZ;
import X.C1528305rq;
import X.C1559805wv;
import X.C1563205xT;
import X.C1563805xZ;
import X.C16005068i;
import X.C16028069f;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1673506aA;
import X.C187O;
import X.C1889107Li;
import X.C1DHJ;
import X.C1DLE;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C284470Ayg;
import X.InterfaceC1129004Mz;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162304Zu;
import X.InterfaceC1439640nSR;
import X.InterfaceC1439650nSS;
import X.InterfaceC1460480o03;
import X.InterfaceC1551405vZ;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702406ep;
import X.InterfaceC1808906w0;
import X.InterfaceC2336331GQq;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS296S0100000_3;
import Y.AObjectS486S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.profile.api.IProfileService;
import com.bytedance.android.live.room.api.IAudienceRankService;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.room.api.rank.IAudienceRankType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitMediaReviewFragment;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveBroadcastToolbarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.widget.LiveMediaReviewingWidget;
import com.bytedance.android.livesdk.config.INTERCEPT_DISPOSED_ROOMS;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_APM_MONITOR_V2;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.LiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.WidgetLoadState;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes34.dex */
public class AnchorPortraitMediaReviewFragment extends DialogFragment implements C04QX, InterfaceC1551405vZ, WeakHandler.IHandler, InterfaceC1439650nSS, InterfaceC1439640nSR, InterfaceC2336331GQq, InterfaceC1129004Mz, OnMessageListener, SceneInterface {
    public boolean currentUsingEnterRoom;
    public DataCenter dataCenter;
    public RoomContext dataContext;
    public AnimationSet l2RAnimationSet;
    public C061O mAnchorFlingCallback;
    public String mEnterLiveSource;
    public EnterRoomExtra mEnterRoomExtra;
    public View mFilterLayout;
    public TextView mFilterText;
    public GestureDetectLayout mGestureDetectLayout;
    public GestureDetector mGestureDetector;
    public Boolean mIsAnchor;
    public boolean mIsMediaRoom;
    public boolean mIsViewValid;
    public LiveBroadcastToolbarWidget mLiveBroadcastToolbarWidget;
    public LiveMediaReviewingWidget mLiveMediaReviewingWidget;
    public LiveMode mLiveMode;
    public AbstractC1554105w0 mLiveStatusListener;
    public Widget mNetSpeedMonitorWidget;
    public Room mRoom;
    public LiveRecyclableWidget mRoomUserInfoWidget;
    public Widget mWatchUserWidget;
    public RecyclableWidgetManager mWidgetManager;
    public IMessageManagerV2 messageManager;
    public Widget profileServiceWidget;
    public AnimationSet r2LAnimationSet;
    public View rootView;
    public final WidgetLoadState widgetLoadState = new WidgetLoadState(this);
    public CompositeDisposable compositeDisposable = new CompositeDisposable();
    public View.OnTouchListener mGestureTouchListener = new ATListenerS614S0100000_3(this, 4);

    private boolean isEnableTextMessageWidgetSlide() {
        return false;
    }

    private void registerRxBusEvent() {
    }

    @Override // X.C04QX
    public void addOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener) {
    }

    @Override // X.C04QX
    public void addOnTouchEventListener(View.OnTouchListener onTouchListener) {
    }

    @Override // X.C04QX
    public void addRadioStateCallback(RadioStateCallback radioStateCallback) {
    }

    @Override // X.C04QX
    public void adjustMatchRoomForPad(PadOrientation padOrientation) {
    }

    @Override // X.InterfaceC2336331GQq
    public boolean checkStageCanLoad() {
        return false;
    }

    public void com_bytedance_android_livesdk_chatroom_broadcast_interact_AnchorPortraitMediaReviewFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // X.C04QX
    public void continueRoomEnter(Room room, EnterRoomExtra enterRoomExtra, Runnable runnable) {
    }

    @Override // X.C04QX
    public void disposePlayControlTimer() {
    }

    @Override // X.InterfaceC1439640nSR
    public void faceDetectHintView(boolean z) {
    }

    @Override // X.C04QX
    public FrameLayout getAnchorStickerContainerView() {
        return null;
    }

    @Override // X.C04QX
    public View getOrientationSwitch() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/broadcast/interact/AnchorPortraitMediaReviewFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnchorPortraitMediaReviewFragment";
    }

    @Override // X.C04QX
    public View getToolbarCloseView() {
        return null;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    @Override // X.C04QX
    public void hideFloatFragment() {
    }

    @Override // X.C04QX
    public void hideInteractionView() {
    }

    @Override // X.C04QX
    public boolean interceptCloseRoom(Runnable runnable, boolean z) {
        return false;
    }

    public boolean isAnchorPortrait() {
        return false;
    }

    @Override // X.C04QX
    public boolean isAudienceLandscape() {
        return false;
    }

    @Override // X.C04QX
    public boolean isAudiencePortrait() {
        return false;
    }

    @Override // X.C04QX
    public boolean isHideInteractLayout() {
        return false;
    }

    @Override // X.C04QX
    public boolean isPortraitView() {
        return false;
    }

    @Override // X.C04QX
    public boolean isScreenPortrait() {
        return true;
    }

    @Override // X.C04QX
    public /* bridge */ /* synthetic */ void loadLiveStreamData() {
    }

    @Override // X.C04QX
    public void notifySeiForMonitor(String str) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_livesdk_chatroom_broadcast_interact_AnchorPortraitMediaReviewFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.android.live.platformplayer.widget.SeiCallback
    public void onBinarySei(ByteBuffer byteBuffer) {
    }

    @Override // X.InterfaceC1551405vZ
    public void onControlMessage(ControlMessage controlMessage) {
    }

    @Override // X.InterfaceC2336331GQq
    public void onEnterRoomPrepared(Room room) {
    }

    public void onEnterRoomUpdate(EnterRoomExtra enterRoomExtra) {
    }

    @Override // X.C04QX
    public /* bridge */ /* synthetic */ void onOuterPageScrollStateChanged(int i) {
    }

    @Override // X.C04QX
    public void onPageScrollStateChanged(int i) {
    }

    @Override // X.C04QX
    public void onScreenRotation() {
    }

    @Override // com.bytedance.android.live.platformplayer.widget.SeiCallback
    public void onSei(String str) {
    }

    @Override // X.C04QX
    public void onSurfaceRenderReady() {
    }

    @Override // X.C04QX
    public void onUpdateEnterRoomInfo(EnterRoomInfoResult enterRoomInfoResult) {
    }

    @Override // X.C04QX
    public void postOnViewModulePrepared(Runnable runnable) {
    }

    public void prepareCloseRoomInterceptor() {
    }

    @Override // X.InterfaceC2336331GQq
    public void prepareOtherWidgetWithEnterRoom(Room room) {
    }

    @Override // X.InterfaceC2336331GQq
    public void prepareP0WidgetWithRoom(Room room, boolean z) {
    }

    @Override // X.InterfaceC2336331GQq
    public void prepareP1WidgetWithEnterRoom(Room room) {
    }

    @Override // X.InterfaceC2336331GQq
    public void prepareP2WidgetWithEnterRoom(Room room) {
    }

    @Override // X.C04QX
    public void registerInteractionListener(IRoomInteractionLifecycleObserver iRoomInteractionLifecycleObserver) {
    }

    @Override // X.C04QX
    public void removeOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener) {
    }

    @Override // X.C04QX
    public void removeOnTouchEventListener(View.OnTouchListener onTouchListener) {
    }

    public void removeRadioStateCallback(RadioStateCallback radioStateCallback) {
    }

    @Override // X.C04QX
    public Fragment self() {
        return this;
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
    }

    @Override // X.C04QX
    public void setInteractionVisibility() {
    }

    @Override // X.C04QX
    public void setLiveBroadcastFragment(C061U c061u) {
    }

    @Override // X.C04QX
    public void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs) {
    }

    @Override // X.C04QX
    public void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb) {
    }

    @Override // X.C04QX
    public void setNestedOutside(boolean z) {
    }

    @Override // X.C04QX
    public void setRoomLogger(C04R9 c04r9) {
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
    }

    @Override // X.C04QX
    public void stopInteractionLoad() {
    }

    @Override // X.C04QX
    public void stopLive() {
    }

    @Override // X.C04QX
    public void switchRecordEnable(boolean z) {
    }

    @Override // X.InterfaceC2336331GQq
    public void updateP0WidgetWithEnterRoom(Room room) {
    }

    @Override // X.C04QX
    public void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
    }

    public LiveMode getLiveMode() {
        return LiveMode.MEDIA;
    }

    public boolean isViewValid() {
        return this.mIsViewValid;
    }

    @Override // X.InterfaceC1129004Mz
    public boolean onBackPressed() {
        postAction(8);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ViewModel lambda$prepareWidgets$1() {
        return new BottomToolbarViewModel(getContext(), this.dataCenter, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.clear();
        this.messageManager.removeMessageListener(this);
    }

    private void applyArguments() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.mEnterLiveSource = arguments.getString("live.intent.extra.ENTER_LIVE_SOURCE", "");
    }

    private String getEnterSource() {
        Map<String, String> map;
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ("ttlive_room", "prepare load widget");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274770Aj2.class);
        if (filter != null && (map = filter.getMap()) != null && map.containsKey("source")) {
            return map.get("source");
        }
        return "";
    }

    @Override // X.C04QX
    public void unloadWidgetIfNecessary() {
        RecyclableWidgetManager recyclableWidgetManager = this.mWidgetManager;
        if (recyclableWidgetManager == null) {
            return;
        }
        recyclableWidgetManager.unload(this.mRoomUserInfoWidget);
        this.mWidgetManager.unload(this.mLiveMediaReviewingWidget);
        this.mWidgetManager.unload(this.mNetSpeedMonitorWidget);
        this.mWidgetManager.unload(this.mRoomUserInfoWidget);
        this.mWidgetManager.unload(this.mLiveBroadcastToolbarWidget);
        this.mWidgetManager.unload(this.mWatchUserWidget);
        this.mWidgetManager.unload(this.profileServiceWidget);
        C187O.LIZJ().LIZIZ();
    }

    private void startFetchMessage() throws Exception {
        boolean z;
        new ArrayList();
        C1DHJ c1dhjLIZ = C1408970mey.LIZ(new C1DLE(getContext(), this.mRoom.getId(), String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr()), true, "media", true, false, null, null));
        this.messageManager = c1dhjLIZ;
        c1dhjLIZ.addMessageListener(MessageType.REMIND.getIntType(), this);
        this.messageManager.addMessageListener(MessageType.ROOM_AUTH_MESSAGE.getIntType(), this);
        try {
            this.messageManager.startMessage();
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                z = true;
            } else {
                z = false;
            }
            String name = ThreadMethodProxy.currentThread().getName();
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start query message, isMain=");
            sb.append(z);
            sb.append(", name=");
            sb.append(name);
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LIZ("ttlive_msg", strRelease);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.int3.anc79", "stfetme", "java/lang/Exception", ProfileManager.VERSION);
            if (((IHostContext) ServiceManager.getService(IHostContext.class)).isLocalTest()) {
                throw e;
            }
        }
        this.dataContext.cm1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 103));
    }

    @Override // X.C04QX
    public void setAnchorFlingCallback(C061O c061o) {
        this.mAnchorFlingCallback = c061o;
    }

    @Override // X.C04QX
    public void setDataContext(RoomContext roomContext) {
        this.dataContext = roomContext;
    }

    private void postAction(LiveEvent liveEvent) {
        RxBus.LIZJ().LIZ(liveEvent);
    }

    /* renamed from: execSlideAction, reason: merged with bridge method [inline-methods] */
    public void lambda$onViewCreated$0(float f) {
        onAnchorFling(-f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realStartLiveStream(Integer num) {
        IMessageManagerV2 iMessageManagerV2;
        if (num.intValue() == 2 && (iMessageManagerV2 = this.messageManager) != null) {
            iMessageManagerV2.stopMessage(true);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        if (iMessage instanceof BaseLiveMessage) {
            handleOnMessage((BaseLiveMessage) iMessage);
        }
    }

    public void postAction(int i) {
        postAction(new LiveEvent(i));
    }

    public static /* synthetic */ InterfaceC1618680s7D lambda$prepareWidgets$2(InterfaceC1702406ep interfaceC1702406ep) {
        if (interfaceC1702406ep.getValue() instanceof InterfaceC1618680s7D) {
            return (InterfaceC1618680s7D) interfaceC1702406ep.getValue();
        }
        return null;
    }

    public static /* synthetic */ InterfaceC1808906w0 lambda$prepareWidgets$3(InterfaceC1702406ep interfaceC1702406ep) {
        if (interfaceC1702406ep.getValue() instanceof InterfaceC1808906w0) {
            return (InterfaceC1808906w0) interfaceC1702406ep.getValue();
        }
        return null;
    }

    private boolean onAnchorFling(float f) {
        C061O c061o;
        if (getLiveMode().isUsingCamera && (c061o = this.mAnchorFlingCallback) != null) {
            c061o.LIZ(f);
            return true;
        }
        return true;
    }

    private void handleOnMessage(BaseLiveMessage baseLiveMessage) {
        if (this.mIsViewValid && baseLiveMessage != null) {
            int i = C1563205xT.LIZ[((MessageType) baseLiveMessage.getMessageType()).ordinal()];
            if (i != 1) {
                if (i == 2) {
                    updateRoomAuth((C1889107Li) baseLiveMessage);
                    return;
                }
                return;
            }
            showRemindInfo((C1481430oXq) baseLiveMessage);
        }
    }

    private void updateRoomAuth(C1889107Li c1889107Li) {
        Room room;
        if (c1889107Li != null && (room = this.mRoom) != null) {
            RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
            if (roomAuthStatus == null) {
                roomAuthStatus = new RoomAuthStatus();
                this.mRoom.setRoomAuthStatus(roomAuthStatus);
            }
            roomAuthStatus.setEnableUserCard(c1889107Li.a);
            InterfaceC1460480o03 interfaceC1460480o03 = (InterfaceC1460480o03) this.dataCenter.get("data_user_info_callback", (String) null);
            if (interfaceC1460480o03 != null && !c1889107Li.a) {
                C1526605rZ.LIZ = interfaceC1460480o03;
            } else {
                C1526605rZ.LIZ = null;
            }
            this.dataCenter.lambda$put$1("data_user_card_change", Boolean.valueOf(c1889107Li.a));
        }
    }

    @Override // X.C04QX
    public void setLiveMode(LiveMode liveMode) {
        this.mLiveMode = liveMode;
        this.dataContext.Yl1().LIZLLL(liveMode);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C16005068i.class);
        if (filter != null) {
            filter.setData(new C16005068i(liveMode, "0"));
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateLiveMode(this.mLiveMode);
        }
    }

    private void oldOnViewCreated(Bundle bundle) throws Exception {
        C284470Ayg.LJI("oldOnViewCreated started");
        View view = getView();
        if (view == null) {
            C284470Ayg.LJI("oldOnViewCreated return due to getView is null");
            return;
        }
        if (this.dataCenter == null) {
            C284470Ayg.LJI("oldOnViewCreated return due to dataCenter is null");
            return;
        }
        if (this.dataContext == null) {
            C284470Ayg.LJI("oldOnViewCreated return due to dataContext is null");
            return;
        }
        prepareWidgets(view, bundle);
        if (isScreenPortrait()) {
            C078W c078w = new C078W() { // from class: X.06P0
                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                }

                @Override // X.C078W
                public final void LLLLLLIL(View view2, DataCenter dataCenter) {
                }

                @Override // X.C078W
                public final void j0(View view2, DataCenter dataCenter) {
                }

                @Override // X.C078W
                public final /* synthetic */ void onDialogClose() {
                    IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void onHide(boolean z) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
                }

                @Override // X.C078W
                public final /* synthetic */ RedDot q() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                }

                @Override // X.C078W
                public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
                }

                @Override // X.C078W
                public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                }

                @Override // X.C078W
                public final /* synthetic */ void setAlpha(float f) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                }

                @Override // X.C078W
                public final boolean showRedDot() {
                    return false;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, C06P0.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(C06P0 c06p0, View view2) {
                    String simpleName;
                    c06p0.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c06p0.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.int3.AnchorPortraitMediaReviewFragment$ToolbarShareBehavior", "com_bytedance_android_livesdk_chatroom_broadcast_interact_AnchorPortraitMediaReviewFragment$ToolbarShareBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            C1673506aA.LIZ().LIZJ(c078w, ToolbarButton.SHARE);
            DataCenter dataCenter = this.dataCenter;
            Boolean bool = Boolean.FALSE;
            if (((Boolean) dataCenter.get("data_pending_show_share_dialog", (String) bool)).booleanValue()) {
                c078w.onClick(null);
                this.dataCenter.lambda$put$1("data_pending_show_share_dialog", bool);
            }
        }
    }

    private void showRemindInfo(C1481430oXq c1481430oXq) {
        if (this.mIsViewValid && c1481430oXq != null && this.dataContext != null) {
            int i = c1481430oXq.b;
            if (i != 7) {
                if (i == 8) {
                    ALogger.e("AnchorPortraitMediaReviewFragment", "media_status_review_fail");
                    this.dataContext.cm1().setValue(3);
                    RoomContext roomContext = this.dataContext;
                    ((InterfaceC1162304Zu) roomContext.d9.LIZ(roomContext, RoomContext.S9[29])).setValue(c1481430oXq);
                    return;
                }
                return;
            }
            ALogger.e("AnchorPortraitMediaReviewFragment", "media_status_review_success");
            this.dataContext.cm1().setValue(2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Exception {
        int iHashCode;
        super.onActivityCreated(bundle);
        C284470Ayg.LJI("onActivityCreated");
        RoomContext roomContext = this.dataContext;
        if ((roomContext == null || roomContext.isCleared()) && INTERCEPT_DISPOSED_ROOMS.INSTANCE.getValue().booleanValue()) {
            RoomContext roomContext2 = this.dataContext;
            if (roomContext2 != null) {
                iHashCode = roomContext2.hashCode();
            } else {
                iHashCode = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RoomContext is not valid, this=");
            sb.append(hashCode());
            sb.append(" context=");
            sb.append(iHashCode);
            ALogger.w("AnchorPortraitMediaReviewFragment", StringBuilderCache.release(sb));
            return;
        }
        oldOnViewCreated(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(null);
        C284470Ayg.LJI("onCreate");
        setStyle(1, R.style.__res_0x7f120bd8);
        setCancelable(false);
        registerRxBusEvent();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C050E.LIZ = new WeakReference<>(activity);
        }
        C0C7H.LJIIJ().LJIILL(0);
        if (this.mLiveMode == null) {
            this.mLiveMode = LiveMode.VIDEO;
        }
        applyArguments();
        LiveNtpUtil.ensureInitialized(getContext());
    }

    public void prepareGlobalData(String str) {
        DataCenter dataCenter = this.dataCenter;
        dataCenter.lambda$put$1("data_room", this.mRoom);
        dataCenter.lambda$put$1("data_room_id", Long.valueOf(this.mRoom.getId()));
        dataCenter.lambda$put$1("data_is_portrait", Boolean.valueOf(isScreenPortrait()));
        dataCenter.lambda$put$1("data_live_mode", this.mLiveMode);
        dataCenter.lambda$put$1("data_user_center", ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ());
        dataCenter.lambda$put$1("data_enter_source", str);
        this.dataContext.getRoom().setValue(this.mRoom);
        DataCenter dataCenter2 = this.dataCenter;
        Boolean bool = Boolean.TRUE;
        dataCenter2.lambda$put$1("data_is_anchor", bool);
        this.dataContext.isAnchor().LIZLLL(bool);
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updateLiveMode(this.mLiveMode);
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updatePortrait(isScreenPortrait());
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
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.063A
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

    public <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(consumer);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r6, android.os.Bundle r7) {
        /*
            r5 = this;
            super.onViewCreated(r6, r7)
            r4 = 1
            r5.mIsViewValid = r4
            r5.rootView = r6
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r5.dataCenter
            r2 = 0
            if (r3 == 0) goto L74
            java.lang.String r1 = "data_is_anchor"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r3.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L74
            r1 = 1
        L1e:
            boolean r0 = X.C1503405np.LIZIZ
            if (r0 == 0) goto L70
            boolean r0 = X.C1503405np.LIZJ
            if (r0 == 0) goto L5c
            if (r1 != 0) goto L70
            r6.setFitsSystemWindows(r2)
        L2b:
            r0 = 2131393950(0x7f0a7d9e, float:1.840857E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            com.bytedance.android.livesdk.widget.GestureDetectLayout r1 = (com.bytedance.android.livesdk.widget.GestureDetectLayout) r1
            r5.mGestureDetectLayout = r1
            boolean r0 = r5.isEnableTextMessageWidgetSlide()
            r1.setEnableSlide(r0)
            com.bytedance.android.livesdk.widget.GestureDetectLayout r1 = r5.mGestureDetectLayout
            X.063B r0 = new X.063B
            r0.<init>()
            r1.setSlideAction(r0)
            r0 = 2131377139(0x7f0a3bf3, float:1.8374474E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.mFilterText = r0
            r0 = 2131377138(0x7f0a3bf2, float:1.8374472E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            r5.mFilterLayout = r0
            return
        L5c:
            if (r1 != 0) goto L70
            X.05rg r0 = X.C1527305rg.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L70
            r6.setFitsSystemWindows(r2)
            goto L2b
        L70:
            r6.setFitsSystemWindows(r4)
            goto L2b
        L74:
            r1 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitMediaReviewFragment.onViewCreated(android.view.View, android.os.Bundle):void");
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

    private void prepareWidgets(View view, Bundle bundle) throws Exception {
        prepareGlobalData(getEnterSource());
        RecyclableWidgetManager recyclableWidgetManagerGV = RecyclableWidgetManager.GV(this, view);
        this.mWidgetManager = recyclableWidgetManagerGV;
        recyclableWidgetManagerGV.c = C187O.LIZJ();
        this.mWidgetManager.setDataCenter(this.dataCenter);
        this.mWidgetManager.setWidgetConfigHandler(new C16028069f(this.dataContext));
        LiveWidgetLoadTaskScheduler liveWidgetLoadTaskScheduler = new LiveWidgetLoadTaskScheduler(this.widgetLoadState, new InterfaceC1144304Sw<C1563805xZ>() { // from class: X.05xY
            @Override // X.InterfaceC1144304Sw
            public final C1563805xZ get() {
                AnchorPortraitMediaReviewFragment anchorPortraitMediaReviewFragment = this.LIZ;
                return new C1563805xZ(anchorPortraitMediaReviewFragment.mRoom, anchorPortraitMediaReviewFragment.currentUsingEnterRoom);
            }
        });
        this.dataContext.qn1().LIZLLL(new DelegateWidgetLoadTaskScheduler());
        this.dataContext.qn1().LIZ(new AObjectS296S0100000_3(liveWidgetLoadTaskScheduler, 0));
        if (NewCommonSlotOpt.LIZIZ() && ToolbarDynamicConfig.isV1Open()) {
            InterfaceC1702406ep<ViewModel> interfaceC1702406epMl1 = this.dataContext.ml1();
            interfaceC1702406epMl1.LIZJ(new AObjectS486S0100000_3(this, 3));
            this.dataContext.nl1().LIZJ(new AObjectS486S0100000_3(interfaceC1702406epMl1, 4));
            this.dataContext.Vm1().LIZJ(new AObjectS486S0100000_3(interfaceC1702406epMl1, 5));
        }
        this.currentUsingEnterRoom = true;
        liveWidgetLoadTaskScheduler.onDirectCompleteShow();
        startFetchMessage();
        onEnterRoomUpdate(this.mEnterRoomExtra);
        this.mRoomUserInfoWidget = this.mWidgetManager.wV(R.id._0sd_res_0x7f0aae5c, ((INavigationService) ServiceManager.getService(INavigationService.class)).getUserInfoWidget(), false, null);
        this.mWatchUserWidget = this.mWidgetManager.wV(R.id._00n_res_0x7f0aafab, ((IAudienceRankService) ServiceManager.getService(IAudienceRankService.class)).getAudienceRankWidget(IAudienceRankType.LIVE_PORTRAIT_RANK_WIDGET), false, null);
        ALogger.i("AnchorPortraitMediaReviewFragment", "LiveRoomAudienceWidget");
        if (!LIVE_ANCHOR_APM_MONITOR_V2.INSTANCE.getValue().booleanValue()) {
            RecyclableWidgetManager recyclableWidgetManager = this.mWidgetManager;
            Widget netStatusWidget = ((IDiscoveryService) ServiceManager.getService(IDiscoveryService.class)).getNetStatusWidget();
            this.mNetSpeedMonitorWidget = netStatusWidget;
            recyclableWidgetManager.load(R.id.r3x, netStatusWidget);
        }
        this.mLiveBroadcastToolbarWidget = (LiveBroadcastToolbarWidget) this.mWidgetManager.wV(R.id._0tz_res_0x7f0aae9a, LiveBroadcastToolbarWidget.class, false, null);
        this.mLiveMediaReviewingWidget = (LiveMediaReviewingWidget) this.mWidgetManager.wV(R.id.o8n, LiveMediaReviewingWidget.class, false, null);
        this.profileServiceWidget = ((IProfileService) ServiceManager.getService(IProfileService.class)).getProfileServiceWidget();
        this.mWidgetManager.load(this.profileServiceWidget);
        liveWidgetLoadTaskScheduler.onPartShow();
        this.dataContext.getInteractionDataPrepared().setValue(this.mRoom);
        C1673506aA.LIZJ().LJIIJ(ToolbarButton.COMMENT, "正式开始直播后该功能才可使用");
        C1673506aA.LIZJ().LJIIJ(ToolbarButton.BROADCAST_PAUSE, "正式开始直播后该功能才可使用");
        C1673506aA.LIZJ().LJIIJ(ToolbarButton.SHARE, "正式开始直播后该功能才可使用");
        this.mGestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.06O8
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                return super.onDoubleTap(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return super.onDown(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                return super.onSingleTapConfirmed(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                return super.onSingleTapUp(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return this.a.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            }
        });
        this.mGestureDetectLayout.LIZIZ(this.mGestureTouchListener);
        if (C1559805wv.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C1528305rq());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bb1, viewGroup, false);
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (motionEvent != null && motionEvent2 != null) {
            float x = motionEvent2.getX() - motionEvent.getX();
            if (Math.abs(x) >= 100.0f && Math.abs(f) >= 100.0f) {
                return onAnchorFling(x);
            }
        }
        return false;
    }

    @Override // X.C04QX
    public void setData(DataCenter dataCenter, boolean z, AbstractC1554105w0 abstractC1554105w0, EnterRoomExtra enterRoomExtra) {
        boolean z2;
        this.dataCenter = dataCenter;
        this.mIsAnchor = Boolean.valueOf(z);
        this.mRoom = (Room) dataCenter.get("data_room");
        this.mEnterRoomExtra = enterRoomExtra;
        applyArguments();
        if (this.mEnterLiveSource == null) {
            this.mEnterLiveSource = "";
        }
        Room room = this.mRoom;
        if (room != null && room.isMediaRoom()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mIsMediaRoom = z2;
        this.mLiveStatusListener = abstractC1554105w0;
    }
}
