package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16OB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OB implements InterfaceC20819416Sf {
    public final InterfaceC1916910zsE LIZ;

    @Override // X.InterfaceC20819416Sf
    public final Map<String, String> LIZ() {
        return this.LIZ.g1().LLLZZIL().LIZ();
    }

    public C16OB(InterfaceC1916910zsE context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC20819416Sf
    public final void LIZIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ.g1().LLLZZIL().LIZIZ(eventName, map);
    }

    public final void LIZJ(String str, String str2, JSONObject jSONObject) {
        this.LIZ.g1().LLLZZIL().LIZJ(str, str2, jSONObject);
    }
}
