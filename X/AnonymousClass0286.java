package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0286, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0286 {
    public static final String LIZ(String str, String str2, String str3) {
        if (str != null) {
            if (!StringsKt__StringsKt.isBlank(str)) {
                if (!StringsKt__StringsKt.isBlank(str2) && str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                    String string = Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                if (str != null) {
                    return str;
                }
            } else {
                return str;
            }
        }
        return "";
    }
}
