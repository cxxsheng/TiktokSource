package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HGN, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HGN {
    public static final String LIZ(long j) {
        if (j < 0) {
            return "0";
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            String strLIZIZ = LIZIZ(j, ImSdkSlowDbOpCostLimitSettings.DEFAULT, "");
            if (Intrinsics.areEqual(strLIZIZ, "10000.0")) {
                return "1.0 亿";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append(" 万");
            return StringBuilderCache.release(sb);
        }
        return LIZIZ(j, 100000000L, " 亿");
    }

    public static final String LIZIZ(long j, long j2, String str) {
        BigDecimal bigDecimalDivide = new BigDecimal(j).divide(new BigDecimal(j2), 1, RoundingMode.HALF_UP);
        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
        String string = bigDecimalDivide.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
