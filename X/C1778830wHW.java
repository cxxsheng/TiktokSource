package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wHW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778830wHW {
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
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        return str;
    }
}
