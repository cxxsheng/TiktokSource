package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054T, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C054T {
    public static final String LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i / 1000)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(" 秒");
        return StringBuilderCache.release(sb);
    }
}
