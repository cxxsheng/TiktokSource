package X;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import org.json.JSONObject;

/* renamed from: X.0zZB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905100zZB {
    public final String LIZ;

    public C1905100zZB(String str) {
        this.LIZ = str;
    }

    public final void LIZ(int i, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", String.valueOf(i));
        jSONObject.put("resource_url", str);
        jSONObject.put("message", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("virtual_aid", this.LIZ);
        HybridMultiMonitor.getInstance().customReport(str, "", "alpha_video_runtime_error", jSONObject, null, null, jSONObject2, 2);
    }
}
