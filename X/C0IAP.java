package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IAP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAP {
    public static long LIZ = -1;
    public static long LIZIZ = -1;
    public static long LIZJ = -1;
    public static long LIZLLL = -1;

    public static void onEvent() throws JSONException {
        if (C0IAC.LIZLLL.nextInt(100) < C0IBQ.LIZLLL) {
            Logger.debug();
            C0I94 c0i94 = C0I92.LJIJI;
            if (c0i94 == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("params_for_special", "uc_login");
                long j = LIZIZ;
                if (j > 0) {
                    long j2 = LIZ;
                    if (j2 > 0) {
                        jSONObject.putOpt("sdk_init_to_start_time", Long.valueOf(j - j2));
                    }
                }
                long j3 = LIZLLL;
                if (j3 > 0) {
                    long j4 = LIZJ;
                    if (j4 > 0) {
                        jSONObject.putOpt("pre_handle_dtrait_time", Long.valueOf(j3 - j4));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.mo.DTraitTimeMonitorEvent", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            }
            c0i94.onDeviceRegisterEvent("dtrait_time", jSONObject);
            LIZ = -1L;
            LIZIZ = -1L;
            LIZJ = -1L;
            LIZLLL = -1L;
        }
    }
}
