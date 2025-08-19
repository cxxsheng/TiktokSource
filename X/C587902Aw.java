package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C587902Aw {
    public static final float LIZ(float f, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%.");
        sb.append(i);
        sb.append('f');
        String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return Float.parseFloat(str);
    }
}
