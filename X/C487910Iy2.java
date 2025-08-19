package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Iy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487910Iy2 {
    public final JSONArray LIZ;

    public C487910Iy2(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("appList", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZ = (JSONArray) param;
        } else {
            this.LIZ = null;
        }
        boolean z = apiInvokeInfo.getParam("extraData", JSONObject.class) instanceof JSONObject;
    }
}
