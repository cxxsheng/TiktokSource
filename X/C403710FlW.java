package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0FlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403710FlW {
    public static final JSONArray LIZ(List<C1211140hVt> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((C1211140hVt) it.next()).LJIJ());
        }
        return jSONArray;
    }
}
