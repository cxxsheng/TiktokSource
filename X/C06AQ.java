package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06AQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06AQ {
    public static String LIZ(long j) {
        String strRelease;
        if (j < 0) {
            strRelease = "0";
        } else {
            strRelease = "";
        }
        boolean z = false;
        if (0 <= j && j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            strRelease = String.valueOf(j);
        }
        if (ImSdkSlowDbOpCostLimitSettings.DEFAULT <= j && j < 100000000) {
            z = true;
        }
        if (z) {
            String str = new DecimalFormat(".0").format(Float.valueOf(j / 10000.0f));
            Intrinsics.checkNotNull(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append((char) 19975);
            strRelease = StringBuilderCache.release(sb);
        }
        if (j >= 100000000) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(new DecimalFormat(".0").format(Float.valueOf(j / 1.0E8f)));
            sb2.append((char) 20159);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }
}
