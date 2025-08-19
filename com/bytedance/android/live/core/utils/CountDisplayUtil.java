package com.bytedance.android.live.core.utils;

import X.C952260amL;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes16.dex */
public class CountDisplayUtil {
    public static String getDisplayCount(long j) {
        return LIZ(j);
    }

    public static String getDisplayCountDetail(long j) {
        return LIZ(j);
    }

    public static String LIZ(long j) {
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C952260amL.LIZIZ("%.1f", Double.valueOf((j * 1.0d) / 10000.0d)));
        sb.append("w");
        return StringBuilderCache.release(sb);
    }

    public static String getChineseDisplayCountDownRounding(long j) {
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C952260amL.LIZ(Double.valueOf((j * 1.0d) / 10000.0d)));
            sb.append("万");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C952260amL.LIZ(Double.valueOf((j * 1.0d) / 1.0E8d)));
        sb2.append("亿");
        return StringBuilderCache.release(sb2);
    }

    public static String getDouyinChineseCountDetail(long j) {
        if (j >= 100000000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C952260amL.LIZIZ("%.1f", Double.valueOf((j * 1.0d) / 1.0E8d)));
            sb.append("亿");
            return StringBuilderCache.release(sb);
        }
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C952260amL.LIZIZ("%.1f", Double.valueOf((j * 1.0d) / 10000.0d)));
            sb2.append("万");
            return StringBuilderCache.release(sb2);
        }
        return String.valueOf(j);
    }

    public static String getDouyinChineseDisplayCount(long j) {
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C952260amL.LIZIZ("%.1f", Double.valueOf((j * 1.0d) / 10000.0d)));
            sb.append("万");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C952260amL.LIZIZ("%.1f", Double.valueOf((j * 1.0d) / 1.0E8d)));
        sb2.append("亿");
        return StringBuilderCache.release(sb2);
    }
}
