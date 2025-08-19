package X;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xSJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823960xSJ {
    public final Map<String, C1822660xQD> LIZ = Collections.synchronizedMap(new LinkedHashMap());

    public final C1822660xQD LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1822660xQD c1822660xQD = this.LIZ.get(name);
        if (c1822660xQD == null) {
            C1822660xQD c1822660xQD2 = new C1822660xQD(name);
            Map<String, C1822660xQD> userList = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(userList, "userList");
            userList.put(name, c1822660xQD2);
            return c1822660xQD2;
        }
        return c1822660xQD;
    }
}
