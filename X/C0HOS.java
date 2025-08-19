package X;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HOS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HOS {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "application/json", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "text/plain", false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
