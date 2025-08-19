package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.026r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5770026r {
    public static String LIZ(long j) {
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 1048576.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (StringsKt__StringsJVMKt.endsWith$default(str, "0", false, 2, null) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
            String strSubstring = str.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }
}
