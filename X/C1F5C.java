package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F5C, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F5C {
    public final ArrayList<C1F58> LIZ = new ArrayList<>();
    public final Map<String, String> LIZIZ = new HashMap();
    public C1F5D LIZJ = new C1F5D() { // from class: X.1F5E
        @Override // X.C1F5D
        public final void LIZ(String eventName, JSONObject category, JSONObject metric, JSONObject extra, JSONObject common) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(metric, "metric");
            Intrinsics.checkNotNullParameter(extra, "extra");
            Intrinsics.checkNotNullParameter(common, "common");
        }
    };

    public final void LIZ(C1F58 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZ.add(interceptor);
    }
}
