package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ak5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950860ak5 {
    public static Map LIZ(Map objMap) {
        Intrinsics.checkNotNullParameter(objMap, "objMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayListLIZLLL = C950360ajH.LIZLLL(objMap);
        int i = 0;
        while (true) {
            Intrinsics.checkNotNullParameter(arrayListLIZLLL, "<this>");
            if (i < arrayListLIZLLL.size()) {
                Object obj = arrayListLIZLLL.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "_mKeys[i]");
                Object obj2 = objMap.get(obj);
                if (obj2 != null) {
                    linkedHashMap.put(obj, String.valueOf(obj2));
                }
                i++;
            } else {
                return linkedHashMap;
            }
        }
    }
}
