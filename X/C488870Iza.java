package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488870Iza extends AbstractC488850IzY {
    public final IApiRuntime LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C488870Iza(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.0IzY
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C488860IzZ c488860IzZ = new C488860IzZ(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c488860IzZ.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C488870Iza c488870Iza = (C488870Iza) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                String appId = c488870Iza.LIZIZ.getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                HostRelatedService hostRelatedService = (HostRelatedService) c488870Iza.LIZ.getService(HostRelatedService.class);
                String str = c488860IzZ.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.openId");
                String str2 = c488860IzZ.LIZJ;
                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.clientKey");
                hostRelatedService.openUserProfile(str, str2, appId, new ExtendOperateListenerWrapper<HostRelatedService.OpenUserProfileError>() { // from class: X.0IzU
                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                    public final void onSuccess() {
                        this.LIZ.callbackOk();
                    }

                    {
                        super(this.LIZ);
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                    public final void onBusinessError(Enum r9, ExtendOperateResult operateResult) {
                        HostRelatedService.OpenUserProfileError failType = (HostRelatedService.OpenUserProfileError) r9;
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        int i = C488800IzT.LIZ[failType.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                C488870Iza c488870Iza2 = this.LIZ;
                                c488870Iza2.callbackData(ApiCallbackData.Builder.createFail(c488870Iza2.getApiName(), String.format("service error, error_no = %s", operateResult.getErrMsg()), 21103, 1, "F").build());
                                return;
                            }
                            return;
                        }
                        C488870Iza c488870Iza3 = this.LIZ;
                        c488870Iza3.callbackData(ApiCallbackData.Builder.createFail(c488870Iza3.getApiName(), String.format("get secuid error, status_code = %s", operateResult.getErrMsg()), 21103, 1, "F").build());
                    }
                });
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = sandboxAppApiRuntime;
    }
}
