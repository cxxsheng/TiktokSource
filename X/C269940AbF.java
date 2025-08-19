package X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0AbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269940AbF {
    public final Map<String, List<String>> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("actions", new ArrayList()), TuplesKt.to("others", new ArrayList()));

    public final void LIZ(String str) {
        List<String> list;
        if (str != null && (list = this.LIZ.get("actions")) != null) {
            list.add(str);
        }
    }
}
