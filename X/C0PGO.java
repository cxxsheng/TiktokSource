package X;

import android.view.View;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.LocalLifeCreateBtmSourceTokenResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGO extends C0Q0Q<C0PGQ, LocalLifeCreateBtmSourceTokenResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0PGN] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        LinkedHashMap linkedHashMap;
        C0PGQ params = (C0PGQ) obj;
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
        String strCreateBtmSourceToken = iHostLiveLocalLife.createBtmSourceToken(hybridView, strLIZIZ, linkedHashMap);
        LocalLifeCreateBtmSourceTokenResultModel localLifeCreateBtmSourceTokenResultModel = new LocalLifeCreateBtmSourceTokenResultModel();
        localLifeCreateBtmSourceTokenResultModel.LIZ(LocalLifeCreateBtmSourceTokenResultModel.Code.Success);
        ?? r0 = new Object() { // from class: X.0PGN

            @SerializedName("token")
            public String LIZ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }
        };
        r0.LIZ(strCreateBtmSourceToken);
        localLifeCreateBtmSourceTokenResultModel.LIZIZ(r0);
        finishWithResult(localLifeCreateBtmSourceTokenResultModel);
    }
}
