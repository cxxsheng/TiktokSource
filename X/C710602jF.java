package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.02jF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C710602jF {
    public static final String LIZ(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null) && str.length() == 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append((Object) str.subSequence(7, 9));
            sb.append((Object) str.subSequence(1, 7));
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
