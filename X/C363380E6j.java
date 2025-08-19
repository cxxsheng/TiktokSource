package X;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0E6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363380E6j {
    public static final Map<String, Object> LIZ(C0E6Y c0e6y) {
        Map<String, Object> mapLIZLLL;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("node_key", c0e6y.LJIJJ());
        pairArr[1] = TuplesKt.to("fields", c0e6y.LJIILLIIL());
        C0E5Z c0e5zLJIILJJIL = c0e6y.LJIILJJIL();
        if (c0e5zLJIILJJIL != null) {
            mapLIZLLL = c0e5zLJIILJJIL.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        pairArr[2] = TuplesKt.to("features", mapLIZLLL);
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}
