package com.bytedance.android.gamecp.live_impl.card;

import X.C19552811Vb;
import X.C19610911hI;
import X.C19698711vS;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePropIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS71S1000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamePromoteCardLogger {
    public static long LIZ = -1;
    public static long LIZIZ = -1;
    public static String LIZJ = "";

    public static void LIZ(GameIntroduceCardItem gameIntroduceCardItem) {
        String strLIZIZ;
        String strLIZ;
        String type;
        IntroduceShowType introduceShowType;
        long jCurrentTimeMillis = 0;
        if (LIZ > 0) {
            jCurrentTimeMillis = (System.currentTimeMillis() - LIZ) / 1000;
        }
        Pair[] pairArr = new Pair[5];
        if (gameIntroduceCardItem == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = C19698711vS.LIZIZ(gameIntroduceCardItem);
        }
        boolean z = false;
        pairArr[0] = TuplesKt.to("game_name", strLIZIZ);
        if (gameIntroduceCardItem == null) {
            strLIZ = "";
        } else {
            strLIZ = C19698711vS.LIZ(gameIntroduceCardItem);
        }
        pairArr[1] = TuplesKt.to("game_id", strLIZ);
        pairArr[2] = TuplesKt.to("user_id", HostProxy.getHostService().getUserService().getCurUserId());
        pairArr[3] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis));
        if (gameIntroduceCardItem == null || (introduceShowType = gameIntroduceCardItem.g) == null || (type = introduceShowType.getType()) == null) {
            type = "";
        }
        pairArr[4] = TuplesKt.to("show_type", type);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        int currentScene = HostProxy.getHostService().getLiveService().getCurrentScene();
        HostProxy.getHostService().getLiveService().putFunctionTypeToLogMap(mapMutableMapOf, currentScene);
        if (currentScene == 0 && LIZJ.length() > 0) {
            mapMutableMapOf.put("function_type", LIZJ);
            LIZJ = "";
        }
        if (gameIntroduceCardItem != null && gameIntroduceCardItem.e == IntroduceCardType.GAME.getType()) {
            z = true;
        }
        if (z) {
            C19552811Vb.LIZ(C19698711vS.LIZ(gameIntroduceCardItem), mapMutableMapOf, new ALambdaS71S1000000_20("livesdk_game_promote_user_ad_passive_duration", 2));
        } else {
            C19552811Vb.LJI("livesdk_game_promote_user_ad_passive_duration", new String[]{"Room", "PageSourceLog"}, mapMutableMapOf);
        }
    }

    public static void LIZJ(GameIntroduceCardItem gameIntroduceCardItem, int i) {
        String strLIZ;
        String strLIZIZ;
        String str;
        GamePropIntroduceCardItem gamePropIntroduceCardItem;
        String str2;
        GamePropIntroduceCardItem gamePropIntroduceCardItem2;
        JSONObject jSONObject = new JSONObject();
        String str3 = "";
        if (gameIntroduceCardItem == null) {
            strLIZ = "";
        } else {
            strLIZ = C19698711vS.LIZ(gameIntroduceCardItem);
        }
        jSONObject.put("game_id", strLIZ);
        if (gameIntroduceCardItem == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = C19698711vS.LIZIZ(gameIntroduceCardItem);
        }
        jSONObject.put("game_name", strLIZIZ);
        if (gameIntroduceCardItem == null || (gamePropIntroduceCardItem2 = gameIntroduceCardItem.i) == null || (str = gamePropIntroduceCardItem2.f) == null) {
            str = "";
        }
        jSONObject.put("prop_id", str);
        if (gameIntroduceCardItem != null && (gamePropIntroduceCardItem = gameIntroduceCardItem.i) != null && (str2 = gamePropIntroduceCardItem.e) != null) {
            str3 = str2;
        }
        jSONObject.put("prop_name", str3);
        jSONObject.put("use_animation_queue", ProfileManager.VERSION);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("active", i);
        jSONObject2.put("duration", String.valueOf((System.currentTimeMillis() - LIZIZ) / 1000));
        C19610911hI.LIZJ(1301, jSONObject, jSONObject2);
    }

    public static void LIZIZ(GameIntroduceCardItem gameIntroduceCardItem, String failReason) {
        String strLIZIZ;
        String strLIZ;
        String type;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString;
        IntroduceShowType introduceShowType;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        Pair[] pairArr = new Pair[6];
        String str = "";
        if (gameIntroduceCardItem == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = C19698711vS.LIZIZ(gameIntroduceCardItem);
        }
        pairArr[0] = TuplesKt.to("game_name", strLIZIZ);
        if (gameIntroduceCardItem == null) {
            strLIZ = "";
        } else {
            strLIZ = C19698711vS.LIZ(gameIntroduceCardItem);
        }
        pairArr[1] = TuplesKt.to("game_id", strLIZ);
        pairArr[2] = TuplesKt.to("user_id", HostProxy.getHostService().getUserService().getCurUserId());
        pairArr[3] = TuplesKt.to("show_time", "live");
        if (gameIntroduceCardItem == null || (introduceShowType = gameIntroduceCardItem.g) == null || (type = introduceShowType.getType()) == null) {
            type = "";
        }
        pairArr[4] = TuplesKt.to("show_type", type);
        pairArr[5] = TuplesKt.to("fail_reason", failReason);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.put("if_clear_mode", HostProxy.getHostService().getLiveService().getIfClearModeValueWithIntroCardShow());
        if (gameIntroduceCardItem != null) {
            try {
                String introduceCardNew = gameIntroduceCardItem.getIntroduceCardNew();
                if (introduceCardNew != null && (jSONObjectOptJSONObject = new JSONObject(introduceCardNew).optJSONObject("game_info")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("download_info")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("android_info")) != null && (strOptString = jSONObjectOptJSONObject3.optString("download_extra")) != null) {
                    String strOptString2 = new JSONObject(strOptString).optString("TraceID");
                    if (strOptString2 != null) {
                        str = strOptString2;
                    }
                }
                mapMutableMapOf.put("trace_id", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.gam14", "gtra1id", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        HostProxy.getHostService().getLiveService().putFunctionTypeToLogMap(mapMutableMapOf, HostProxy.getHostService().getLiveService().getCurrentScene());
        C19552811Vb.LJI("livesdk_game_promote_user_ad_show_fail", new String[]{"Room", "PageSourceLog", "LiveAdLog"}, mapMutableMapOf);
    }
}
