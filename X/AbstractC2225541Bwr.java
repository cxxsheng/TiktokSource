package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2225541Bwr extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C2225551Bws c2225551Bws, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackRandomValuesIllegalLength() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "The value of 'length' is out of range. It must be > 0 && <= 1048576.", 21401, 1, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new C2225551Bws(this, apiInvokeInfo), apiInvokeInfo);
    }

    public final void callbackRandomValuesException(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("Unknown error. %s", str), 21402, 2, "F").build());
    }

    public AbstractC2225541Bwr(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
