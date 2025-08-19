package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() <= 16) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = str.substring(0, 16);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append("...");
        return StringBuilderCache.release(sb);
    }
}
