package X;

import Y.AConsumerS268S0200000_2;
import Y.AConsumerS90S0100000_2;
import Y.AObserverS236S0100000_2;
import android.util.Pair;
import android.view.View;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.detail.LiveRoomDurationRetrieveLogger;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.ContentDurationLogger;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.RoomDataType;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115704Hw extends AbstractC1132304Og<C1120504Js> {
    public String b;
    public String c;
    public C1116504Ie d;
    public C04IW e;

    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomDataConst_live_room_logger_context";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C1120504Js();
    }

    public static void LJIILL() {
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            if (filter.getMap() != null && filter.getMap().containsKey("previous_enter_method")) {
                filter.getMap().remove("previous_enter_method");
            }
            if (filter.getMap() != null && filter.getMap().containsKey("previous_enter_from_merge")) {
                filter.getMap().remove("previous_enter_from_merge");
            }
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib context) {
        this.d = C04IU.LJFF(context);
        this.e = C04IU.LIZJ(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib context) {
        C907970Zcu c907970Zcu = ((C1120504Js) this.a).LIZJ;
        if (c907970Zcu != null) {
            c907970Zcu.LJI();
        }
        C907970Zcu c907970Zcu2 = ((C1120504Js) this.a).LIZLLL;
        if (c907970Zcu2 != null) {
            c907970Zcu2.LJI();
        }
        ContentDurationLogger contentDurationLogger = ((C1120504Js) this.a).LJ;
        if (contentDurationLogger != null) {
            contentDurationLogger.LIZ();
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJFF(C1116204Ib c1116204Ib) {
        IRoomEventHub eventHub = this.d.LIZLLL.getEventHub();
        eventHub.getPlaying().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 14));
        eventHub.getStopped().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 15));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIILIIL(C1116204Ib context) {
        long jLongValue;
        if (this.d.LJIILJJIL.booleanValue()) {
            CameraMatchInfo cameraMatchInfo = null;
            if (C1756906nc.LJIIJJI() != null) {
                VSCameraInfo vSCameraInfoLJIILJJIL = C1756906nc.LJIIJJI().LJIILJJIL(C04IU.LIZLLL(context).getCameraId().getValue().longValue(), context.LJIJ);
                if (vSCameraInfoLJIILJJIL != null) {
                    cameraMatchInfo = vSCameraInfoLJIILJJIL.cameraMatchInfo;
                }
            }
            C907970Zcu c907970Zcu = ((C1120504Js) this.a).LIZLLL;
            if (c907970Zcu != null) {
                c907970Zcu.LIZLLL(0L);
            }
            ContentDurationLogger contentDurationLogger = ((C1120504Js) this.a).LJ;
            if (contentDurationLogger != null && cameraMatchInfo != null) {
                contentDurationLogger.LIZIZ(cameraMatchInfo.getContentId());
            }
        } else {
            C907970Zcu c907970Zcu2 = ((C1120504Js) this.a).LIZJ;
            if (c907970Zcu2 != null) {
                Long l = context.LIZJ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                c907970Zcu2.LIZLLL(jLongValue);
            }
            C907970Zcu c907970Zcu3 = ((C1120504Js) this.a).LIZLLL;
            if (c907970Zcu3 != null) {
                c907970Zcu3.LIZLLL(0L);
            }
            ContentDurationLogger contentDurationLogger2 = ((C1120504Js) this.a).LJ;
            if (contentDurationLogger2 != null) {
                contentDurationLogger2.LIZIZ(0L);
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib c1116204Ib) {
        C2359291HGy.LIZLLL().addSendLogFilter(C0CH4.class, C0CH4.a);
        C2359291HGy.LIZLLL().addSendLogFilter(C308810Bwq.class, C308810Bwq.a);
        C2359291HGy.LIZLLL().addSendLogFilter(C308840Bwt.class, C308840Bwt.a);
        C2359291HGy.LIZLLL().addSendLogFilter(C308850Bwu.class, C308850Bwu.a);
        C2359291HGy.LIZLLL().addSendLogFilter(C308800Bwp.class, C308800Bwp.a);
        C2359291HGy.LIZLLL().addSendLogFilter(C308790Bwo.class, C308790Bwo.a);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C920810Zxc c920810Zxc = C920810Zxc.a;
        iLiveLoggerLIZLLL.addSendLogFilter(C920810Zxc.class, c920810Zxc);
        C2359291HGy.LIZLLL().addSendLogFilter(C308740Bwj.class, C308740Bwj.a);
        c920810Zxc.getClass();
        C920810Zxc.b = 0L;
        ((LinkedHashMap) C920810Zxc.c).clear();
        C2359291HGy.LIZLLL().addSendLogFilter(C920820Zxd.class, C920820Zxd.a);
        C2359291HGy.LIZLLL().addSendLogFilter(C308820Bwr.class, C308820Bwr.a);
        C2359291HGy.LIZLLL().addSendLogFilter(C308830Bws.class, C308830Bws.a);
        C308730Bwi c308730Bwi = C308730Bwi.a;
        View view = c1116204Ib.LJII.getView();
        c308730Bwi.getClass();
        if (view != null) {
            C308730Bwi.b = new WeakReference<>(view);
        }
        C2359291HGy.LIZLLL().addSendLogFilter(C308730Bwi.class, c308730Bwi);
        if (LiveRoomDurationRetrieveLogger.LIZLLL()) {
            C2359291HGy.LIZLLL().addSendLogFilter(C921000Zxv.class, C921000Zxv.a);
        }
        if (ServiceManager.getService(IInteractService.class) != null) {
            Pair<String, InterfaceC2359281HGx> pairProvideFunctionTypeLogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).provideFunctionTypeLogInjector();
            if (pairProvideFunctionTypeLogInjector != null) {
                C2359291HGy.LIZLLL().addSendLogFilter(pairProvideFunctionTypeLogInjector.first, (InterfaceC2359281HGx) pairProvideFunctionTypeLogInjector.second);
            }
            Pair<String, InterfaceC2359281HGx> pairProvidePlayModeLogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).providePlayModeLogInjector();
            if (pairProvidePlayModeLogInjector != null) {
                C2359291HGy.LIZLLL().addSendLogFilter(pairProvidePlayModeLogInjector.first, (InterfaceC2359281HGx) pairProvidePlayModeLogInjector.second);
            }
            Pair<String, InterfaceC2359281HGx> pairProvideChorusInfoLogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).provideChorusInfoLogInjector();
            if (pairProvideChorusInfoLogInjector != null) {
                C2359291HGy.LIZLLL().addSendLogFilter(pairProvideChorusInfoLogInjector.first, (InterfaceC2359281HGx) pairProvideChorusInfoLogInjector.second);
            }
            Pair<String, InterfaceC2359281HGx> pairProvideStageModeLogInjector = ((IKtvService) ServiceManager.getService(IKtvService.class)).provideStageModeLogInjector();
            if (pairProvideStageModeLogInjector != null) {
                C2359291HGy.LIZLLL().addSendLogFilter(pairProvideStageModeLogInjector.first, (InterfaceC2359281HGx) pairProvideStageModeLogInjector.second);
            }
            Pair<String, InterfaceC2359281HGx> pairProvideKtvBizParamInjector = ((IKtvService) ServiceManager.getService(IKtvService.class)).provideKtvBizParamInjector();
            if (pairProvideKtvBizParamInjector != null) {
                C2359291HGy.LIZLLL().addSendLogFilter(pairProvideKtvBizParamInjector.first, (InterfaceC2359281HGx) pairProvideKtvBizParamInjector.second);
            }
            Pair<String, InterfaceC2359281HGx> pairProvideFunctionType2LogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).provideFunctionType2LogInjector();
            if (pairProvideFunctionType2LogInjector != null) {
                C2359291HGy.LIZLLL().addSendLogFilter(pairProvideFunctionType2LogInjector.first, (InterfaceC2359281HGx) pairProvideFunctionType2LogInjector.second);
            }
            Pair<String, InterfaceC2359281HGx> pairProvideSubscribeLogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).provideSubscribeLogInjector();
            if (pairProvideSubscribeLogInjector != null) {
                C2359291HGy.LIZLLL().addSendLogFilter(pairProvideSubscribeLogInjector.first, (InterfaceC2359281HGx) pairProvideSubscribeLogInjector.second);
            }
            Pair<String, InterfaceC2359281HGx> pairProvideFromAudienceSourceLogInjector = ((IInteractService) ServiceManager.getService(IInteractService.class)).provideFromAudienceSourceLogInjector();
            if (pairProvideFromAudienceSourceLogInjector != null) {
                C2359291HGy.LIZLLL().addSendLogFilter(pairProvideFromAudienceSourceLogInjector.first, (InterfaceC2359281HGx) pairProvideFromAudienceSourceLogInjector.second);
            }
        }
        if (!this.e.LJIIIZ) {
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).registerRxBusSync(C1127404Mj.class, new AConsumerS90S0100000_2(this, 39));
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJII(C1116204Ib context, C04JD c04jd) {
        ILiveLogFilter filter;
        if (c04jd.LIZIZ == RoomDataType.ALL_ROOM && (filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class)) != null && (filter instanceof IMiddlewareRoomFilter)) {
            ((IMiddlewareRoomFilter) filter).setCurrentVrType(VrUtils.LJIIJJI(context.LJIIZILJ));
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        ((C1120504Js) this.a).LIZJ = new C907970Zcu(c1116204Ib.LJIIZILJ, false);
        ((C1120504Js) this.a).LIZLLL = new C907970Zcu(c1116204Ib.LJIIZILJ, true);
        ((C1120504Js) this.a).LJ = new ContentDurationLogger(c1116204Ib.LJIIZILJ);
        RoomContext roomContextRz = ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).Rz();
        roomContextRz.am1().LIZLLL(new C1749606mR(c1116204Ib.LJIIZILJ));
        ((InterfaceC918970Zue) roomContextRz.pl1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(c1116204Ib.LJII))).LIZ(new AConsumerS268S0200000_2(this, roomContextRz, 14));
        C04IU.LIZJ(c1116204Ib).LIZLLL.LJ.LIZJ.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 16));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIIZZ(C1116204Ib context, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) {
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE) {
            C907970Zcu c907970Zcu = ((C1120504Js) this.a).LIZJ;
            if (c907970Zcu != null) {
                c907970Zcu.LJFF();
            }
            C907970Zcu c907970Zcu2 = ((C1120504Js) this.a).LIZLLL;
            if (c907970Zcu2 != null) {
                c907970Zcu2.LJFF();
            }
            ContentDurationLogger contentDurationLogger = ((C1120504Js) this.a).LJ;
            if (contentDurationLogger != null) {
                contentDurationLogger.LIZIZ(0L);
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        C04MP c04mp;
        C04MP c04mp2;
        C907970Zcu c907970Zcu;
        C04IW c04iwLIZJ = C04IU.LIZJ(context);
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE) {
            C04MP c04mp3 = c04iwLIZJ.LJI;
            if (c04mp3 != null) {
                c04mp3.LJJIIJZLJL();
                c04iwLIZJ.LJI.LJIJI();
            }
            C907970Zcu c907970Zcu2 = ((C1120504Js) this.a).LIZJ;
            if (c907970Zcu2 != null) {
                c907970Zcu2.LJ();
            }
            C907970Zcu c907970Zcu3 = ((C1120504Js) this.a).LIZLLL;
            if (c907970Zcu3 != null) {
                c907970Zcu3.LJI();
            }
            ContentDurationLogger contentDurationLogger = ((C1120504Js) this.a).LJ;
            if (contentDurationLogger != null) {
                contentDurationLogger.LIZ();
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            C907970Zcu c907970Zcu4 = ((C1120504Js) this.a).LIZJ;
            if (c907970Zcu4 != null) {
                c907970Zcu4.LJI();
            }
            C907970Zcu c907970Zcu5 = ((C1120504Js) this.a).LIZLLL;
            if (c907970Zcu5 != null) {
                c907970Zcu5.LJI();
            }
            ContentDurationLogger contentDurationLogger2 = ((C1120504Js) this.a).LJ;
            if (contentDurationLogger2 != null) {
                contentDurationLogger2.LIZ();
            }
            C04MP c04mp4 = c04iwLIZJ.LJI;
            if (c04mp4 != null) {
                c04mp4.reset();
                c04iwLIZJ.LJI.destory();
            }
            c04iwLIZJ.LJI = null;
        }
        if (containerLifecycle == ContainerLifecycle.TRY_USER_CLOSE) {
            LJIILL();
        }
        if (containerLifecycle == ContainerLifecycle.ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER && (c907970Zcu = ((C1120504Js) this.a).LIZJ) != null) {
            c907970Zcu.LJI();
        }
        if (containerLifecycle == ContainerLifecycle.ON_BACK_PRESSED) {
            LJIILL();
        }
        if (containerLifecycle == ContainerLifecycle.ON_DRAWER_OPENED && context.LJII.getUserVisibleHint() && (c04mp2 = this.e.LJI) != null) {
            c04mp2.LJIILLIIL(this.b, this.c);
        }
        if (containerLifecycle == ContainerLifecycle.ON_DRAWER_CLOSE) {
            C907970Zcu c907970Zcu6 = ((C1120504Js) this.a).LIZJ;
            if (c907970Zcu6 != null) {
                c907970Zcu6.LJFF();
            }
            if (context.LJII.getUserVisibleHint() && (c04mp = this.e.LJI) != null) {
                c04mp.LJJI();
                this.b = "";
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
