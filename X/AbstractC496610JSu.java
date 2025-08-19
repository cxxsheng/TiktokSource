package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC496610JSu extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C496620JSv c496620JSv, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackExtractFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "页面信息处理失败", 21102, 2, "F").build());
    }

    public final void callbackKeyIsNull() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "crypto不为空的时候，key为空", 21103, 3, "F").build());
    }

    public final void callbackSettingSwitchOff() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Settings 拒绝", 21101, 1, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C496620JSv c496620JSv = new C496620JSv(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c496620JSv.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c496620JSv, apiInvokeInfo);
        }
    }

    public AbstractC496610JSu(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
