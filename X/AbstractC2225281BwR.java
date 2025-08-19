package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.1BwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2225281BwR extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackEnableIsFalse() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "settings enable is false", 0, 2, "D").build());
    }

    public final void callbackVersionIsNotFound() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "version is not found", 0, 1, "D").build());
    }

    public AbstractC2225281BwR(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
