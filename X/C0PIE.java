package X;

import X.C646040PFn;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.ICloudGamePreCheckApi;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.hybrid_impl.jsb.PerformXPlayPreCheckResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS591S0200000_15;
import kotlin.jvm.internal.ALambdaS635S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PIE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIE extends AbstractC667400Pzr<C0PIG, PerformXPlayPreCheckResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int iIntValue;
        ICloudGamePreCheckApi cloudGamePreCheckApi;
        ICloudGamePreCheckApi cloudGamePreCheckApi2;
        ICloudGamePreCheckApi cloudGamePreCheckApi3;
        C0PIG params = (C0PIG) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numLIZJ = params.LIZJ();
        String strLIZIZ = params.LIZIZ();
        Integer numLIZ = params.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            final PerformXPlayPreCheckResultModel performXPlayPreCheckResultModel = new PerformXPlayPreCheckResultModel();
            performXPlayPreCheckResultModel.LIZIZ(new C646040PFn());
            C646040PFn c646040PFnLIZ = performXPlayPreCheckResultModel.LIZ();
            if (c646040PFnLIZ != null) {
                c646040PFnLIZ.LIZIZ(new JsonObject());
            }
            if (numLIZJ != null) {
                if (numLIZJ.intValue() == 1) {
                    IXPlayApiForLive iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII();
                    if (iXPlayApiForLiveLJJIII != null && (cloudGamePreCheckApi3 = iXPlayApiForLiveLJJIII.getCloudGamePreCheckApi()) != null) {
                        cloudGamePreCheckApi3.getAgreementUrl(strLIZIZ, new Function6<Integer, String, String, String, String, String, Unit>() { // from class: com.bytedance.android.gamecp.hybrid_impl.jsb.PerformXplayPreCheckMethod$invoke$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(6);
                            }

                            @Override // kotlin.jvm.functions.Function6
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, String str2, String str3, String str4, String str5) {
                                JsonObject jsonObjectLIZ;
                                Integer code = num;
                                String msg = str;
                                String userServiceAgreementUrl = str2;
                                String privacyAgreementUrl = str3;
                                Intrinsics.checkNotNullParameter(code, "code");
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                Intrinsics.checkNotNullParameter(userServiceAgreementUrl, "userServiceAgreementUrl");
                                Intrinsics.checkNotNullParameter(privacyAgreementUrl, "privacyAgreementUrl");
                                Intrinsics.checkNotNullParameter(str4, "<unused var>");
                                Intrinsics.checkNotNullParameter(str5, "<unused var>");
                                C646040PFn c646040PFnLIZ2 = performXPlayPreCheckResultModel.LIZ();
                                if (c646040PFnLIZ2 != null && (jsonObjectLIZ = c646040PFnLIZ2.LIZ()) != null) {
                                    jsonObjectLIZ.addProperty("code", code);
                                    jsonObjectLIZ.addProperty("msg", msg);
                                    jsonObjectLIZ.addProperty("user_service_agreement_url", userServiceAgreementUrl);
                                    jsonObjectLIZ.addProperty("privacy_agreement_url", privacyAgreementUrl);
                                }
                                this.finishWithResult(performXPlayPreCheckResultModel);
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (numLIZJ.intValue() == 2) {
                    if (iIntValue == 0) {
                        finishWithFailure();
                    }
                    IXPlayApiForLive iXPlayApiForLiveLJJIII2 = HostProxy.getHostService().getCloudGameService().LJJIII();
                    if (iXPlayApiForLiveLJJIII2 == null || (cloudGamePreCheckApi2 = iXPlayApiForLiveLJJIII2.getCloudGamePreCheckApi()) == null) {
                        return;
                    }
                    cloudGamePreCheckApi2.isActionFinished(strLIZIZ, iIntValue, new ALambdaS635S0200000_15(performXPlayPreCheckResultModel, this, 0));
                    return;
                }
                if (numLIZJ.intValue() == 3) {
                    if (iIntValue == 0) {
                        finishWithFailure();
                    }
                    IXPlayApiForLive iXPlayApiForLiveLJJIII3 = HostProxy.getHostService().getCloudGameService().LJJIII();
                    if (iXPlayApiForLiveLJJIII3 == null || (cloudGamePreCheckApi = iXPlayApiForLiveLJJIII3.getCloudGamePreCheckApi()) == null) {
                        return;
                    }
                    cloudGamePreCheckApi.uploadAction(strLIZIZ, iIntValue, new ALambdaS591S0200000_15(performXPlayPreCheckResultModel, this, 0));
                    return;
                }
            }
            finishWithFailure();
            return;
        }
        finishWithFailure();
    }
}
