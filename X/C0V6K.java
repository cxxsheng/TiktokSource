package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0V6K, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6K {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "@", 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            return "";
        }
        String strSubstring = str.substring(iLastIndexOf$default, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
