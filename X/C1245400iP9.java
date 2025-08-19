package X;

import com.bytedance.timonbase.report.TMDataCollector;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iP9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245400iP9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", str);
        TMDataCollector.INSTANCE.reportMonitorEvent("timon_log_error", jSONObject, null, null, 0, false);
    }
}
