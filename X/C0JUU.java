package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0JUU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JUU {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONArray LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;

    public C0JUU(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("cameraPosition", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("finishButtonText", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("mediaType", JSONArray.class);
        if (param3 instanceof JSONArray) {
            this.LIZJ = (JSONArray) param3;
        } else {
            this.LIZJ = null;
        }
        Object param4 = apiInvokeInfo.getParam("sizeType", String.class);
        if (param4 instanceof String) {
            this.LIZLLL = (String) param4;
        } else {
            this.LIZLLL = null;
        }
        Object param5 = apiInvokeInfo.getParam("maxVideoDuration", Integer.class);
        if (param5 instanceof Integer) {
            this.LJ = (Integer) param5;
        } else {
            this.LJ = null;
        }
        Object param6 = apiInvokeInfo.getParam("minVideoDuration", Integer.class);
        if (param6 instanceof Integer) {
            this.LJFF = (Integer) param6;
        } else {
            this.LJFF = null;
        }
    }
}
