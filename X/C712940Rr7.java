package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Rr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712940Rr7 {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "effect_id=", false, 2, (Object) null)) {
            return str;
        }
        String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, "effect_id=", 0, false, 6, (Object) null) + 10, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
