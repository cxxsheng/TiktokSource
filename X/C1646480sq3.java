package X;

import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;

/* renamed from: X.0sq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646480sq3 {
    public static final Map<Integer, Integer> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(2, 0), TuplesKt.to(0, 1), TuplesKt.to(1, 2));
    public static final Map<Integer, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(1, 0), TuplesKt.to(0, 2), TuplesKt.to(2, 1));
    public static final Set<Integer> LIZJ = SetsKt__SetsJVMKt.setOf(1);

    public static String LIZ(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "" : "desc" : "asc" : "default";
    }

    public static String LIZIZ() {
        return LIZ(C1648290ssy.LJIILL(C1648290ssy.LJFF()));
    }

    public static boolean LIZLLL(int i) {
        if (((Number) C1646450sq0.LIZJ.getValue(null, C1646450sq0.LIZ[1])).intValue() != 0 && LIZJ.contains(Integer.valueOf(i)) && !GiftUtilsKt.LJIJJLI()) {
            return true;
        }
        return false;
    }

    public static int LIZJ(int i) {
        Integer num;
        int iIntValue = ((Number) C1646450sq0.LIZJ.getValue(null, C1646450sq0.LIZ[1])).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 2 && (num = LIZIZ.get(Integer.valueOf(i))) != null) {
                    return num.intValue();
                }
                return 0;
            }
            Integer num2 = LIZ.get(Integer.valueOf(i));
            if (num2 != null) {
                return num2.intValue();
            }
            return 0;
        }
        return 0;
    }
}
