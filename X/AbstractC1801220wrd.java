package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wrd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1801220wrd extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1801230wre c1801230wre = new C1801230wre(apiInvokeInfo);
        final C1801240wrf c1801240wrf = (C1801240wrf) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((LaunchAppService) c1801240wrf.LIZ.getService(LaunchAppService.class)).navigateBackMiniApp(new SandboxJsonObject(c1801230wre.LIZ).toJson(), new LaunchAppService.NavigateMiniAppCallback() { // from class: X.0wrc
            @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService.NavigateMiniAppCallback
            public final void onNavigateSuccess() {
                ((ExitReasonService) c1801240wrf.LIZ.getService(ExitReasonService.class)).setExitReason(ExitReason.API, getApiName());
                callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService.NavigateMiniAppCallback
            public final void onNavigateInternalError(String errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                callbackInternalError(errorInfo);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService.NavigateMiniAppCallback
            public final void onNavigateFail(int i) {
                if (i == 1) {
                    C1801240wrf c1801240wrf2 = c1801240wrf;
                    c1801240wrf2.callbackData(ApiCallbackData.Builder.createFail(c1801240wrf2.getApiName(), "not open by NavigateToMiniProgram", 21100, 1, "D").build());
                } else {
                    callbackUnknownError("onNavigateFail");
                }
            }
        });
    }

    public AbstractC1801220wrd(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
