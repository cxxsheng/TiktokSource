package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.1C0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227581C0j {
    public final JSONArray LIZ;

    public C2227581C0j(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("prefetchIds", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZ = (JSONArray) param;
        } else {
            this.LIZ = null;
        }
    }
}
