package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1800310wqA extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1800320wqB c1800320wqB, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackInvalidValue() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "The value of 'interval' is too small. It must be >= 50.", 21401, 1, "").build());
    }

    public final void callbackSensorDisable() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "sensor disable", 21402, 2, "").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new C1800320wqB(apiInvokeInfo), apiInvokeInfo);
    }

    public AbstractC1800310wqA(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
