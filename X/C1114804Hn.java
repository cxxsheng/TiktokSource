package X;

import Y.AConsumerS90S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS485S0100000_2;
import Y.AObserverS236S0100000_2;
import Y.AObserverS383S0200000_2;
import Y.ARunnableS144S0200000_2;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.screenrotation.api.IMiddlewareScreenRotateService;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.apm.ILiveMkMetricHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.event.DisableRotateSensorEvent;
import com.bytedance.android.livesdk.chatroom.interact.utils.InteractionShowStateMachine;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.config.INTERCEPT_DISPOSED_ROOMS;
import com.bytedance.android.livesdk.config.LiveEnterPerformanceOpt;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.event.ConfigurationChangedEvent;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapeScene;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1114804Hn extends AbstractC1132304Og<C1121804Kf> {
    public static int A = -1;
    public static final boolean B = C04LZ.LIZ.getValue().booleanValue();
    public C1116204Ib b;
    public C04IW c;
    public boolean d;
    public C04MM f;
    public AObjectS142S0100000_2 g;
    public C1116504Ie h;
    public C04KB i;
    public C1120504Js j;
    public Disposable k;
    public Disposable l;
    public final int r;
    public final C1115804Hx s;

    /* renamed from: t, reason: collision with root package name */
    public final C04LE f1175t;
    public C1902807Qp u;
    public InterfaceC1903307Qu v;
    public int w;
    public boolean x;
    public final boolean y;
    public final boolean z;
    public final C276630Am2 e = new C276630Am2();

    /* renamed from: m, reason: collision with root package name */
    public Observer f1174m = null;
    public Observer n = null;
    public String o = null;
    public final InteractionShowStateMachine p = new InteractionShowStateMachine(new InterfaceC2398311Inq() { // from class: X.04I1
        @Override // X.InterfaceC2398311Inq
        public final void hide() {
            ALogger.i("【widget】", "RoomInteracrionNode hide");
            this.LIZ.LJIJJLI();
        }

        @Override // X.InterfaceC2398311Inq
        public final void LIZ(Room room) {
            ALogger.i("【widget】", "RoomInteracrionNode directShowComplete");
            if (PerformanceTestSettings.TEST_DISABLE_INTERACTION.getValue().booleanValue()) {
                ALogger.i("【widget】", "RoomInteracrionNode directShowComplete return");
                return;
            }
            ToolbarLoadTimeStatsVM.Companion.LIZIZ(C04IU.LIZLLL(this.LIZ.b)).recordStatus("DirectShow");
            this.LIZ.LJJIFFI(room);
            if (C284470Ayg.LIZIZ()) {
                this.LIZ.LJJ("complete_show");
            }
        }

        @Override // X.InterfaceC2398311Inq
        public final void LIZIZ(Room room) {
            EnterRoomExtra enterRoomExtra;
            long id;
            ALogger.i("【widget】", "RoomInteracrionNode continueShow");
            if (PerformanceTestSettings.TEST_DISABLE_INTERACTION.getValue().booleanValue()) {
                ALogger.i("【widget】", "RoomInteracrionNode continueShow return");
                return;
            }
            ToolbarLoadTimeStatsVM.Companion.LIZIZ(C04IU.LIZLLL(this.LIZ.b)).recordStatus("ContinueShow");
            C1114804Hn c1114804Hn = this.LIZ;
            c1114804Hn.getClass();
            if (ServiceManager.getService(IRoomModuleService.class) != null) {
                ILiveMkMetricHelper liveMkMetricHelper = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveMkMetricHelper();
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                liveMkMetricHelper.onContinueShowStart(id, c1114804Hn.b.LIZLLL);
            }
            room.setRequestId(c1114804Hn.c.LIZLLL.LJFF.getRequestId());
            room.setLog_pb(c1114804Hn.c.LIZLLL.LJFF.getLogPb());
            room.setUserFrom(c1114804Hn.c.LIZLLL.LJFF.getUserFrom());
            if (((C1121804Kf) c1114804Hn.a).LIZJ != null) {
                if (!((InterfaceC1119404Jh) c1114804Hn.b.LIZ(InterfaceC1119404Jh.class)).b90().booleanValue() && INTERCEPT_DISPOSED_ROOMS.INSTANCE.getValue().booleanValue()) {
                    C284470Ayg.LJI("Current RoomContext is cleared, return continue room enter");
                } else {
                    c1114804Hn.LJJI(room);
                    IEnterRoomController iEnterRoomController = c1114804Hn.c.LIZLLL.LJIIZILJ;
                    if (iEnterRoomController != null && (iEnterRoomController.getResult() instanceof C919820Zw1)) {
                        enterRoomExtra = ((C919820Zw1) c1114804Hn.c.LIZLLL.LJIIZILJ.getResult()).LIZIZ;
                    } else {
                        enterRoomExtra = null;
                    }
                    ((C1121804Kf) c1114804Hn.a).LIZJ.setLiveMode(c1114804Hn.c.LIZLLL.LJIILLIIL);
                    c1114804Hn.LJJIII();
                    C284470Ayg.LJI("postOnViewModulePreparedAction on continueShowInteractionFragment");
                    c1114804Hn.h.LIZJ.setInteractionFragment(((C1121804Kf) c1114804Hn.a).LIZJ);
                    C04QX c04qx = ((C1121804Kf) c1114804Hn.a).LIZJ;
                    if (c04qx instanceof C04QX) {
                        c04qx.continueRoomEnter(room, enterRoomExtra, new ARunnableS144S0200000_2(c1114804Hn, room, 8));
                    }
                    C278020AoH.LJIILL().LJIIZILJ(room);
                }
            }
            this.LIZ.LJJ("continue_show");
        }

        @Override // X.InterfaceC2398311Inq
        public final void LIZJ(Room room) {
            long id;
            ALogger.i("【widget】", "RoomInteracrionNode showPartly");
            if (PerformanceTestSettings.TEST_DISABLE_INTERACTION.getValue().booleanValue()) {
                ALogger.i("【widget】", "RoomInteracrionNode showPartly return");
                return;
            }
            ToolbarLoadTimeStatsVM.Companion.LIZIZ(C04IU.LIZLLL(this.LIZ.b)).recordStatus("PartShow");
            ((C04MS) this.LIZ.b.LJII).U3().Np();
            C1114804Hn c1114804Hn = this.LIZ;
            c1114804Hn.getClass();
            if (ServiceManager.getService(IRoomModuleService.class) != null) {
                ILiveMkMetricHelper liveMkMetricHelper = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveMkMetricHelper();
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                liveMkMetricHelper.onPartShowStart(id, c1114804Hn.b.LIZLLL);
            }
            ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
            if (iLiveUxTracer != null) {
                iLiveUxTracer.recordSingleTimeStamp("play_part_show_interaction");
            }
            RoomContext roomContextLIZLLL = C04IU.LIZLLL(c1114804Hn.b);
            ToolbarLoadTimeStatsVM.Companion.LIZIZ(roomContextLIZLLL);
            ToolbarLoadTimeStatsVM.Companion.LIZIZ(roomContextLIZLLL).Oz0("start_part_show");
            Bundle bundle = c1114804Hn.b.LIZLLL;
            if (bundle == null) {
                bundle = new Bundle();
            }
            RoomSession roomSession = c1114804Hn.c.LIZLLL;
            RoomEnterInfo roomEnterInfo = new RoomEnterInfo(bundle);
            roomSession.getClass();
            roomSession.LJFF = roomEnterInfo;
            room.setRequestId(c1114804Hn.c.LIZLLL.LJFF.getRequestId());
            room.setLog_pb(c1114804Hn.c.LIZLLL.LJFF.getLogPb());
            room.setUserFrom(c1114804Hn.c.LIZLLL.LJFF.getUserFrom());
            String str = c1114804Hn.c.LIZLLL.LJFF.LJIIIIZZ;
            if (UserIdCompat.CC.isValidUid(str) && !UserIdCompat.CC.compareEqual(room.getOwnerUserIdString(), str)) {
                c1114804Hn.c.LIZLLL.LJJLIIIIJ = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check mic room on part show : isPseudoLiving is ");
            sb.append(c1114804Hn.c.LIZLLL.LJJLIIIIJ);
            C284470Ayg.LJI(StringBuilderCache.release(sb));
            c1114804Hn.b.LJIIZILJ.lambda$put$1("cmd_interact_is_part_show", Boolean.TRUE);
            c1114804Hn.LJIILL(room, c1114804Hn.b);
            this.LIZ.LJJ("part_show");
        }
    });
    public final AObjectS485S0100000_2 q = new AObjectS485S0100000_2(this, 35);

    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomDataConst_live_room_interaction_context";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.C1139804Rd r29) {
        /*
            Method dump skipped, instructions count: 2082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114804Hn.onEvent(X.04Rd):void");
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C1121804Kf();
    }

    public final RoomContext LJIIZILJ() {
        return C04IU.LIZLLL(this.b);
    }

    public final InterfaceC282640Avj LJIL() {
        return C04IU.LJII(this.b);
    }

    public final int LJIJ() {
        return this.b.LJII.hashCode();
    }

    public final void LJIJJ() {
        this.p.LIZ(new C1122404Kl());
        ILiveAudienceEndFragment iLiveAudienceEndFragment = this.i.LIZJ;
        if (iLiveAudienceEndFragment != null) {
            iLiveAudienceEndFragment.onHideInteractionFragment();
        }
    }

    public final HashMap<String, String> LJIILLIIL() {
        HashMap<String, String> map = new HashMap<>();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter != null) {
            RoomSession roomSession = this.c.LIZLLL;
            if (roomSession != null && roomSession.LJLLLLLL != null) {
                filter.filter(map, this.c.LIZLLL.LJLLLLLL);
            } else {
                filter.filter(map);
            }
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter2 != null) {
            filter2.filter(map);
        }
        return map;
    }

    public final IScreenRotateMonitor LJIJI() {
        IScreenRotateService iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
        if (iScreenRotateService != null && ((C04MS) this.b.LJII).U3().Y7()) {
            IScreenRotateMonitor iScreenRotateMonitorRotateMonitor = iScreenRotateService.rotateMonitor(this.b.LJIIZILJ);
            if (iScreenRotateMonitorRotateMonitor != null) {
                iScreenRotateMonitorRotateMonitor.bindInteractionCallback(this.q);
            }
            return iScreenRotateMonitorRotateMonitor;
        }
        return null;
    }

    public final void LJJIII() {
        ILivePlayerClient iLivePlayerClient = this.h.LIZLLL;
        if (iLivePlayerClient != null && iLivePlayerClient.isPlaying()) {
            this.c.LIZLLL.LJIIJ = this.h.LIZLLL.isVideoHorizontal();
        }
        DataCenter dataCenter = this.b.LJIIZILJ;
        RoomSession roomSession = this.c.LIZLLL;
        dataCenter.lambda$put$1("cmd_video_orientation_changed", new C079R(roomSession.LJIIJ, roomSession.LJJJJIZL));
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.04Hx] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.04LE] */
    public C1114804Hn() {
        Integer value = C1131404Nx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.r = value.intValue();
        this.s = new C04ML() { // from class: X.04Hx
            @Override // X.C04ML
            public final void onScreenOrientationChanged(int i) {
                boolean z;
                boolean zLLFZ;
                boolean zLJIJJ;
                boolean z2;
                boolean z3;
                boolean z4;
                C04ZS c04zs;
                MutableLiveData<Boolean> mutableLiveData;
                LiveVerticalViewPager viewPager;
                Room room;
                C1114804Hn c1114804Hn = this.LIZ;
                if (((C04MS) c1114804Hn.b.LJII).U3().Y7() && OrientationUtils.LJIIIZ(c1114804Hn.b.LJIIIZ)) {
                    C1116204Ib c1116204Ib = c1114804Hn.b;
                    if (!c1116204Ib.LJIJJLI && !((InterfaceC1120004Jn) c1116204Ib.LIZ(InterfaceC1120004Jn.class)).oK0()) {
                        if (VrUtils.LJJI() && (room = c1114804Hn.b.LJIJ) != null && room.isVrRoom()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ((C04IU.LIZLLL(c1114804Hn.b).LLJJIJIIJIL() && !z) || C04IU.LIZLLL(c1114804Hn.b).En1().getValue().booleanValue() || C1713006gX.LIZLLL().LJ().isRecording()) {
                            return;
                        }
                        C07F3.LIZLLL().getClass();
                        if (C07F3.LJ() || C04N4.LIZ > 0) {
                            return;
                        }
                        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
                        if ((iHostGameCP != null && iHostGameCP.LLLFF()) || ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).hasLiveAdDialogShowing()) {
                            return;
                        }
                        if (C04ME.LIZ.getValue().booleanValue() && ServiceManager.getService(IRechargeServiceExternal.class) != null && ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).isRechargeDialogShowing()) {
                            return;
                        }
                        DataCenter dataCenter = c1114804Hn.b.LJIIZILJ;
                        if (dataCenter != null && ((Boolean) dataCenter.get("data_guide_page_showing", (String) Boolean.FALSE)).booleanValue()) {
                            return;
                        }
                        DataCenter dataCenter2 = c1114804Hn.b.LJIIZILJ;
                        if (dataCenter2 != null && ((Boolean) dataCenter2.get("data_share_dialog_showing", (String) Boolean.FALSE)).booleanValue()) {
                            return;
                        }
                        DataCenter dataCenter3 = c1114804Hn.b.LJIIZILJ;
                        if (dataCenter3 != null && ((Boolean) dataCenter3.get("data_dou_plus_dialog_showing", (String) Boolean.FALSE)).booleanValue()) {
                            return;
                        }
                        DataCenter dataCenter4 = c1114804Hn.b.LJIIZILJ;
                        if (dataCenter4 != null && ((Boolean) dataCenter4.get("data_ren_qi_bao_dialog_showing", (String) Boolean.FALSE)).booleanValue()) {
                            return;
                        }
                        RoomSession roomSession = c1114804Hn.c.LIZLLL;
                        if (roomSession != null && roomSession.LJLIIIL) {
                            ALogger.i("RoomInteractionNode", "screen rotate but is rotating...");
                            return;
                        }
                        if (((InterfaceC1122804Kp) c1114804Hn.b.LIZ(InterfaceC1122804Kp.class)).Ct() != null && C1114804Hn.B && (viewPager = ((InterfaceC1122804Kp) c1114804Hn.b.LIZ(InterfaceC1122804Kp.class)).Ct().getViewPager()) != null && viewPager.getHeight() > 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewPager) % viewPager.getHeight() != 0) {
                            return;
                        }
                        int iIntValue = ((Integer) c1114804Hn.b.LJIIZILJ.get("data_link_state", (String) 0)).intValue();
                        boolean zLIZ = C270180Abd.LIZ(iIntValue, 4);
                        boolean zLIZ2 = C270180Abd.LIZ(iIntValue, 64);
                        if (!zLIZ && !zLIZ2) {
                            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                            if (iVSPlayerService != null && iVSPlayerService.provideVSPlayerViewControlService(c1114804Hn.b.LJIIZILJ) != null && iVSPlayerService.provideVSPlayerViewControlService(c1114804Hn.b.LJIIZILJ).getLockStatus()) {
                                return;
                            }
                            if (C07NN.LIZLLL(c1114804Hn.b.LJIIZILJ).ch() && !C07NN.LIZLLL(c1114804Hn.b.LJIIZILJ).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                                return;
                            }
                            if (c1114804Hn.b.LIZLLL.getBoolean("live.intent.extra.is_multi_tab_container", false) && (c04zs = c1114804Hn.c.LJIILIIL) != null && (mutableLiveData = c04zs.a) != null && mutableLiveData.getValue() != null && c1114804Hn.c.LJIILIIL.a.getValue().booleanValue()) {
                                return;
                            }
                            C04QX c04qx = ((C1121804Kf) c1114804Hn.a).LIZJ;
                            if (c04qx != null && !c04qx.isAdded()) {
                                return;
                            }
                            InteractionShowStateMachine interactionShowStateMachine = c1114804Hn.p;
                            if (interactionShowStateMachine != null && !Intrinsics.areEqual(interactionShowStateMachine.LIZIZ.LIZIZ(), C2398361Inv.LIZ)) {
                                return;
                            }
                            boolean zLJIIIIZZ = OrientationUtils.LJIIIIZZ(c1114804Hn.b.LJIIIZ);
                            if (C04IU.LIZLLL(c1114804Hn.b) != null) {
                                zLLFZ = C04IU.LIZLLL(c1114804Hn.b).LLFZ();
                            } else {
                                zLLFZ = false;
                            }
                            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                            if (currentClient != null) {
                                zLJIJJ = currentClient.extraRenderController().LJIJJ();
                            } else {
                                zLJIJJ = false;
                            }
                            if (RoomContext.xo1(c1114804Hn.b.LJIIZILJ) != null && RoomContext.xo1(c1114804Hn.b.LJIIZILJ).S && VSMediaUIConfigHelper.LIZJ(c1114804Hn.b.LJIIZILJ)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!zLJIJJ && !z2) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (FoldScreenUtils.LJ() && C1125704Ls.LIZ.getValue().booleanValue()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            DataCenter dataCenter5 = c1114804Hn.b.LJIIZILJ;
                            if (dataCenter5 != null) {
                                dataCenter5.lambda$put$1("data_live_screen_orientation_change", Integer.valueOf(i));
                            }
                            IScreenRotateMonitor iScreenRotateMonitorLJIJI = c1114804Hn.LJIJI();
                            if (i != 0) {
                                if (i != 1) {
                                    if (i != 8) {
                                        return;
                                    }
                                } else {
                                    if (OrientationUtils.screenRotateType() != 1 || !zLJIIIIZZ || z3) {
                                        return;
                                    }
                                    if (iScreenRotateMonitorLJIJI != null) {
                                        iScreenRotateMonitorLJIJI.markSensorToRotate(0);
                                    }
                                    if (z) {
                                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1114804Hn.b.LJIIZILJ, 0L, 2);
                                        if (roomContextLIZLLL != null && roomContextLIZLLL.z9 == null) {
                                            roomContextLIZLLL.z9 = new ArrayList();
                                        }
                                    }
                                    C1139804Rd c1139804Rd = new C1139804Rd(1);
                                    c1139804Rd.LJ = 3;
                                    RxBus.LIZJ().LIZ(c1139804Rd);
                                    return;
                                }
                            }
                            if (OrientationUtils.screenRotateType() != 2) {
                                if (!zLJIIIIZZ) {
                                    if (OrientationUtils.screenRotateType() != 1 || z3 || z4) {
                                        return;
                                    }
                                    C281180AtN.LJ(new Pair(Long.valueOf(c1114804Hn.b.LJIJ.getId()), LandscapeScene.ROTATE));
                                    if (iScreenRotateMonitorLJIJI != null) {
                                        iScreenRotateMonitorLJIJI.markSensorToRotate(1);
                                    }
                                    if (z) {
                                        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, c1114804Hn.b.LJIIZILJ, 0L, 2);
                                        if (roomContextLIZLLL2 != null && roomContextLIZLLL2.z9 == null) {
                                            roomContextLIZLLL2.z9 = new ArrayList();
                                        }
                                    }
                                    C1139804Rd c1139804Rd2 = new C1139804Rd(2);
                                    c1139804Rd2.LJ = 3;
                                    RxBus.LIZJ().LIZ(c1139804Rd2);
                                    return;
                                }
                            } else if (!zLJIIIIZZ) {
                                return;
                            }
                            Activity activity = c1114804Hn.b.LJIIIZ;
                            if (activity != null && activity.getResources().getConfiguration().orientation == i) {
                                return;
                            }
                            C281180AtN.LJ(new Pair(Long.valueOf(c1114804Hn.b.LJIJ.getId()), LandscapeScene.ROTATE));
                            if (iScreenRotateMonitorLJIJI != null) {
                                iScreenRotateMonitorLJIJI.markSensorToRotate(2);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(c1114804Hn.b.LJIIIZ, i);
                            String strLIZIZ = C1359805Dt.LIZIZ(i);
                            C2359291HGy.LJII = strLIZIZ;
                            MiddlewareLiveLogger.LJ = strLIZIZ;
                            String strRelease = "";
                            if (c1114804Hn.b.LJIJ != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(c1114804Hn.b.LJIJ.getRoomId());
                                sb.append("");
                                strRelease = StringBuilderCache.release(sb);
                            }
                            C1359805Dt.LIZJ(i, 2, strRelease, "landscape_to_landscape", C1359805Dt.LIZ(c1114804Hn.b.LJIJ, zLLFZ), "", VrUtils.LJIIJJI(c1114804Hn.b.LJIIZILJ));
                            return;
                        }
                        ALogger.i("auto_rotate", "in pk or multiAnchor");
                    }
                }
            }
        };
        this.f1175t = new InterfaceC1126904Me() { // from class: X.04LE
        };
        this.w = -1;
        this.x = false;
        this.y = C04MD.LIZ.getValue().booleanValue();
        this.z = C04MC.LIZ.getValue().booleanValue();
    }

    public final void LJIJJLI() {
        if (((C1121804Kf) this.a).LIZJ == null) {
            return;
        }
        C921280ZyN.LIZ(1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        GlobalHandler.cmcUnloadTasksAndReleaseDispatch(CMCIdentifyGen.genRoomIdentify(this.b.LJIIZILJ));
        ((C1121804Kf) this.a).LIZJ.hideFloatFragment();
        ((C1121804Kf) this.a).LIZJ.hideInteractionView();
        if (!((C04YA) this.b.LJII).isDestroyed()) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.b.LJII.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(((C1121804Kf) this.a).LIZJ.self());
            try {
                C284470Ayg.LJI("hideInteractionFragmentInternal remove InteractionFragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.boo2.r.roo17", "hiint8frint1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("hideInteractionFragmentInternal", "", e);
                LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                StackTraceElement[] stackTrace = e.getStackTrace();
                liveTraceLoggerInst.getClass();
                AbstractC212611182c.LJIILJJIL(stackTrace, 6);
            }
        }
        this.d = true;
        ((C1121804Kf) this.a).LIZJ = null;
        this.h.LIZJ.setInteractionFragment(null);
        if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
            if (this.c.LIZLLL.LJII() == 1) {
                int i = A;
                if (i <= this.r && i != -1) {
                    A = i + 1;
                    return;
                }
                A = 0;
            }
            C281190AtO.al1((int) (System.currentTimeMillis() - jCurrentTimeMillis), "hide_interaction");
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib context) {
        this.e.LIZJ();
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJFF(C1116204Ib c1116204Ib) {
        IRoomEventHub eventHub = this.h.LIZLLL.getEventHub();
        if (Boolean.TRUE.equals(eventHub.getPlaying().getValue())) {
            this.e.LIZLLL();
        }
        eventHub.getPlaying().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 48));
        eventHub.getSeiUpdate().observe(c1116204Ib.LJII, new AObjectS142S0100000_2(this, 116));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib c1116204Ib) {
        this.b = c1116204Ib;
        this.h = C04IU.LJFF(c1116204Ib);
        this.i = (C04KB) c1116204Ib.LIZIZ("RoomDataConst_live_end_room_page_context");
        this.j = C04IU.LIZIZ(this.b);
        this.c = C04IU.LIZJ(this.b);
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib context) {
        if (!this.c.LJIIIZ) {
            if (C06FR.LIZIZ()) {
                this.b.LJJI.add(((IMiddlewareScreenRotateService) ServiceManager.getService(IScreenRotateService.class)).rotation().LIZ().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2(this, 114)));
            }
            ((InterfaceC1116404Id) context.LIZ(InterfaceC1116404Id.class)).registerRxBus(C1139804Rd.class, new AConsumerS90S0100000_2(this, 112));
            ((InterfaceC1116404Id) context.LIZ(InterfaceC1116404Id.class)).registerRxBus(DisableRotateSensorEvent.class, new AConsumerS90S0100000_2(this, 113));
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJ(String str) {
        Bundle bundle;
        if (!LiveEnterPerformanceOpt.enableLoggerOpt() && (bundle = this.b.LIZLLL) != null && bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME") > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b.LIZLLL.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(jCurrentTimeMillis));
            map.put("room_type", LivePerformanceManager.convertRoomType(LiveMode.valueOf(this.b.LIZLLL.getInt("live.intent.extra.STREAM_TYPE", 0))));
            map.put("is_anchor", "0");
            map.put("stage", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_interaction_load_stage", map, Room.class, C274780Aj3.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_interaction_load_stage: ");
            sb.append(str);
            sb.append(" duration: ");
            sb.append(jCurrentTimeMillis);
            C284470Ayg.LJI(StringBuilderCache.release(sb));
        }
    }

    public final void LJJIFFI(Room room) {
        long id;
        if (ServiceManager.getService(IRoomModuleService.class) != null) {
            ILiveMkMetricHelper liveMkMetricHelper = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveMkMetricHelper();
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            liveMkMetricHelper.onDirectShowStart(id, this.b.LIZLLL);
        }
        room.setRequestId(this.c.LIZLLL.LJFF.getRequestId());
        room.setLog_pb(this.c.LIZLLL.LJFF.getLogPb());
        room.setUserFrom(this.c.LIZLLL.LJFF.getUserFrom());
        if (((C1121804Kf) this.a).LIZJ != null) {
            return;
        }
        this.b.LJIIZILJ.lambda$put$1("cmd_interact_is_part_show", Boolean.FALSE);
        LJIILL(room, this.b);
        C284470Ayg.LJI("postOnViewModulePreparedAction on showInteractionFragmentInternal");
        C04QX c04qx = ((C1121804Kf) this.a).LIZJ;
        if (c04qx != null) {
            c04qx.postOnViewModulePrepared(new ARunnableS144S0200000_2(this, room, 9));
        }
        this.h.LIZJ.setInteractionFragment(((C1121804Kf) this.a).LIZJ);
        C278020AoH.LJIILL().LJIIZILJ(room);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0247  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.bytedance.android.livesdkapi.depend.model.live.Room r14) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114804Hn.LJJI(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        LiveZygoteEventHub liveZygoteEventHub = C04IU.LIZJ(c1116204Ib).LIZLLL.LJ;
        liveZygoteEventHub.getEnterRoomInfo().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 44));
        if (C284470Ayg.LIZIZ()) {
            liveZygoteEventHub.LJII.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 45));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeHideInteractionEventHub isFromLongerVideoHorizontal = ");
        sb.append(c1116204Ib.LJIJJLI);
        ALogger.i("RoomInteractionNode", StringBuilderCache.release(sb));
        LiveZygoteEventHub liveZygoteEventHub2 = this.c.LIZLLL.LJ;
        if (!c1116204Ib.LJIJJLI && !C04LU.LIZ.getValue().booleanValue()) {
            liveZygoteEventHub2.LJIIIZ.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 41));
        } else {
            if (this.g == null) {
                this.g = new AObjectS142S0100000_2(this, 117);
            }
            liveZygoteEventHub2.LJIIIZ.removeObserver(this.g);
            ALogger.i("RoomInteractionNode", "observeHideInteractionEventHub");
            liveZygoteEventHub2.LJIIIZ.observeForever(this.g);
        }
        liveZygoteEventHub.LJIIIIZZ.observe(c1116204Ib.LJII, new AObserverS383S0200000_2(this, c1116204Ib, 6));
        liveZygoteEventHub.getEnterRoomInfo().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 46));
        if (C284470Ayg.LIZIZ()) {
            liveZygoteEventHub.LJII.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 47));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x030e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.bytedance.android.livesdkapi.depend.model.live.Room r22, X.C1116204Ib r23) {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114804Hn.LJIILL(com.bytedance.android.livesdkapi.depend.model.live.Room, X.04Ib):void");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIIZZ(C1116204Ib context, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) {
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_HORIZONTAL_PLAY_EVENT) {
            onEvent(((C04JM) c1128804Mx).LIZ);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        C1121004Jx c1121004Jx;
        C04L5 c04l5ConfigHandler;
        Room room;
        int i;
        C04QX c04qx;
        PadOrientation padOrientation;
        if (containerLifecycle == ContainerLifecycle.ON_CONFIGURATION_CHANGED) {
            C04JB c04jb = (C04JB) c1128804Mx;
            IScreenRotateMonitor iScreenRotateMonitorLJIJI = LJIJI();
            if (iScreenRotateMonitorLJIJI != null && ((C04MS) context.LJII).U3().Y7()) {
                iScreenRotateMonitorLJIJI.onConfigurationChanged(c04jb.LIZ);
            }
            if (!c04jb.LIZIZ.booleanValue()) {
                long jLongValue = context.LIZJ.longValue();
                RxBus.LIZJ().LIZ(new C1134904Pg(jLongValue, c04jb.LIZ.orientation));
                if (PadConfigUtils.LIZJ()) {
                    this.c.LJIIIIZZ.LIZIZ(1);
                    context.LJIIZILJ.lambda$put$1("cmd_orientation_portrait", 1);
                    if (PadConfigUtils.LIZJ() && (c04qx = ((C1121804Kf) this.a).LIZJ) != null) {
                        if (OrientationUtils.LJIIL()) {
                            padOrientation = PadOrientation.LANDSCAPE;
                        } else {
                            padOrientation = PadOrientation.PORTRAIT;
                        }
                        c04qx.adjustMatchRoomForPad(padOrientation);
                        if (context.LJIJ.isMergeVSRoom() || VSMediaUIConfigHelper.LIZJ(context.LJIIZILJ)) {
                            if (C04IU.LIZLLL(context).nl1().getValue() != null && (C04IU.LIZLLL(context).nl1().getValue() instanceof InterfaceC1618680s7D)) {
                                InterfaceC1618680s7D value = C04IU.LIZLLL(context).nl1().getValue();
                                value.H1(34);
                                value.H1(37);
                                value.H1(38);
                            }
                            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                            if (iVSPlayerService != null && iVSPlayerService.provideVSPlayerViewControlService(context.LJIIZILJ) != null) {
                                iVSPlayerService.provideVSPlayerViewControlService(context.LJIIZILJ).setVisibilityStatus(true);
                            }
                        }
                    }
                    RxBus.LIZJ().LIZ(new ConfigurationChangedEvent(c04jb.LIZ.orientation));
                    if (OrientationUtils.LJIIL()) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    context.LJIIZILJ.lambda$put$1("cmd_screen_orientation_change", Integer.valueOf(i));
                } else {
                    this.c.LJIIIIZZ.LIZIZ(c04jb.LIZ.orientation);
                }
                C281230AtS.Zk1(c04jb.LIZ.orientation, jLongValue);
                C279780Ar7.LJFF(c04jb.LIZ.orientation, context.LJIIZILJ);
                if (LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && (room = context.LJIJ) != null && room.isMergeVSRoom() && FoldScreenUtils.LJFF() && ((Integer) context.LJIIZILJ.get("data_device_fold_state", (String) (-1))).intValue() != -1 && ((Integer) context.LJIIZILJ.get("data_device_fold_state", (String) (-1))).intValue() != FoldScreenUtils.LIZJ(c04jb.LIZ)) {
                    LJIJJLI();
                    LJJIFFI(context.LJIJ);
                }
                context.LJIIZILJ.lambda$put$1("data_device_fold_state", Integer.valueOf(FoldScreenUtils.LIZ()));
                if (ServiceManager.getService(IFeatureService.class) != null) {
                    InterfaceC912590ZkM featureManager = ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager();
                    Integer numValueOf = Integer.valueOf(FoldScreenUtils.LIZ());
                    FeatureType featureType = FeatureType.MONITOR;
                    featureManager.LJIILL("fold_type", numValueOf, featureType);
                    ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager().LJIILL("watch_live_orientation", Boolean.valueOf(OrientationUtils.isUIPhysicalLandscape()), featureType);
                }
                IScreenRotateService iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
                if (iScreenRotateService != null && (c04l5ConfigHandler = iScreenRotateService.configHandler()) != null) {
                    c04l5ConfigHandler.LIZ(context.LJIIZILJ, c04jb.LIZ);
                }
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            C276630Am2 c276630Am2 = this.e;
            if (c276630Am2 != null) {
                c276630Am2.LIZJ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeHideInteractionEventHub isFromLongerVideoHorizontal = ");
            sb.append(context.LJIJJLI);
            ALogger.i("RoomInteractionNode", StringBuilderCache.release(sb));
            if ((context.LJIJJLI || C04LU.LIZ.getValue().booleanValue()) && this.c.LIZLLL != null && this.g != null) {
                ALogger.i("RoomInteractionNode", "removeHideInteractionEventHub");
                this.c.LIZLLL.LJ.LJIIIZ.removeObserver(this.g);
            }
            if (ServiceManager.getService(IVisibilityControlBrickService.class) != null) {
                ((IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)).releaseService(context.LJIIZILJ);
            }
            C04MM c04mm = this.f;
            if (c04mm != null) {
                if (c04mm.LIZJ && (c1121004Jx = c04mm.LIZIZ) != null) {
                    c1121004Jx.disable();
                    c04mm.LIZJ = false;
                }
                C04MM c04mm2 = this.f;
                C1115804Hx c1115804Hx = this.s;
                if (c1115804Hx != null) {
                    c04mm2.LIZ.remove(c1115804Hx);
                } else {
                    c04mm2.getClass();
                }
                this.f = null;
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER) {
            GlobalHandler.cmcUnloadTasksAndReleaseDispatch(CMCIdentifyGen.genRoomIdentify(this.b.LJIIZILJ));
            this.c.LJIIIIZZ.LIZJ(false);
        }
        if (containerLifecycle == ContainerLifecycle.ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK) {
            int iIntValue = ((C1128904My) c1128804Mx).LIZ.intValue();
            C04QX c04qx2 = ((C1121804Kf) this.a).LIZJ;
            if (c04qx2 != null && (c1128804Mx instanceof C1128904My)) {
                c04qx2.onPageScrollStateChanged(iIntValue);
                Activity activity = context.LJIIIZ;
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && !((C04YA) context.LJII).isDestroyed() && !context.LJII.isDetached() && iIntValue == 1) {
                    C04QX c04qx3 = ((C1121804Kf) this.a).LIZJ;
                    if (c04qx3 instanceof C04QX) {
                        c04qx3.disposePlayControlTimer();
                    }
                }
            }
            this.e.LJ(iIntValue);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
