package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0Iji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479030Iji {
    public final JSONObject LIZ;

    public C479030Iji(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("lifeServiceResult", JSONObject.class);
        if (param instanceof JSONObject) {
            this.LIZ = (JSONObject) param;
        } else {
            this.LIZ = null;
        }
    }
}
