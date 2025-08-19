package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* renamed from: X.1HGI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HGI {
    public static String LIZ(long j) {
        if (j < 0) {
            return String.valueOf(0);
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            String strLIZJ = LIZJ(j, ImSdkSlowDbOpCostLimitSettings.DEFAULT, "");
            if (strLIZJ.equals("10000.0")) {
                return "1.0亿";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZJ);
            sb.append("w");
            return StringBuilderCache.release(sb);
        }
        return LIZJ(j, 100000000L, "亿");
    }

    public static String LIZIZ(long j) {
        if (j < 0) {
            return String.valueOf(0);
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            String strLIZJ = LIZJ(j, ImSdkSlowDbOpCostLimitSettings.DEFAULT, "");
            if (strLIZJ.equals("10000.0")) {
                return "1.0亿";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZJ);
            sb.append("万");
            return StringBuilderCache.release(sb);
        }
        return LIZJ(j, 100000000L, "亿");
    }

    public static String LIZJ(long j, long j2, String str) {
        String string = new BigDecimal(j).divide(new BigDecimal(j2), 1, RoundingMode.HALF_UP).toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
