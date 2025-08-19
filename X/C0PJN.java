package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.OpenHeliumGameResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PJN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PJN extends AbstractC667340Pzl<C0PJO, OpenHeliumGameResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IGameCpGameService gameService;
        int iIntValue;
        String string;
        C0PJO params = (C0PJO) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("openHeliumGame", json);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (gameService = iGameCPService.getGameService()) != null) {
            Integer numLIZIZ = params.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 3;
            }
            String strLIZJ = params.LIZJ();
            Integer numLJFF = params.LJFF();
            if (numLJFF == null || (string = numLJFF.toString()) == null) {
                string = "0";
            }
            IGameCpGameService.DefaultImpls.openMiniApp$default(gameService, iIntValue, strLIZJ, Intrinsics.areEqual(string, ProfileManager.VERSION), params.LIZ(), params.LIZLLL(), params.LJ(), new InterfaceC19630111kO() { // from class: X.0PJP
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v1, types: [X.0PJQ] */
                @Override // X.InterfaceC19630111kO
                public final void onSuccess() {
                    C0PJN c0pjn = this.LIZ;
                    OpenHeliumGameResultModel openHeliumGameResultModel = new OpenHeliumGameResultModel();
                    openHeliumGameResultModel.LIZIZ(OpenHeliumGameResultModel.Code.Success);
                    openHeliumGameResultModel.LIZJ(new Object() { // from class: X.0PJQ

                        @SerializedName("allowLaunch")
                        public Boolean LIZ;

                        public final void LIZ(Boolean bool) {
                            this.LIZ = bool;
                        }
                    });
                    C0PJQ c0pjqLIZ = openHeliumGameResultModel.LIZ();
                    Intrinsics.checkNotNull(c0pjqLIZ);
                    c0pjqLIZ.LIZ(Boolean.TRUE);
                    c0pjn.finishWithResult(openHeliumGameResultModel);
                }

                @Override // X.InterfaceC19630111kO
                public final void onFail(int i, String str) {
                    C0PJN c0pjn = this.LIZ;
                    OpenHeliumGameResultModel openHeliumGameResultModel = new OpenHeliumGameResultModel();
                    openHeliumGameResultModel.LIZIZ(OpenHeliumGameResultModel.Code.Failed);
                    c0pjn.finishWithResult(openHeliumGameResultModel);
                }
            }, null, 128, null);
        }
    }
}
