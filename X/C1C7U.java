package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1C7U, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C7U {
    public final Integer LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;

    public C1C7U(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("size", Integer.class);
        if (param instanceof Integer) {
            this.LIZ = (Integer) param;
        } else {
            this.LIZ = 819200;
        }
        Object param2 = apiInvokeInfo.getParam("src", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("definition", JSONObject.class);
        if (param3 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param3;
        } else {
            this.LIZJ = null;
        }
        Object param4 = apiInvokeInfo.getParam("xToutiao", JSONObject.class);
        if (param4 instanceof JSONObject) {
            this.LIZLLL = (JSONObject) param4;
        } else {
            this.LIZLLL = null;
        }
    }
}
