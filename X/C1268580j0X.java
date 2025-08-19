package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* renamed from: X.0j0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268580j0X {
    public static String LIZ(long j, long j2, String str) {
        String string = new BigDecimal(j).divide(new BigDecimal(j2), 1, RoundingMode.HALF_UP).toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
