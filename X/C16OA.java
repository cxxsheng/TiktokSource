package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16OA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OA implements InterfaceC20819516Sg {
    public final InterfaceC1918100zu9 LIZ;

    @Override // X.InterfaceC20819516Sg
    public final Map<String, String> LIZ() {
        return this.LIZ.g1().LLLZZIL().LIZ();
    }

    public C16OA(InterfaceC1918100zu9 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC20819516Sg
    public final void LIZIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ.g1().LLLZZIL().LIZIZ(eventName, map);
    }

    public final void LIZJ(String str, String str2, JSONObject jSONObject) {
        this.LIZ.g1().LLLZZIL().LIZJ(str, str2, jSONObject);
    }
}
