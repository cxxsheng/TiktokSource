package X;

import android.view.View;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.LocalLifeSetBcmParamResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGP extends C0Q0U<C0PGR, LocalLifeSetBcmParamResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PGR params = (C0PGR) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
        if (iHostLiveLocalLife == null) {
            finishWithFailure();
            return;
        }
        View hybridView = context.getHybridView();
        if (hybridView == null) {
            finishWithFailure();
            return;
        }
        JsonObject jsonObjectLIZ = params.LIZ();
        if (jsonObjectLIZ == null) {
            finishWithFailure();
            return;
        }
        GsonMap gsonMapLIZLLL = UtilsKt.LIZLLL(jsonObjectLIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : gsonMapLIZLLL.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        iHostLiveLocalLife.setBcmParams(hybridView, linkedHashMap);
        LocalLifeSetBcmParamResultModel localLifeSetBcmParamResultModel = new LocalLifeSetBcmParamResultModel();
        localLifeSetBcmParamResultModel.LIZ(LocalLifeSetBcmParamResultModel.Code.Success);
        finishWithResult(localLifeSetBcmParamResultModel);
    }
}
