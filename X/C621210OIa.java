package X;

import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621210OIa {
    public final Map<String, String> LIZ = new LinkedHashMap();
    public final Map<String, Pair<String, String>> LIZIZ = new LinkedHashMap();

    public static void LIZJ(String str, Pair pair) {
        C622230OLy c622230OLy = new C622230OLy("schema_report", BaseParams.INSTANCE);
        c622230OLy.LIZJ("location", (String) pair.getFirst());
        c622230OLy.LIZJ("business", "live_purchase_refactor");
        c622230OLy.LIZJ("in_schema", str);
        c622230OLy.LIZJ("out_schema", (String) pair.getSecond());
        c622230OLy.LJII(null);
    }

    public final void LIZ(String sessionId, String str) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (this.LIZIZ.containsKey(sessionId)) {
            Pair<String, String> pairRemove = this.LIZIZ.remove(sessionId);
            if (pairRemove != null) {
                LIZJ(str, pairRemove);
                return;
            }
            return;
        }
        this.LIZ.put(sessionId, str);
    }

    public final void LIZIZ(String sessionId, Pair<String, String> schema) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (this.LIZ.containsKey(sessionId)) {
            String strRemove = this.LIZ.remove(sessionId);
            if (strRemove != null) {
                LIZJ(strRemove, schema);
                return;
            }
            return;
        }
        this.LIZIZ.put(sessionId, schema);
    }
}
