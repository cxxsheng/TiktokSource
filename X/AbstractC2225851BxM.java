package X;

import com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.LynxModalEventHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2225851BxM extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        final Boolean boolValueOf;
        final C2225841BxL c2225841BxL = new C2225841BxL(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2225841BxL.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C2225871BxO c2225871BxO = (C2225871BxO) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (c2225841BxL.LIZJ.has("isShow")) {
            boolValueOf = Boolean.valueOf(c2225841BxL.LIZJ.optBoolean("isShow"));
        } else {
            boolValueOf = null;
        }
        LynxModalEventHelper.LIZ(c2225871BxO.LIZ, c2225841BxL.LIZIZ, null, LynxModalEventHelper.OPERATIONTYPE.UPDATE, LynxModalEventHelper.STAGE.START, null, boolValueOf);
        ((BdpLynxModalService) BdpManager.getInst().getService(BdpLynxModalService.class)).updateLynxModal(c2225871BxO.LIZ.getCurrentActivity(), c2225841BxL.LIZIZ, c2225841BxL.LIZJ, new LynxModalCallback() { // from class: X.1BxN
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback
            public final void onResponse(Integer num, String str) {
                if (num != null && num.intValue() == 100) {
                    callbackOk();
                    LynxModalEventHelper.LIZ(c2225871BxO.LIZ, c2225841BxL.LIZIZ, null, LynxModalEventHelper.OPERATIONTYPE.UPDATE, LynxModalEventHelper.STAGE.SUCCESS, null, boolValueOf);
                } else if (num != null && num.intValue() == 7) {
                    C2225871BxO c2225871BxO2 = c2225871BxO;
                    c2225871BxO2.callbackData(ApiCallbackData.Builder.createFail(c2225871BxO2.getApiName(), "containerId does not exist", 0, 2, "D").build());
                    LynxModalEventHelper.LIZ(c2225871BxO.LIZ, c2225841BxL.LIZIZ, null, LynxModalEventHelper.OPERATIONTYPE.UPDATE, LynxModalEventHelper.STAGE.ERROR, "containerId does not exist", boolValueOf);
                } else {
                    C2225871BxO c2225871BxO3 = c2225871BxO;
                    c2225871BxO3.callbackData(ApiCallbackData.Builder.createFail(c2225871BxO3.getApiName(), String.format("%s", str), 0, 3, "F").build());
                    LynxModalEventHelper.LIZ(c2225871BxO.LIZ, c2225841BxL.LIZIZ, null, LynxModalEventHelper.OPERATIONTYPE.UPDATE, LynxModalEventHelper.STAGE.ERROR, str, boolValueOf);
                }
            }
        });
    }

    public AbstractC2225851BxM(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
