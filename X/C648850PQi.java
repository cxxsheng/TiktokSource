package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.RealTimeChorusStage;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648850PQi {
    public static long LIZ = 0;
    public static long LIZIZ = 0;
    public static int LIZJ = 0;
    public static int LIZLLL = 0;
    public static Integer LJ = null;
    public static String LJFF = "";
    public static String LJI = "";

    public static final String LJFF(int i) {
        switch (i) {
            case 1:
                return "fans";
            case 2:
                return "fans_club";
            case 3:
                return "vip";
            case 4:
                return "mutual";
            case 5:
                return "specify";
            case 6:
                return "gift";
            default:
                return "all";
        }
    }

    public static final String LIZLLL() {
        MusicPanel musicPanelCl1;
        String string;
        if (!Intrinsics.areEqual(LJI, "")) {
            return LJI;
        }
        int i = C648950PQs.g;
        C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
        if (c648950PQsLIZ == null || (musicPanelCl1 = c648950PQsLIZ.cl1()) == null || (string = Long.valueOf(musicPanelCl1.getMusicId()).toString()) == null) {
            return "";
        }
        return string;
    }

    public static final String LJ() {
        MusicPanel musicPanelCl1;
        String title;
        if (!Intrinsics.areEqual(LJFF, "")) {
            return LJFF;
        }
        int i = C648950PQs.g;
        C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
        if (c648950PQsLIZ == null || (musicPanelCl1 = c648950PQsLIZ.cl1()) == null || (title = musicPanelCl1.getTitle()) == null) {
            return "";
        }
        return title;
    }

    public static final String LJI() {
        Integer num = LJ;
        int value = RealTimeChorusStage.RealTimeChorusStage_Normal.getValue();
        if (num != null && num.intValue() == value) {
            return "level_1";
        }
        int value2 = RealTimeChorusStage.RealTimeChorusStage_Carnival.getValue();
        if (num != null && num.intValue() == value2) {
            return "level_2";
        }
        int value3 = RealTimeChorusStage.RealTimeChorusStage_Peak.getValue();
        if (num == null || num.intValue() != value3) {
            return "level_1";
        }
        return "level_3";
    }

    public static final boolean LJII() {
        ILinkPlayerInfoBridge guestInfo;
        String strLIZJ = C307660Buz.LIZJ();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (guestInfo = iInteractService.getGuestInfo(strLIZJ, null)) != null && guestInfo.getChorusGuestStatus() > 0) {
            return true;
        }
        return false;
    }

    public static final void LJIIIZ() {
        String str;
        if (LIZ == 0) {
            return;
        }
        HashMap map = new HashMap();
        LIZ(map);
        LIZJ(map);
        LIZIZ(map);
        if (LJII()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fixed_guest", str);
        map.put("duration", String.valueOf((LIZIZ + (System.currentTimeMillis() - LIZ)) / 1000));
        map.put("stage_level", LJI());
        MiddlewareLiveLogger.inst().sendLog("livesdk_chorus_exit_success", map, IRoom.class, C274780Aj3.class);
        LIZ = 0L;
    }

    public static final void LIZJ(HashMap<String, String> map) {
        map.put("song_name", LJ());
        map.put("ksong_id", LIZLLL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(HashMap<String, String> map) {
        String str;
        map.put("function_type", "chorus");
        map.put("function_type2", "chorus");
        if (C270760AcZ.LJIIIIZZ()) {
            str = "anchor";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 2) {
                str = "guest";
            } else {
                str = "user";
            }
        }
        map.put("user_type", str);
    }

    public static final void LIZIZ(HashMap<String, String> map) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(map, "map");
        boolean z = C310600Bzj.LIZ;
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_lead_singer", str);
        C311420C2n.c.getClass();
        if (!C648770PQa.LJ()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_setting_lead", str2);
        if (!C648770PQa.LJIIIIZZ() || C648770PQa.LIZLLL() != 3) {
            str3 = "0";
        }
        map.put("is_cdn_song_user", str3);
    }

    public static final void LJIIJJI(Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        HashMap map = new HashMap();
        LIZ(map);
        map.putAll(extraParams);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chorus_user_pay_popup_click", map, IRoom.class, C274780Aj3.class);
    }

    public static final void LJIIL(Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        HashMap map = new HashMap();
        LIZ(map);
        map.putAll(extraParams);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chorus_user_pay_popup_show", map, IRoom.class, C274780Aj3.class);
    }

    public static final void LJIIJ(String buttonType) {
        String str;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        HashMap map = new HashMap();
        LIZ(map);
        LIZJ(map);
        LIZIZ(map);
        map.put("button_type", buttonType);
        if (LJII()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fixed_guest", str);
        map.put("order_limit", LJFF(LIZJ));
        map.put("join_limit", LJFF(LIZLLL));
        MiddlewareLiveLogger.inst().sendLog("livesdk_chorus_join_icon_click", map, IRoom.class, C274780Aj3.class);
    }

    public static final void LJIIIIZZ(int i, int i2, int i3, String str) {
        String str2;
        HashMap map = new HashMap();
        map.put("order_limit", LJFF(i));
        map.put("join_limit", LJFF(i2));
        if (i3 != 0) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_leader_type", str2);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            if (str == null) {
                str = "";
            }
            map.put("source", str);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_chorus_success", map, IRoom.class, C274780Aj3.class);
    }

    public static final void LJIILIIL(int i, Boolean bool, String action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        HashMap map = new HashMap();
        if (bool != null) {
            map.put("lastVisibleState", String.valueOf(bool.booleanValue()));
        } else {
            map.put("lastVisibleState", "false");
        }
        map.put("isAnchor", String.valueOf(z));
        map.put("currentLoginUserRoleType", String.valueOf(i));
        map.put("action", action);
        MiddlewareLiveLogger.inst().sendLog("detection_howling_exception", map, IRoom.class, C274780Aj3.class);
    }
}
