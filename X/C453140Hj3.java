package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0Hj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453140Hj3 {
    public static boolean LIZ = false;
    public static String LIZIZ = "";
    public static int LIZJ = -1000;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;

    public static void onEvent() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_request", LJFF);
            jSONObject.put("is_free_state", LIZLLL);
            jSONObject.put("is_mobile_type", LJ);
            jSONObject.put("result", LIZ);
            jSONObject.put("error_msg", LIZIZ);
            jSONObject.put("sim_card_type", LIZJ);
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("cdid", C1G1S.LJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ent1.MobileQueryFlowMonitor", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC445720HTb interfaceC445720HTbLJII = C1G1S.LJII();
        if (interfaceC445720HTbLJII != null) {
            interfaceC445720HTbLJII.onEvent("mobile_query_flow_event", jSONObject);
        }
        if (C1G1S.LJIIIZ()) {
            C444500HOj.LIZIZ("mobile_query_flow_event, " + jSONObject);
        }
    }
}
