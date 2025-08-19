package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445710HTa {
    public static boolean LIZ = false;
    public static String LIZIZ = "";
    public static String LIZJ;

    public static void onEvent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", LIZ);
            jSONObject.put("network_status", LIZJ);
            jSONObject.put("error_msg", LIZIZ);
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("cdid", C1G1S.LJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ent1.MobileNetworkStatusMonitor", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC445720HTb interfaceC445720HTbLJII = C1G1S.LJII();
        if (interfaceC445720HTbLJII != null) {
            interfaceC445720HTbLJII.onEvent("mobile_network_status_event", jSONObject);
        }
        if (C1G1S.LJIIIZ()) {
            C444500HOj.LIZIZ("mobile_network_status_event, " + jSONObject);
        }
    }
}
