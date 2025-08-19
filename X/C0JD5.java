package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0JD5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JD5 {
    public final JSONArray LIZ;

    public C0JD5(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("menus", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZ = (JSONArray) param;
        } else {
            this.LIZ = null;
        }
    }
}
