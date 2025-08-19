package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HI, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HI {
    public static final String LIZ(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "str");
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
