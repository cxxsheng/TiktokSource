package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* renamed from: X.1HGH, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HGH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Long l, String defaultText) {
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
        if (l != null && l.longValue() != -1 && l.longValue() != 0) {
            if (new LongRange(1L, 9999L).contains(l.longValue())) {
                return l.toString();
            }
            if (new LongRange(ImSdkSlowDbOpCostLimitSettings.DEFAULT, 99999999L).contains(l.longValue())) {
                String strLIZIZ = LIZIZ(l.longValue(), ImSdkSlowDbOpCostLimitSettings.DEFAULT, "");
                if (Intrinsics.areEqual(strLIZIZ, "10000.0")) {
                    return "1.0亿";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append("w");
                return StringBuilderCache.release(sb);
            }
            return LIZIZ(l.longValue(), 100000000L, "亿");
        }
        return defaultText;
    }

    public static String LIZIZ(long j, long j2, String str) {
        String string = new BigDecimal(j).divide(new BigDecimal(j2), 1, RoundingMode.HALF_UP).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
