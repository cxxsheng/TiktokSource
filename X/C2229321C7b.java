package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229321C7b {
    public final ApiCallbackData LIZ;
    public final Boolean LIZIZ;

    public C2229321C7b(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("isClosed", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZIZ = (Boolean) param;
        } else {
            this.LIZIZ = Boolean.FALSE;
        }
        Boolean bool = this.LIZIZ;
        if (bool != null && !bool.equals(Boolean.TRUE) && !this.LIZIZ.equals(Boolean.FALSE)) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "isClosed");
        }
    }
}
