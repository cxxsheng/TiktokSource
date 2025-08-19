package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.keva.Keva;
import org.json.JSONObject;

/* renamed from: X.0I2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464330I2q {
    public static volatile SharedPreferences LIZ;
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("fastboot", 1);

    public static void LIZIZ(JSONObject jSONObject) {
        SharedPreferences sharedPreferences;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9 = true;
        if (jSONObject.optJSONObject("general") != null) {
            C464340I2r.LIZJ(32, !r1.optBoolean("enable_salvage_log", true));
        }
        JSONObject jSONObjectOptJSONObject = JsonUtils.optJSONObject(jSONObject, "performance_modules", "smooth");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.optInt("block_enable_upload", 0) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            C464340I2r.LIZJ(1, z3);
            if (jSONObjectOptJSONObject.optInt("enable_trace", 0) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            C464340I2r.LIZJ(2, z4);
            if (jSONObjectOptJSONObject.optInt("enable_stack_sampling", 0) == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            C464340I2r.LIZJ(64, z5);
            if (jSONObjectOptJSONObject.optInt("enable_history_message_logging", 0) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            C464340I2r.LIZJ(128, z6);
            C464340I2r.LJ = jSONObjectOptJSONObject.optLong("atrace_tag", 0L);
            C464340I2r.LIZLLL = ((C1284460jQ9.LIZIZ(jSONObject) << 29) & (-536870912)) + (C464340I2r.LIZLLL & 536870911);
            if (jSONObjectOptJSONObject.optInt("enable_socket_total_traffic_collect", 0) == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            C464340I2r.LIZJ(256, z7);
            if (jSONObjectOptJSONObject.optInt("enable_socket_dumpstack_collect", 0) == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            C464340I2r.LIZJ(512, z8);
        }
        JSONObject jSONObjectOptJSONObject2 = JsonUtils.optJSONObject(jSONObject, "performance_modules", "start_trace");
        if (jSONObjectOptJSONObject2 != null) {
            if (jSONObjectOptJSONObject2.optInt("enable_perf_data_collect", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            C464340I2r.LIZJ(4, z);
            if (jSONObjectOptJSONObject2.optInt("enable_lock_data_collect", 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            C464340I2r.LIZJ(8, z2);
            if (jSONObjectOptJSONObject2.optInt("enable_long_sleep_data_collect", 0) != 1) {
                z9 = false;
            }
            C464340I2r.LIZJ(16, z9);
        }
        if ((jSONObjectOptJSONObject != null || jSONObjectOptJSONObject2 != null) && (sharedPreferences = C464340I2r.LIZIZ) != null) {
            sharedPreferences.edit().putInt("monitor_switch_config_first_flag", C464340I2r.LIZLLL).putLong("monitor_switch_config_atrace_flag", C464340I2r.LJ).apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap<java.lang.String, java.lang.Long> LIZ(android.content.Context r44) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C464330I2q.LIZ(android.content.Context):java.util.HashMap");
    }
}
