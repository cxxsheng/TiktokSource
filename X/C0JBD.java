package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JBD, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JBD extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract void LIZ(C0JBC c0jbc, ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C0JBC c0jbc = new C0JBC(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c0jbc.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            LIZ(c0jbc, apiInvokeInfo);
        }
    }

    public C0JBD(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
