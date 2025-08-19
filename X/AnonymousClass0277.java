package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0277, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0277 {
    public static final String LIZ(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            String strTrimEnd = StringsKt__StringsKt.trimEnd(str, '/');
            String strTrimStart = StringsKt__StringsKt.trimStart(str2, '/');
            if (strTrimStart.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strTrimEnd);
                sb.append('/');
                sb.append(strTrimStart);
                return StringBuilderCache.release(sb);
            }
            return strTrimEnd;
        }
        return null;
    }
}
