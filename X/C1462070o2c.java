package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0o2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462070o2c {
    public static final C1462070o2c LIZ = new C1462070o2c();

    public static String LJIIJJI(long j, boolean z, boolean z2) {
        return z2 ? "self_bind" : z ? "search" : j == 2 ? "recently" : j == 3 ? "recommend" : j == 4 ? "interact" : "other";
    }

    public static void LJIIJ() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_search_click", MapsKt__MapsKt.mutableMapOf(new Pair("entrance_type", "search_icon")), Room.class);
    }

    public static void LJIIIZ(boolean z) {
        if (z) {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_program_search", new LinkedHashMap(), Room.class);
        } else {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_takepage_function_panel_program_search");
        }
    }

    public static String LJIIL(InteractID interactID) {
        Intrinsics.checkNotNullParameter(interactID, "<this>");
        int i = C1431130nEi.LIZ[interactID.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "unknown type";
                    }
                    return "little_game";
                }
                return "little_game_sonic";
            }
            return "little_program";
        }
        return "little_plugin";
    }

    public static void LIZ(String appId, String gameName, String clickPosition) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_game_anchor_function_page_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_app_id", appId), TuplesKt.to("game_name", gameName), TuplesKt.to("click_position", clickPosition)), Room.class);
    }

    public static void LIZJ(String programName, String programId, String gameAmount) {
        Intrinsics.checkNotNullParameter(programName, "programName");
        Intrinsics.checkNotNullParameter(programId, "programId");
        Intrinsics.checkNotNullParameter(gameAmount, "gameAmount");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_program_consume_list_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("program_id", programId), TuplesKt.to("program_name", programName), TuplesKt.to("game_amount", gameAmount)), Room.class);
    }

    public static void LJ(long j, String contentName, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(contentName, "contentName");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("content_id", String.valueOf(j));
        pairArr[1] = TuplesKt.to("content_name", contentName);
        pairArr[2] = TuplesKt.to("source", "game");
        if (z) {
            str = "cancel";
        } else {
            str = "share";
        }
        pairArr[3] = TuplesKt.to("button_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_game_screen_share_icon_click", MapsKt__MapsKt.mutableMapOf(pairArr), Room.class, C1465640o8N.class);
    }

    public static void LJFF(long j, String contentName, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(contentName, "contentName");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("content_id", String.valueOf(j));
        pairArr[1] = TuplesKt.to("content_name", contentName);
        pairArr[2] = TuplesKt.to("source", "game");
        if (z) {
            str = "cancel";
        } else {
            str = "share";
        }
        pairArr[3] = TuplesKt.to("button_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_game_screen_share_icon_show", MapsKt__MapsKt.mutableMapOf(pairArr), Room.class, C1465640o8N.class);
    }

    public static void LJII(String programName, String programId, String userId, String selectType) {
        Intrinsics.checkNotNullParameter(programName, "programName");
        Intrinsics.checkNotNullParameter(programId, "programId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(selectType, "selectType");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_program_pay_panel_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("program_id", programId), TuplesKt.to("program_name", programName), TuplesKt.to("user_id", userId), TuplesKt.to("select_type", selectType)), Room.class);
    }

    public static void LIZIZ(String programNameNow, String programIdNow, String programNameNext, String programIdNext, String actionType) {
        Intrinsics.checkNotNullParameter(programNameNow, "programNameNow");
        Intrinsics.checkNotNullParameter(programIdNow, "programIdNow");
        Intrinsics.checkNotNullParameter(programNameNext, "programNameNext");
        Intrinsics.checkNotNullParameter(programIdNext, "programIdNext");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_program_change_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("program_id_now", programIdNow), TuplesKt.to("program_name_now", programNameNow), TuplesKt.to("program_id_next", programIdNext), TuplesKt.to("program_name_next", programNameNext), TuplesKt.to("action_type", actionType)), Room.class);
    }

    public static void LJI(String mpId, String enterPosition, boolean z, Integer num, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("mp_id", mpId);
        pairArr[1] = TuplesKt.to("_param_for_special", "micro_app");
        pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, "023009");
        pairArr[3] = TuplesKt.to("launch_from", "live");
        pairArr[4] = TuplesKt.to("location", "preview");
        pairArr[5] = TuplesKt.to("enter_position", enterPosition);
        pairArr[6] = TuplesKt.to("entrance_form", "solid_entrance");
        pairArr[7] = TuplesKt.to("enter_from_merge", "live_take_page");
        if (z) {
            str2 = "in_live";
        } else {
            str2 = "before_live";
        }
        pairArr[8] = TuplesKt.to("live_status", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            mapMutableMapOf.put("recommend_reason", str);
        }
        if (num != null) {
            num.intValue();
            mapMutableMapOf.put("bind_mp_order", num.toString());
        }
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_show", false, mapMutableMapOf, new Object[0]);
    }

    public static void LJIIIIZZ(int i, String programName, long j, String programId, String gameId, String gameCategory) {
        String value;
        InterfaceC1162704Zy<String> interfaceC1162704ZyKl1;
        String value2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtJl1;
        Intrinsics.checkNotNullParameter(programName, "programName");
        Intrinsics.checkNotNullParameter(programId, "programId");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("program_id", programId);
        pairArr[1] = TuplesKt.to("program_name", programName);
        pairArr[2] = TuplesKt.to("game_id", gameId);
        pairArr[3] = TuplesKt.to("duration", String.valueOf(j));
        pairArr[4] = TuplesKt.to("status", String.valueOf(i));
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ == null || (interfaceC1162204ZtJl1 = c1462970o44LIZ.jl1()) == null || (value = interfaceC1162204ZtJl1.getValue()) == null) {
            value = LiveAudienceAvatarConfig.DEFAULT;
        }
        pairArr[5] = TuplesKt.to("source_type", value);
        pairArr[6] = TuplesKt.to("source", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource());
        pairArr[7] = TuplesKt.to("game_category", gameCategory);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
        if (c1462970o44LIZ2 != null && (interfaceC1162704ZyKl1 = c1462970o44LIZ2.kl1()) != null && (value2 = interfaceC1162704ZyKl1.getValue()) != null) {
            mapMutableMapOf.put("activity_name", value2);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_program_loading_duration", mapMutableMapOf, Room.class);
    }

    public static void LIZLLL(boolean z, String programId, String programName, InteractID interactID, long j, boolean z2, String str, Integer num, String str2, String str3, Integer num2) {
        String str4;
        Intrinsics.checkNotNullParameter(programId, "programId");
        Intrinsics.checkNotNullParameter(programName, "programName");
        Intrinsics.checkNotNullParameter(interactID, "interactID");
        if (!C1654106Sy.LIZ.getValue().booleanValue()) {
            InteractID.Companion.getClass();
            if (interactID != InteractID.OpenGame && interactID != InteractID.OpenMicroApp && interactID != InteractID.SonicMiniGame && interactID != InteractID.OpenMicroGame && interactID != InteractID.EffectGame) {
                return;
            }
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("program_id", programId), TuplesKt.to("program_name", programName), TuplesKt.to("program_type", LJIIL(interactID)), TuplesKt.to("mp_position", LJIIJJI(j, z2, false)), TuplesKt.to("enter_from", str2), TuplesKt.to("params_array", str3), TuplesKt.to("play_status", String.valueOf(num2)));
        if (z) {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_program_click", mapMutableMapOf, Room.class);
        } else {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_takepage_function_panel_program_click", mapMutableMapOf, new Object[0]);
        }
        String enterPosition = LJIIJJI(j, z2, false);
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("mp_id", programId);
        pairArr[1] = TuplesKt.to("_param_for_special", "micro_app");
        pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, "023009");
        pairArr[3] = TuplesKt.to("launch_from", "live");
        pairArr[4] = TuplesKt.to("location", "preview");
        pairArr[5] = TuplesKt.to("enter_position", enterPosition);
        pairArr[6] = TuplesKt.to("entrance_form", "solid_entrance");
        pairArr[7] = TuplesKt.to("enter_from_merge", "live_take_page");
        if (z) {
            str4 = "in_live";
        } else {
            str4 = "before_live";
        }
        pairArr[8] = TuplesKt.to("live_status", str4);
        Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            mapMutableMapOf2.put("recommend_reason", str);
        }
        if (num != null) {
            num.intValue();
            mapMutableMapOf2.put("bind_mp_order", num.toString());
        }
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_click", false, mapMutableMapOf2, new Object[0]);
    }
}
