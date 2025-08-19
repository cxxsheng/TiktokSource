package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439460H4z {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        if (j >= 10000000) {
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf((j * 1.0d) / 10000)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append((char) 19975);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(j);
    }
}
