package X;

import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GWA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GWA extends NativeCommon {
    public long LIZ;
    public String LIZIZ = "web";
    public final JSONObject LIZJ = new JSONObject();
    public final JSONObject LIZLLL = new JSONObject();

    @Override // com.bytedance.android.monitorV2.entity.NativeCommon, com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jSONObject) throws JSONException {
        super.fillInJsonObject(jSONObject);
        JsonUtils.safePut(jSONObject, "js_dependency_version", "2.2.1");
        JsonUtils.safePut(jSONObject, "webview_type", this.LIZIZ);
        JsonUtils.deepCopy(jSONObject, this.LIZJ);
        JsonUtils.deepCopy(jSONObject, this.LIZLLL);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("debug_context");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            JsonUtils.safePut(jSONObject, "debug_context", jSONObjectOptJSONObject);
        }
        JsonUtils.safePut(jSONObjectOptJSONObject, "is_ttweb_enable", String.valueOf(((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIILIIL()));
    }
}
