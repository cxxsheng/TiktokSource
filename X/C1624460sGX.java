package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0sGX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624460sGX {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        return C06XN.LIZ.getValue().LIZIZ();
    }

    public static boolean LIZIZ() {
        return C06XN.LIZ.getValue().LIZJ();
    }

    public static boolean LIZLLL() {
        return C06XN.LIZ.getValue().LJFF();
    }

    public static boolean LIZJ(int i) {
        Boolean bool;
        C06XN c06xn = C06XN.LIZ;
        Map<String, Boolean> mapLJIIIIZZ = c06xn.getValue().LJIIIIZZ();
        if (mapLJIIIIZZ != null && mapLJIIIIZZ.isEmpty()) {
            c06xn.getValue().LJIIJJI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("10", Boolean.FALSE)));
        }
        Map<String, Boolean> mapLJIIIIZZ2 = c06xn.getValue().LJIIIIZZ();
        if (mapLJIIIIZZ2 == null || (bool = mapLJIIIIZZ2.get(String.valueOf(i))) == null) {
            return true;
        }
        return bool.booleanValue();
    }
}
