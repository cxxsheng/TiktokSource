package X;

import Y.AObjectS64S0200000_2;
import Y.AObserverS236S0100000_2;
import Y.AObserverS383S0200000_2;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerPhoneStateReceiver;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.live.room.apm.IBlackScreenMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.widget.RevFeedViewHandleWidget;
import com.bytedance.android.livesdk.config.LIVE_WORMHOLE_CONFIG;
import com.bytedance.android.livesdk.config.PLAYER_INNER_DRAW_CONFIG;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.RoomDataType;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.utils.ab.PlayerTextureRenderConfigHelper;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.04Hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115204Hr extends AbstractC1132304Og<C1116504Ie> implements C04MU {
    public C1115304Hs b;
    public C04I7 c;
    public ViewGroup d;
    public View e;
    public View f;
    public ILivePlatformPlayerPhoneStateReceiver g;
    public C910600Zh9 h;
    public Disposable i;
    public int j;
    public C04IW k;
    public C1116204Ib l;

    /* renamed from: m, reason: collision with root package name */
    public C1121804Kf f1177m;
    public final C04J3 n = new IPlayerWidgetContainerFragment() { // from class: X.04J3
        @Override // com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment
        public final boolean parentIsPreview() {
            return false;
        }

        @Override // com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment
        public final Activity getActivity() {
            return this.LIZ.l.LJII.getActivity();
        }

        @Override // com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment
        public final Bundle getArguments() {
            return this.LIZ.l.LJII.getArguments();
        }

        @Override // com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment
        public final View getView() {
            return this.LIZ.l.LJII.getView();
        }

        @Override // com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment
        public final boolean isHide() {
            return this.LIZ.l.LJII.isHidden();
        }

        @Override // com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment
        public final boolean isResumed() {
            return this.LIZ.l.LJII.isResumed();
        }

        @Override // com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment
        public final boolean isUserVisible() {
            return this.LIZ.l.LJII.getUserVisibleHint();
        }
    };

    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomDataConst_live_room_player_context";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C1116504Ie();
    }

    public final IBlackScreenMonitor LJIILLIIL() {
        RoomSession roomSession = this.k.LIZLLL;
        if (roomSession != null) {
            return roomSession.LJLLLL;
        }
        return null;
    }

    public final boolean LJIJ() {
        if (this.k.LIZLLL == null) {
            return true;
        }
        if (!C07NN.LIZLLL(this.l.LJIIZILJ).LIZJ().LJIIL(this.l.LJIIZILJ) && !C07NN.LIZLLL(this.l.LJIIZILJ).Gg(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) {
            return true;
        }
        return false;
    }

    @Override // X.C04MU
    public final void checkBlackScreenBeforeLeave() {
        boolean z;
        ILivePlayerClient playerClient;
        NextLiveData<Boolean> nextLiveData;
        RoomSession roomSession = this.k.LIZLLL;
        if (roomSession != null && roomSession.LJLLJ != LiveRoomState.LIVE_FINISHED) {
            LiveZygoteEventHub liveZygoteEventHub = roomSession.LJ;
            if (liveZygoteEventHub != null && (nextLiveData = liveZygoteEventHub.LJ) != null && nextLiveData.getValue() == Boolean.TRUE) {
                z = true;
            } else {
                z = false;
            }
            boolean zIsInteracting = C04IU.LJFF(this.l).LIZJ.isInteracting();
            if (!z) {
                Room room = this.l.LJIJ;
                if ((room == null || room.getStatus() != 4) && !zIsInteracting && LJIILLIIL() != null) {
                    IBlackScreenMonitor iBlackScreenMonitorLJIILLIIL = LJIILLIIL();
                    RoomSession roomSession2 = this.k.LIZLLL;
                    if (roomSession2 != null && RoomBaseSessionExtKt.getPlayerClient(roomSession2) != null) {
                        playerClient = RoomBaseSessionExtKt.getPlayerClient(this.k.LIZLLL);
                    } else {
                        playerClient = ((C1116504Ie) this.a).LIZLLL;
                    }
                    iBlackScreenMonitorLJIILLIIL.tryCheckOnLeave(playerClient, ((C1116504Ie) this.a).LIZJ, this.e, this.f);
                }
            }
        }
    }

    public final void LJIIZILJ() {
        if (LIVE_WORMHOLE_CONFIG.INSTANCE.getValue().LIZ && LivePlatformPlayerManager.getCurrentClient() != null) {
            if (PLAYER_INNER_DRAW_CONFIG.INSTANCE.getValue().getFixPhoneCallUnmuteWhenLostFocus()) {
                if (LivePlatformPlayerManager.getCurrentClient().getHasAudioFocus()) {
                    LivePlatformPlayerManager.getCurrentClient().unmute("RoomPlayerBusiness.handleCallCancel1");
                }
            } else {
                LivePlatformPlayerManager.getCurrentClient().unmute("RoomPlayerBusiness.handleCallCancel2");
            }
        } else if (PLAYER_INNER_DRAW_CONFIG.INSTANCE.getValue().getFixPhoneCallUnmuteWhenLostFocus()) {
            if (((C1116504Ie) this.a).LIZLLL.getHasAudioFocus()) {
                ((C1116504Ie) this.a).LIZLLL.unmute("RoomPlayerBusiness.handleCallCancel3");
            }
        } else {
            ((C1116504Ie) this.a).LIZLLL.unmute("RoomPlayerBusiness.handleCallCancel4");
        }
        T t2 = this.a;
        if (((C1116504Ie) t2).LIZJ != null) {
            ((C1116504Ie) t2).LIZJ.wK(false);
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIL(C1116204Ib context) {
        this.b.LIZ("stopRoom");
        this.c.a = false;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static Long LJIILL(C1116204Ib c1116204Ib) {
        if (c1116204Ib != null) {
            c1116204Ib.LIZ(InterfaceC1122804Kp.class);
            if (((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Ct() != null) {
                return Long.valueOf(((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Ct().hashCode());
            }
        }
        return 0L;
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib context) {
        ILivePlayerWidget iLivePlayerWidget = ((C1116504Ie) this.a).LIZJ;
        if (iLivePlayerWidget != null) {
            iLivePlayerWidget.cancelNetworkToast();
        }
        C910600Zh9 c910600Zh9 = this.h;
        if (c910600Zh9 != null) {
            c910600Zh9.LIZIZ(false);
            this.h = null;
        }
        ((C04KZ) this.l.LIZ(C04KZ.class)).F40();
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib context) {
        RoomSession roomSession;
        if (((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ() && (roomSession = this.k.LIZLLL) != null) {
            roomSession.LJJJJ = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib c1116204Ib) {
        this.l = c1116204Ib;
        this.k = C04IU.LIZJ(c1116204Ib);
        this.f1177m = C04IU.LJ(c1116204Ib);
        this.b = new C1115304Hs(this.k, (C1116504Ie) this.a, c1116204Ib, this.h);
        this.c = new C04I7(c1116204Ib);
        c1116204Ib.LIZJ(C04JH.class, this.b);
        c1116204Ib.LIZJ(C04KZ.class, this.c);
        c1116204Ib.LIZJ(C04MU.class, this);
    }

    @Override // X.AbstractC1132304Og
    public final void LJFF(C1116204Ib c1116204Ib) {
        this.b.LIZ("observePlayerEventHub");
        IRoomEventHub eventHub = ((C1116504Ie) this.a).LIZLLL.getEventHub();
        Boolean bool = Boolean.TRUE;
        if (bool.equals(eventHub.getFirstFrame().getValue())) {
            ((C04MS) c1116204Ib.LJII).U3().we1();
            ((C1116504Ie) this.a).LJIILJJIL = Boolean.FALSE;
            String strValueOf = String.valueOf(c1116204Ib.LIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RoomPlayerBusiness:");
            sb.append(c1116204Ib.LJII.hashCode());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playerMute:");
            sb2.append(eventHub.getPlayerMute());
            LiveFeedMainMonitor.printFeedLog("room", "onFirstFrame", strValueOf, "", strRelease, StringBuilderCache.release(sb2));
        }
        eventHub.getFirstFrame().observe(c1116204Ib.LJII, new AObserverS383S0200000_2(this, c1116204Ib, 7));
        eventHub.getStallStart().observe(c1116204Ib.LJII, new AObjectS64S0200000_2(this, c1116204Ib, 12));
        eventHub.getStallEnd().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 51));
        eventHub.getSeiUpdate().observe(c1116204Ib.LJII, new AObjectS64S0200000_2(this, c1116204Ib, 13));
        if (C04M2.LIZ.getValue().booleanValue()) {
            eventHub.getSurfaceReady().observe(c1116204Ib.LJII, new AObserverS383S0200000_2(this, eventHub, 8));
        }
        if (bool.equals(eventHub.getPlayPrepared().getValue()) && this.c.a) {
            ((C1116504Ie) this.a).LIZLLL.mute("RoomPlayerBusiness.playerBindReady");
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIILIIL(C1116204Ib c1116204Ib) {
        boolean z;
        if (((C1116504Ie) this.a).LJIILJJIL.booleanValue()) {
            return;
        }
        if (c1116204Ib.LJIIZILJ != null) {
            ALogger.i("DeviceDegrade", "RoomPlayerBusiness onFirstFrame true");
            c1116204Ib.LJIIZILJ.lambda$put$1("room_first_frame_time", Long.valueOf(System.currentTimeMillis()));
            c1116204Ib.LJIIZILJ.lambda$put$1("interaction_on_first_frame", Boolean.TRUE);
        }
        InterfaceC282640Avj interfaceC282640AvjParentPage = ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage();
        if (interfaceC282640AvjParentPage.getRealAction().g7() != null) {
            interfaceC282640AvjParentPage.getRealAction().g7().LJIIIIZZ();
        }
        RoomContext roomContextLIZLLL = C04IU.LIZLLL(c1116204Ib);
        roomContextLIZLLL.Bn1().LIZLLL(Unit.INSTANCE);
        if (roomContextLIZLLL.Kl1() != null) {
            roomContextLIZLLL.Kl1().LIZLLL(Long.valueOf(SystemClock.elapsedRealtime()));
        }
        IRoomEventHub eventHub = ((C1116504Ie) this.a).LIZLLL.getEventHub();
        if ((eventHub.getPlayerMute().getValue() != null && eventHub.getPlayerMute().getValue().booleanValue()) || this.c.a) {
            z = true;
        } else {
            z = false;
        }
        if (this.b.f && ((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ() && z) {
            ((C1116504Ie) this.a).LIZLLL.mute("RoomPlayerBusiness.streamFirstDataReady");
            ALogger.e("MultiPlayerPrePullStream", "first frame mute");
        }
        this.b.f = false;
    }

    @Override // X.AbstractC1132304Og
    public final void LJII(C1116204Ib context, C04JD c04jd) {
        RoomContext roomContextXo1;
        if (c04jd.LIZIZ == RoomDataType.ALL_ROOM && C04IB.LJI(context.LIZLLL)) {
            C910600Zh9 c910600Zh9 = new C910600Zh9();
            this.h = c910600Zh9;
            c910600Zh9.LIZ(((C1116504Ie) this.a).LIZLLL);
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(context.LIZLLL);
            if (enterLiveExtra != null && ProfileManager.VERSION.equals(enterLiveExtra.getString("is_mini_window")) && (roomContextXo1 = RoomContext.xo1(context.LJIIZILJ)) != null) {
                roomContextXo1.j7 = SystemClock.elapsedRealtime();
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIJI(int i, String str) {
        if (C04IU.LJII(this.l) != null && C04IU.LJII(this.l).getRealAction().g7() != null) {
            C04IU.LJII(this.l).getRealAction().g7().LJII();
        }
        C1115304Hs c1115304Hs = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceUserClose");
        sb.append(i);
        sb.append(str);
        c1115304Hs.LIZJ(i, StringBuilderCache.release(sb));
        RevFeedViewHandleWidget revFeedViewHandleWidget = ((C1120204Jp) this.l.LIZIZ("RoomDataConst_live_room_rev_container_context")).LIZLLL;
        if (revFeedViewHandleWidget != null) {
            revFeedViewHandleWidget.LIZ("leave");
        }
    }

    public final void LJIJJ(C1116204Ib c1116204Ib, Runnable runnable) {
        String enterMethod;
        C04KB c04kb;
        C04MP c04mp = this.k.LJI;
        C04L4 c04l4 = C04L4.LIZ;
        if (c04l4.getValue().LIZ() && c04mp != null) {
            c04mp.LJIIIZ();
        }
        if (c04l4.getValue().LIZIZ()) {
            if (c04mp != null) {
                enterMethod = c04mp.getEnterMethod();
            } else {
                enterMethod = "";
            }
            if (c04l4.getValue().LJFF().contains(enterMethod)) {
                if (c1116204Ib == null) {
                    c04kb = null;
                } else {
                    c04kb = (C04KB) c1116204Ib.LIZIZ("RoomDataConst_live_end_room_page_context");
                }
                c04kb.LIZLLL = runnable;
                c1116204Ib.LJIIIZ.finish();
                if (c04mp != null) {
                    c04mp.LJIIIZ();
                    return;
                }
                return;
            }
            runnable.run();
            return;
        }
        runnable.run();
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        Bundle bundle;
        boolean zCanDisableByRoom;
        LiveZygoteEventHub liveZygoteEventHub = this.k.LIZLLL.LJ;
        liveZygoteEventHub.LJJ.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(c1116204Ib, 49));
        liveZygoteEventHub.LJJI.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(c1116204Ib, 50));
        long jLongValue = c1116204Ib.LIZJ.longValue();
        if (C1124804Lj.LIZ.getValue().booleanValue() && this.k.LIZLLL != null && ServiceManager.getService(IRoomModuleService.class) != null) {
            IBlackScreenMonitor iBlackScreenMonitorNewBlackScreenMonitor = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newBlackScreenMonitor(this.l.LJII, jLongValue);
            iBlackScreenMonitorNewBlackScreenMonitor.bindPlayer(RoomBaseSessionExtKt.getPlayerClient(this.k.LIZLLL));
            this.k.LIZLLL.LJLLLL = iBlackScreenMonitorNewBlackScreenMonitor;
        }
        if (LJIILLIIL() != null) {
            LJIILLIIL().startObserve();
        }
        ILivePlayerClient iLivePlayerClient = ((C1116504Ie) this.a).LIZLLL;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.markStart();
        }
        C1122604Kn c1122604Kn = new C1122604Kn();
        c1122604Kn.LIZ = c1116204Ib.LJIIJ;
        InterfaceC282640Avj interfaceC282640AvjParentPage = ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage();
        if (interfaceC282640AvjParentPage != null) {
            c1122604Kn.LIZIZ = interfaceC282640AvjParentPage.getRealAction().bM();
        }
        RoomSession roomSession = this.k.LIZLLL;
        LivePlatformPlayerManager.curRoomPlayer(roomSession.LJIIL, roomSession.LJJLIIIIJ).LJJLIL(c1122604Kn);
        InterfaceC282640Avj interfaceC282640AvjParentPage2 = ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage();
        boolean z = false;
        if ((interfaceC282640AvjParentPage2 != null && interfaceC282640AvjParentPage2.getRealAction().isNestedOutside()) || C04IB.LJFF(c1116204Ib.LIZLLL) || (bundle = c1116204Ib.LIZLLL) == null || !bundle.getBoolean("live.intent.extra.extra_room_disable_texture_render", false)) {
            zCanDisableByRoom = false;
        } else {
            zCanDisableByRoom = PlayerTextureRenderConfigHelper.canDisableByRoom(bundle.containsKey("live.intent.extra.VS_LOG_EXTRA"), LiveMode.valueOf(bundle.getInt("live.intent.extra.STREAM_TYPE", 0)));
        }
        c1116204Ib.LIZLLL.putBoolean("live.intent.extra.extra_room_disable_texture_render", zCanDisableByRoom);
        ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).tryInstallPullStreamPlugin();
        ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).tryInstallBMFPlugin();
        C04IW c04iw = this.k;
        RoomSession roomSession2 = c04iw.LIZLLL;
        if (roomSession2 != null) {
            if (roomSession2.LLFFF && C902290ZLc.LIZIZ(((C1116504Ie) this.a).LIZLLL) && (((C902290ZLc.LIZ(c04iw.LIZLLL.LIZIZ.containsKey("live.intent.extra.VS_LOG_EXTRA"), c04iw.LIZLLL.LJIILLIIL) && C902290ZLc.LJII(c04iw.LIZLLL.LIZIZ.getString("enter_method", ""), c04iw.LIZLLL.LIZIZ.getString("enter_from_merge", ""))) || c04iw.LIZLLL.LIZIZ.getBoolean("smooth_enter_double_render_request")) && C04O6.LJFF())) {
                z = true;
            }
            roomSession2.LJJL = z;
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIIZZ(C1116204Ib context, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) {
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE && context.LJII.getView() != null) {
            TimonTransmit.android_view_View_post(context.LJII.getView(), new Runnable() { // from class: X.04Jy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LJIILLIIL() != null) {
                        this.a.LJIILLIIL().reset();
                    }
                }
            });
            if (LJIILLIIL() != null) {
                LJIILLIIL().updateVisibility(true);
            }
        }
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_IN_VISIBLE && LJIILLIIL() != null) {
            LJIILLIIL().updateVisibility(false);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x0538  */
    @Override // X.AbstractC1132304Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final X.C1116204Ib r23, com.bytedance.android.livesdk.room.state.ContainerLifecycle r24, X.C1128804Mx r25) {
        /*
            Method dump skipped, instructions count: 1360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1115204Hr.LIZLLL(X.04Ib, com.bytedance.android.livesdk.room.state.ContainerLifecycle, X.04Mx):void");
    }
}
