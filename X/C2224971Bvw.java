package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224971Bvw {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C2224971Bvw(ApiInvokeInfo apiInvokeInfo) {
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
        Object param2 = apiInvokeInfo.getParam("fileName", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("fileType", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = "";
        }
        String str = this.LIZLLL;
        if (str != null && !str.equals("") && !this.LIZLLL.equals("doc") && !this.LIZLLL.equals("docx") && !this.LIZLLL.equals("xls") && !this.LIZLLL.equals("xlsx") && !this.LIZLLL.equals("ppt") && !this.LIZLLL.equals("pptx") && !this.LIZLLL.equals("pdf")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "fileType");
        }
    }
}
