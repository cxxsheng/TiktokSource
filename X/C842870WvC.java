package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842870WvC {
    public final HashMap<String, String> LIZ = new HashMap<>();

    public final void LJ(Map map) {
        if (map != null) {
            this.LIZ.putAll(map);
        }
    }

    public final void LIZ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strValueOf = String.valueOf(i);
        InterfaceC842860WvB.LIZ.getClass();
        LIZLLL(key, strValueOf, C842850WvA.LIZIZ);
    }

    public final void LIZIZ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strValueOf = String.valueOf(j);
        InterfaceC842860WvB.LIZ.getClass();
        LIZLLL(key, strValueOf, C842850WvA.LIZIZ);
    }

    public final void LIZJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            String json = GsonProtectorUtils.toJson(new Gson(), obj);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            InterfaceC842860WvB.LIZ.getClass();
            LIZLLL(key, json, C842850WvA.LIZIZ);
        }
    }

    public final void LIZLLL(String key, String str, InterfaceC842860WvB rule) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (str != null) {
            this.LIZ.put(key, rule.LIZ(str));
        }
    }
}
