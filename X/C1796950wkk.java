package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.0wkk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796950wkk {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C1796950wkk(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        }
    }
}
