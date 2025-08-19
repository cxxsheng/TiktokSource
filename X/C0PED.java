package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GetGameCPReserveStatusResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PED, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PED extends AbstractC667200PzX<C0PEE, GetGameCPReserveStatusResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PE7] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Number gameReserveStatus;
        C0PEE params = (C0PEE) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("getGameCPReserveStatus", json);
        ?? r2 = new Object() { // from class: X.0PE7

            @SerializedName("reseverStatus")
            public Number LIZ;

            public final void LIZ(Number number) {
                this.LIZ = number;
            }
        };
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            gameReserveStatus = iGameCPService.getGameReserveStatus(params.LIZ());
        } else {
            gameReserveStatus = null;
        }
        r2.LIZ(gameReserveStatus);
        GetGameCPReserveStatusResultModel getGameCPReserveStatusResultModel = new GetGameCPReserveStatusResultModel();
        getGameCPReserveStatusResultModel.LIZ(GetGameCPReserveStatusResultModel.Code.Success);
        getGameCPReserveStatusResultModel.LIZIZ(r2);
        finishWithResult(getGameCPReserveStatusResultModel);
    }
}
