package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226071Bxi {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C2226071Bxi(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("url", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "url");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "url", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "url");
        }
        Object param2 = apiInvokeInfo.getParam("channel", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "channel");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "channel", "String");
            }
            this.LIZJ = null;
        }
        String str2 = this.LIZJ;
        if (str2 != null && !str2.equals("wechat") && !this.LIZJ.equals("alipay")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "channel");
        }
    }
}
