package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.OpenGameRankPromotePanelResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646280PGl extends AbstractC667320Pzj<C646290PGm, OpenGameRankPromotePanelResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0PFo] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C646290PGm params = (C646290PGm) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("openGameRankPromotePanel", json);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != 0) {
            Context context2 = context.getContext();
            String strLIZ = params.LIZ();
            if (strLIZ == null) {
                strLIZ = "rank";
            }
            iGameCPService.H(context2, strLIZ, new C0WPI() { // from class: X.0PFo
                @Override // X.C0WPI
                public final void LIZ(boolean z) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [X.0PFp] */
                @Override // X.C0WPI
                public final void onStatusChanged(int i) {
                    ?? r3 = new Object() { // from class: X.0PFp

                        @SerializedName("authorization")
                        public Number LIZ;

                        public final void LIZ(Number number) {
                            this.LIZ = number;
                        }
                    };
                    r3.LIZ(Integer.valueOf(i));
                    C646280PGl c646280PGl = this.LIZ;
                    OpenGameRankPromotePanelResultModel openGameRankPromotePanelResultModel = new OpenGameRankPromotePanelResultModel();
                    openGameRankPromotePanelResultModel.LIZ(OpenGameRankPromotePanelResultModel.Code.Success);
                    openGameRankPromotePanelResultModel.LIZIZ(r3);
                    c646280PGl.finishWithResult(openGameRankPromotePanelResultModel);
                }
            });
        }
    }
}
