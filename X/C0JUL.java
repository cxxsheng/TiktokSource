package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0JUL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JUL {
    public final Integer LIZ;
    public final JSONArray LIZIZ;
    public final JSONArray LIZJ;
    public final Long LIZLLL;
    public final JSONArray LJ;

    public C0JUL(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("count", Integer.class);
        if (param instanceof Integer) {
            this.LIZ = (Integer) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("mediaType", JSONArray.class);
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
        Object param4 = apiInvokeInfo.getParam("maxDuration", Long.class);
        if (param4 instanceof Long) {
            this.LIZLLL = (Long) param4;
        } else {
            this.LIZLLL = null;
        }
        Object param5 = apiInvokeInfo.getParam("sizeType", JSONArray.class);
        if (param5 instanceof JSONArray) {
            this.LJ = (JSONArray) param5;
        } else {
            this.LJ = null;
        }
    }
}
