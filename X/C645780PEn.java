package X;

import com.bytedance.android.live.browser.jsbridge.base.GameShowExplainCardLynxContainerResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645780PEn extends C0Q0L<C645790PEo, GameShowExplainCardLynxContainerResultModel> {
    public static void LJIIIIZZ(String str) {
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            HashMap map = new HashMap();
            map.put("status", str);
            map.put("from", "jsb");
            interfaceC19606011gV.reportFullLinkEvent(map);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean zBooleanValue;
        C645790PEo params = (C645790PEo) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIIIZZ("show invoke");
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
                interfaceC19606011gV.showIntroduceCard(jsonObjectLIZ, zBooleanValue, zBooleanValue2);
            }
            GameShowExplainCardLynxContainerResultModel gameShowExplainCardLynxContainerResultModel = new GameShowExplainCardLynxContainerResultModel();
            gameShowExplainCardLynxContainerResultModel.LIZ(GameShowExplainCardLynxContainerResultModel.Code.Success);
            finishWithResult(gameShowExplainCardLynxContainerResultModel);
            LJIIIIZZ("show success");
            return;
        }
        GameShowExplainCardLynxContainerResultModel gameShowExplainCardLynxContainerResultModel2 = new GameShowExplainCardLynxContainerResultModel();
        gameShowExplainCardLynxContainerResultModel2.LIZ(GameShowExplainCardLynxContainerResultModel.Code.Failed);
        finishWithResult(gameShowExplainCardLynxContainerResultModel2);
        LJIIIIZZ("show fail");
    }
}
