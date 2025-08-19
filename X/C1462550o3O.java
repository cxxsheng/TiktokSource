package X;

import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462550o3O {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i) {
        return i != 1 ? i != 2 ? i != 4 ? i != 5 ? "" : "tool" : "barrage" : "revenue" : "ecology";
    }

    public static void LIZ(C1463530o4y gameItem, String str) {
        long jLJIILL;
        String strLIZIZ;
        String value;
        String strLIZIZ2;
        String str2;
        String value2;
        boolean z;
        String currentFunctionType;
        int iLJI;
        C1464280o6B c1464280o6BLIZ;
        String strLIZIZ3;
        C1467750oBm c1467750oBmLJIJJLI;
        InterfaceC1162204Zt<String> interfaceC1162204ZtRl1;
        String value3;
        C1467750oBm c1467750oBmLJIJJLI2;
        String string;
        InterfaceC1162204Zt<String> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtJl1;
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        C1464280o6B c1464280o6BLIZ2 = gameItem.LIZ();
        if (c1464280o6BLIZ2 != null) {
            jLJIILL = c1464280o6BLIZ2.LJIILL();
        } else {
            jLJIILL = 0;
        }
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZ = LivePluginProperties.LIVE_BROADCAST_PAGE_START_TIME.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        map.put("time_from_start", String.valueOf((jCurrentTimeMillis - lLIZ.longValue()) / 1000));
        map.put("game_id", String.valueOf(jLJIILL));
        map.put("game_name", gameItem.b);
        C1464280o6B c1464280o6BLIZ3 = gameItem.LIZ();
        String str3 = "";
        if (c1464280o6BLIZ3 == null || (strLIZIZ = c1464280o6BLIZ3.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        map.put("game_app_id", strLIZIZ);
        map.put("program_name", gameItem.b);
        map.put("guide_type", "no");
        map.put("user_type", "anchor");
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ == null || (interfaceC1162204ZtJl1 = c1462970o44LIZ.jl1()) == null || (value = interfaceC1162204ZtJl1.getValue()) == null) {
            value = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("source_type", value);
        C1464280o6B c1464280o6BLIZ4 = gameItem.LIZ();
        if (c1464280o6BLIZ4 == null || (strLIZIZ2 = c1464280o6BLIZ4.LIZIZ()) == null) {
            strLIZIZ2 = "";
        }
        InteractGameContext.o.getClass();
        if (InteractGameContext.Companion.LJIIIIZZ()) {
            if (InteractGameContext.Companion.LJIIIZ(strLIZIZ2)) {
                str2 = "3";
            } else {
                str2 = "2";
            }
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("click_status_type", str2);
        map.put("game_type", String.valueOf(gameItem.a));
        C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
        if (c1462970o44LIZ2 == null || (interfaceC1162204ZtIl1 = c1462970o44LIZ2.il1()) == null || (value2 = interfaceC1162204ZtIl1.getValue()) == null) {
            value2 = "all_used";
        }
        map.put("click_position", value2);
        map.put("source", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource());
        C1461020o0v c1461020o0v = InteractID.Companion;
        int i = gameItem.a;
        c1461020o0v.getClass();
        if (C1461020o0v.LIZ(C1461020o0v.LIZIZ(i))) {
            C1464280o6B c1464280o6BLIZ5 = gameItem.LIZ();
            if ((c1464280o6BLIZ5 == null || (strLIZIZ3 = c1464280o6BLIZ5.LIZIZ()) == null) && ((c1464280o6BLIZ = gameItem.LIZ()) == null || (c1467750oBmLJIJJLI = c1464280o6BLIZ.LJIJJLI()) == null || (strLIZIZ3 = c1467750oBmLJIJJLI.LIZ) == null)) {
                strLIZIZ3 = "";
            }
            map.put("program_id", strLIZIZ3);
            map.put("program_type", C1462070o2c.LJIIL(C1461020o0v.LIZIZ(gameItem.a)));
            if (str != null) {
                if (Intrinsics.areEqual(str, "tab")) {
                    str = "game_tab";
                }
                map.put("source", str);
            }
            C1464280o6B c1464280o6BLIZ6 = gameItem.LIZ();
            if (c1464280o6BLIZ6 != null && (c1467750oBmLJIJJLI2 = c1464280o6BLIZ6.LJIJJLI()) != null) {
                String str4 = c1467750oBmLJIJJLI2.LJ;
                if (str4 == null) {
                    str4 = "";
                }
                map.put("task_id", str4);
                Integer num = c1467750oBmLJIJJLI2.LJIILJJIL;
                if (num == null || (string = num.toString()) == null) {
                    string = "";
                }
                map.put("bid_type", string);
            }
            C1462970o44 c1462970o44LIZ3 = C1929407aL.LIZ();
            if (c1462970o44LIZ3 != null && (interfaceC1162204ZtRl1 = c1462970o44LIZ3.rl1()) != null && (value3 = interfaceC1162204ZtRl1.getValue()) != null) {
                str3 = value3;
            }
            map.put("search_word", str3);
        }
        if (gameItem.a == InteractID.KTV.getValue() || gameItem.a == InteractID.InteractiveSong.getValue()) {
            String currentFunctionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
            if (currentFunctionType2 != null && currentFunctionType2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String functionType2 = "live";
            if (z) {
                currentFunctionType = "live";
            } else {
                currentFunctionType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
            }
            String functionType22 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
            if (functionType22 != null && functionType22.length() != 0) {
                functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
            }
            map.put("live_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLiveTypeForLog());
            map.put("function_type", currentFunctionType);
            map.put("function_type2", functionType2);
        }
        C1464280o6B c1464280o6BLIZ7 = gameItem.LIZ();
        if (c1464280o6BLIZ7 != null) {
            iLJI = c1464280o6BLIZ7.LJI();
        } else {
            iLJI = 0;
        }
        map.put("game_category", LIZIZ(iLJI));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_game_click", map, Room.class);
    }

    public static void LIZLLL(Long l, String str, String gameCategory, String buttonClicked) {
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        Intrinsics.checkNotNullParameter(buttonClicked, "buttonClicked");
        C2359291HGy.LIZLLL().sendLog("livesdk_interact_game_certification_selection", MapsKt__MapsKt.mapOf(TuplesKt.to("game_id", String.valueOf(l)), TuplesKt.to("game_name", String.valueOf(str)), TuplesKt.to("game_category", gameCategory), TuplesKt.to("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()), TuplesKt.to("button_clicked", buttonClicked)), Room.class);
    }

    public static void LJFF(String gameName, String gameId, String failType, String gameCategory, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(failType, "failType");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("game_name", gameName);
        pairArr[1] = TuplesKt.to("game_id", gameId);
        pairArr[2] = TuplesKt.to("fail_type", failType);
        pairArr[3] = TuplesKt.to("game_category", gameCategory);
        if (z) {
            str = "anchor";
        } else {
            str = "audience";
        }
        pairArr[4] = TuplesKt.to("user_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_game_pay_fail", MapsKt__MapsKt.mutableMapOf(pairArr), Room.class, C274780Aj3.class);
    }

    public static void LJ(String gameName, String gameId, String failType, String gameCategory, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(failType, "failType");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        if (z) {
            str = "livesdk_anchor_game_launch_fail";
        } else {
            str = "livesdk_audience_game_launch_fail";
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_name", gameName), TuplesKt.to("game_id", gameId), TuplesKt.to("fail_type", failType), TuplesKt.to("game_category", gameCategory));
        if (!z) {
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            mapMutableMapOf.put("user_id", currentUserIdStr);
        }
        mapMutableMapOf.put("miniplugin_live_scene_type", String.valueOf(C1951107dq.LIZ()));
        C2359291HGy.LIZLLL().sendLog(str, mapMutableMapOf, Room.class, C274780Aj3.class);
    }

    public static void LIZJ(long j, String gameName, String gameCategory, String result, String authScope, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(authScope, "authScope");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("game_id", String.valueOf(j));
        pairArr[1] = TuplesKt.to("game_name", gameName);
        pairArr[2] = TuplesKt.to("game_category", gameCategory);
        pairArr[3] = TuplesKt.to("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        if (Intrinsics.areEqual(authScope, "scope.userInfo")) {
            authScope = "user_info";
        }
        pairArr[4] = TuplesKt.to("certification_mode", authScope);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[5] = TuplesKt.to("if_apply_first_time", str);
        int iHashCode = result.hashCode();
        if (iHashCode != -1738800519) {
            if (iHashCode != -266960777) {
                if (iHashCode == 3548 && result.equals("ok")) {
                    result = "success";
                }
            } else if (result.equals("userDeny")) {
                result = "user_decline";
            }
        } else if (result.equals("sysDeny")) {
            result = "system_decline";
        }
        pairArr[6] = TuplesKt.to("request_result", result);
        iLiveLoggerLIZLLL.sendLog("livesdk_little_game_authorize_result", MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }
}
