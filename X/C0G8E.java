package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0G8E, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G8E {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(str, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(separator);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
