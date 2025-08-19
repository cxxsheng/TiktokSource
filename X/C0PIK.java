package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameCloseGameDetailResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PIK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIK extends AbstractC667220PzZ<C0PIL, GameCloseGameDetailResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PIL params = (C0PIL) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            context.getContext();
            iGameCPService.N();
        }
        String strLIZ = params.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            HostProxy.getHostService().getActionHandleService().handle(context.getContext(), params.LIZ());
        }
        GameCloseGameDetailResultModel gameCloseGameDetailResultModel = new GameCloseGameDetailResultModel();
        gameCloseGameDetailResultModel.LIZ(GameCloseGameDetailResultModel.Code.Success);
        gameCloseGameDetailResultModel.LIZIZ("success");
        finishWithResult(gameCloseGameDetailResultModel);
    }
}
