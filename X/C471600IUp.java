package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471600IUp {
    public static final Map<String, Integer> LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = C1F6D.LJIIIIZZ(jsonObject).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            linkedHashMap.put(str, Integer.valueOf(C1F6D.LJFF(jsonObject, str, 0)));
        }
        return linkedHashMap;
    }
}
