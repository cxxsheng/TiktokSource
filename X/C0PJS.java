package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.PreloadInteractGameResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PJS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PJS extends AbstractC667430Pzu<C0PJT, PreloadInteractGameResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IGameCpGameService gameService;
        C0PJT params = (C0PJT) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("preloadInteractGame", json);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (gameService = iGameCPService.getGameService()) != null) {
            gameService.preloadInteractGame(params.LIZIZ(), params.LIZ(), new ALambdaS846S0100000_15(this, 5), new ALambdaS846S0100000_15(this, 6));
        }
    }
}
