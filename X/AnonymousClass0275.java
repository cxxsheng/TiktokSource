package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0275, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0275 {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('/');
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
