package X;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568210qno extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "feed_visible_status";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF value;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567810qnA c1567810qnA = this.LIZ;
        boolean z = false;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null) {
            C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragmentLIZLLL, 6);
            if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.j) != null && (value = c1673830tYA.getValue()) != null) {
                z = value.LIZ;
            }
            iReturn.onRawSuccess(new JSONObject().put("code", 1).put("visible", z));
            return;
        }
        iReturn.onFailed(0, "loki context data is null");
    }
}
