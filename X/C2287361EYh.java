package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287361EYh {
    public static String LIZ(long j) {
        if (C2308711FIk.LIZ) {
            return C1478810oTc.LIZLLL(j, "w");
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 100000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1756140vgv.LIZ("%.1f", Double.valueOf((j * 1.0d) / 10000.0d)));
            sb.append("万");
            return StringBuilderCache.release(sb);
        }
        if (j < 1000000) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1756140vgv.LIZ("%.0f", Double.valueOf((j * 1.0d) / 10000.0d)));
            sb2.append("万");
            return StringBuilderCache.release(sb2);
        }
        if (j < 10000000) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C1756140vgv.LIZ("%.0f", Double.valueOf((j * 1.0d) / 10000.0d)));
            sb3.append("万");
            return StringBuilderCache.release(sb3);
        }
        if (j < 100000000) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C1756140vgv.LIZ("%.1f", Double.valueOf((j * 1.0d) / 1.0E7d)));
            sb4.append("千万");
            return StringBuilderCache.release(sb4);
        }
        if (j < 1000000000) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(C1756140vgv.LIZ("%.1f", Double.valueOf((j * 1.0d) / 1.0E8d)));
            sb5.append("亿");
            return StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(C1756140vgv.LIZ("%.0f", Double.valueOf((j * 1.0d) / 1.0E8d)));
        sb6.append("亿");
        return StringBuilderCache.release(sb6);
    }
}
