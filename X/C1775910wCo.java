package X;

import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775910wCo implements InterfaceC1759020vlZ {
    public final HashMap<String, Pair<Object, C1759010vlY>> LIZ = new HashMap<>();
    public InterfaceC1759020vlZ LIZIZ;

    @Override // X.InterfaceC1759020vlZ
    public final void LIZIZ() {
        InterfaceC1759020vlZ interfaceC1759020vlZ = this.LIZIZ;
        if (interfaceC1759020vlZ != null) {
            interfaceC1759020vlZ.LIZIZ();
        } else {
            this.LIZ.remove("scoreboard_pos");
        }
    }

    @Override // X.InterfaceC1759020vlZ
    public final void LIZ(String key, JSONObject value, C1759010vlY attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC1759020vlZ interfaceC1759020vlZ = this.LIZIZ;
        if (interfaceC1759020vlZ != null) {
            interfaceC1759020vlZ.LIZ(key, value, attributes);
        } else {
            this.LIZ.put(key, TuplesKt.to(value, attributes));
        }
    }
}
