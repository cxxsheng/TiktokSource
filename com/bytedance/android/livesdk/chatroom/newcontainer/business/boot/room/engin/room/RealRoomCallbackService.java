package com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room;

import X.C04IU;
import X.C04IW;
import X.C04J0;
import X.C04J2;
import X.C04JH;
import X.C04JM;
import X.C04JT;
import X.C04KJ;
import X.C04KX;
import X.C04KY;
import X.C04KZ;
import X.C04L7;
import X.C04LC;
import X.C04MP;
import X.C04MU;
import X.C04QX;
import X.C04ZU;
import X.C0ZNJ;
import X.C1116204Ib;
import X.C1116504Ie;
import X.C1116604If;
import X.C1118804Jb;
import X.C1119604Jj;
import X.C1120104Jo;
import X.C1120404Jr;
import X.C1126504Ma;
import X.C1132404Oh;
import X.C1578850r4y;
import X.C1634230sWI;
import X.C275720AkZ;
import X.C277830Any;
import X.InterfaceC1116404Id;
import X.InterfaceC1117404In;
import X.InterfaceC1119404Jh;
import X.InterfaceC275220Ajl;
import X.InterfaceC282640Avj;
import X.InterfaceC918970Zue;
import Y.AConsumerS90S0100000_2;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room.RealRoomCallbackService;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.feedback.LiveRoomFeedbackWidget;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.LiveRoomNewState;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.room.state.WidgetLevel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.SurfaceViewWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RealRoomCallbackService implements InterfaceC1116404Id {
    public final AbsRoomEngine a;
    public final C1116204Ib b;
    public final C04J2 c;
    public boolean d;
    public boolean e;
    public boolean f;

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // X.InterfaceC275220Ajl
    public final InterfaceC275220Ajl getRealAction() {
        return this;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a212";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return true;
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1116404Id
    public final AbsRoomEngine Oi0() {
        return this.a;
    }

    @Override // X.InterfaceC1116404Id
    public final boolean Y7() {
        return this.d;
    }

    @Override // X.InterfaceC1116404Id
    public final boolean isVisible() {
        return this.f;
    }

    @Override // X.InterfaceC1116404Id
    public final RoomSession getRoomSession() {
        return this.c.LIZIZ.LIZLLL;
    }

    @Override // X.InterfaceC1116404Id
    public final void Kr() {
        transition(LiveRoomNewState.ROOM_PLAYER_BIND_FINISH);
    }

    @Override // X.InterfaceC1116404Id
    public final void Np() {
        transition(LiveRoomNewState.ROOM_HIDE_START_LOAD_INTERACTION);
    }

    @Override // X.InterfaceC275220Ajl
    public final void attachSurfaceView() {
        AbsLivePlayerView absLivePlayerView;
        C1116504Ie c1116504Ie = this.c.LIZJ;
        if (c1116504Ie != null && (absLivePlayerView = c1116504Ie.LJII) != null) {
            absLivePlayerView.attachSurfaceView();
        }
    }

    @Override // X.InterfaceC1116404Id
    public final void checkBlackScreenBeforeLeave() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04MU) c1116204Ib.LIZ(C04MU.class)).checkBlackScreenBeforeLeave();
        }
    }

    @Override // X.C04KJ
    public final void checkSwipe() {
        ((C04KJ) this.c.LIZ.LIZ(C04L7.class)).checkSwipe();
    }

    @Override // X.InterfaceC275220Ajl
    public final void detachSurfaceView() {
        AbsLivePlayerView absLivePlayerView;
        C1116504Ie c1116504Ie = this.c.LIZJ;
        if (c1116504Ie != null && (absLivePlayerView = c1116504Ie.LJII) != null) {
            absLivePlayerView.detachSurfaceView();
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void exitWormhole() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04KZ) c1116204Ib.LIZ(C04KZ.class)).F40();
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final Fragment getFragment() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            return c1116204Ib.LJII;
        }
        return null;
    }

    @Override // X.InterfaceC275220Ajl
    public final void notifyToolbarWidgetClearData() {
        DataCenter dataCenter;
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (dataCenter = c1116204Ib.LJIIZILJ) != null) {
            dataCenter.lambda$put$1("cmd_toolbar_fast_start_live", Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void onScrolling() {
        SurfaceViewWrapper surfaceViewWrapper = this.c.LIZJ.LJ;
        if (surfaceViewWrapper != null) {
            surfaceViewWrapper.LIZJ = true;
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSlide() {
        LiveRoomFeedbackWidget liveRoomFeedbackWidget = this.c.LJ.LIZJ;
        if (liveRoomFeedbackWidget != null) {
            liveRoomFeedbackWidget.Ig();
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final InterfaceC282640Avj parentPage() {
        C04JT c04jtCt = this.a.a.Ct();
        if (c04jtCt == null) {
            return new C04ZU();
        }
        return c04jtCt;
    }

    @Override // X.InterfaceC275220Ajl
    public final void preBackendRoom() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04KY) c1116204Ib.LIZ(C04KY.class)).preBackendRoom();
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void preEnterRoom() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04KY) c1116204Ib.LIZ(C04KY.class)).preEnterRoom();
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void prePlaySwitchRes() {
        ILivePlayerClient iLivePlayerClient = this.c.LIZJ.LIZLLL;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.prePlaySwitchRes();
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void resetSmoothDoubleRenderSurface() {
        ((C04JH) this.c.LIZ.LIZ(C04JH.class)).resetSmoothDoubleRenderSurface();
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopInteractionLoad() {
        C04QX c04qx = this.c.LIZLLL.LIZJ;
        if (c04qx != null) {
            c04qx.stopInteractionLoad();
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopPlayerForNextRoomPrePullStream() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04JH) c1116204Ib.LIZ(C04JH.class)).stopPlayerForNextRoomPrePullStream();
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void wormholeNoStreamCheck() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04KZ) c1116204Ib.LIZ(C04KZ.class)).wormholeNoStreamCheck();
        }
    }

    @Override // X.InterfaceC1116404Id
    public final void CD0() {
        C1132404Oh c1132404Oh = this.a.e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_DRAWER_OPENED;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
    }

    @Override // X.InterfaceC275220Ajl
    public final void forceSmoothExit() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveRoomState getCurState() {
        LiveRoomState liveRoomState;
        RoomSession roomSession = this.c.LIZIZ.LIZLLL;
        if (roomSession == null) {
            liveRoomState = LiveRoomState.IDLE;
        } else {
            liveRoomState = roomSession.LJLLJ;
        }
        Intrinsics.checkNotNullExpressionValue(liveRoomState, "getCurState(...)");
        return liveRoomState;
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveMode getStreamType() {
        LiveMode liveMode;
        RoomSession roomSession = this.c.LIZIZ.LIZLLL;
        if (roomSession != null) {
            liveMode = roomSession.LJIILLIIL;
        } else {
            liveMode = LiveMode.VIDEO;
        }
        Intrinsics.checkNotNullExpressionValue(liveMode, "getStreamType(...)");
        return liveMode;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isInWormhole() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            return ((C04KZ) c1116204Ib.LIZ(C04KZ.class)).v40();
        }
        return false;
    }

    @Override // X.InterfaceC1116404Id
    public final Boolean isPrePullStream() {
        return Boolean.valueOf(((C04JH) this.c.LIZ.LIZ(C04JH.class)).isPrePullStream());
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isRoomEnd() {
        RoomSession roomSession;
        LiveZygoteEventHub liveZygoteEventHub;
        NextLiveData<Boolean> nextLiveData;
        C04IW c04iw = this.c.LIZIZ;
        if (c04iw != null && (roomSession = c04iw.LIZLLL) != null && (liveZygoteEventHub = roomSession.LJ) != null && (nextLiveData = liveZygoteEventHub.LJ) != null && nextLiveData.getValue() == Boolean.TRUE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isSmoothLeaveDoubleRenderSurface() {
        C1120104Jo c1120104Jo;
        C04J2 c04j2 = this.c;
        RoomSession roomSession = c04j2.LIZIZ.LIZLLL;
        if (roomSession != null && (c1120104Jo = c04j2.LIZJ.LJFF) != null && roomSession.LJJLI && c1120104Jo.LIZJ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1116404Id
    public final void jB0() {
        C1132404Oh c1132404Oh = this.a.e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_VIEW_MODULE_PREPARED;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
    }

    @Override // X.InterfaceC1116404Id
    public final void mF() {
        C1132404Oh c1132404Oh = this.a.e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_INTERACTION_UPDATE_ROOM;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
    }

    @Override // X.InterfaceC1116404Id
    public final void notifyEndRoomByScroll() {
        C04J2 c04j2 = this.c;
        C04IW c04iw = c04j2.LIZIZ;
        if (c04iw.LIZJ != null && !c04iw.LJ.LIZIZ(c04j2.LIZ.LJIIIZ)) {
            c04j2.LIZIZ.LIZJ.endRoomV2(EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE);
        }
    }

    @Override // X.InterfaceC275220Ajl, X.InterfaceC1129004Mz
    public final boolean onBackPressed() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC275220Ajl
    public final void onUserLeaveHint() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04LC) c1116204Ib.LIZ(C04LC.class)).au(this.b);
        }
    }

    @Override // X.InterfaceC1130204Nl
    public final ILivePlatformPlayer roomPlayerContext() {
        return ((C04JH) this.c.LIZ.LIZ(C04JH.class)).roomPlayerContext();
    }

    @Override // X.InterfaceC275220Ajl
    public final void startRoom() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateCurrentController() {
        RoomSession roomSession = this.c.LIZIZ.LIZLLL;
        if (roomSession != null) {
            long j = roomSession.LJIILIIL;
            if (j == 0) {
                j = roomSession.LJIIL;
            }
            LivePlatformPlayerManager.setCurInfo(j, roomSession.LJJLIIIIJ);
        }
        bindEngineWithPlayerClient();
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateEnterRoomMonitor() {
        C04J2 c04j2 = this.c;
        RoomSession roomSession = c04j2.LIZIZ.LIZLLL;
        if (roomSession != null) {
            roomSession.LJJJJJ().updateEnterRoomMonitor();
            c04j2.LIZIZ.LIZLLL.LJ.LJJIJ.postValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1116404Id
    public final void we1() {
        C1116604If c1116604If;
        AbsRoomEngine absRoomEngine = this.a;
        absRoomEngine.e.transition(LiveRoomNewState.ROOM_STREAM_READY);
        C1116204Ib c1116204Ib = absRoomEngine.b;
        if (c1116204Ib != null && (c1116604If = c1116204Ib.LJJIFFI) != null) {
            c1116604If.LJII = Boolean.TRUE;
        }
    }

    @Override // X.InterfaceC1116404Id
    public final void bindEngineWithPlayerClient() {
        C1116204Ib c1116204Ib = this.b;
        Boolean boolValueOf = null;
        if (c1116204Ib != null) {
            boolValueOf = Boolean.valueOf(((C04JH) c1116204Ib.LIZ(C04JH.class)).AU(null));
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && this.c.LIZJ.LIZLLL != null) {
            transition(LiveRoomNewState.ROOM_PLAYER_BIND_FINISH);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final IRoom getCurRoom() {
        boolean z;
        C1116204Ib c1116204Ib = this.b;
        if (C04IU.LIZ(c1116204Ib).LIZJ != null && C04IU.LIZ(c1116204Ib).LIZJ.fragmentIsVisible()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ILiveAudienceEndFragment iLiveAudienceEndFragment = C04IU.LIZ(this.b).LIZJ;
            if (iLiveAudienceEndFragment == null) {
                return null;
            }
            return iLiveAudienceEndFragment.getCurRoom();
        }
        C1116204Ib c1116204Ib2 = this.b;
        if (c1116204Ib2 == null) {
            return null;
        }
        return c1116204Ib2.LJIJ;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isAllWidgetLoaded() {
        DataCenter dataCenter;
        C0ZNJ c0znj;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (dataCenter = c1116204Ib.LJIIZILJ) != null && (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) != null && (mutableLiveData = c0znj.LJIILJJIL) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isP1WidgetLoaded() {
        DataCenter dataCenter;
        C0ZNJ c0znj;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (dataCenter = c1116204Ib.LJIIZILJ) != null && (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) != null && (mutableLiveData = c0znj.LJIIL) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isP2WidgetLoaded() {
        DataCenter dataCenter;
        C0ZNJ c0znj;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (dataCenter = c1116204Ib.LJIIZILJ) != null && (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) != null && (mutableLiveData = c0znj.LJIILIIL) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final void preInitLandscapeRoomUIContext() {
        C04J2 c04j2 = this.c;
        if (c04j2.LIZLLL.LIZJ != null) {
            C1116204Ib c1116204Ib = c04j2.LIZ;
            if (c1116204Ib != null && ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).q01()) {
                return;
            }
            C04IU.LIZLLL(c04j2.LIZ).Im1().LIZLLL(((C04JH) c04j2.LIZ.LIZ(C04JH.class)).Fm());
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void preload() {
        C04J2 c04j2 = this.c;
        if (c04j2.LIZIZ.LIZJ != null) {
            ALogger.i("rtm_preload", "true preload");
            c04j2.LIZIZ.LIZJ.preLoadV2();
            c04j2.LIZ.LIZLLL.putInt("rts_preload_state", 2);
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopRoomWithoutReleasePlayer() throws Throwable {
        this.a.LIZ(ContainerLifecycle.ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER, null);
        Runnable runnable = new Runnable() { // from class: X.04Je
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.a.LIZ(ContainerLifecycle.ROOM_DISPOSE_CONTEXT, null);
            }
        };
        if (LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT.INSTANCE.getValue().getEnableDoChangePageSplit()) {
            GlobalHandler.LIZLLL(runnable);
        } else {
            this.a.LIZ(ContainerLifecycle.ROOM_DISPOSE_CONTEXT, null);
        }
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        Room room;
        HashMap map = new HashMap();
        map.put("business_id", this.c.LIZIZ.LJIIJ);
        map.put("uni_key", Integer.valueOf(hashCode()));
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (room = c1116204Ib.LJIJ) != null) {
            map.put("room_id", Long.valueOf(room.getId()));
            if (!TextUtils.isEmpty(room.getIdStr())) {
                map.put("room_id_str", room.getIdStr());
            }
        }
        return map;
    }

    @Override // X.InterfaceC1116404Id
    public final void Fg1(boolean z) {
        this.e = z;
    }

    @Override // X.InterfaceC275220Ajl
    public final void injectOperateRecorder(C275720AkZ c275720AkZ) {
        this.c.getClass();
    }

    @Override // X.InterfaceC275220Ajl
    public final void setLiveRoomListener(InterfaceC1117404In interfaceC1117404In) {
        this.c.LIZIZ.LJII = interfaceC1117404In;
    }

    @Override // X.InterfaceC275220Ajl
    public final void enterWormhole(boolean z) {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04KZ) c1116204Ib.LIZ(C04KZ.class)).enterWormhole(z);
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void mutePlayerClient(boolean z) {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04JH) c1116204Ib.LIZ(C04JH.class)).mutePlayerClient(z);
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSelected(boolean z) {
        C1116504Ie c1116504Ie = this.c.LIZJ;
        c1116504Ie.LJIILIIL = z;
        SurfaceViewWrapper surfaceViewWrapper = c1116504Ie.LJ;
        if (surfaceViewWrapper != null) {
            surfaceViewWrapper.LIZJ(z);
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void scrollEnd(boolean z) {
        SurfaceViewWrapper surfaceViewWrapper = this.c.LIZJ.LJ;
        if (surfaceViewWrapper != null && z) {
            surfaceViewWrapper.LIZLLL();
        }
    }

    @Override // X.C04KJ
    public final void setUpPositionOffset(float f) {
        ((C04KJ) this.c.LIZ.LIZ(C04L7.class)).setUpPositionOffset(f);
    }

    @Override // X.InterfaceC275220Ajl
    public final void showPlayerBackground(String str) {
        ILivePlayerWidget iLivePlayerWidget = this.c.LIZJ.LIZJ;
        if (iLivePlayerWidget != null) {
            iLivePlayerWidget.showBackground("prePull stream");
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void tryPauseStream(String str) {
        ILivePlayerWidget iLivePlayerWidget = this.c.LIZJ.LIZJ;
        if (iLivePlayerWidget != null) {
            iLivePlayerWidget.pauseStream(str);
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateStartTimeForLog(long j) {
        RoomSession roomSession = this.c.LIZIZ.LIZLLL;
        if (roomSession != null) {
            roomSession.LJJJJJ().updateStartTime(j);
        }
    }

    @Override // X.InterfaceC1116404Id
    public final void JD(C1118804Jb c1118804Jb) {
        C1132404Oh c1132404Oh = this.a.e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_DRAWER_CLOSE;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZIZ(containerLifecycle, c1118804Jb));
    }

    @Override // X.InterfaceC1116404Id
    public final void Rf0(C04JM c04jm) {
        C1132404Oh c1132404Oh = this.a.e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        RoomStateChangeLifecycle roomStateChangeLifecycle = RoomStateChangeLifecycle.LIVE_HORIZONTAL_PLAY_EVENT;
        c1120404Jr.getClass();
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_STATE_CHANGE;
        liveRoomNewState.setRoomStateChangeLifecycle(roomStateChangeLifecycle);
        liveRoomNewState.setExtraContainerData(c04jm);
        c1132404Oh.transition(liveRoomNewState);
    }

    @Override // X.InterfaceC275220Ajl
    public final void addDoChangePageDelayTime(long j) {
        C04J2 c04j2 = this.c;
        Long lValueOf = Long.valueOf(j);
        C04MP c04mp = c04j2.LIZIZ.LJI;
        if (c04mp != null) {
            c04mp.LIZLLL(lValueOf.longValue());
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void ensureMute(boolean z) {
        ((C04JH) this.c.LIZ.LIZ(C04JH.class)).ensureMute(true);
    }

    @Override // X.InterfaceC275220Ajl
    public final void initLogger(Bundle bundle) {
        Bundle enterLiveExtra;
        C04J2 c04j2 = this.c;
        if (bundle != null) {
            c04j2.getClass();
            enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        } else {
            enterLiveExtra = null;
        }
        RoomSession roomSession = c04j2.LIZIZ.LIZLLL;
        if (roomSession != null) {
            roomSession.LJJJJJ().initRoomFilter(enterLiveExtra);
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void onPageScrollStateChanged(int i) throws Throwable {
        this.a.LIZ(ContainerLifecycle.ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK, new C04J0(Integer.valueOf(i), null, 503));
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final void preFetchRoomInfo(boolean z) {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04KY) c1116204Ib.LIZ(C04KY.class)).fq0(new Runnable() { // from class: X.04Iy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RealRoomCallbackService realRoomCallbackService = this.a;
                    if (realRoomCallbackService.c.LIZJ.LIZLLL != null) {
                        realRoomCallbackService.a.e.transition(LiveRoomNewState.ROOM_PLAYER_BIND_FINISH);
                    }
                }
            }, z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final boolean prePrepare(String str) {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            return ((C04JH) c1116204Ib.LIZ(C04JH.class)).uc1(str);
        }
        return false;
    }

    @Override // X.C04KJ
    public final void resetRecommendSwipeState(boolean z) {
        ((C04KJ) this.c.LIZ.LIZ(C04L7.class)).resetRecommendSwipeState(false);
    }

    @Override // X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws Throwable {
        this.a.LIZ(ContainerLifecycle.ON_SET_USER_VISIBLE_HINT, new C04J0(null, Boolean.valueOf(z), 495));
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopRoom(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateRoomSession(long j) {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            try {
                ((C04KX) c1116204Ib.LIZ(C04KX.class)).uW0(c1116204Ib, j);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.boo2.r.engin.r.RealRoomCallbackService", "updateRoomSession", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1116404Id
    public final void QO(WidgetLevel widgetLevel) {
        Intrinsics.checkNotNullParameter(widgetLevel, "widgetLevel");
        AbsRoomEngine absRoomEngine = this.a;
        absRoomEngine.getClass();
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_WIDGET_LOAD_FINISH;
        liveRoomNewState.setExtraContainerData(new C1119604Jj(widgetLevel));
        absRoomEngine.e.transition(liveRoomNewState);
        C1116204Ib c1116204Ib = absRoomEngine.b;
        if (c1116204Ib != null) {
            C1116604If c1116604If = c1116204Ib.LJJIFFI;
            if (c1116604If != null) {
                c1116604If.LJIIIIZZ = Boolean.TRUE;
            }
            C1116604If c1116604If2 = c1116204Ib.LJJIFFI;
            if (c1116604If2 != null) {
                c1116604If2.LJIIIZ = widgetLevel.name();
            }
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void goneOnPageSelected(int i) {
        C04J2 c04j2 = this.c;
        C04QX c04qx = c04j2.LIZLLL.LIZJ;
        if (c04qx != null && (c04qx instanceof AudiencePortraitInteractionFragment)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("goneOnPageSelected mInteractionFragment ");
            sb.append(c04j2.LIZLLL.LIZJ);
            ALogger.i("SlideRenderOpt", StringBuilderCache.release(sb));
            ((AbsInteractionFragment) c04j2.LIZLLL.LIZJ).setInteractionVisibility();
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void setRefreshStatusObservable(PublishSubject<Boolean> publishSubject) {
        Fragment fragment;
        if (publishSubject != null) {
            C1116204Ib c1116204Ib = this.b;
            if (c1116204Ib != null) {
                fragment = c1116204Ib.LJII;
            } else {
                fragment = null;
            }
            InterfaceC918970Zue interfaceC918970Zue = (InterfaceC918970Zue) publishSubject.as(C1634230sWI.LIZLLL(fragment));
            if (interfaceC918970Zue != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 72), 38), RxUtil.LIZIZ);
            }
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void setScrollStatusObservable(PublishSubject<Boolean> publishSubject) {
        Fragment fragment;
        if (publishSubject != null) {
            C1116204Ib c1116204Ib = this.b;
            if (c1116204Ib != null) {
                fragment = c1116204Ib.LJII;
            } else {
                fragment = null;
            }
            InterfaceC918970Zue interfaceC918970Zue = (InterfaceC918970Zue) publishSubject.as(C1634230sWI.LIZLLL(fragment));
            if (interfaceC918970Zue != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 73), 38), RxUtil.LIZIZ);
            }
        }
    }

    @Override // X.InterfaceC1116404Id
    public final void re(boolean z) throws Throwable {
        C1116204Ib c1116204Ib;
        Long l;
        if (z && this.e) {
            if (!this.d) {
                this.d = true;
                this.f = true;
                this.a.LIZJ(RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE);
                C1116204Ib c1116204Ib2 = this.b;
                if (c1116204Ib2 != null && c1116204Ib2.LJIJJ) {
                    c1116204Ib2.LJIJJ = false;
                    InterfaceC282640Avj realAction = parentPage().getRealAction();
                    if (realAction != null) {
                        realAction.e7("draw");
                    }
                }
                RoomContext roomContextLIZLLL = C04IU.LIZLLL(this.b);
                if (roomContextLIZLLL != null && roomContextLIZLLL.G2() != null && (c1116204Ib = this.b) != null && c1116204Ib.LIZLLL != null && (l = c1116204Ib.LJIILIIL) != null) {
                    roomContextLIZLLL.G2().setValue(Long.valueOf(l.longValue()));
                    return;
                }
                return;
            }
            return;
        }
        if (!this.d) {
            return;
        }
        this.d = false;
        this.f = false;
        this.a.LIZJ(RoomStateChangeLifecycle.LIVE_PAGE_ON_IN_VISIBLE);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final void prePullStream(boolean z, String str) {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04JH) c1116204Ib.LIZ(C04JH.class)).prePullStream(z, str);
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void onPageSelected(int i, InterfaceC275220Ajl interfaceC275220Ajl) {
        C277830Any.LIZIZ = 1;
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            ((C04L7) c1116204Ib.LIZ(C04L7.class)).resetRecommendSwipeView();
        }
    }

    @Override // X.InterfaceC1116404Id
    public final <T> void registerRxBusSync(Class<T> cls, Consumer<T> consumer) {
        CompositeDisposable compositeDisposable;
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (compositeDisposable = c1116204Ib.LJJI) != null) {
            compositeDisposable.add(RxBus.LIZJ().registerCurrently(cls).subscribe(consumer));
        }
    }

    @Override // X.InterfaceC1116404Id
    public final <T> void registerRxBus(Class<T> clazz, Consumer<T> consumer) {
        CompositeDisposable compositeDisposable;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (compositeDisposable = c1116204Ib.LJJI) != null) {
            compositeDisposable.add(RxBus.LIZJ().LIZIZ(clazz).subscribe(consumer));
        }
    }

    public RealRoomCallbackService(C1116204Ib c1116204Ib, AbsRoomEngine mAbsRoomEngine, C04J2 playContainerProxy) {
        Intrinsics.checkNotNullParameter(mAbsRoomEngine, "mAbsRoomEngine");
        Intrinsics.checkNotNullParameter(playContainerProxy, "playContainerProxy");
        this.a = mAbsRoomEngine;
        this.b = c1116204Ib;
        this.c = playContainerProxy;
    }

    @Override // X.InterfaceC275220Ajl
    public final void setLinkShareInviteId(String str, String str2, long j) throws NumberFormatException {
        RoomContext roomContextVo1;
        long j2;
        C04J2 c04j2 = this.c;
        Long lValueOf = Long.valueOf(j);
        RoomSession roomSession = c04j2.LIZIZ.LIZLLL;
        long jLongValue = lValueOf.longValue();
        if (roomSession != null && roomSession.LJIIL == jLongValue && (roomContextVo1 = RoomContext.vo1()) != null) {
            try {
                C1126504Ma value = roomContextVo1.ko1().getValue();
                if (value != null) {
                    j2 = value.LIZ;
                } else {
                    j2 = -1;
                }
                if (!str.isEmpty()) {
                    long j3 = Long.parseLong(str.trim());
                    if (j3 != j2) {
                        roomContextVo1.ko1().setValue(new C1126504Ma(j3, str2));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.lin.r.roo26", "selinshinv3id", "java/lang/Exception", ProfileManager.VERSION);
                C1578850r4y.LJII(str);
            }
        }
    }

    @Override // X.C04KJ
    public final void showRecommendSwipe(float f, float f2, boolean z, int i, boolean z2, float f3, LiveVerticalViewPager liveVerticalViewPager, String str, String str2) {
        ((C04KJ) this.c.LIZ.LIZ(C04L7.class)).showRecommendSwipe(f, f2, z, i, z2, f3, liveVerticalViewPager, str, str2);
    }
}
