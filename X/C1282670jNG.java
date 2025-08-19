package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jNG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282670jNG {
    public static volatile C1282670jNG LIZ;

    public static JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC1270210j3A interfaceC1270210j3A = (InterfaceC1270210j3A) C1283360jON.LIZ(InterfaceC1270210j3A.class);
            jSONObject.put("process_usage", interfaceC1270210j3A.getCpuRate());
            jSONObject.put("stat_speed", interfaceC1270210j3A.getCpuSpeed());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.PerfDataCenter", "getCpuInfo", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
