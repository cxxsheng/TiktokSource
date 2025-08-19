package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cQ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015300cQ1 extends AbstractC1015100cPh {
    public final Map<String, String> LIZ;

    @Override // X.AbstractC1015100cPh
    public final Object LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1014840cPH
    public final JSONObject toJson() {
        return C599402Fh.LIZIZ(this.LIZ);
    }

    public C1015300cQ1(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    @Override // X.InterfaceC1014840cPH
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.get(key);
    }

    @Override // X.InterfaceC1014840cPH
    public final boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.containsKey(key);
    }

    @Override // X.InterfaceC1014840cPH
    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1022990ccQ.LIZLLL(this.LIZ, key, String.valueOf(obj));
    }

    @Override // X.InterfaceC1014840cPH
    public final void put(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, String.valueOf(obj));
    }
}
