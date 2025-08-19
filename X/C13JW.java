package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.13JW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JW {
    public static String LIZ(Object obj, String str, String str2) {
        if (obj != null && obj.toString() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{{");
            sb.append(str2);
            sb.append("}}");
            return StringsKt__StringsJVMKt.replace$default(str, StringBuilderCache.release(sb), obj.toString(), false, 4, (Object) null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Value for the variable ");
        sb2.append(str2);
        sb2.append(" is null");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
