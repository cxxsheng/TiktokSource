package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804070wwE {
    public final JSONObject LIZ;

    public C1804070wwE(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("data", JSONObject.class);
        if (param instanceof JSONObject) {
            this.LIZ = (JSONObject) param;
        } else {
            this.LIZ = null;
        }
    }
}
