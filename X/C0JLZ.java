package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0JLZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JLZ {
    public final JSONObject LIZ;

    public C0JLZ(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("shortcutOptions", JSONObject.class);
        if (param instanceof JSONObject) {
            this.LIZ = (JSONObject) param;
        } else {
            this.LIZ = null;
        }
    }
}
