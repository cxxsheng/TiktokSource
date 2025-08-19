package X;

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

/* renamed from: X.1BxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225831BxK extends AbstractC2225811BxI {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2225831BxK(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.1BxI
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C2225801BxH c2225801BxH = new C2225801BxH(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c2225801BxH.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                final C2225831BxK c2225831BxK = (C2225831BxK) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                ((BdpLynxModalService) BdpManager.getInst().getService(BdpLynxModalService.class)).sendLynxEvent(Boolean.TRUE, c2225831BxK.LIZ.getCurrentActivity(), c2225831BxK.LIZIZ, c2225801BxH.LIZIZ, c2225801BxH.LIZJ, new LynxModalCallback() { // from class: X.1BxJ
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback
                    public final void onResponse(Integer num, String str) {
                        if (num != null && num.intValue() == 100) {
                            c2225831BxK.callbackOk();
                            return;
                        }
                        C2225831BxK c2225831BxK2 = c2225831BxK;
                        if (str == null) {
                            str = "";
                        }
                        c2225831BxK2.callbackInternalError(str);
                    }
                });
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.LIZ = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "ma_on_lx_modal_event";
    }
}
