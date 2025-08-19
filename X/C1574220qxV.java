package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574220qxV extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "downgrade";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        InterfaceC21510018zv interfaceC21510018zv;
        C1574870qyY c1574870qyY;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1553790qQY c1553790qQYLIZLLL = contextHolder.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null && (c1574870qyY = c1553790qQYLIZLLL.LIZ) != null) {
            c1574870qyY.LJII++;
            c1574870qyY.LIZ(contextHolder);
        }
        String strOptString = params.optString("msg", "downgrade by fe");
        iReturn.onSuccess("success");
        C1519400pX5 c1519400pX5 = contextHolder.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            contextHolder.LJ.LJIIIIZZ().LJI(interfaceC21510018zv, new C1673790tY6(-1, 2, strOptString));
        }
    }
}
