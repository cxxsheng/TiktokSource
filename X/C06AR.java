package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.DecimalFormat;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06AR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06AR {
    @JvmStatic
    public static final String LIZ(long j) {
        if (j < 0) {
            return "0";
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        DecimalFormat decimalFormat = new DecimalFormat(".0");
        if (ImSdkSlowDbOpCostLimitSettings.DEFAULT <= j && j < 100000000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(decimalFormat.format(Float.valueOf(j / 10000.0f)));
            sb.append('w');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(decimalFormat.format(Float.valueOf(j / 1.0E8f)));
        sb2.append((char) 20159);
        return StringBuilderCache.release(sb2);
    }
}
