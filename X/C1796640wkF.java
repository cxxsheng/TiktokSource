package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0wkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796640wkF {
    public final Integer LIZ;
    public final JSONArray LIZIZ;
    public final String LIZJ;

    public C1796640wkF(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("fontSize", Integer.class);
        if (param instanceof Integer) {
            this.LIZ = (Integer) param;
        } else {
            this.LIZ = 0;
        }
        Object param2 = apiInvokeInfo.getParam("font", JSONArray.class);
        if (param2 instanceof JSONArray) {
            this.LIZIZ = (JSONArray) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("text", String.class);
        if (param3 instanceof String) {
            this.LIZJ = (String) param3;
        } else {
            this.LIZJ = "";
        }
    }
}
