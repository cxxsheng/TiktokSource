package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796040wjH {
    public final JSONArray LIZ;
    public final JSONObject LIZIZ;

    public C1796040wjH(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("urls", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZ = (JSONArray) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("params", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZIZ = (JSONObject) param2;
        } else {
            this.LIZIZ = null;
        }
    }
}
