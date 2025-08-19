package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1794080wg7 extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1794070wg6 c1794070wg6, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackContextDestroyed() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "engine has been destroyed,please invoke tt.createRtcRoomContext create new engine", 21110, 10, "D").build());
    }

    public final void callbackExitJoinRoomTask() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user is joining the room,please not invoke again", 21111, 11, "D").build());
    }

    public final void callbackJoinRoomFirst() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "please join room first", 21113, 13, "D").build());
    }

    public final void callbackParamsInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "params invalid", 20000, 99, "D").build());
    }

    public final void callbackTokenInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid token", 21101, 2, "D").build());
    }

    public final void callbackAlreadyInRoom(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21100, 1, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1794070wg6 c1794070wg6 = new C1794070wg6(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1794070wg6.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1794070wg6, apiInvokeInfo);
        }
    }

    public final void callbackJoinRoomError(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21102, 3, "F").build());
    }

    public final void callbackOperateFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("operate fail, status=%s", str), 21112, 12, "F").build());
    }

    public AbstractC1794080wg7(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
