package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYJ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RYJ {
    public static final String LIZ(String str, String toBeAppend) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(toBeAppend, "toBeAppend");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" AND ");
            sb2.append(toBeAppend);
            toBeAppend = StringBuilderCache.release(sb2);
        }
        sb.append(toBeAppend);
        return StringBuilderCache.release(sb);
    }
}
