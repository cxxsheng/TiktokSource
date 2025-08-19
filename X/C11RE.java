package X;

import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11RE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11RE {
    public static final Keva LIZ = Keva.getRepo("reserve_data_migrate_task");
    public static boolean LIZIZ;

    public static void LIZ(JSONArray jSONArray, String str, boolean z) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("count", String.valueOf(jSONArray.length()));
            linkedHashMap.put("games", jSONArray.toString());
            linkedHashMap.put("success", String.valueOf(z));
            if (!z) {
                linkedHashMap.put("failed_reason", str);
            }
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJIFFI(null, "dygame_tech_reserve_data_migrate_end", linkedHashMap);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.res21", "rmig1end", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(String str, String str2, String str3, JSONArray jSONArray) throws JSONException {
        LIZIZ(str, str2, str3, false);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("game_id", str);
        jSONObject.put("game_name", str2);
        jSONObject.put("failed_reason", str3);
        jSONArray.put(jSONObject);
    }

    public static void LIZIZ(String str, String str2, String str3, boolean z) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("game_id", str);
            linkedHashMap.put("game_name", str2);
            linkedHashMap.put("success", String.valueOf(z));
            if (!z) {
                linkedHashMap.put("failed_reason", str3);
            }
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJII("dygame_tech_reserve_data_single_task_end", linkedHashMap);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.res21", "rmig1sintaend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
