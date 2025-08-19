package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Xe9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857780Xe9 {
    public static final String LIZ(String str) {
        String str2 = File.separator;
        Intrinsics.checkExpressionValueIsNotNull(str2, "File.separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
