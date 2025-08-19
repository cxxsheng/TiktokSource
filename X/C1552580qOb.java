package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552580qOb {
    public static final LinkedHashMap<Integer, C1556550qV0> LIZ = new LinkedHashMap<>();

    public static C1556550qV0 LIZ() {
        LinkedHashMap<Integer, C1556550qV0> linkedHashMap = LIZ;
        C1556550qV0 next = null;
        if (!linkedHashMap.isEmpty()) {
            Iterator<C1556550qV0> it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                next = it.next();
            }
        }
        return next;
    }

    public static void LIZJ(int i) {
        LinkedHashMap<Integer, C1556550qV0> linkedHashMap = LIZ;
        if (linkedHashMap.containsKey(Integer.valueOf(i))) {
            linkedHashMap.remove(Integer.valueOf(i));
        }
    }

    public static void LIZIZ(int i, C1556550qV0 adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        LIZ.put(Integer.valueOf(i), adInfo);
    }
}
