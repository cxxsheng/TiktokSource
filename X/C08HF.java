package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HF, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i, String str) {
        if (str.length() < i) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append("...");
        return StringBuilderCache.release(sb);
    }
}
