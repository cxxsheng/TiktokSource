package X;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.util.JsonUtils;
import org.json.JSONObject;

/* renamed from: X.1GYC, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GYC extends BaseNativeInfo {
    public BaseNativeInfo LIZ;
    public final JSONObject LIZIZ;

    public C1GYC() {
        super("performance");
        this.LIZIZ = new JSONObject();
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jSONObject) {
        JSONObject jsonObject;
        BaseNativeInfo baseNativeInfo = this.LIZ;
        if (baseNativeInfo != null) {
            jsonObject = baseNativeInfo.toJsonObject();
        } else {
            jsonObject = null;
        }
        JsonUtils.deepCopy(jSONObject, jsonObject);
        JsonUtils.deepCopy(jSONObject, this.LIZIZ);
    }
}
