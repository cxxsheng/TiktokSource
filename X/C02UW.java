package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02UW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UW {
    public static final boolean LIZ(String str, String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) string, false, 2, (Object) null);
    }
}
