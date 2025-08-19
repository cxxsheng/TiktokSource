package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0JUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497050JUm {
    public final Long LIZ;
    public final JSONArray LIZIZ;

    public C497050JUm(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("maxDuration", Long.class);
        if (param instanceof Long) {
            this.LIZ = (Long) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("sourceType", JSONArray.class);
        if (param2 instanceof JSONArray) {
            this.LIZIZ = (JSONArray) param2;
        } else {
            this.LIZIZ = null;
        }
    }
}
