package com.bytedance.android.livesdk.chatroom.interact;

import X.AbstractC1553205vr;
import X.AbstractC1554105w0;
import X.AbstractC15790060b;
import X.AbstractC15869063c;
import X.AnonymousClass0610;
import X.AnonymousClass0671;
import X.C04OR;
import X.C060E;
import X.C060X;
import X.C061L;
import X.C061P;
import X.C062L;
import X.C069B;
import X.C06N6;
import X.C06PW;
import X.C07GQ;
import X.C0AOU;
import X.C0BVR;
import X.C0C5J;
import X.C0C61;
import X.C0C6V;
import X.C0C7G;
import X.C0CAZ;
import X.C0ZL5;
import X.C0ZNJ;
import X.C1127404Mj;
import X.C1295704vQ;
import X.C1461740o25;
import X.C1478810oTc;
import X.C1481430oXq;
import X.C1486070ofK;
import X.C1503405np;
import X.C1535805t3;
import X.C1546205uj;
import X.C1551605vb;
import X.C1563605xX;
import X.C1566205xx;
import X.C1567405y9;
import X.C1576505zc;
import X.C15801060m;
import X.C15805060q;
import X.C15806060r;
import X.C15810060v;
import X.C15812060x;
import X.C1588460rKT;
import X.C15938065t;
import X.C1596210rWy;
import X.C15988067r;
import X.C15990067t;
import X.C1631590sS2;
import X.C1638606Mz;
import X.C1641106Ny;
import X.C1644006Pb;
import X.C1673506aA;
import X.C1713006gX;
import X.C1769106pa;
import X.C1769206pb;
import X.C1807306vk;
import X.C1929207aJ;
import X.C1952607e5;
import X.C1EL5;
import X.C2359291HGy;
import X.C2572909vw;
import X.C270180Abd;
import X.C274780Aj3;
import X.C276310AlW;
import X.C278020AoH;
import X.C284470Ayg;
import X.C285200Azr;
import X.C669060Q6b;
import X.C914140Zmr;
import X.C915140ZoT;
import X.C936670aNC;
import X.C940140aSn;
import X.C941030aUE;
import X.InterfaceC1409230mfO;
import X.InterfaceC1448280ngN;
import X.InterfaceC1525205rL;
import X.InterfaceC1525505rO;
import X.InterfaceC1574005zD;
import X.InterfaceC15807060s;
import X.InterfaceC15814060z;
import X.InterfaceC1596470rXO;
import X.InterfaceC15989067s;
import X.InterfaceC1939807c1;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC909120Zel;
import X.InterfaceC909130Zem;
import X.RunnableC15804060p;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS230S0000000_3;
import Y.AFunctionS439S0100000_3;
import Y.AObjectS102S0000000_3;
import Y.AObjectS13S0000000_3;
import Y.ARunnableS342S0100000_3;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenControlWidget;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.functional.Function;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractControlWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.LinkWidgetDelegate;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.game.player.RoomGamePlayerHelper;
import com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment;
import com.bytedance.android.livesdk.chatroom.model.CheckAnchorMemorialResult;
import com.bytedance.android.livesdk.chatroom.model.ConnectPage;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.PermissionCheckSyncWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.interactivity.api.IGroupLiveService;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.live.api.RoomStateApi;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.message.model.PullStreamChangeMessage;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.room.util.ConvertorKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.MagicGestureActivityAudienceWidget;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public abstract class AbsAudienceInteractionFragment extends AbsInteractionFragment {
    public C061L mLinkMultiControlWidget;
    public MagicGestureActivityAudienceWidget mMagicGestureActivityAudienceWidget;
    public AbstractC15869063c mMediaLinkControlWidget;
    public C060X mPkInteractControlWidget;
    public AbstractC15790060b mScreenLinkControlWidget;
    public InterfaceC316240CLb mVideoClientFactory;
    public static final Cert NETWORK_TOKEN = TokenCert.with("bpea-live_absaudienceinteractionfragment_get_network_type");
    public static final List<String> FOLLOW_SCENES = Arrays.asList("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public final LinkWidgetDelegate mLinkWidgetDelegate = new LinkWidgetDelegate();
    public final boolean enableSeiOpt = C0ZL5.LIZIZ();
    public InterfaceC15814060z backupSeiGuestManager = null;
    public LiveNetworkBroadcastReceiver mNetworkBroadcastReceiver = new LiveNetworkBroadcastReceiver();
    public LiveNetworkBroadcastReceiver.OnNetworkChangeListener mNetworkChangeListener = new LiveNetworkBroadcastReceiver.OnNetworkChangeListener() { // from class: X.060w
        @Override // com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver.OnNetworkChangeListener
        public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
        }
    };

    public static /* synthetic */ void lambda$checkAnchorMemorial$5(C941030aUE c941030aUE) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public abstract /* synthetic */ void adjustMatchRoomForPad(PadOrientation padOrientation);

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void banLeftSlide(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/interact/AbsAudienceInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.livesdk.chatroom.ui.MiddleAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsAudienceInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public /* bridge */ /* synthetic */ void loadLiveStreamData() {
    }

    public boolean onAudienceFling(float f, float f2) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public abstract /* synthetic */ void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs);

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean shouldShowGiftAndGiftTrayWidget() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onSeiPause() {
        super.onSeiPause();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onSeiResume() {
        super.onSeiResume();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareInRoomBannerManager() {
        super.prepareInRoomBannerManager();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean needShowRecordButton() {
        return C1952607e5.LJFF(this.mRoom, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        checkResetClearStatus();
    }

    private AbstractC1553205vr gameAudienceDelegate() {
        GameAbsInteractionDelegate gameAbsInteractionDelegate = this.absGameDelegate;
        if (gameAbsInteractionDelegate instanceof AbstractC1553205vr) {
            return (AbstractC1553205vr) gameAbsInteractionDelegate;
        }
        return null;
    }

    private void showNewStyleAnchorPauseTipsView() {
        if (!C15801060m.LIZ(this.mNewLiveStatusErrorView, this.dataCenter)) {
            return;
        }
        logShowAnchorPause(true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void registerRxBusEvent() {
        super.registerRxBusEvent();
        registerRxBus(C15810060v.class, new AConsumerS91S0100000_3((Object) this, 115));
    }

    private void checkResetClearStatus() {
        boolean z = ClearScreenUtils.LIZ;
        if (ClearScreenUtils.LJIILIIL && !ClearScreenHelper.LJFF(this.dataCenter)) {
            ClearScreenUtils.LJIIZILJ(false);
        }
    }

    private void computeVideoBottom() {
        float f = this.mVideoBottom;
        float f2 = C1563605xX.LIZ;
        if (f >= C1563605xX.LIZ) {
            TimonTransmit.android_view_View_post(this.mInteractLayout, new ARunnableS342S0100000_3(this, 14));
        }
    }

    private boolean enableMultiLinkBizBackupSei() {
        return C1807306vk.LIZ(C1807306vk.LIZIZ(this.mRoom, this.mIsAnchor.booleanValue()), 2);
    }

    private boolean isDylite() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS102S0000000_3(1))).booleanValue();
    }

    private boolean isPortrait() {
        int i = this.mNewOritation;
        if (i == -1) {
            if (!OrientationUtils.LJIIL()) {
                return true;
            }
            return false;
        }
        if (!OrientationUtils.LJIILIIL(i)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$computeVideoBottom$10() {
        Rect rect = new Rect();
        this.mInteractLayout.getGlobalVisibleRect(rect);
        int i = (rect.bottom - rect.top) - this.mVideoBottom;
        this.mAbsBottomToVideoHeight = i;
        this.dataCenter.lambda$put$1("data_abs_bottom_to_video_height", Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public String getScheduleMessageContent() {
        Room room = this.mRoom;
        if (room != null && !TextUtils.isEmpty(room.anchorScheduledTimeText)) {
            return this.mRoom.anchorScheduledTimeText;
        }
        return null;
    }

    public void initPermissionCheckWidget() {
        if (this.mWidgetManager != null && !this.isPermissionCheckSyncWidgetAttached) {
            this.mWidgetManager.load(new PermissionCheckSyncWidget());
            this.isPermissionCheckSyncWidgetAttached = true;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void liveWatchOneMinLog() {
        Intent intent;
        super.liveWatchOneMinLog();
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        if (activityLIZ != null && (intent = activityLIZ.getIntent()) != null) {
            intent.putExtra("live_room_effect_watch_one_min", true);
        }
    }

    private void initCloudCollaborateWidget() {
        IGroupLiveService iGroupLiveService;
        if (this.mWidgetManager != null && C15806060r.LIZ.getValue().booleanValue() && (iGroupLiveService = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class)) != null) {
            this.mWidgetManager.vV(R.id.d47, iGroupLiveService.getCollaborateWidgetClass());
        }
    }

    private void loadDouyinStarWidget() {
        RecyclableWidgetManager recyclableWidgetManager;
        InterfaceC15807060s interfaceC15807060s = (InterfaceC15807060s) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC15807060s.class);
        if (interfaceC15807060s != null && (recyclableWidgetManager = this.mWidgetManager) != null) {
            recyclableWidgetManager.EV(interfaceC15807060s.LIZIZ(), false, false);
            this.mWidgetManager.EV(interfaceC15807060s.LIZ(), false, false);
        }
    }

    private void reportUxPerformanceLogWhenResumed() {
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("interaction_resume", "end");
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("enter_room", "end");
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).markDurationForReport("enter_room_ux_response", "enter_room", "start", "interaction_resume", "end");
    }

    private void unbindBackupSeiGuestManager() {
        if (this.backupSeiGuestManager != null) {
            int iHashCode = hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unbindBackupSeiGuestManager: roomId = ");
            sb.append(this.mRoom.getRoomId());
            C069B.LIZ(iHashCode, "AbsInteractionFragment", StringBuilderCache.release(sb), true);
            this.backupSeiGuestManager.detach();
        }
    }

    public void changeLiveStatusErrorViewStatus() {
        this.mNewLiveStatusErrorViewInterface.setIllegalStatus(true);
        InterfaceC1525505rO interfaceC1525505rO = this.mNewLiveStatusErrorViewInterface;
        C1551605vb c1551605vb = C1551605vb.LIZ;
        interfaceC1525505rO.LLLILZLLLI(c1551605vb.getValue().LIZJ(), c1551605vb.getValue().LIZ(), c1551605vb.getValue().LIZIZ());
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void continueAfterWidgetLoaded() {
        super.continueAfterWidgetLoaded();
        Room room = this.mRoom;
        if (room != null && room.getStatus() == 3) {
            ControlMessage controlMessageLIZ = C2572909vw.LIZ(this.mRoom.getId());
            IMessageManager iMessageManagerLJ = C1461740o25.LJ(this.dataCenter);
            if (iMessageManagerLJ != null) {
                C1588460rKT.LIZLLL(controlMessageLIZ, PSMessageAction.SYSTEM);
                iMessageManagerLJ.insertMessage(controlMessageLIZ, true);
            }
            RxBus.LIZJ().LIZ(new ApmTraceEvent("roomStatus", "enter api"));
        }
        openConnectPage();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public Map<InterfaceC15989067s, InterfaceC1939807c1> createHolderMap() {
        Map<InterfaceC15989067s, InterfaceC1939807c1> value;
        HashMap map = new HashMap(super.createHolderMap());
        map.put(C15988067r.LIZ, new C15938065t(this.dataCenter));
        C1641106Ny c1641106Ny = this.interactionContext;
        if (c1641106Ny != null && (value = c1641106Ny.bl1().getValue()) != null) {
            if (map.keySet().removeAll(value.keySet())) {
                C15990067t.LIZ("place holder duplicated");
            }
            map.putAll(value);
        }
        return map;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onAudienceUp() {
        float fLIZLLL;
        float x = this.mInteractLayout.getX();
        float width = this.mInteractLayout.getWidth();
        C060E c060e = C1576505zc.LIZ;
        if (c060e.LIZIZ()) {
            fLIZLLL = c060e.LIZLLL();
        } else {
            fLIZLLL = 2.0f;
        }
        if (x >= width / fLIZLLL) {
            onAudienceFling(200.0f, 0.0f);
        } else {
            onAudienceFling(-1.0f, 0.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onResume() {
        C0ZNJ c0znj;
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("interaction_resume", "start");
        super.onResume();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) != null) {
            c0znj.LJJIIJZLJL.postValue(Boolean.TRUE);
        }
        boolean z = C940140aSn.LIZ;
        C940140aSn.LJI(getActivity());
        reportUxPerformanceLogWhenResumed();
        checkUserLiveStatus();
    }

    private void checkUserLiveStatus() {
        Room room;
        if (C15805060q.LIZ.getValue().booleanValue() && (room = this.mRoom) != null && room.getOwner() != null && this.mRoom.getOwner().getUserId() != null) {
            ((RoomStateApi) LiveClient.get().getService(RoomStateApi.class)).checkUserLiveStatus(this.mRoom.getOwner().getUserId(), "195", null, null, null, null, null, "inner_interval", null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Object) this, 114), new AConsumerS174S0000000_3(5));
        }
    }

    private void openConnectPage() {
        if (this.mEnterRoomExtra == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) this.dataCenter.get("data_connect_page_shown", (String) Boolean.FALSE)).booleanValue();
        ConnectPage connectPage = this.mEnterRoomExtra.mConnectPage;
        if (!zBooleanValue && connectPage != null && !TextUtils.isEmpty(connectPage.schema)) {
            this.dataCenter.lambda$put$1("data_connect_page_shown", Boolean.TRUE);
            try {
                if (TTLiveService.getLiveService() != null) {
                    TTLiveService.getLiveService().handleSchema(getContext(), Uri.parse(connectPage.schema));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.int3.abs13", "opcon9pag", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.throwable(6, "enter_room_connect_page", "failed to open uri $uriString", th);
            }
        }
    }

    private void openDrawer() {
        getArguments();
        if (C285200Azr.LIZIZ(getRoom())) {
            if ((!FOLLOW_SCENES.contains(C278020AoH.LJIILL().getReqFrom()) || ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) && this.mInteractLayout.getTranslationX() == 0.0f) {
                Bundle bundle = new Bundle();
                bundle.putString("pull_type", "draw");
                bundle.putBoolean("bundle_extra_direct_expend_drawer", true);
                RxBus.LIZJ().LIZ(new C1127404Mj("draw", null));
                C1EL5.LIZJ(getActivity(), true, bundle, this.dataCenter);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void checkAnchorMemorial() {
        CompositeDisposable compositeDisposable = this.compositeSubscription;
        C1713006gX.LIZLLL().getClass();
        compositeDisposable.add(((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).checkAnchorMemorial(this.mRoom.getOwner().getIdStr()).subscribeOn(Schedulers.io()).flatMap(new AFunctionS230S0000000_3(0)).flatMap(new AFunctionS439S0100000_3(this, 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS174S0000000_3(6), new AConsumerS174S0000000_3(8)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C914140Zmr.LIZJ = null;
        if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractFloatWindowService() != null) {
            ((C0CAZ) ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractFloatWindowService()).LIZIZ(null);
        }
        this.mNetworkBroadcastReceiver.unBind();
        this.mNetworkBroadcastReceiver.removeChangeListener(this.mNetworkChangeListener);
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            iHostGameCP.LLLLZLLLI(getRoom().getRoomId());
        }
        InterfaceC1525505rO interfaceC1525505rO = this.mNewLiveStatusErrorViewInterface;
        if (interfaceC1525505rO != null) {
            interfaceC1525505rO.setIllegalStatus(false);
        }
        unbindBackupSeiGuestManager();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareCloseRoomInterceptor() {
        LinkRevControlWidget widget;
        if (getLiveMode() != LiveMode.MEDIA) {
            if (this.mLinkMultiControlWidget != null && !getCloseRoomInterceptorList().contains(this.mLinkMultiControlWidget)) {
                getCloseRoomInterceptorList().add(0, this.mLinkMultiControlWidget);
            }
            LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
            List<InterfaceC1525205rL> closeRoomInterceptorList = getCloseRoomInterceptorList();
            AnonymousClass0610 anonymousClass0610 = linkWidgetDelegate.LIZ;
            if (anonymousClass0610 != null && (widget = anonymousClass0610.getWidget()) != null && closeRoomInterceptorList != null) {
                closeRoomInterceptorList.add(0, widget);
            }
            if (this.mPkInteractControlWidget != null) {
                getCloseRoomInterceptorList().add(this.mPkInteractControlWidget);
            }
        }
        super.prepareCloseRoomInterceptor();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void popFollowRemindDialog() throws JSONException {
        if (!this.mIsViewValid || !((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin() || this.mRoom.isMediaRoom()) {
            return;
        }
        if (!this.mRoom.getOwner().isFollowing()) {
            toggleRemindFollow(true);
            this.hasShownRemindDialog = true;
            JSONObject jSONObject = new JSONObject();
            try {
                String str = "";
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (filter.getMap().containsKey("enter_from")) {
                    str = filter.getMap().get("enter_from");
                }
                jSONObject.put("request_id", this.mRoom.getRequestId());
                jSONObject.put("log_pb", this.mRoom.getLog_pb());
                jSONObject.put("enter_from", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.int3.abs13", "pop1folrem2di", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            MobLogger.with(getActivity()).send("live_follow_popup", "show", UserIdCompat.CC.toAwemeUserId(this.mRoom.getOwner().getIdStr()), InterfaceC1448280ngN.LIZIZ.getValue().intValue(), jSONObject);
        }
        resetExitFollowDialog(120000L);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void reportInteractionLoadDuration() {
        if (!C04OR.LIZ.getValue().LIZLLL && getArguments() != null && !this.hasReportLoadDuration && getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME") > 0) {
            this.hasReportLoadDuration = true;
            long jCurrentTimeMillis = System.currentTimeMillis() - getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(jCurrentTimeMillis));
            map.put("room_type", LivePerformanceManager.convertRoomType(LiveMode.valueOf(getArguments().getInt("live.intent.extra.STREAM_TYPE", 0))));
            map.put("is_anchor", "0");
            C2359291HGy.LIZLLL().sendLog("livesdk_interaction_load_duration", map, Room.class, C274780Aj3.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_interaction_load_duration:  duration: ");
            sb.append(jCurrentTimeMillis);
            C284470Ayg.LJI(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb) {
        this.mVideoClientFactory = interfaceC316240CLb;
    }

    private boolean isAudienceMessage(String str) {
        return "pull".equals(str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP2WidgetWithEnterRoom(Room room) {
        super.prepareChildP2WidgetWithEnterRoom(room);
        initiateAiPredictor(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$fixActionResume$9(String str) {
        if (!TextUtils.isEmpty(str)) {
            C1478810oTc.LIZIZ(getActivity(), str);
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    /* renamed from: execSlideAction */
    public void lambda$initViews$20(float f) {
        if (f > 0.0f) {
            openDrawer();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean needHandleStreamMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return isAudienceMessage(str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setDataContext(RoomContext roomContext) {
        super.setDataContext(roomContext);
        this.mLinkWidgetDelegate.LIZIZ(roomContext);
    }

    public static /* synthetic */ void lambda$checkUserLiveStatus$8(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error_");
        sb.append(th.getMessage());
        ALogger.d("CheckUserLiveStatus", StringBuilderCache.release(sb));
    }

    public static /* synthetic */ CallResult lambda$isDylite$2(CallScope callScope) {
        callScope.on(2, new AObjectS13S0000000_3(3));
        return callScope.onDefault(new AObjectS13S0000000_3(4));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void handleKickOut(boolean z) {
        int i;
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (z) {
            i = 45;
        } else {
            i = 20;
        }
        rxBusLIZJ.LIZ(new LiveEvent(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void handleStreamChangeMessage(PullStreamChangeMessage pullStreamChangeMessage) {
        long roomId = this.mRoom.getRoomId();
        if (roomId <= 0) {
            return;
        }
        RoomGamePlayerHelper.LIZ(roomId, pullStreamChangeMessage, this, this.dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void notifySeiForMonitor(String sei) {
        AnonymousClass0610 anonymousClass0610;
        LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
        linkWidgetDelegate.getClass();
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (linkWidgetDelegate.LIZIZ && (anonymousClass0610 = linkWidgetDelegate.LIZ) != null) {
            anonymousClass0610.notifySeiForMonitor(sei);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("interaction_activity_create", "start");
        super.onActivityCreated(bundle);
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("interaction_activity_create", "end");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onControlActionResume(ControlMessage controlMessage) {
        this.isStreamPaused = false;
        AbstractC1554105w0 abstractC1554105w0 = this.mLiveStatusListener;
        if (abstractC1554105w0 != null) {
            abstractC1554105w0.LIZIZ(2);
        }
        this.dataCenter.lambda$put$1("data_broadcast_pause_state_new", Boolean.FALSE);
        fixActionResume(controlMessage);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean onDiggTap(MotionEvent motionEvent) {
        MagicGestureActivityAudienceWidget magicGestureActivityAudienceWidget = this.mMagicGestureActivityAudienceWidget;
        if (magicGestureActivityAudienceWidget != null && magicGestureActivityAudienceWidget.oB(motionEvent)) {
            ALogger.e("AbsInteractionFragment", "onDiggTap isMagicClick is true ");
            this.mMagicGestureActivityAudienceWidget.Ur0();
            return false;
        }
        return super.onDiggTap(motionEvent);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareGlobalData(String str) {
        super.prepareGlobalData(str);
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        dataCenter.lambda$put$1("data_is_anchor", bool);
        this.dataContext.isAnchor().LIZLLL(bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ObservableSource lambda$checkAnchorMemorial$3(C941030aUE c941030aUE) {
        if (((CheckAnchorMemorialResult) c941030aUE.data).isMemorial) {
            return C1631590sS2.LIZLLL(((CheckAnchorMemorialResult) r1).interval, TimeUnit.SECONDS).take(2147483647L);
        }
        return Observable.empty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObservableSource lambda$checkAnchorMemorial$4(Long l) {
        C1713006gX.LIZLLL().getClass();
        return ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).updateAnchorMemorial(this.mRoom.getOwner().getIdStr());
    }

    private void updateAnchorIsPlayingGameState(Room room) {
        int i;
        long j;
        C0AOU c0aou;
        if (room != null && (c0aou = room.gameExtraInfo) != null) {
            j = c0aou.LIZJ;
            i = c0aou.LJFF;
        } else {
            i = 0;
            j = 0;
        }
        boolean zLIZ = C1546205uj.LIZ(i, j);
        if (C1929207aJ.kl1() != null) {
            C1929207aJ.kl1().gl1().setValue(Boolean.valueOf(zLIZ));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordSingleTimeStamp("interaction_create");
        this.mNetworkBroadcastReceiver.bind(getContext(), NETWORK_TOKEN);
        this.mNetworkBroadcastReceiver.addChangeListener(this.mNetworkChangeListener, NETWORK_TOKEN);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP1WidgetWithEnterRoom(Room room) {
        if (this.dataCenter != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.dataCenter.lambda$put$1("data_live_interaction_load_p1_ts", Long.valueOf(jCurrentTimeMillis));
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updateLoad1Ts(jCurrentTimeMillis);
        }
        super.prepareChildP1WidgetWithEnterRoom(room);
    }

    private void fixActionResume(ControlMessage controlMessage) {
        if (this.mRoom.getMosaicStatus() == 0) {
            sendAnchorPauseTipsLog(false, "receive resume control msg.");
            UIUtils.setViewVisibility(this.mAnchorPauseTipsView, 8);
            UIUtils.setViewVisibility(this.mNewLiveStatusErrorView, 8);
            if (this.dataCenter != null) {
                BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
                broadcastPauseEvent.LIZ = 3;
                this.dataCenter.lambda$put$1("data_broadcast_pause_state", broadcastPauseEvent);
                ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).notifyPauseStatus(broadcastPauseEvent.LIZ);
            }
            RxBus.LIZJ().LIZ(new LiveEvent(31));
            getControlMessageDisplayText(controlMessage, new Function() { // from class: X.060u
                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final /* synthetic */ Function andThen(Function function) {
                    return Function.CC.$default$andThen(this, function);
                }

                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final Object apply(Object obj) {
                    return this.LIZ.lambda$fixActionResume$9((String) obj);
                }

                @Override // com.bytedance.android.live.core.utils.functional.Function
                public final /* synthetic */ Function compose(Function function) {
                    return Function.CC.$default$compose(this, function);
                }
            });
            return;
        }
        sendAnchorPauseTipsLog(true, "receive resume control msg but on mosaic status.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkUserLiveStatus$7(C0BVR c0bvr) {
        for (C06N6 c06n6 : c0bvr.LIZ()) {
            if (c06n6 != null && c06n6.LIZ() == 195) {
                for (C276310AlW c276310AlW : c06n6.LIZIZ()) {
                    if (c276310AlW != null && TextUtils.equals(String.valueOf(c276310AlW.LIZLLL()), this.mRoom.getOwner().getIdStr()) && c276310AlW.LIZJ() == 0) {
                        handleKickOut(true);
                        ALogger.d("CheckUserLiveStatus", "Close check_user_live_status failed");
                    }
                }
            }
        }
    }

    private void logShowAnchorPause(boolean z) {
        HashMap map = new HashMap();
        int linkMode = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode();
        if (!C270180Abd.LIZ(linkMode, 32) && !C270180Abd.LIZ(linkMode, 8)) {
            if (C270180Abd.LIZ(linkMode, 2)) {
                map.put("interact_function", "audience_connect");
            } else if (C270180Abd.LIZ(linkMode, 4) || C270180Abd.LIZ(linkMode, 64)) {
                map.put("interact_function", "anchor_connect");
            }
        } else {
            map.put("interact_function", "chat_room");
        }
        if (z) {
            map.put("anchor_status", "suspend");
        } else {
            map.put("anchor_status", "background");
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_suspend_reminder_show", map, C274780Aj3.class, Room.class);
    }

    public void bindBackupSeiGuestManager(IRoom iRoom) {
        if (!C0C6V.LIZ(iRoom, false)) {
            return;
        }
        final IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindBackupSeiGuestManager: roomId = ");
        sb.append(iRoom.getRoomId());
        sb.append(", client = ");
        sb.append(currentClient);
        sb.append(", msgManager = ");
        sb.append(iMessageManager);
        C069B.LIZ(iHashCode, "AbsInteractionFragment", StringBuilderCache.release(sb), true);
        if (currentClient != null && iMessageManager != null) {
            C936670aNC c936670aNCLIZ = C061P.LIZ(iRoom, 0, currentClient, new InterfaceC909130Zem() { // from class: X.05zF
                @Override // X.InterfaceC909130Zem
                public final void LIZ(int i, C936680aND c936680aND) {
                    iMessageManager.removeMessageListener(i, c936680aND);
                }

                @Override // X.InterfaceC909130Zem
                public final void LIZIZ(int i, C936680aND c936680aND) {
                    iMessageManager.addMessageListener(i, c936680aND);
                }
            }, new InterfaceC909120Zel() { // from class: X.060t
                @Override // X.InterfaceC909120Zel
                public final void onSei(String str, C0C61 c0c61) {
                    this.LIZ.onSeiCallbackByBackup(str, c0c61);
                }
            });
            this.backupSeiGuestManager = c936670aNCLIZ;
            c936670aNCLIZ.LIZIZ();
            return;
        }
        C069B.LIZ(hashCode(), "AbsInteractionFragment", "bindBackupSeiGuestManager: failure", true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void handleIllegalLiveBlock(final C1481430oXq c1481430oXq) {
        if (getView() != null) {
            TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ca3), new Runnable() { // from class: X.05w2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.mRoom.isLiveTypeAudio()) {
                        if (this.b.mAnchorPauseTipsView.getVisibility() != 0) {
                            UIUtils.setViewVisibility(this.b.mAnchorPauseTipsView, 0);
                        }
                    } else {
                        if (this.b.mNewLiveStatusErrorView == null) {
                            return;
                        }
                        if (C1551605vb.LIZ.getValue().LIZLLL()) {
                            C1481430oXq c1481430oXq2 = c1481430oXq;
                            if (c1481430oXq2.c >= 2 && c1481430oXq2.b == 2) {
                                AbsAudienceInteractionFragment absAudienceInteractionFragment = this.b;
                                if (absAudienceInteractionFragment.mNewLiveStatusErrorViewInterface != null) {
                                    absAudienceInteractionFragment.changeLiveStatusErrorViewStatus();
                                }
                            }
                        }
                        this.b.mNewLiveStatusErrorView.setVisibility(0);
                    }
                }
            });
        }
        sendAnchorPauseTipsLog(true, "by live illegal block");
        if (C1551605vb.LIZ.getValue().LIZLLL() && this.mRoom.getRoomOthers() != null && c1481430oXq.c >= 2 && c1481430oXq.b == 2) {
            this.mRoom.getRoomOthers().setMV(2L);
        }
        this.mRoom.setMosaicStatus(1);
        AbstractC1554105w0 abstractC1554105w0 = this.mLiveStatusListener;
        if (abstractC1554105w0 != null) {
            abstractC1554105w0.LIZ(c1481430oXq);
        }
        this.dataCenter.lambda$put$1("cmd_force_close_linkin", Boolean.TRUE);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void handleStreamControlMessage(String str) throws NumberFormatException {
        ILivePlayerClient currentClient;
        StreamUrl streamUrl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStreamControlMessage controlMessage: ");
        sb.append(str);
        sb.append(", mRoom: ");
        sb.append(this.mRoom);
        sb.append(", mIsViewValid: ");
        sb.append(this.mIsViewValid);
        ALogger.d("AbsInteractionFragment", StringBuilderCache.release(sb));
        if (this.mIsViewValid && this.mRoom != null && !TextUtils.isEmpty(str) && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null) {
            long streamId = this.mRoom.getStreamId();
            if (this.mRoom.isCompoundScene() && (streamUrl = this.mRoom.getStreamUrl()) != null) {
                try {
                    StreamUrl.PlaySetting playSetting = streamUrl.play;
                    if (playSetting != null) {
                        streamId = Long.parseLong(playSetting.getVertical());
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.int3.abs13", "hstr1con10me", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            }
            currentClient.handleControlMessage(str, this.mRoom.getId(), streamId);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onPkStateChanged(LinkCrossRoomEvent linkCrossRoomEvent) {
        HSImageView hSImageView;
        HSImageView hSImageView2;
        if (!this.mIsViewValid) {
            return;
        }
        super.onPkStateChanged(linkCrossRoomEvent);
        int i = linkCrossRoomEvent.LIZ;
        if (i == 0) {
            if (!C0ZL5.LIZ()) {
                ImageLoader.LJIIJ(this.mAnchorInteractBackground, C915140ZoT.LIZ.getValue());
                UIUtils.setViewVisibility(this.mAnchorInteractBackground, 0);
            }
        } else if (i == 1) {
            UIUtils.setViewVisibility(this.mAnchorInteractBackground, 8);
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ() && (hSImageView2 = this.mAnchorInteractBackground) != null) {
            hSImageView2.setPadding(-3, -C1503405np.LIZ(getContext()), -3, -3);
        }
        if (PadConfigUtils.LIZJ() && !isPortrait() && (hSImageView = this.mAnchorInteractBackground) != null) {
            hSImageView.setPadding(-3, 0, -3, -3);
        }
    }

    private void initiateAiPredictor(Room room) {
        IHostGameCP iHostGameCP;
        String strName;
        int iIntValue;
        if (isGamePromoteEnabled() && !C1535805t3.LIZ.getValue().booleanValue() && (iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class)) != null && getContext() != null) {
            if (((Boolean) this.dataCenter.get("data_current_is_preview", (String) Boolean.FALSE)).booleanValue()) {
                strName = ILiveRoomControllerProvider.ProviderSource.PREVIEW.name();
                iIntValue = ((Integer) this.dataCenter.get("data_current_unique_id_preview", (String) 0)).intValue();
            } else {
                strName = ILiveRoomControllerProvider.ProviderSource.DEFAULT.name();
                iIntValue = ((Integer) this.dataCenter.get("room_controller_unique_key", (String) 0)).intValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(room.getRoomId());
            sb.append("_");
            sb.append(iIntValue);
            iHostGameCP.LLZILL(getContext(), room.getRoomId(), StringBuilderCache.release(sb), strName);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void initViews(View view) {
        boolean zBooleanValue;
        super.initViews(view);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            zBooleanValue = ((Boolean) dataCenter.get("data_broadcast_pause_state_new", (String) Boolean.FALSE)).booleanValue();
        } else {
            zBooleanValue = false;
        }
        Room room = this.mRoom;
        if (room != null && room.getRoomOthers() != null && this.mRoom.getMosaicStatus() == 1 && this.mRoom.getRoomOthers().getMV().longValue() == 2 && this.mNewLiveStatusErrorViewInterface != null && C1551605vb.LIZ.getValue().LIZLLL()) {
            sendAnchorPauseTipsLog(true, "under mosaic status.");
            if (this.mRoom.isLiveTypeAudio()) {
                UIUtils.setViewVisibility(this.mAnchorPauseTipsView, 0);
                return;
            } else {
                changeLiveStatusErrorViewStatus();
                UIUtils.setViewVisibility(this.mNewLiveStatusErrorView, 0);
                return;
            }
        }
        Room room2 = this.mRoom;
        if ((room2 == null || room2.getMosaicStatus() != 1) && !zBooleanValue) {
            return;
        }
        sendAnchorPauseTipsLog(true, "under mosaic status.");
        if (this.mRoom.isLiveTypeAudio()) {
            UIUtils.setViewVisibility(this.mAnchorPauseTipsView, 0);
        } else {
            UIUtils.setViewVisibility(this.mNewLiveStatusErrorView, 0);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void onControlActionPause(ControlMessage controlMessage) {
        View view;
        this.isStreamPaused = true;
        AbstractC1554105w0 abstractC1554105w0 = this.mLiveStatusListener;
        if (abstractC1554105w0 != null) {
            abstractC1554105w0.LIZIZ(3);
        }
        int iIntValue = ((Integer) this.dataCenter.get("data_link_state", (String) 0)).intValue();
        RxBus.LIZJ().LIZ(new LiveEvent(30));
        this.dataCenter.lambda$put$1("data_broadcast_pause_state_new", Boolean.TRUE);
        View view2 = getView();
        if (view2 != null && !C270180Abd.LIZ(iIntValue, 4) && !C270180Abd.LIZ(iIntValue, 256) && !C270180Abd.LIZ(iIntValue, 64)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ca3);
            if (C669060Q6b.LIZJ.getValue().LIZ() && !this.mRoom.isLiveTypeAudio()) {
                if (this.mNewLiveStatusErrorView.getVisibility() != 0) {
                    showNewStyleAnchorPauseTipsView();
                }
            } else if (this.mAnchorPauseTipsView.getVisibility() != 0) {
                if (controlMessage.getExtraInfo() != null && "anchor_pause".equals(controlMessage.getExtraInfo().getSource())) {
                    showAnchorPauseTipsView(true);
                } else {
                    showAnchorPauseTipsView(false);
                }
            }
        }
        AnchorPauseTipsView anchorPauseTipsView = this.mAnchorPauseTipsView;
        if (anchorPauseTipsView != null && anchorPauseTipsView.getVisibility() == 8 && (view = this.mNewLiveStatusErrorView) != null && view.getVisibility() == 8 && controlMessage.getExtraInfo() != null && "anchor_pause".equals(controlMessage.getExtraInfo().getSource()) && this.dataCenter != null) {
            BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
            broadcastPauseEvent.LIZ = 1;
            this.dataCenter.lambda$put$1("data_broadcast_pause_state", broadcastPauseEvent);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).notifyPauseStatus(broadcastPauseEvent.LIZ);
        }
    }

    public void onEvent(C15810060v c15810060v) {
        Room room;
        final boolean z;
        String str;
        if (c15810060v != null && (room = c15810060v.LIZ) != null && this.mRoom != null && room.getId() == this.mRoom.getId() && this.dataContext != null && !C1713006gX.LIZLLL().LJ().isRecording() && getView() != null) {
            final InterfaceC639450Ovs recordLiveStream = this.mLiveStream;
            if (recordLiveStream == null) {
                z = true;
                if (NewBroadcastSharedConfig.LIZ()) {
                    ScopeManager scopeManager = ScopeManager.LIZ;
                    BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
                    scopeManager.getClass();
                    if (ScopeManager.LJFF(companion, InterfaceC1409230mfO.class) != null) {
                        ((InterfaceC1409230mfO) ScopeManager.LJFF(companion, InterfaceC1409230mfO.class)).init();
                    }
                } else {
                    ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).init();
                }
                recordLiveStream = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getRecordLiveStream(getContext());
            } else {
                z = false;
            }
            RxBus.LIZJ().LIZ(new C1644006Pb(recordLiveStream, new C06PW() { // from class: X.06PT
                @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                public final void onStartRecorder() {
                    InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                    if (interfaceC639450Ovs != null && z) {
                        if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                            Object[] objArr = {"live record"};
                            if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                extraInfo.setHashTokenValue(-1643914524);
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
                public final void onRecorderStoped(String str2) {
                    InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                    if (interfaceC639450Ovs != null && z) {
                        if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                            Object[] objArr = {"live record"};
                            if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                extraInfo.setHashTokenValue(1979518987);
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
                                extraInfo.setHashTokenValue(1390731569);
                                extraInfo.psm = 0;
                                if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                    return;
                                }
                            }
                        }
                        interfaceC639450Ovs.LJJJJLI("live record");
                    }
                }
            }, false, 0L, this.dataContext.isAnchor().getValue().booleanValue(), c15810060v.LIZIZ));
            HashMap map = new HashMap();
            map.put("anchor_id", String.valueOf(this.mRoom.author().getIdString()));
            map.put("room_id", String.valueOf(this.mRoom.getId()));
            AdminRecordManager.LJIIIZ(map);
            if (isScreenPortrait()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("room_orientation", str);
            map.put("enter_way", "long_press");
            C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_screen_click", map, new C274780Aj3(), Room.class);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, com.bytedance.android.live.platformplayer.widget.SeiCallback
    public void onSei(String sei) {
        super.onSei(sei);
        AbstractC15869063c abstractC15869063c = this.mMediaLinkControlWidget;
        if (abstractC15869063c != null) {
            abstractC15869063c.onSei(sei);
        }
        AbstractC15790060b abstractC15790060b = this.mScreenLinkControlWidget;
        if (abstractC15790060b != null) {
            ((ScreenControlWidget) abstractC15790060b).onSei(sei);
        }
        boolean z = C0C6V.LIZ;
        if (!C0C6V.LIZ(this.mRoom, false)) {
            C061L c061l = this.mLinkMultiControlWidget;
            if (c061l != null) {
                ((C0C5J) c061l).onSei(sei);
            }
            InterfaceC1574005zD interfaceC1574005zD = this.mRadioWidget;
            if (interfaceC1574005zD != null) {
                interfaceC1574005zD.onSei(sei);
            }
        }
        LinkWidgetDelegate linkWidgetDelegate = this.mLinkWidgetDelegate;
        linkWidgetDelegate.getClass();
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!linkWidgetDelegate.LIZIZ) {
            linkWidgetDelegate.LJFF = new RunnableC15804060p(linkWidgetDelegate, sei);
        } else {
            AnonymousClass0610 anonymousClass0610 = linkWidgetDelegate.LIZ;
            if (anonymousClass0610 != null) {
                anonymousClass0610.onSei(sei);
            }
        }
        C060X c060x = this.mPkInteractControlWidget;
        if (c060x != null) {
            ((LinkPkInteractControlWidget) c060x).onSei(sei);
        }
        if (ServiceManager.getService(IInteractGameService.class) != null) {
            ((IInteractGameService) ServiceManager.getService(IInteractGameService.class)).onSei(sei);
        }
        MagicGestureActivityAudienceWidget magicGestureActivityAudienceWidget = this.mMagicGestureActivityAudienceWidget;
        if (magicGestureActivityAudienceWidget != null) {
            magicGestureActivityAudienceWidget.pp(sei, this.mGestureDetectLayout, this.mRoom);
        }
        if (this.enableSeiOpt) {
            if (sei.contains("miniapp_anchor_operation_page_sei")) {
                ((IOpenPlatformAudienceService) ServiceManager.getService(IOpenPlatformAudienceService.class)).onSei(sei);
                return;
            }
            return;
        }
        ((IOpenPlatformAudienceService) ServiceManager.getService(IOpenPlatformAudienceService.class)).onSei(sei);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0106 A[PHI: r6
      0x0106: PHI (r6v3 java.lang.Integer) = (r6v2 java.lang.Integer), (r6v5 java.lang.Integer), (r6v5 java.lang.Integer), (r6v5 java.lang.Integer) binds: [B:52:0x0103, B:39:0x00e1, B:41:0x00e9, B:43:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void showAnchorPauseTipsView(boolean r8) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment.showAnchorPauseTipsView(boolean):void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP2Widgets(Room room, Function0<Unit> function0) {
        super.loadChildP2Widgets(room, function0);
        initiateAiPredictor(room);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void updateVideoDirection(boolean z, int i) {
        super.updateVideoDirection(z, i);
        computeVideoBottom();
        updatePublicScreenWH("updateVideoDirection");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!isDylite()) {
            ((IInteractGameService) ServiceManager.getService(IInteractGameService.class)).initGameContext(this, false);
            updateAnchorIsPlayingGameState(this.mRoom);
        }
    }

    private void getControlMessageDisplayText(ControlMessage controlMessage, final Function<String, Void> function) {
        if (controlMessage != null && controlMessage.getBaseMessage() != null && controlMessage.getBaseMessage().getDisplayText() != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy.LIZIZ.LJ(controlMessage.getBaseMessage().getDisplayText(), null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0684
                @Override // X.InterfaceC1596470rXO
                public final void LIZ(IImageModel iImageModel) {
                }

                @Override // X.InterfaceC1596470rXO
                public final void LIZJ(SpannableString spannableString, C1596560rXX c1596560rXX) {
                    function.apply(spannableString.toString());
                }
            });
        } else {
            function.apply(controlMessage.getActionString(this.mIsAudienceMediaRoom));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP1Widgets(Room room, Function0<Unit> function0) {
        if (this.dataCenter != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.dataCenter.lambda$put$1("data_live_interaction_load_p1_ts", Long.valueOf(jCurrentTimeMillis));
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updateLoad1Ts(jCurrentTimeMillis);
        }
        super.loadChildP1Widgets(room, function0);
    }

    public void onSeiCallbackByBackup(String str, C0C61 c0c61) {
        if (enableMultiLinkBizBackupSei()) {
            int iHashCode = hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call onSeiCallbackByBackup, ");
            sb.append(c0c61);
            sb.append(", sei = ");
            sb.append(str);
            C069B.LIZ(iHashCode, "AbsInteractionFragment", StringBuilderCache.release(sb), false);
            C061L c061l = this.mLinkMultiControlWidget;
            if (c061l != null) {
                c061l.j(str, c0c61);
            }
            InterfaceC1574005zD interfaceC1574005zD = this.mRadioWidget;
            if (interfaceC1574005zD != null) {
                interfaceC1574005zD.j(str, c0c61);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void parseStreamControlMessage(String str, C062L c062l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStreamControlMessage type: ");
        sb.append(c062l.LIZ);
        sb.append(", mIsAnchor: false");
        ALogger.d("AbsInteractionFragment", StringBuilderCache.release(sb));
        if (!isAudienceMessage(c062l.LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleStreamControlMessage type is error: ");
            sb2.append(c062l.LIZ);
            ALogger.e("AbsInteractionFragment", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareChildP0WidgetWithRoom(Room room, boolean z) {
        super.prepareChildP0WidgetWithRoom(room, z);
        if (this.dataCenter != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.dataCenter.lambda$put$1("data_live_interaction_load_p0_ts", Long.valueOf(jCurrentTimeMillis));
            this.dataCenter.lambda$put$1("data_prepare_room", room);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updateLoad0Ts(jCurrentTimeMillis);
        }
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null) {
            roomContextXo1.Am1().setValue(room);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildOtherWidgets(Room room, Function0<Unit> function0) {
        super.loadChildOtherWidgets(room, function0);
        Lazy<AudioLiveNotificationManager> lazy = AudioLiveNotificationManager.LJFF;
        C1567405y9.LIZ();
        if (this.mRoom != null) {
            this.mWidgetManager.EV(C1638606Mz.class, false, false);
        }
        this.mWidgetManager.EV(C07GQ.class, false, false);
        Room room2 = this.mRoom;
        if (room2 != null && this.rootView != null && room2.isStar()) {
            loadDouyinStarWidget();
        }
        if (C1952607e5.LJ(getRoom()) && !C1769206pb.LIZ.LJ(this.mRoom, isScreenPortrait())) {
            C1673506aA.LIZJ().LIZJ(new C1769106pa(getActivity(), isPortraitView()), ToolbarButton.AUDIENCE_RECORD);
            if (!this.mRoom.isMediaRoom() && !isPortraitView()) {
                C1673506aA.LIZLLL().LIZJ(new C1769106pa(getActivity(), isPortraitView()), ToolbarButton.AUDIENCE_RECORD);
            }
            HashMap map = new HashMap();
            if (getRoom() != null) {
                map.put("live_type", C0C7G.LIZ(getRoom().getStreamType()));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_audience_live_record_get", map, Room.class, C274780Aj3.class);
        }
        AdminRecordManager.LIZIZ(getActivity(), this.dataCenter);
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        initPermissionCheckWidget();
        initCloudCollaborateWidget();
        if (iMicRoomService != null) {
            if (iMicRoomService.isMicRoom(this.mRoom)) {
                this.mWidgetManager.EV(iMicRoomService.getMicRoomAudienceControlWidget(), false, false);
            } else {
                this.mWidgetManager.EV(iMicRoomService.getMicRoomEnterOfficialWidget(), false, false);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void prepareOtherChildWidgets(View view, Bundle bundle) {
        Lazy<AudioLiveNotificationManager> lazy = AudioLiveNotificationManager.LJFF;
        C1567405y9.LIZ();
        if (this.mRoom != null) {
            this.mWidgetManager.EV(C1638606Mz.class, false, false);
        }
        this.mWidgetManager.EV(C07GQ.class, false, false);
        Room room = this.mRoom;
        if (room != null && view != null && room.isStar()) {
            loadDouyinStarWidget();
        }
        if (C1952607e5.LJ(getRoom()) && !C1769206pb.LIZ.LJ(this.mRoom, isScreenPortrait())) {
            C1673506aA.LIZJ().LIZJ(new C1769106pa(getActivity(), isPortraitView()), ToolbarButton.AUDIENCE_RECORD);
            if (!this.mRoom.isMediaRoom() && !isPortraitView()) {
                C1673506aA.LIZLLL().LIZJ(new C1769106pa(getActivity(), isPortraitView()), ToolbarButton.AUDIENCE_RECORD);
            }
            HashMap map = new HashMap();
            if (getRoom() != null) {
                map.put("live_type", C0C7G.LIZ(getRoom().getStreamType()));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_audience_live_record_get", map, Room.class, C274780Aj3.class);
        }
        AdminRecordManager.LIZIZ(getActivity(), this.dataCenter);
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        initPermissionCheckWidget();
        initCloudCollaborateWidget();
        if (iMicRoomService != null) {
            if (iMicRoomService.isMicRoom(this.mRoom)) {
                this.mWidgetManager.EV(iMicRoomService.getMicRoomAudienceControlWidget(), false, false);
            } else {
                this.mWidgetManager.EV(iMicRoomService.getMicRoomEnterOfficialWidget(), false, false);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public void loadChildP0Widgets(Room room, boolean z, Function0<Unit> function0) {
        super.loadChildP0Widgets(room, z, function0);
        if (this.dataCenter != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.dataCenter.lambda$put$1("data_live_interaction_load_p0_ts", Long.valueOf(jCurrentTimeMillis));
            this.dataCenter.lambda$put$1("data_prepare_room", room);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updateLoad0Ts(jCurrentTimeMillis);
        }
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null) {
            roomContextXo1.Am1().setValue(room);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (motionEvent != null && motionEvent2 != null) {
            float x = motionEvent2.getX() - motionEvent.getX();
            float y = motionEvent2.getY() - motionEvent.getY();
            if (Math.abs(x) >= 100.0f && Math.abs(f) >= 100.0f) {
                z = true;
            } else {
                z = false;
            }
            if (Math.abs(y) >= 100.0f) {
                Math.abs(f2);
            }
            if (z) {
                return onAudienceFling(x, f);
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment, X.C04QX
    public void setData(DataCenter dataCenter, boolean z, AbstractC1554105w0 abstractC1554105w0, EnterRoomExtra enterRoomExtra) {
        super.setData(dataCenter, z, abstractC1554105w0, enterRoomExtra);
        C914140Zmr.LIZJ = dataCenter;
        if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractFloatWindowService() != null) {
            ((C0CAZ) ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractFloatWindowService()).LIZIZ(dataCenter);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public boolean isShowBanUserTip(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Room room;
        if (LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE.INSTANCE.getValue().booleanValue() && (room = this.mRoom) != null && room.getRoomAuthStatus() != null && !this.mRoom.getRoomAuthStatus().isEnableUserCard() && !z && !z2 && !z3 && !z4 && !z5) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment
    public RoomState buildRoomState(Bundle bundle, Room room, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, boolean z) {
        return ConvertorKt.LIZLLL(false, isScreenPortrait(), bundle, room, map, map2, map3, z);
    }
}
