package X;

import android.view.View;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.LocalLifeRegisterBtmPageResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGU extends C0Q0T<C0PGV, LocalLifeRegisterBtmPageResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        LinkedHashMap linkedHashMap;
        C0PGV params = (C0PGV) obj;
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
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ == null) {
            finishWithFailure();
            return;
        }
        JsonObject jsonObjectLIZ = params.LIZ();
        if (jsonObjectLIZ != null) {
            GsonMap gsonMapLIZLLL = UtilsKt.LIZLLL(jsonObjectLIZ);
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : gsonMapLIZLLL.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (iHostLiveLocalLife.registerBtmPage(hybridView, strLIZIZ, params.LIZJ(), linkedHashMap)) {
            LocalLifeRegisterBtmPageResultModel localLifeRegisterBtmPageResultModel = new LocalLifeRegisterBtmPageResultModel();
            localLifeRegisterBtmPageResultModel.LIZ(LocalLifeRegisterBtmPageResultModel.Code.Success);
            finishWithResult(localLifeRegisterBtmPageResultModel);
            return;
        }
        finishWithFailure(new Throwable("register btm page failed"));
    }
}
