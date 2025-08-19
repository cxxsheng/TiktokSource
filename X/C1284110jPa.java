package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284110jPa implements InterfaceC1283950jPK {
    public final JSONArray LIZ;

    @Override // X.InterfaceC1283950jPK
    public final String getLogType() {
        return "tracing";
    }

    @Override // X.InterfaceC1283950jPK
    public final boolean isValid() {
        return true;
    }

    @Override // X.InterfaceC1283950jPK
    public final JSONObject toJsonObject() throws JSONException {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("wrapper_array_data", this.LIZ);
            jSONObjectPut.put("log_type", "tracing");
            jSONObjectPut.put("wrapper_type_description", 1);
            return jSONObjectPut;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.uti.BatchLogWrapUtils", "wrapData", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C1284110jPa(JSONArray jSONArray) {
        this.LIZ = jSONArray;
    }

    public C1284110jPa(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        this.LIZ = jSONArray;
    }
}
