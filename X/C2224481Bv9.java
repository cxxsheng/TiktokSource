package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.1Bv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224481Bv9 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONArray LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final String LJI;

    public C2224481Bv9(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("fd", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "fd");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "fd", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("data", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
        if (param3 instanceof JSONArray) {
            this.LIZLLL = (JSONArray) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("offset", Long.class);
        if (param4 instanceof Long) {
            this.LJ = (Long) param4;
        } else {
            this.LJ = 0L;
        }
        Object param5 = apiInvokeInfo.getParam("length", Long.class);
        if (param5 instanceof Long) {
            this.LJFF = (Long) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("encoding", String.class);
        if (param6 instanceof String) {
            this.LJI = (String) param6;
        } else {
            this.LJI = "utf-8";
        }
        String str = this.LJI;
        if (str != null && !str.equals("ascii") && !this.LJI.equals("base64") && !this.LJI.equals("binary") && !this.LJI.equals("hex") && !this.LJI.equals("ucs2") && !this.LJI.equals("ucs-2") && !this.LJI.equals("utf16le") && !this.LJI.equals("utf-16le") && !this.LJI.equals("utf-8") && !this.LJI.equals("utf8") && !this.LJI.equals("latin1")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "encoding");
        }
    }
}
