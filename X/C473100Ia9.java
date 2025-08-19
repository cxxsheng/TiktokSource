package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0Ia9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473100Ia9 {
    public final ApiCallbackData LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final Integer LIZLLL;

    public C473100Ia9(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("toolBarVisible", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZIZ = (Boolean) param;
        } else {
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("statusBarVisible", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZJ = (Boolean) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("webviewId", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
            return;
        }
        if (param3 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "webviewId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "webviewId", "Integer");
        }
        this.LIZLLL = null;
    }
}
