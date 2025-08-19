package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.approute.contextservice.AppRouterService;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.utils.EventHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC487550IxS extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        final C487560IxT c487560IxT = new C487560IxT(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c487560IxT.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C487570IxU c487570IxU = (C487570IxU) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONObject jSONObject = c487560IxT.LIZLLL;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        EventHelper.reportMpClickMpShow(c487560IxT.LIZIZ);
        AppRouterService appRouterService = (AppRouterService) c487570IxU.LIZ.getService(AppRouterService.class);
        String str = c487560IxT.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.appId");
        appRouterService.navigateToMiniApp(new NavigateToMiniAppEntity(str, c487560IxT.LIZJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new SandboxJsonObject(c487560IxT.LJ).toJson(), c487560IxT.LJFF, c487560IxT.LJI, c487560IxT.LJII, c487560IxT.LJIIIIZZ, c487560IxT.LJIIIZ), new ExtendOperateListenerWrapper<NavigateToMiniAppError>(c487560IxT) { // from class: X.0IxR
            public final /* synthetic */ C487560IxT LIZIZ;

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final void onSuccess() {
                ((ExitReasonService) this.LIZ.LIZ.getService(ExitReasonService.class)).setExitReason(ExitReason.API, getApiName());
                callbackOk();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZ);
                this.LIZIZ = c487560IxT;
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final void onBusinessError(Enum r9, ExtendOperateResult operateResult) {
                NavigateToMiniAppError failType = (NavigateToMiniAppError) r9;
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                int i = C485540IuD.LIZ[failType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                callbackUnknownError("onBusinessError");
                                return;
                            } else {
                                callbackFailCancel();
                                return;
                            }
                        }
                        C487570IxU c487570IxU2 = this.LIZ;
                        c487570IxU2.callbackData(ApiCallbackData.Builder.createFail(c487570IxU2.getApiName(), String.format("appId %s is not in navigateToMiniProgramAppIdList", this.LIZIZ.LIZIZ), 21102, 2, "D").build());
                        return;
                    }
                    C487570IxU c487570IxU3 = this.LIZ;
                    c487570IxU3.callbackData(ApiCallbackData.Builder.createFail(c487570IxU3.getApiName(), "can not jump to self", 21101, 1, "D").build());
                    return;
                }
                C487570IxU c487570IxU4 = this.LIZ;
                c487570IxU4.callbackData(ApiCallbackData.Builder.createFail(c487570IxU4.getApiName(), "unSupport on game", 21100, 4, "D").build());
            }
        });
    }

    public AbstractC487550IxS(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
