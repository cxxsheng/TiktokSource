package X;

import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.LocalLifeGetPageBtmResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646180PGb extends C0Q0S<JsonObject, LocalLifeGetPageBtmResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0PGc] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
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
        JsonObject pageBtmInfo = iHostLiveLocalLife.getPageBtmInfo(hybridView);
        LocalLifeGetPageBtmResultModel localLifeGetPageBtmResultModel = new LocalLifeGetPageBtmResultModel();
        localLifeGetPageBtmResultModel.LIZ(LocalLifeGetPageBtmResultModel.Code.Success);
        ?? r0 = new Object() { // from class: X.0PGc

            @SerializedName("btmInfo")
            public JsonObject LIZ;

            public final void LIZ(JsonObject jsonObject) {
                this.LIZ = jsonObject;
            }
        };
        r0.LIZ(pageBtmInfo);
        localLifeGetPageBtmResultModel.LIZIZ(r0);
        finishWithResult(localLifeGetPageBtmResultModel);
    }
}
