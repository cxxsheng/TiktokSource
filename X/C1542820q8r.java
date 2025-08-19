package X;

import android.content.Context;
import com.bytedance.ies.android.base.runtime.depend.IUserDepend;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542820q8r extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "login";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, final InterfaceC1565110qio iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        final IUserDepend iUserDepend = C1544500qBZ.LJIIJ;
        if (iUserDepend != null) {
            if (iUserDepend.hasLogin()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "loggedIn");
                iReturn.onSuccess(jSONObject);
                return;
            } else {
                Context contextLIZLLL = LIZLLL();
                if (contextLIZLLL != null) {
                    iUserDepend.login(contextLIZLLL, new InterfaceC19572811b9() { // from class: X.0q8s
                        @Override // X.InterfaceC19572811b9
                        public final void onFail() throws JSONException {
                            InterfaceC1565110qio interfaceC1565110qio = iReturn;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("status", "cancelled");
                            interfaceC1565110qio.onSuccess(jSONObject2);
                        }

                        @Override // X.InterfaceC19572811b9
                        public final void onSuccess() throws JSONException {
                            if (iUserDepend.hasLogin()) {
                                InterfaceC1565110qio interfaceC1565110qio = iReturn;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("status", "loggedIn");
                                interfaceC1565110qio.onSuccess(jSONObject2);
                                return;
                            }
                            InterfaceC1565110qio interfaceC1565110qio2 = iReturn;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("status", "cancelled");
                            interfaceC1565110qio2.onSuccess(jSONObject3);
                        }
                    });
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
        }
        iReturn.onFailed(0, "userDepend depend is null");
    }
}
