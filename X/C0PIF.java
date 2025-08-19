package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CgRegisterTeamPlayRefundToastResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PIF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIF extends AbstractC667180PzV<JsonObject, CgRegisterTeamPlayRefundToastResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        HostProxy.getHostService().getCloudGameService().LJJJJJL();
        CgRegisterTeamPlayRefundToastResultModel cgRegisterTeamPlayRefundToastResultModel = new CgRegisterTeamPlayRefundToastResultModel();
        cgRegisterTeamPlayRefundToastResultModel.LIZ(CgRegisterTeamPlayRefundToastResultModel.Code.Success);
        finishWithResult(cgRegisterTeamPlayRefundToastResultModel);
    }
}
