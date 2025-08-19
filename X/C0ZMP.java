package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZMP, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZMP {
    @JvmStatic
    public static String LIZ(int i, long j) {
        if (i <= 0) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%0");
        sb.append(i);
        sb.append('d');
        String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
