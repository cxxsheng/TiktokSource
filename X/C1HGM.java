package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* renamed from: X.1HGM, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HGM {
    public static String LIZ(long j) {
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            return LIZIZ(j, ImSdkSlowDbOpCostLimitSettings.DEFAULT, "万");
        }
        return LIZIZ(j, 100000000L, "亿");
    }

    public static String LIZIZ(long j, long j2, String str) {
        String string = new BigDecimal(j).divide(new BigDecimal(j2), 1, RoundingMode.HALF_UP).toString();
        if ('0' == string.charAt(string.length() - 1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string.substring(0, string.length() - 2));
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string);
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }
}
