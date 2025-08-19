package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0JPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495670JPe {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public C495670JPe(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("containerId", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = "";
        }
        Object param2 = apiInvokeInfo.getParam("params", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZIZ = (JSONObject) param2;
        } else {
            this.LIZIZ = null;
        }
    }
}
