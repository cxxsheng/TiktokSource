package X;

import com.bytedance.keva.Keva;
import org.json.JSONObject;

/* renamed from: X.18TR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TR {
    public static void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        long jOptLong = jSONObject.optLong("hot_show_interval", 0L);
        long jOptLong2 = jSONObject.optLong("hot_req_interval", 0L);
        long jOptLong3 = jSONObject.optLong("hot_leave_interval", 0L);
        long jOptLong4 = jSONObject.optLong("cold_show_interval", 0L);
        long jOptLong5 = jSONObject.optLong("cold_req_interval", 0L);
        Keva repo = Keva.getRepo("splash_keva_repo");
        if (repo == null) {
            return;
        }
        repo.storeLong("hot_show_interval", jOptLong);
        repo.storeLong("hot_req_interval", jOptLong2);
        repo.storeLong("hot_leave_interval", jOptLong3);
        repo.storeLong("cold_show_interval", jOptLong4);
        repo.storeLong("cold_req_interval", jOptLong5);
    }
}
