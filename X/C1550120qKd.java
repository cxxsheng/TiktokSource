package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550120qKd extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "openSchema";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("schema");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() == 0) {
            iReturn.onFailed(0, "schema is empty");
            return;
        }
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJII(params.optString("creative_id"));
        c1554270qRK.LJIILL(params.optString("log_extra"));
        c1554270qRK.LJIJ(strOptString);
        c1554270qRK.LJIILLIIL(strOptString);
        c1554270qRK.LJJIFFI(strOptString);
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL != null) {
            ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LIZIZ(c1554520qRj, contextLIZLLL).execute();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", "success");
            iReturn.onSuccess(jSONObject);
        }
        iReturn.onFailed(0, "context is NULL");
    }
}
