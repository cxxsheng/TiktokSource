package Y;

import X.C04IU;
import X.C04IW;
import X.C04JT;
import X.C04KB;
import X.C04KI;
import X.C04LP;
import X.C04MS;
import X.C04MT;
import X.C04QX;
import X.C04YA;
import X.C1114704Hm;
import X.C1114804Hn;
import X.C1115004Hp;
import X.C1115204Hr;
import X.C1115504Hu;
import X.C1116204Ib;
import X.C1116504Ie;
import X.C1121804Kf;
import X.C1122104Ki;
import X.C1122404Kl;
import X.C1124104Lc;
import X.C1127904Mo;
import X.C1131104Nu;
import X.C1132004Od;
import X.C1296304vW;
import X.C1469950oFK;
import X.C1532005sR;
import X.C1606010rmm;
import X.C1617020s4X;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C2398381Inx;
import X.C274780Aj3;
import X.C281240AtT;
import X.C284470Ayg;
import X.InterfaceC1116404Id;
import X.InterfaceC1117404In;
import X.InterfaceC1120004Jn;
import X.InterfaceC1122804Kp;
import X.InterfaceC275220Ajl;
import X.InterfaceC282640Avj;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.end.vs.AudienceEndFragmentForVs;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.lifecycle.ILifeCycleAware;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes23.dex */
public class AObserverS383S0200000_2 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onChanged$1(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) throws JSONException {
        ((LivePlayFragment) aObserverS383S0200000_2.l0).lambda$observePlayerEventHub$8((IRoomEventHub) aObserverS383S0200000_2.l1, (Boolean) obj);
    }

    public static final void onChanged$2(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        ((LivePlayFragment) aObserverS383S0200000_2.l0).lambda$observePlayerEventHub$10((IRoomEventHub) aObserverS383S0200000_2.l1, (Boolean) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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
        }
    }

    public static final void onChanged$0(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        C1115504Hu c1115504Hu = (C1115504Hu) aObserverS383S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS383S0200000_2.l1;
        c1115504Hu.getClass();
        if (((Boolean) obj).booleanValue()) {
            C1115504Hu.LJIILL(c1116204Ib);
        }
    }

    public static final void onChanged$3(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        C1114704Hm c1114704Hm = (C1114704Hm) aObserverS383S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS383S0200000_2.l1;
        c1114704Hm.getClass();
        if (((Boolean) obj).booleanValue()) {
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).bindEngineWithPlayerClient();
        }
    }

    public static final void onChanged$4(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        C1114704Hm c1114704Hm = (C1114704Hm) aObserverS383S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS383S0200000_2.l1;
        c1114704Hm.getClass();
        if (((Boolean) obj).booleanValue()) {
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).bindEngineWithPlayerClient();
        }
    }

    public static final void onChanged$5(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        C1114704Hm c1114704Hm = (C1114704Hm) aObserverS383S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS383S0200000_2.l1;
        c1114704Hm.getClass();
        if (((Integer) obj).intValue() == 1 && ServiceManager.getService(IRoomModuleService.class) != null) {
            ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomForceLoginHelper().invokeLogin(c1116204Ib.LJIIJ, ((C04IW) c1114704Hm.a).LIZLLL);
        }
    }

    public static final void onChanged$7(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        C1115204Hr c1115204Hr = (C1115204Hr) aObserverS383S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS383S0200000_2.l1;
        c1115204Hr.getClass();
        if (Boolean.TRUE.equals(obj)) {
            ((C04MS) c1116204Ib.LJII).U3().we1();
            ((C1116504Ie) c1115204Hr.a).LJIILJJIL = Boolean.FALSE;
        }
    }

    public static final void onChanged$8(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        ILivePlayerWidget iLivePlayerWidget;
        C1115204Hr c1115204Hr = (C1115204Hr) aObserverS383S0200000_2.l0;
        IRoomEventHub iRoomEventHub = (IRoomEventHub) aObserverS383S0200000_2.l1;
        c1115204Hr.getClass();
        Boolean bool = Boolean.TRUE;
        if (bool.equals(obj) && (iLivePlayerWidget = ((C1116504Ie) c1115204Hr.a).LIZJ) != null) {
            iLivePlayerWidget.resizeVideoView(C1621630sBy.LJJI(), "surfaceControl_first_frame");
            if (((C1116504Ie) c1115204Hr.a).LIZLLL.getHasFirstFrame()) {
                iRoomEventHub.getSurfaceControlChange().setValue(bool);
                ((C1116504Ie) c1115204Hr.a).LIZJ.hideBackground("surfaceControl_first_frame", false);
            }
        }
    }

    public static final void onChanged$6(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        TransmitHandler transmitHandler;
        RoomSession roomSession;
        boolean zIsAudienceLandscape;
        C1114804Hn c1114804Hn = (C1114804Hn) aObserverS383S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aObserverS383S0200000_2.l1;
        IRoom iRoom = (IRoom) obj;
        c1114804Hn.getClass();
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.ShowCInteractionFirstWidget;
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        Fragment fragment = c1116204Ib.LJII;
        c1132004Od.getClass();
        fragment.getLifecycle();
        c1116204Ib.LJII.getLifecycle();
        DataCenter dataCenter = c1114804Hn.b.LJIIZILJ;
        if (dataCenter != null && ((Boolean) dataCenter.get("DATA_PICTURE_MODE", (String) Boolean.FALSE)).booleanValue()) {
            UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1116204Ib.LJIIJJI, R.id.hkp), 8);
        }
        Room room = (Room) iRoom;
        if (LiveLandscapeSlideConfig.isSettingExtEnable() && (roomSession = c1114804Hn.c.LIZLLL) != null && ((C1121804Kf) c1114804Hn.a).LIZJ != null) {
            if (roomSession.LJII() == 1) {
                zIsAudienceLandscape = ((C1121804Kf) c1114804Hn.a).LIZJ.isAudiencePortrait();
            } else if (c1114804Hn.c.LIZLLL.LJII() == 0) {
                zIsAudienceLandscape = ((C1121804Kf) c1114804Hn.a).LIZJ.isAudienceLandscape();
            }
            if (!zIsAudienceLandscape) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkFragmentMatchOrientation error orientation:");
                sb.append(c1114804Hn.c.LIZLLL.LJII());
                sb.append(" fragment:");
                sb.append(((C1121804Kf) c1114804Hn.a).LIZJ);
                ALogger.e("RoomInteracrionNode", StringBuilderCache.release(sb));
                c1114804Hn.p.LIZ(new C1122404Kl());
            }
        }
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer != null) {
            iLiveUxTracer.recordSingleTimeStamp("play_show_interaction");
        }
        c1114804Hn.LJJI(room);
        RoomContext roomContextLIZLLL = C04IU.LIZLLL(c1114804Hn.b);
        if (ToolbarLoadTimeStatsVM.Companion.LIZJ() >= 2) {
            roomContextLIZLLL.Rl1().setValue(room);
        } else if ((room.isGameCPRoom() && (C04LP.LIZ.getValue().booleanValue() || C1124104Lc.LIZ.getValue().booleanValue())) || C1469950oFK.LIZ(room)) {
            roomContextLIZLLL.Rl1().setValue(room);
        }
        roomContextLIZLLL.getInteractionDataPrepared().setValue(room);
        if (ToolbarLoadTimeStatsVM.Companion.LIZJ() == 3 && Intrinsics.areEqual(c1114804Hn.p.LIZIZ.LIZIZ(), C2398381Inx.LIZ) && (transmitHandler = c1114804Hn.b.LJIILLIIL) != null) {
            transmitHandler.post(new ARunnableS144S0200000_2(c1114804Hn, room, 10));
        } else {
            c1114804Hn.p.LIZ(new C1122104Ki(room));
            if (!C284470Ayg.LIZIZ()) {
                c1114804Hn.LJJ("complete_show_no_opt");
            }
        }
        InterfaceC1117404In interfaceC1117404In = c1114804Hn.c.LJII;
        if (interfaceC1117404In != null) {
            interfaceC1117404In.mI();
        }
        ((C04MS) c1116204Ib.LJII).U3().Np();
    }

    public static final void onChanged$9(AObserverS383S0200000_2 aObserverS383S0200000_2, Object obj) {
        boolean z;
        EnterRoomExtra enterRoomExtra;
        LiveVerticalViewPager viewPager;
        String idStr;
        IAutoPageChangeManager iAutoPageChangeManagerNs;
        int iTriggerAutoPageChange;
        Room room;
        long j;
        final C1115004Hp c1115004Hp = (C1115004Hp) aObserverS383S0200000_2.l0;
        final C1116204Ib c1116204Ib = (C1116204Ib) aObserverS383S0200000_2.l1;
        Boolean bool = (Boolean) obj;
        c1115004Hp.getClass();
        if (((InterfaceC1120004Jn) c1116204Ib.LIZ(InterfaceC1120004Jn.class)).LLJLIL() != null && ((InterfaceC1120004Jn) c1116204Ib.LIZ(InterfaceC1120004Jn.class)).LLJLIL().fc()) {
            return;
        }
        if (bool.booleanValue()) {
            RoomSession roomSession = c1115004Hp.d.LIZLLL;
            Intrinsics.checkNotNullParameter(roomSession, "roomSession");
            C281240AtT.LIZLLL(C281240AtT.LIZ(roomSession));
            C04IW c04iw = c1115004Hp.d;
            InterfaceC1117404In interfaceC1117404In = c04iw.LJII;
            RoomSession roomSession2 = c04iw.LIZLLL;
            if (roomSession2 != null) {
                j = roomSession2.LJIIL;
            } else {
                j = 0;
            }
            interfaceC1117404In.enableViewPagerCache(j, "live_end");
        }
        if (bool.booleanValue()) {
            if (c1116204Ib.LJII.isAdded() && ((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Rp0()) {
                C04IW c04iwLIZJ = C04IU.LIZJ(c1116204Ib);
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                boolean z2 = false;
                if (iHostBusiness != null && (room = c1116204Ib.LJIJ) != null) {
                    iHostBusiness.onIMLiveRoomStatusChange(room.getOwnerUserIdString(), 0);
                }
                final InterfaceC282640Avj interfaceC282640AvjParentPage = ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage();
                if (c1116204Ib.LJIJJLI) {
                    if (interfaceC282640AvjParentPage.getRealAction().g7() != null) {
                        interfaceC282640AvjParentPage.getRealAction().g7().onDispatchLiveRoomHostEvent(new LiveRoomHostEvent("moveToNext", "live_end"));
                    }
                    ALogger.i("EndRoomNode", "showLiveEnd is called, longer video horizontal move to next, because live end");
                } else {
                    C04JT c04jtCt = ((InterfaceC1122804Kp) c1115004Hp.f.LIZ(InterfaceC1122804Kp.class)).Ct();
                    if (c04jtCt != null && (iAutoPageChangeManagerNs = c04jtCt.Ns()) != null && ((iTriggerAutoPageChange = iAutoPageChangeManagerNs.triggerAutoPageChange(c1116204Ib.LJIIJ, c1116204Ib.LIZLLL, "reason_live_finish", c04iwLIZJ.LIZLLL, "showLiveEnd")) == 1 || iTriggerAutoPageChange == 2)) {
                        RoomSession roomSession3 = c04iwLIZJ.LIZLLL;
                        if (roomSession3 != null) {
                            roomSession3.LJJLL = true;
                        }
                    } else {
                        if (((InterfaceC1120004Jn) c1116204Ib.LIZ(InterfaceC1120004Jn.class)).Yb() && interfaceC282640AvjParentPage != null && interfaceC282640AvjParentPage.getRealAction().g7() != null) {
                            interfaceC282640AvjParentPage.getRealAction().g7().LJI();
                        }
                        RoomSession roomSession4 = c04iwLIZJ.LIZLLL;
                        if (roomSession4 != null) {
                            roomSession4.LJJLL = false;
                        }
                        C04QX c04qx = c1115004Hp.e.LIZJ;
                        if (c04qx != null) {
                            c04qx.hideFloatFragment();
                        }
                        InterfaceC1117404In interfaceC1117404In2 = c1115004Hp.d.LJII;
                        if (interfaceC1117404In2 != null) {
                            interfaceC1117404In2.Mg();
                        }
                        DataCenter dataCenter = c1116204Ib.LJIIZILJ;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("cmd_on_live_end_fragment_show", new Object());
                        }
                        C04IU.LIZLLL(c1116204Ib).Fn1().LIZLLL(Boolean.TRUE);
                        ((C04KI) c1115004Hp.f.LIZ(C04KI.class)).hideLoading();
                        Room room2 = c04iwLIZJ.LIZLLL.LJLLLLLL;
                        if (room2 != null) {
                            ((IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class)).getLiveRoomController(room2.getId(), ((Integer) c1116204Ib.LJIIZILJ.get("room_controller_unique_key", (String) 0)).intValue()).LJII(c1116204Ib.LJIIJ, C1532005sR.LIZ(room2, !OrientationUtils.LJ(c04iwLIZJ.LIZLLL.LJII()), c1116204Ib.LJIIZILJ));
                        }
                        ILifeCycleAware iLifeCycleAware = (ILifeCycleAware) ServiceManager.getService(ILifeCycleAware.class);
                        if (iLifeCycleAware != null) {
                            Room room3 = c1116204Ib.LJIJ;
                            if (room3 != null && room3.getIdStr() != null) {
                                idStr = c1116204Ib.LJIJ.getIdStr();
                            } else {
                                idStr = "unknown";
                            }
                            HashMap<String, String> map = new HashMap<>();
                            if (c1115004Hp.h instanceof EndReason.LIVE_END) {
                                map.put(MiPushCommandMessage.KEY_REASON, "live_end");
                            }
                            iLifeCycleAware.onEndSession(idStr, map);
                        }
                        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
                        if (iHostLiveAdLJIILIIL != null) {
                            iHostLiveAdLJIILIIL.livePlayerReceivedBroadcastFinishMsg();
                        }
                        if (OrientationUtils.LJ(c04iwLIZJ.LIZLLL.LJII())) {
                            c04iwLIZJ.LIZLLL.LJIILLIIL(OrientationUtils.LIZJ(1, false));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(c1116204Ib.LJIIIZ, OrientationUtils.LIZJ(1, false));
                            C2359291HGy.LJII = "0";
                            MiddlewareLiveLogger.LJ = "0";
                        }
                        DataCenter dataCenter2 = c1116204Ib.LJIIZILJ;
                        if (dataCenter2 != null) {
                            dataCenter2.lambda$put$1("cmd_on_live_end_fragment_show", new Object());
                        }
                        RxBus.LIZJ().LIZ(new C1127904Mo());
                        if (((C04KB) c1115004Hp.a).LIZJ == null) {
                            FragmentManager childFragmentManager = c1116204Ib.LJII.getChildFragmentManager();
                            ActivityResultCaller activityResultCallerFindFragmentByTag = childFragmentManager.findFragmentByTag("LiveEndFragment");
                            if (activityResultCallerFindFragmentByTag == null) {
                                Room room4 = c04iwLIZJ.LIZLLL.LJLLLLLL;
                                if (room4 != null) {
                                    if (UserIdCompat.Companion.isValidUid(c04iwLIZJ.LIZLLL.LJFF.LJIIIIZZ) && !UserIdCompat.CC.compareEqual(c04iwLIZJ.LIZLLL.LJFF.LJIIIIZZ, room4.getOwnerUserIdString())) {
                                        c04iwLIZJ.LIZLLL.LJJLIIIIJ = true;
                                    }
                                    if (!UserIdCompat.CC.compareEqual(c04iwLIZJ.LIZLLL.LJFF.LJIIIIZZ, room4.getOwnerUserIdString()) && !c04iwLIZJ.LIZLLL.LJFF.isLoyalAudience()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
                                    if (iMicRoomService != null) {
                                        iMicRoomService.setPseudoLiving(c04iwLIZJ.LIZLLL.LJJLIIIIJ);
                                        iMicRoomService.setLoyalAudience(z);
                                    }
                                    IEnterRoomController iEnterRoomController = c04iwLIZJ.LIZLLL.LJIIZILJ;
                                    if (iEnterRoomController != null && (iEnterRoomController.getRoomExtra() instanceof EnterRoomExtra)) {
                                        enterRoomExtra = (EnterRoomExtra) c04iwLIZJ.LIZLLL.LJIIZILJ.getRoomExtra();
                                    } else {
                                        enterRoomExtra = null;
                                    }
                                    C04MT c04mt = (C04MT) VSScopeUtil.INSTANCE.provideService(C04MT.class);
                                    if (C04IU.LIZLLL(c1116204Ib).LLFZ() && C1617020s4X.LIZ.getValue().LIZIZ() && c04mt != null) {
                                        C04KB c04kb = (C04KB) c1115004Hp.a;
                                        AudienceEndFragmentForVs audienceEndFragmentForVsLIZ = c04mt.LIZ();
                                        C1296304vW c1296304vW = new C1296304vW();
                                        c1296304vW.c = audienceEndFragmentForVsLIZ;
                                        c04kb.LIZJ = c1296304vW;
                                    } else if (enterRoomExtra != null && enterRoomExtra.isVSType() && c04mt != null) {
                                        HashMap map2 = new HashMap();
                                        map2.put("vs_type", enterRoomExtra.vsType);
                                        map2.put("room_id", String.valueOf(c04iwLIZJ.LIZLLL.LJIIL));
                                        map2.put("error_msg", enterRoomExtra.errorMsg);
                                        C2359291HGy.LIZLLL().sendLogNoPrefix("vs_live_end_error_page_show", map2, Room.class, C274780Aj3.class);
                                        C04KB c04kb2 = (C04KB) c1115004Hp.a;
                                        AudienceEndFragmentForVs audienceEndFragmentForVsLIZ2 = c04mt.LIZ();
                                        C1296304vW c1296304vW2 = new C1296304vW();
                                        c1296304vW2.c = audienceEndFragmentForVsLIZ2;
                                        c04kb2.LIZJ = c1296304vW2;
                                    } else {
                                        ((C04KB) c1115004Hp.a).LIZJ = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newLiveAudienceEndFragment();
                                        if (C1131104Nu.LIZ.getValue().LIZLLL() && (viewPager = c04jtCt.getViewPager()) != null && viewPager.getAdapter() != null) {
                                            ((C04KB) c1115004Hp.a).LIZJ.hT(viewPager.getAdapter().getCount());
                                        }
                                    }
                                    ((C04KB) c1115004Hp.a).LIZJ.setDataCenter(c1116204Ib.LJIIZILJ);
                                    ILiveAudienceEndFragment iLiveAudienceEndFragment = ((C04KB) c1115004Hp.a).LIZJ;
                                    if (iMicRoomService != null && iMicRoomService.isMicRoom(room4) && !iMicRoomService.isLoyalAudience()) {
                                        z2 = true;
                                    }
                                    iLiveAudienceEndFragment.setMicRoomNotLoyalUser(z2);
                                    ((C04KB) c1115004Hp.a).LIZJ.setData(room4, new Function0<Boolean>() { // from class: X.04Ip
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            MobLogger.with(c1116204Ib.LJIIIZ).send("audience_live_over", "back", 0L, 0L);
                                            LiveTraceLogger.inst().getClass();
                                            AbstractC212611182c.LIZ("ttlive_room_exit", "user close on end fragment");
                                            ((C1116904Ii) c1115004Hp.f.LJII).c.LJFF(8, null);
                                            return Boolean.TRUE;
                                        }
                                    }, c04iwLIZJ.LJI.LJIIZILJ(), c1116204Ib.LIZLLL);
                                    FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                                    fragmentTransactionBeginTransaction.add(R.id.hkp, (Fragment) ((C04KB) c1115004Hp.a).LIZJ, "LiveEndFragment");
                                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                                    ((Fragment) ((C04KB) c1115004Hp.a).LIZJ).getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: X.04K1
                                        @Override // androidx.lifecycle.LifecycleEventObserver
                                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                            if (event.equals(Lifecycle.Event.ON_START) && interfaceC282640AvjParentPage.getRealAction().g7() != null && ((C04KB) c1115004Hp.a).LIZJ != null) {
                                                interfaceC282640AvjParentPage.getRealAction().g7().LJIIIZ(((C04KB) c1115004Hp.a).LIZJ.getView(), ((C04KB) c1115004Hp.a).LIZJ.backToMainView());
                                            }
                                        }
                                    });
                                }
                            } else {
                                ((C04KB) c1115004Hp.a).LIZJ = (ILiveAudienceEndFragment) activityResultCallerFindFragmentByTag;
                            }
                            ((C04KB) c1115004Hp.a).LIZJ.setDataCenter(c1116204Ib.LJIIZILJ);
                        }
                    }
                }
            }
            DataCenter dataCenter3 = c1116204Ib.LJIIZILJ;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("cmd_end_live", Boolean.TRUE);
            }
        } else if (((C04KB) c1115004Hp.a).LIZJ != null) {
            Fragment fragment = c1116204Ib.LJII;
            if ((fragment instanceof C04YA) && !((C04YA) fragment).isDestroyed()) {
                FragmentTransaction fragmentTransactionBeginTransaction2 = c1116204Ib.LJII.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.remove((Fragment) ((C04KB) c1115004Hp.a).LIZJ);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
            ((C04KB) c1115004Hp.a).LIZJ = null;
        }
        ILivePlayerClient iLivePlayerClient = c1115004Hp.c.LIZLLL;
        if (iLivePlayerClient == null) {
            return;
        }
        iLivePlayerClient.getEventHub().getLiveEnd().setValue(bool);
    }

    public AObserverS383S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
