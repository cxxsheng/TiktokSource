package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19mW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21681719mW {
    public final C21682519me LIZ;
    public final List<C21681319mS> LIZIZ;

    public C21681719mW(String defaultReportHost, String defaultReportPath, JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(defaultReportHost, "defaultReportHost");
        Intrinsics.checkNotNullParameter(defaultReportPath, "defaultReportPath");
        this.LIZ = new C21682519me(json.optJSONArray("config_ids"), json.optInt("version", 0));
        this.LIZIZ = new ArrayList();
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("priorities");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    ((ArrayList) this.LIZIZ).add(new C21681319mS(defaultReportHost, defaultReportPath, jSONObjectOptJSONObject));
                }
            }
        }
    }
}
