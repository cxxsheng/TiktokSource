package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0JUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496940JUb {
    public final Integer LIZ;
    public final JSONArray LIZIZ;
    public final JSONArray LIZJ;

    public C496940JUb(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("count", Integer.class);
        if (param instanceof Integer) {
            this.LIZ = (Integer) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("sizeType", JSONArray.class);
        if (param2 instanceof JSONArray) {
            this.LIZIZ = (JSONArray) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("sourceType", JSONArray.class);
        if (param3 instanceof JSONArray) {
            this.LIZJ = (JSONArray) param3;
        } else {
            this.LIZJ = null;
        }
    }
}
