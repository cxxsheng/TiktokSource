package X;

import com.bytedance.android.live.ktv.common.model.api.RateRange;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Phv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656280Phv {
    public static final Map<String, RateRange> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("Perfect", new RateRange(100L, 40L)), TuplesKt.to("Great", new RateRange(40L, 20L)), TuplesKt.to("Good", new RateRange(20L, 0L)));
    public static final Map<String, RateRange> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("Perfect", new RateRange(100L, 90L)), TuplesKt.to("Great", new RateRange(90L, 80L)), TuplesKt.to("Good", new RateRange(80L, 60L)));
    public static final Map<String, Integer> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("Perfect", Integer.valueOf(R.drawable.__res_0x7f086df1)), TuplesKt.to("Great", Integer.valueOf(R.drawable.__res_0x7f086df0)), TuplesKt.to("Good", Integer.valueOf(R.drawable.__res_0x7f086def)));

    public static final int LIZ(float f, Map map) {
        boolean zBooleanValue;
        if (KtvSettingHelper.LJIJJLI()) {
            zBooleanValue = ((Boolean) KtvSettingHelper.LJLJL.getValue()).booleanValue();
        } else {
            zBooleanValue = ((Boolean) C668970Q5s.LLLLLL.getValue(null, C668970Q5s.LIZ[193])).booleanValue();
        }
        if (!zBooleanValue) {
            if (map == null) {
                map = LIZIZ;
            }
        } else {
            map = LIZ;
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Long ceiling = ((RateRange) entry.getValue()).getCeiling();
            Long floor = ((RateRange) entry.getValue()).getFloor();
            if (ceiling != null && floor != null) {
                if (Intrinsics.areEqual(entry.getKey(), "Perfect") && f >= floor.longValue()) {
                    return 3;
                }
                if (f <= ceiling.longValue() && f >= floor.longValue()) {
                    String str = (String) entry.getKey();
                    int iHashCode = str.hashCode();
                    if (iHashCode != 2225373) {
                        if (iHashCode != 69066349) {
                            if (iHashCode != 985815021 || !str.equals("Perfect")) {
                                break;
                            }
                            return 3;
                        }
                        if (str.equals("Great")) {
                            return 2;
                        }
                    } else if (str.equals("Good")) {
                        return 1;
                    }
                }
            }
        }
        return -1;
    }
}
