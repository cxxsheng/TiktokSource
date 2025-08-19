package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.0Ijl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC479060Ijl extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackNetUnAvailableError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "net unavailable", 10103, 85, "U").build());
    }

    public final void callbackNotAuthorizeError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "User has not authorized", 21000, 1, "D").build());
    }

    public final void callbackServiceError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "server error", 21001, 2, "F").build());
    }

    public AbstractC479060Ijl(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
