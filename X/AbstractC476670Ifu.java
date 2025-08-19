package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.0Ifu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC476670Ifu extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackRequestFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "request fail", 21102, 2, "F").build());
    }

    public final void callbackRequestNoLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not login", 21101, 1, "D").build());
    }

    public final void callbackServerError(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("server error(%s)", str), 21103, 3, "F").build());
    }

    public AbstractC476670Ifu(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
