package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20888316hq {
    public static String LIZ(String str) {
        if (str == null || str.length() == 0 || str.length() <= 5) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = str.substring(0, 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append("...");
        return StringBuilderCache.release(sb);
    }
}
