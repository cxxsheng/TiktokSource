package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.PreloadHeliumGameResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PFC, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PFC extends AbstractC667420Pzt<C0PFD, PreloadHeliumGameResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IGameCpGameService gameService;
        C0PFD params = (C0PFD) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("preloadHeliumGame", json);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (gameService = iGameCPService.getGameService()) != null) {
            gameService.preloadMiniGame(params.LIZ());
        }
        PreloadHeliumGameResultModel preloadHeliumGameResultModel = new PreloadHeliumGameResultModel();
        preloadHeliumGameResultModel.LIZ(PreloadHeliumGameResultModel.Code.Success);
        finishWithResult(preloadHeliumGameResultModel);
    }
}
