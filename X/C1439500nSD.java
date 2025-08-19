package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.browser.jsbridge.base.GetStrategyFactorResultModel;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nSD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439500nSD extends AbstractC1412030mju<C1439510nSE, GetStrategyFactorResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0nSF] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String str;
        C1439510nSE params = (C1439510nSE) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        GetStrategyFactorResultModel getStrategyFactorResultModel = new GetStrategyFactorResultModel();
        getStrategyFactorResultModel.LIZ(GetStrategyFactorResultModel.Code.Success);
        ?? r2 = new Object() { // from class: X.0nSF

            @SerializedName("factorValue")
            public String LIZ;

            public final void LIZ(String str2) {
                this.LIZ = str2;
            }
        };
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        String str2 = "";
        if (iStrategyService != null) {
            String strLIZ = params.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            LiveData factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, strLIZ, "", false, false, 12, null);
            if (factor$default != null && (str = (String) factor$default.getValue()) != null) {
                str2 = str;
            }
        }
        r2.LIZ(str2);
        getStrategyFactorResultModel.LIZIZ(r2);
        finishWithResult(getStrategyFactorResultModel);
    }
}
