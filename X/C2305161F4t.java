package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305161F4t {
    public final Map<Integer, InterfaceC938040aPP> LIZ = new HashMap();

    public C2305161F4t() {
        LIZ(0, new InterfaceC938040aPP() { // from class: X.1F4s
            @Override // X.InterfaceC938040aPP
            public final AbstractC2302801EyB LIZ(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                return new C2305181F4v();
            }
        });
    }

    public final void LIZ(int i, InterfaceC938040aPP factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        ((HashMap) this.LIZ).put(Integer.valueOf(i), factory);
    }
}
