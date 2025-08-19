package com.bytedance.android.livesdk.floatview.mob;

import X.C04YG;
import X.C0C7G;
import X.C16027069e;
import X.C2359291HGy;
import X.C270180Abd;
import X.C274780Aj3;
import X.C442650HHg;
import X.C940140aSn;
import X.C941020aUD;
import android.os.SystemClock;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.floatview.FloatWindowRevisitParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VideoFloatWindowLogger {
    public static final Lazy<VideoFloatWindowLogger> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(494));

    public static void LIZLLL() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LJI = "click";
        iLiveLoggerLIZLLL.sendLog("mini_window_setting_open", null, c274780Aj3, Room.class);
    }

    public static boolean LIZ() {
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIIIZ(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), false) && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().W(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr())) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        Object obj;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        boolean z = C940140aSn.LIZ;
        if (!C940140aSn.LIZJ(C442650HHg.LIZ()) && !C940140aSn.LIZLLL()) {
            map.put("switch_type", LiveAudienceAvatarConfig.DEFAULT);
        } else {
            map.put("switch_type", "mini_window");
        }
        C16027069e.LIZ(map);
        C16027069e.LIZIZ(map);
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 8) || C270180Abd.LIZ(linkMode, 32)) {
            if (LIZ()) {
                map.put("user_type", "connection_user");
            } else {
                map.put("user_type", "live_user");
            }
        }
        boolean zLIZ = LIZ();
        String str = ProfileManager.VERSION;
        if (zLIZ) {
            if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableCaptureAudioOnBackground(true)) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_voice", obj);
        }
        if (C940140aSn.LIZLLL()) {
            if (!C940140aSn.LJ()) {
                str = "0";
            }
            map.put("is_valid", str);
        } else {
            if (!C940140aSn.LIZJ(C442650HHg.LIZ())) {
                str = "0";
            }
            map.put("is_valid", str);
        }
        map.put("network_type", C2359291HGy.LIZJ());
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null) {
            map.putAll(C0C7G.LIZIZ(currentRoom));
        }
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LJI = "click";
        iLiveLoggerLIZLLL.sendLog("live_exit_backgroud", map, c274780Aj3, new C941020aUD("out", "", "", true), Room.class);
    }

    public static void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("business_name", name);
        iLiveLoggerLIZLLL.sendLog("livesdk_float_window_new_business_source", map, new Object[0]);
    }

    public static void LIZJ(String clickButton) {
        Intrinsics.checkNotNullParameter(clickButton, "clickButton");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("click_button", clickButton);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LJI = "click";
        iLiveLoggerLIZLLL.sendLog("mini_window_guide_click", map, c274780Aj3, Room.class);
    }

    public static void LJFF(String str) {
        HashMap map = new HashMap();
        if (str != null && str.length() != 0) {
            map.put("business_line", str);
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            long j = roomContextLIZLLL.j7;
            FloatWindowRevisitParam floatWindowRevisitParam = roomContextLIZLLL.i7;
            if (j > 0) {
                map.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
            }
            if (floatWindowRevisitParam != null) {
                map.put("return_windows_type", floatWindowRevisitParam.LIZ);
                map.put("initial_page", floatWindowRevisitParam.LIZJ);
                map.put("is_mini_auto_play", floatWindowRevisitParam.LIZLLL);
                map.put("trigger_scene", floatWindowRevisitParam.LJ);
                map.put("duration", String.valueOf(SystemClock.elapsedRealtime() - floatWindowRevisitParam.LIZIZ));
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_mini_window_return_duration", map, new C274780Aj3(), Room.class);
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null) {
            roomContextLIZLLL2.i7 = null;
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null) {
            roomContextLIZLLL3.j7 = 0L;
        }
    }
}
