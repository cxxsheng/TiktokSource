package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.hybrid_impl.jsb.OpenInteractGameResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PFW, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PFW extends AbstractC667350Pzm<C0PFX, OpenInteractGameResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Object objCreateFailure;
        IGameCpGameService gameService;
        C0PFX params = (C0PFX) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("openInteractGame", json);
        String strLIZIZ = params.LIZIZ();
        JsonObject jsonObjectLIZ = params.LIZ();
        try {
            objCreateFailure = (Map) C637502Ty.LJFF(C637502Ty.LJIIIIZZ(params.LIZ()), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sc
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.GameCpOpenInteractGameMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFailure:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1EWE.LIZIZ(4, "OpenLiveMiniPlayMethod", StringBuilderCache.release(sb));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Map<String, ? extends Object> map = (Map) objCreateFailure;
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ) && map != null) {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (gameService = iGameCPService.getGameService()) != null) {
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                gameService.openLiveMiniPlay(context2, strLIZIZ, map, new ALambdaS846S0100000_15(this, 3), new ALambdaS846S0100000_15(this, 4));
                return;
            }
            return;
        }
        ToastUtil.LIZIZ("启动失败", 0);
        C1EWE.LIZIZ(4, "OpenLiveMiniPlayMethod", strLIZIZ + " -> " + jsonObjectLIZ);
        OpenInteractGameResultModel openInteractGameResultModel = new OpenInteractGameResultModel();
        openInteractGameResultModel.LIZ(OpenInteractGameResultModel.Code.Failed);
        finishWithResult(openInteractGameResultModel);
    }
}
