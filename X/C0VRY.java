package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.account.TTAccountInit;
import org.json.JSONObject;

/* renamed from: X.0VRY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRY {
    public static JSONObject LIZ;
    public static final C801920VRb LIZIZ;
    public static C801920VRb LIZJ;

    static {
        C801920VRb c801920VRb = new C801920VRb();
        LIZIZ = c801920VRb;
        LIZJ = c801920VRb;
    }

    public static boolean LIZ() {
        JSONObject jSONObjectOptJSONObject;
        C801920VRb c801920VRb = LIZIZ;
        LIZJ = c801920VRb;
        JSONObject jSONObjectLJFF = C803780VYf.LJIIIIZZ(TTAccountInit.getConfig().getApplicationContext()).LJFF();
        if (jSONObjectLJFF != null) {
            jSONObjectOptJSONObject = jSONObjectLJFF.optJSONObject("auth_expiation_config");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (LIZ != jSONObjectOptJSONObject) {
            LIZ = jSONObjectOptJSONObject;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("auth_expiation_config = ");
            sb.append(LIZ);
            C0VYC.LIZ("AuthExpirationConfigMan", StringBuilderCache.release(sb));
            JSONObject jSONObject = LIZ;
            if (jSONObject != null) {
                c801920VRb.LIZ = jSONObject.optBoolean("enable", false);
            } else {
                c801920VRb.LIZ = false;
            }
        }
        return LIZJ.LIZ;
    }
}
