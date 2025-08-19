package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JWD, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JWD extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract void LIZJ(C0JWE c0jwe, ApiInvokeInfo apiInvokeInfo);

    public final void LIZ() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "The app launch page error", 21105, 10, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C0JWE c0jwe = new C0JWE(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c0jwe.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            LIZJ(c0jwe, apiInvokeInfo);
        }
    }

    public final void LIZIZ(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("url \"%s\" is not in app.json", str), 21500, 5, "D").build());
    }

    public C0JWD(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
