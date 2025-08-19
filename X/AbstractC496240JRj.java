package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC496240JRj extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void callbackLaunchAppFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("launch app fail: launchFailed scheme== %s", str), 21101, 2, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        final C496250JRk c496250JRk = new C496250JRk(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c496250JRk.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C496290JRo c496290JRo = (C496290JRo) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) c496290JRo.LIZ.getService(LaunchExternalAppService.class);
        String str = c496250JRk.LIZJ;
        if (str == null) {
            str = "";
        }
        String str2 = c496250JRk.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.scheme");
        launchExternalAppService.launchExternalApp(new C1809170x4S(str, null, str2, null, null, false, null, null, 250), new ExtendOperateListenerWrapper<LaunchAppError>(c496250JRk) { // from class: X.0JRi
            public final /* synthetic */ C496250JRk LIZIZ;

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final void onSuccess() {
                callbackOk();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZ);
                this.LIZIZ = c496250JRk;
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final void onBusinessError(Enum r8, ExtendOperateResult operateResult) {
                LaunchAppError failType = (LaunchAppError) r8;
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                int i = C496220JRh.LIZ[failType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                callbackLaunchAppFail(this.LIZIZ.LIZIZ);
                                return;
                            }
                            C496290JRo c496290JRo2 = this.LIZ;
                            c496290JRo2.callbackData(ApiCallbackData.Builder.createFail(c496290JRo2.getApiName(), String.format("launch app fail: needUpdate scheme== %s", this.LIZIZ.LIZIZ), 21301, 3, "F").build());
                            return;
                        }
                        callbackFailCancel();
                        return;
                    }
                    callbackLaunchAppFail(this.LIZIZ.LIZIZ);
                    return;
                }
                C496290JRo c496290JRo3 = this.LIZ;
                c496290JRo3.callbackData(ApiCallbackData.Builder.createFail(c496290JRo3.getApiName(), String.format("launch app fail: noSuchApp scheme== %s", this.LIZIZ.LIZIZ), 21300, 1, "D").build());
            }
        });
    }

    public AbstractC496240JRj(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
