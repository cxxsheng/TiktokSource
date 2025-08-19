package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0wyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805450wyS {
    public final ApiCallbackData LIZ;

    public C1805450wyS(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("adUnitId", String.class);
        if (!(param instanceof String)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "adUnitId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "adUnitId", "String");
            }
        }
        boolean z = apiInvokeInfo.getParam("multiton", Boolean.class) instanceof Boolean;
        boolean z2 = apiInvokeInfo.getParam("multitonRewardMsg", JSONArray.class) instanceof JSONArray;
        boolean z3 = apiInvokeInfo.getParam("multitonRewardTimes", Integer.class) instanceof Integer;
        boolean z4 = apiInvokeInfo.getParam("progressTip", Boolean.class) instanceof Boolean;
        boolean z5 = apiInvokeInfo.getParam("minDuration", Integer.class) instanceof Integer;
    }
}
