package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021320cZj {
    public static final Map<String, C1023000ccR> LIZ = new LinkedHashMap();

    public static C1023000ccR LIZ(String reactId) {
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        if (reactId.length() == 0) {
            return null;
        }
        Map<String, C1023000ccR> map = LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(reactId) == null) {
            map.put(reactId, new C1023000ccR());
        }
        return (C1023000ccR) linkedHashMap.get(reactId);
    }
}
