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

/* renamed from: X.1BxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2225891BxQ extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        final C2225901BxR c2225901BxR = new C2225901BxR(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2225901BxR.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C2225911BxS c2225911BxS = (C2225911BxS) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        LynxModalEventHelper.LIZ(c2225911BxS.LIZ, c2225901BxR.LIZIZ, null, LynxModalEventHelper.OPERATIONTYPE.DESTROY, LynxModalEventHelper.STAGE.START, null, null);
        ((BdpLynxModalService) BdpManager.getInst().getService(BdpLynxModalService.class)).destroyLynxModal(c2225901BxR.LIZIZ, new LynxModalCallback() { // from class: X.1BxP
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback
            public final void onResponse(Integer num, String str) {
                if (num != null && num.intValue() == 100) {
                    callbackOk();
                    LynxModalEventHelper.LIZ(c2225911BxS.LIZ, c2225901BxR.LIZIZ, null, LynxModalEventHelper.OPERATIONTYPE.DESTROY, LynxModalEventHelper.STAGE.SUCCESS, null, null);
                } else if (num != null && num.intValue() == 7) {
                    C2225911BxS c2225911BxS2 = c2225911BxS;
                    c2225911BxS2.callbackData(ApiCallbackData.Builder.createFail(c2225911BxS2.getApiName(), "containerId does not exist", 0, 1, "D").build());
                    LynxModalEventHelper.LIZ(c2225911BxS.LIZ, c2225901BxR.LIZIZ, null, LynxModalEventHelper.OPERATIONTYPE.DESTROY, LynxModalEventHelper.STAGE.ERROR, "containerId does not exist", null);
                } else {
                    C2225911BxS c2225911BxS3 = c2225911BxS;
                    c2225911BxS3.callbackData(ApiCallbackData.Builder.createFail(c2225911BxS3.getApiName(), String.format("%s", str), 21101, 2, "F").build());
                    LynxModalEventHelper.LIZ(c2225911BxS.LIZ, c2225901BxR.LIZIZ, null, LynxModalEventHelper.OPERATIONTYPE.DESTROY, LynxModalEventHelper.STAGE.ERROR, str, null);
                }
            }
        });
    }

    public AbstractC2225891BxQ(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
