package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1801130wrU extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1801150wrW c1801150wrW = new C1801150wrW(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1801150wrW.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C1801140wrV c1801140wrV = (C1801140wrV) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        CpApiStateService.CpApiStateType cpApiState = c1801140wrV.LIZIZ.getCpApiState(c1801140wrV.getApiName());
        CpApiStateService.CpApiStateType cpApiStateType = CpApiStateService.CpApiStateType.EXECUTING;
        if (cpApiState == cpApiStateType) {
            c1801140wrV.callbackData(ApiCallbackData.Builder.createFail(c1801140wrV.getApiName(), "previous API call not finished yet", 21100, 3, "D").build());
            c1801140wrV.LIZIZ.changeCpApiState(c1801140wrV.getApiName(), cpApiStateType);
            return;
        }
        c1801140wrV.LIZIZ.changeCpApiState(c1801140wrV.getApiName(), cpApiStateType);
        ICallManager callManager = ((DeviceServiceCn) c1801140wrV.LIZ.getService(DeviceServiceCn.class)).getCallManager();
        String str = c1801150wrW.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.phoneNumber");
        callManager.jumpPhoneCallPage(str, new ExtendOperateListenerWrapper<ICallManager.CallPhoneError>() { // from class: X.0JDk
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final void onSuccess() {
                this.LIZ.callbackOk();
            }

            {
                super(this.LIZ);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final void onBusinessError(Enum r7, ExtendOperateResult operateResult) {
                ICallManager.CallPhoneError failType = (ICallManager.CallPhoneError) r7;
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (C492600JDj.LIZ[failType.ordinal()] == 1) {
                    C1801140wrV c1801140wrV2 = this.LIZ;
                    c1801140wrV2.callbackData(ApiCallbackData.Builder.createFail(c1801140wrV2.getApiName(), "operation time out", 21101, 2, "F").build());
                }
            }
        });
    }

    public AbstractC1801130wrU(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
