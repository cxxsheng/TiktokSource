package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01SS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SS {
    public static final Pair<String, String> LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "_", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return null;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return new Pair<>(strSubstring, strSubstring2);
    }

    public static final String LIZ(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
