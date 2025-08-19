package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HG, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HG {
    public static String LIZ(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() > i) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, i - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
