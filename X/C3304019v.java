package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.019v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3304019v {
    public static final Map<Integer, Integer> LIZ;

    static {
        Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d173a);
        Integer numValueOf2 = Integer.valueOf(R.layout.__res_0x7f0d173c);
        LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, numValueOf), TuplesKt.to(3, numValueOf), TuplesKt.to(2, numValueOf2), TuplesKt.to(4, numValueOf2), TuplesKt.to(5, Integer.valueOf(R.layout.__res_0x7f0d1736)), TuplesKt.to(6, Integer.valueOf(R.layout.__res_0x7f0d1738)), TuplesKt.to(0, Integer.valueOf(R.layout.__res_0x7f0d173b)));
    }

    public static final int LIZ(int i) {
        Integer num;
        Map<Integer, Integer> map = LIZ;
        if (map == null || !map.containsKey(Integer.valueOf(i)) || (num = map.get(Integer.valueOf(i))) == null) {
            return R.layout.__res_0x7f0d173b;
        }
        return num.intValue();
    }
}
