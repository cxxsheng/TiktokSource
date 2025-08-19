package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08GP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08GP {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() != 8) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = str.substring(6, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        String strSubstring2 = str.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        return StringBuilderCache.release(sb);
    }
}
