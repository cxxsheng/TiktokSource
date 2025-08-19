package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.1Eux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300801Eux {
    public final JSONArray LIZ;

    public C2300801Eux(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("logs", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZ = (JSONArray) param;
        } else {
            this.LIZ = null;
        }
    }
}
