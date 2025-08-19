package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0wsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801880wsh {
    public final JSONArray LIZ;

    public C1801880wsh(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("tmplIds", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZ = (JSONArray) param;
        } else {
            this.LIZ = null;
        }
    }
}
