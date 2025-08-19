package com.bytedance.android.live.core.utils;

import X.C1478810oTc;
import X.C1878570ysO;
import android.util.Pair;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes16.dex */
public class LiveCountDisplayUtil {
    public static String getDisplayCount(long j) {
        return C1478810oTc.LIZLLL(j, "w");
    }

    public static Pair<String, String> LIZIZ(long j) {
        String strLIZ;
        String strLIZ2;
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return new Pair<>(String.valueOf(j), "");
        }
        if (j < 100000000) {
            long j2 = (j * 10) / ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            if (j2 % 10 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j2 / 10);
                sb.append("");
                strLIZ2 = StringBuilderCache.release(sb);
            } else {
                strLIZ2 = C1878570ysO.LIZ("%.1f", Float.valueOf(j2 / 10.0f));
            }
            return new Pair<>(strLIZ2, "万");
        }
        long j3 = (j * 10) / 100000000;
        if (j3 % 10 == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j3 / 10);
            sb2.append("");
            strLIZ = StringBuilderCache.release(sb2);
        } else {
            strLIZ = C1878570ysO.LIZ("%.1f", Float.valueOf(j3 / 10.0f));
        }
        return new Pair<>(strLIZ, "亿");
    }

    public static String LIZ(long j) {
        String strLIZ;
        String strLIZ2;
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 100000000) {
            long j2 = (j * 10) / ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            if (j2 % 10 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j2 / 10);
                sb.append("");
                strLIZ2 = StringBuilderCache.release(sb);
            } else {
                strLIZ2 = C1878570ysO.LIZ("%.1f", Float.valueOf(j2 / 10.0f));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZ2);
            sb2.append("万");
            return StringBuilderCache.release(sb2);
        }
        long j3 = (j * 10) / 100000000;
        if (j3 % 10 == 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(j3 / 10);
            sb3.append("");
            strLIZ = StringBuilderCache.release(sb3);
        } else {
            strLIZ = C1878570ysO.LIZ("%.1f", Float.valueOf(j3 / 10.0f));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strLIZ);
        sb4.append("亿");
        return StringBuilderCache.release(sb4);
    }
}
