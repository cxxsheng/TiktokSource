package X;

import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.LocalLifeGetBcmChainResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGX extends C0Q0R<C0PGY, LocalLifeGetBcmChainResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0PGZ] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int iIntValue;
        boolean zBooleanValue;
        C0PGY params = (C0PGY) obj;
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
        Integer numLIZ = params.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 20;
        }
        Boolean boolLIZIZ = params.LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        JsonObject bcmChain = iHostLiveLocalLife.getBcmChain(hybridView, iIntValue, zBooleanValue);
        LocalLifeGetBcmChainResultModel localLifeGetBcmChainResultModel = new LocalLifeGetBcmChainResultModel();
        localLifeGetBcmChainResultModel.LIZ(LocalLifeGetBcmChainResultModel.Code.Success);
        ?? r0 = new Object() { // from class: X.0PGZ

            @SerializedName("chain")
            public JsonObject LIZ;

            public final void LIZ(JsonObject jsonObject) {
                this.LIZ = jsonObject;
            }
        };
        r0.LIZ(bcmChain);
        localLifeGetBcmChainResultModel.LIZIZ(r0);
        finishWithResult(localLifeGetBcmChainResultModel);
    }
}
