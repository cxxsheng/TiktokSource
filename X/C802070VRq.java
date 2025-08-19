package X;

import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: X.0VRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802070VRq {
    public static JSONObject LIZ;
    public static boolean LIZIZ;
    public static final C444940HQb LIZJ = new C444940HQb(new HashSet(Arrays.asList("/passport/device/trust_users/", "/passport/device/one_login/")), true);

    public static void LIZ() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLJFF;
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig != null && (jSONObjectLJFF = ((C803780VYf) C803780VYf.LJIIIIZZ(tTAccountConfig.getApplicationContext())).LJFF()) != null) {
            jSONObjectOptJSONObject = jSONObjectLJFF.optJSONObject("sec_user_id_guard_config");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (LIZ != jSONObjectOptJSONObject) {
            LIZ = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject != null) {
                LIZIZ = jSONObjectOptJSONObject.optBoolean("enable_sec_user_id_guard", false);
                LIZJ.LJ(LIZ.optJSONArray("sec_user_id_guard_paths"));
            } else {
                LIZIZ = false;
                LIZJ.LJ(null);
            }
        }
    }
}
