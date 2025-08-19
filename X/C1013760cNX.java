package X;

import Y.AObjectS31S0000000_23;
import com.ss.android.common.applog.Range;
import com.ss.android.common.applog.ValleyFillingFrequencyConfig;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* renamed from: X.0cNX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013760cNX {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS31S0000000_23(0));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS31S0000000_23(1));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS31S0000000_23(2));
    public static Long LIZLLL;

    public static Long LIZ() {
        List<Range> rangeConfig = ((ValleyFillingFrequencyConfig) C1014560cOp.LIZIZ.getValue()).getRangeConfig();
        if (rangeConfig == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        for (Range range : rangeConfig) {
            if (range.getS_hour() <= i && range.getE_hour() >= i && (range.getS_hour() != i || range.getS_min() <= i2)) {
                if (range.getE_hour() != i || range.getE_min() > i2) {
                    return Long.valueOf(range.getFrequency());
                }
            }
        }
        return null;
    }
}
