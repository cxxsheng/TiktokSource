package com.bytedance.android.live.broadcast.monitor;

import X.C04QB;
import X.C04YG;
import X.C0BVO;
import X.C1448120ng7;
import X.C1486070ofK;
import X.C2359291HGy;
import X.C442650HHg;
import X.C930600aDP;
import X.C944830aaM;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import X.InterfaceC944590aZy;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NewMonitorDepend implements InterfaceC944590aZy {
    public static final NewMonitorDepend LIZ = new NewMonitorDepend();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(308));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(307));

    @Override // X.InterfaceC944590aZy
    public final float getDeviceScore() {
        return DeviceScoreHelper.getScore(false);
    }

    @Override // X.InterfaceC944590aZy
    public final String getAppId() {
        return (String) LIZJ.getValue();
    }

    @Override // X.InterfaceC944590aZy
    public final String getDeviceId() {
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null) {
            return iHostContext.getServerDeviceId();
        }
        return null;
    }

    @Override // X.InterfaceC944590aZy
    public final Integer getProcessId() {
        return Integer.valueOf(((Number) LIZIZ.getValue()).intValue());
    }

    @Override // X.InterfaceC944590aZy
    public final Integer getUpdateVersionCode() {
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null) {
            return Integer.valueOf(iHostContext.getUpdateVersionCode());
        }
        return null;
    }

    @Override // X.InterfaceC944590aZy
    public final Room k6() {
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null) {
            Room streamerRoom = iLiveRoomService.getStreamerRoom();
            if (streamerRoom == null) {
                Room currentRoomFromRoomContext = iLiveRoomService.getCurrentRoomFromRoomContext();
                if (currentRoomFromRoomContext == null) {
                    return iLiveRoomService.getCurrentRoom();
                }
                return currentRoomFromRoomContext;
            }
            return streamerRoom;
        }
        return null;
    }

    @Override // X.InterfaceC944590aZy
    public final boolean l6() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoFn1 = roomContextLIZLLL.Fn1()) != null) {
            return interfaceC1702306eoFn1.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC944590aZy
    public final String getUserId() {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        try {
            C04QB hostService = TTLiveSDKContext.getHostService();
            if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null) {
                String currentUserIdStr = interfaceC1485280oe3LJIIIIZZ.getCurrentUserIdStr();
                if (currentUserIdStr != null) {
                    return currentUserIdStr;
                }
            }
            return "0";
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mon.new32", "gusid", "java/lang/NullPointerException", ProfileManager.VERSION);
            return "0";
        }
    }

    @Override // X.InterfaceC944590aZy
    public final C930600aDP m6() {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C930600aDP c930600aDPM6 = null;
        try {
            C04QB hostService = TTLiveSDKContext.getHostService();
            if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null) {
                c930600aDPM6 = interfaceC1485280oe3LJIIIIZZ.m6();
                return c930600aDPM6;
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mon.new32", "gancatt3", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
        return c930600aDPM6;
    }

    @Override // X.InterfaceC944590aZy
    public final void o6() {
        try {
            if (C944830aaM.LIZ.getValue().booleanValue()) {
                C1448120ng7.LJII(C442650HHg.LIZ());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.mon.new32", "rapp2exii", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC944590aZy
    public final boolean p6() {
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        C0BVO value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null && (value = interfaceC1162704ZyPo1.getValue()) != null) {
            return value.isEngineOn();
        }
        return false;
    }

    @Override // X.InterfaceC944590aZy
    public final void n6(Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        C2359291HGy.LIZLLL().sendLog("ttlive_start_live_dump_info", extra, new Object[0]);
    }
}
