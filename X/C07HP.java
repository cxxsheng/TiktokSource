package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07HP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HP extends BaseStatelessMethod<JSONObject, JSONObject> {
    public final DataCenter a;

    public C07HP(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) dataCenter.get("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", (String) bool)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) this.a.get("DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH", (String) bool)).booleanValue();
            if (zBooleanValue || zBooleanValue2) {
                jSONObject2.put("data", true);
            }
        }
        return jSONObject2;
    }
}
