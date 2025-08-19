package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1803130wui extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract void LIZ(C1803140wuj c1803140wuj, ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1803140wuj c1803140wuj = new C1803140wuj(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1803140wuj.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            LIZ(c1803140wuj, apiInvokeInfo);
        }
    }

    public AbstractC1803130wui(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
