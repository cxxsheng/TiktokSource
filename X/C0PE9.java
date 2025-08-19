package X;

import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.live.browser.jsbridge.base.GamePreloadImageResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PE9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PE9 extends C0Q0J<C0PEA, GamePreloadImageResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0PE8] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PEA params = (C0PEA) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null) {
            IGameCpLiveOuterService iGameCpLiveOuterService = (IGameCpLiveOuterService) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (iGameCpLiveOuterService != null) {
                iGameCpLiveOuterService.preloadImage(strLIZ);
            }
            GamePreloadImageResultModel gamePreloadImageResultModel = new GamePreloadImageResultModel();
            gamePreloadImageResultModel.LIZ(GamePreloadImageResultModel.Code.Success);
            ?? r1 = new Object() { // from class: X.0PE8

                @SerializedName("isSuccess")
                public Boolean LIZ;

                public final void LIZ(Boolean bool) {
                    this.LIZ = bool;
                }
            };
            r1.LIZ(Boolean.TRUE);
            gamePreloadImageResultModel.LIZIZ(r1);
            finishWithResult(gamePreloadImageResultModel);
        }
    }
}
