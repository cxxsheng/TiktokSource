package X;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830540xcv {
    public static Map LIZ() {
        Map<String, ? extends AbstractC1830560xcx> map;
        if (C1830670xd8.LIZ == null) {
            if (C1830590xd0.LIZLLL.LJFF()) {
                Map mutableMap = MapsKt__MapsKt.toMutableMap(C1830670xd8.LIZJ);
                mutableMap.putAll(C1830670xd8.LIZIZ);
                map = MapsKt__MapsKt.toMap(mutableMap);
            } else {
                map = C1830670xd8.LIZJ;
            }
            C1830670xd8.LIZ = map;
        }
        Map<String, ? extends AbstractC1830530xcu> map2 = C1830670xd8.LIZ;
        Intrinsics.checkNotNull(map2);
        return map2;
    }
}
