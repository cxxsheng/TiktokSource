package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465270I6g {
    public static boolean LIZ;
    public static String LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static String LJ;

    public static void onEvent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            long j = LIZLLL - LIZJ;
            if (j <= 0) {
                j = -1;
            }
            jSONObject.put("duration", j);
            jSONObject.put("result", LIZ);
            jSONObject.put("errorMsg", LIZIZ);
            jSONObject.put("data", LJ);
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("cdid", C1G1S.LJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ent1.MobileGetTokenMonitor", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC445720HTb interfaceC445720HTbLJII = C1G1S.LJII();
        if (interfaceC445720HTbLJII != null) {
            interfaceC445720HTbLJII.onEvent("mobile_get_token_event", jSONObject);
        }
        if (C1G1S.LJIIIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobile_get_token_event, ");
            sb.append(jSONObject);
            C444500HOj.LIZIZ(StringBuilderCache.release(sb));
        }
    }
}
