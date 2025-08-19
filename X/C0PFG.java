package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.OpenExternalBrowserResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PFG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PFG extends AbstractC667280Pzf<C0PFH, OpenExternalBrowserResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strLIZ;
        IGameCPService iGameCPService;
        IGameCpGameService gameService;
        C0PFH params = (C0PFH) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("openExternalBrowser", json);
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ != null && (strLIZ = params.LIZ()) != null && (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null && (gameService = iGameCPService.getGameService()) != null) {
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            gameService.openExternalBrowser(context2, strLIZIZ, strLIZ);
        }
        OpenExternalBrowserResultModel openExternalBrowserResultModel = new OpenExternalBrowserResultModel();
        openExternalBrowserResultModel.LIZ(OpenExternalBrowserResultModel.Code.Success);
        finishWithResult(openExternalBrowserResultModel);
    }
}
