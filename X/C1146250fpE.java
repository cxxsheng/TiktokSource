package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146250fpE {
    public final Map<String, String> LIZ = new LinkedHashMap();

    public final C1146020for LIZ() {
        return new C1146020for(MapsKt__MapsKt.toMap(this.LIZ));
    }

    public final void LIZIZ(String str) {
        this.LIZ.put("action_type", str);
    }

    public final void LIZJ(String str) {
        Map<String, String> map = this.LIZ;
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
    }

    public final void LJ(String str) {
        Map<String, String> map = this.LIZ;
        if (str == null) {
            str = "";
        }
        map.put("trigger_scene", str);
    }

    public final void LIZLLL(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> map = this.LIZ;
        if (str == null) {
            str = "";
        }
        map.put(key, str);
    }
}
