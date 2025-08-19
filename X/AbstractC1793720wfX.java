package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1793720wfX extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1793730wfY c1793730wfY, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackRtcRoomIdInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "rtcRoomId not found", 21100, 1, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1793730wfY c1793730wfY = new C1793730wfY(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1793730wfY.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1793730wfY, apiInvokeInfo);
        }
    }

    public AbstractC1793720wfX(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
