package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0whF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1794780whF extends AbsSyncApiHandler {
    public abstract ApiCallbackData handleApi(C1794770whE c1794770whE, ApiInvokeInfo apiInvokeInfo);

    public final ApiCallbackData buildClientNotFetchSetting() {
        return ApiCallbackData.Builder.createFail(getApiName(), "client not fetch setting", 21100).build();
    }

    public final ApiCallbackData buildNoTargetFieldSettingData() {
        return ApiCallbackData.Builder.createFail(getApiName(), "no target field setting data", 21101).build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1794770whE c1794770whE = new C1794770whE(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1794770whE.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c1794770whE, apiInvokeInfo);
    }

    public AbstractC1794780whF(IApiRuntimeBase iApiRuntimeBase, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntimeBase, apiInfoEntity);
    }
}
