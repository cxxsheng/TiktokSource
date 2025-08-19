package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1HFD, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HFD extends C1HFC {
    public static final C1HFD LIZLLL = C1HFG.LIZ;
    public InterfaceC1555070qSc LIZJ;

    @Override // X.C1HFC
    public final void LIZIZ(String serviceName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        InterfaceC1555070qSc interfaceC1555070qSc = this.LIZJ;
        if (interfaceC1555070qSc != null) {
            interfaceC1555070qSc.LIZ(serviceName, 0, null, jSONObject, true);
        }
    }
}
