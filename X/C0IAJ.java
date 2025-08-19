package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IAJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAJ {
    public static boolean LIZ = false;
    public static String LIZIZ = "";
    public static long LIZJ = -2147483648L;
    public static String LIZLLL;

    public static void onEvent() throws JSONException {
        Logger.debug();
        C0I94 c0i94 = C0I92.LJIJI;
        if (c0i94 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("result", Boolean.valueOf(LIZ));
            jSONObject.putOpt("duration", Long.valueOf(LIZJ + C0IAC.LIZIZ("01_collect_dtrait_map ")));
            jSONObject.putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, LIZIZ);
            jSONObject.putOpt("params_for_special", "uc_login");
            jSONObject.putOpt("error", LIZLLL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.mo.DTraitPlainEvent", "tjson", "java/lang/Exception", ProfileManager.VERSION);
        }
        c0i94.onDeviceRegisterEvent("dtrait_plaintext", jSONObject);
        LIZ = false;
        LIZIZ = "";
        LIZJ = -2147483648L;
        LIZLLL = "";
    }
}
