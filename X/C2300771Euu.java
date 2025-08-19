package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Euu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300771Euu {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final JSONArray LJFF;
    public final JSONObject LJI;
    public final JSONObject LJII;
    public final JSONObject LJIIIIZZ;

    public C2300771Euu(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("apiName", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("instanceId", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("callbackId", String.class);
        if (param3 instanceof String) {
            this.LIZJ = (String) param3;
        } else {
            this.LIZJ = null;
        }
        Object param4 = apiInvokeInfo.getParam("invokeId", String.class);
        if (param4 instanceof String) {
            this.LIZLLL = (String) param4;
        } else {
            this.LIZLLL = null;
        }
        Object param5 = apiInvokeInfo.getParam("resultType", String.class);
        if (param5 instanceof String) {
            this.LJ = (String) param5;
        } else {
            this.LJ = null;
        }
        Object param6 = apiInvokeInfo.getParam("callbackParams", JSONArray.class);
        if (param6 instanceof JSONArray) {
            this.LJFF = (JSONArray) param6;
        } else {
            this.LJFF = null;
        }
        Object param7 = apiInvokeInfo.getParam("success", JSONObject.class);
        if (param7 instanceof JSONObject) {
            this.LJI = (JSONObject) param7;
        } else {
            this.LJI = null;
        }
        Object param8 = apiInvokeInfo.getParam("fail", JSONObject.class);
        if (param8 instanceof JSONObject) {
            this.LJII = (JSONObject) param8;
        } else {
            this.LJII = null;
        }
        Object param9 = apiInvokeInfo.getParam("complete", JSONObject.class);
        if (param9 instanceof JSONObject) {
            this.LJIIIIZZ = (JSONObject) param9;
        } else {
            this.LJIIIIZZ = null;
        }
    }
}
