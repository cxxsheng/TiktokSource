package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I5T, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5T {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static String LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;

    public static void onEvent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wifi_to_cellular_result", LIZ);
            jSONObject.put("cellular_to_wifi_result", LIZIZ);
            jSONObject.put("errorMsg", LIZJ);
            jSONObject.put("start_switch_cellular_timestamp", LIZLLL);
            jSONObject.put("finish_switch_cellular_timestamp", LJ);
            jSONObject.put("release_cellular_timestamp", LJFF);
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("cdid", C1G1S.LJ);
            long j = LJ - LIZLLL;
            if (j < 0) {
                j = -1;
            }
            jSONObject.put("wifi_switch_cellular_duration", j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ent1.WifiMobileSwitchMonitor", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC445720HTb interfaceC445720HTbLJII = C1G1S.LJII();
        if (interfaceC445720HTbLJII != null) {
            interfaceC445720HTbLJII.onEvent("mobile_wifi_switch_event", jSONObject);
        }
        if (C1G1S.LJIIIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobile_wifi_switch_event, ");
            sb.append(jSONObject);
            C444500HOj.LIZIZ(StringBuilderCache.release(sb));
        }
    }
}
