package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0p2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500610p2m {
    public static void LIZ(C1019700cX7 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        JSONObject jSONObjectLIZ = C607202Ih.LIZ(new Pair[0]);
        jSONObjectLIZ.put("schema", info.LIZ);
        jSONObjectLIZ.put("host", info.LIZIZ);
        jSONObjectLIZ.put("url", info.LIZJ);
        jSONObjectLIZ.put("newUrl", info.LIZLLL);
        jSONObjectLIZ.put("live_sdk_init", C1500620p2n.LIZ.LIZLLL.LIZ());
        C524120KaF.LIZ.LIZIZ("live_hybrid_log_with_schema", jSONObjectLIZ);
    }
}
