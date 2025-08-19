package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11gH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19604611gH {
    public static final String LIZ(String followUserId) {
        Intrinsics.checkNotNullParameter(followUserId, "followUserId");
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), LIZIZ(followUserId));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static final Map<String, String> LIZIZ(String followUserId) {
        C19604711gI c19604711gI;
        int i;
        String strLJFF;
        String strLJII;
        String str;
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(followUserId, "followUserId");
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        C0IQF c0iqfLJIIIIZZ = GamecpTracker.LJIIIIZZ(C19712811xj.class);
        String strLJ = null;
        jsonElement = null;
        JsonElement jsonElement = null;
        if (c0iqfLJIIIIZZ instanceof C19604711gI) {
            c19604711gI = (C19604711gI) c0iqfLJIIIIZZ;
        } else {
            c19604711gI = null;
        }
        HashMap map = new HashMap();
        C19617511iM c19617511iM = GameDetailTrackV2.LIZ;
        if (c19617511iM != null) {
            i = c19617511iM.e;
        } else {
            i = 0;
        }
        map.putAll(C19602411fv.LIZ(i, false));
        if (c19604711gI != null) {
            strLJFF = c19604711gI.LJFF();
        } else {
            strLJFF = null;
        }
        map.put("promote_scene", strLJFF);
        if (c19604711gI != null) {
            strLJII = c19604711gI.LJII();
        } else {
            strLJII = null;
        }
        map.put("promote_sub_scene", strLJII);
        if (c19604711gI != null) {
            try {
                JsonParser jsonParser = C19776212Iz.LIZLLL;
                Map<String, String> map2 = c19604711gI.LIZ;
                if (map2 == null || (str = map2.get("promote_scene_sub")) == null) {
                    str = "{}";
                }
                JsonElement jsonElement2 = jsonParser.parse(str);
                if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                    jsonElement = asJsonObject.get("activity_id");
                }
                strLJ = C19604711gI.LJ(jsonElement);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.fi.biz2", "gpro6acid", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("BizInfoFilter", e.toString());
                strLJ = "";
            }
        }
        map.put("game_promote_activity_id", strLJ);
        map.put("to_user_id", followUserId);
        map.put("enter_from", "promote_detail_account_banner");
        map.put("event_page", "promote_detail_account_banner");
        return map;
    }
}
