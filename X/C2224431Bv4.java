package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bv4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224431Bv4 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public C2224431Bv4(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("filePath", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "filePath");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "filePath", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "filePath");
        }
        Object param2 = apiInvokeInfo.getParam("encoding", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = "";
        }
        String str2 = this.LIZJ;
        if (str2 != null && !str2.equals("") && !this.LIZJ.equals("ascii") && !this.LIZJ.equals("base64") && !this.LIZJ.equals("binary") && !this.LIZJ.equals("hex") && !this.LIZJ.equals("ucs2") && !this.LIZJ.equals("ucs-2") && !this.LIZJ.equals("utf16le") && !this.LIZJ.equals("utf-16le") && !this.LIZJ.equals("utf-8") && !this.LIZJ.equals("utf8") && !this.LIZJ.equals("latin1")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "encoding");
        }
        Object param3 = apiInvokeInfo.getParam("position", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
        } else {
            this.LIZLLL = 0;
        }
        Object param4 = apiInvokeInfo.getParam("length", Integer.class);
        if (param4 instanceof Integer) {
            this.LJ = (Integer) param4;
        } else {
            this.LJ = null;
        }
    }
}
