package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.common.utils.GsonMap;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.hybrid_impl.jsb.OpenLiveMiniPlayResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645930PFc extends AbstractC667360Pzn<C645940PFd, OpenLiveMiniPlayResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        GsonMap gsonMap;
        C645940PFd params = (C645940PFd) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        if (jsonObjectLIZIZ != null) {
            Lazy lazy = UtilsKt.LIZ;
            gsonMap = new GsonMap(jsonObjectLIZIZ);
        } else {
            gsonMap = null;
        }
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ) && gsonMap != null) {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iGameCPService.openLiveMiniPlay(context2, strLIZ, gsonMap, new ALambdaS846S0100000_15(this, 8), new ALambdaS846S0100000_15(this, 9));
                return;
            }
            return;
        }
        ToastUtil.LIZIZ("启动失败", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(" -> ");
        sb.append(gsonMap);
        C1EWE.LIZIZ(4, "OpenLiveMiniPlayMethod", StringBuilderCache.release(sb));
        OpenLiveMiniPlayResultModel openLiveMiniPlayResultModel = new OpenLiveMiniPlayResultModel();
        openLiveMiniPlayResultModel.LIZ(OpenLiveMiniPlayResultModel.Code.Failed);
        finishWithResult(openLiveMiniPlayResultModel);
    }
}
