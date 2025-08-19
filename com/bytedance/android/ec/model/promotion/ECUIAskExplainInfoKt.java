package com.bytedance.android.ec.model.promotion;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECUIAskExplainInfoKt {
    public static final String transAskExplainNum(long j) {
        if (j >= 1000000) {
            return "99万+";
        }
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf((j * 1.0d) / 10000)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            if ('0' == str.charAt(str.length() - 1)) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = str.substring(0, str.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append((char) 19975);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append((char) 19975);
            return StringBuilderCache.release(sb2);
        }
        return String.valueOf(j);
    }
}
