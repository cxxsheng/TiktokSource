package X;

import com.bytedance.android.live.browser.jsbridge.base.GameDismissExplainCardLynxContainerResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PET, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PET extends C0Q0E<C0PEU, GameDismissExplainCardLynxContainerResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean zBooleanValue;
        C0PEU params = (C0PEU) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObjectLIZ = params.LIZ();
        if (jsonObjectLIZ != null) {
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null) {
                Boolean boolLIZIZ = params.LIZIZ();
                boolean zBooleanValue2 = false;
                if (boolLIZIZ != null) {
                    zBooleanValue = boolLIZIZ.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                Boolean boolLIZJ = params.LIZJ();
                if (boolLIZJ != null) {
                    zBooleanValue2 = boolLIZJ.booleanValue();
                }
                interfaceC19606011gV.hideIntroduceCard(jsonObjectLIZ, zBooleanValue, zBooleanValue2);
            }
            GameDismissExplainCardLynxContainerResultModel gameDismissExplainCardLynxContainerResultModel = new GameDismissExplainCardLynxContainerResultModel();
            gameDismissExplainCardLynxContainerResultModel.LIZ(GameDismissExplainCardLynxContainerResultModel.Code.Success);
            finishWithResult(gameDismissExplainCardLynxContainerResultModel);
            return;
        }
        GameDismissExplainCardLynxContainerResultModel gameDismissExplainCardLynxContainerResultModel2 = new GameDismissExplainCardLynxContainerResultModel();
        gameDismissExplainCardLynxContainerResultModel2.LIZ(GameDismissExplainCardLynxContainerResultModel.Code.Failed);
        finishWithResult(gameDismissExplainCardLynxContainerResultModel2);
    }
}
