package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1793880wfn extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1793890wfo c1793890wfo, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1793890wfo c1793890wfo = new C1793890wfo(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1793890wfo.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1793890wfo, apiInvokeInfo);
        }
    }

    public AbstractC1793880wfn(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
