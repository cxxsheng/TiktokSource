package X;

import android.net.Uri;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.026o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5767026o {
    public static final String LIZ(Uri uri) {
        String encodedAuthority;
        int iIndexOf$default;
        if (Build.VERSION.SDK_INT <= 27 && (encodedAuthority = uri.getEncodedAuthority()) != null && encodedAuthority.length() > 0 && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) encodedAuthority, "\\", 0, false, 6, (Object) null)) >= 0 && iIndexOf$default <= encodedAuthority.length()) {
            String strSubstring = encodedAuthority.substring(0, iIndexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }
        return uri.getEncodedAuthority();
    }

    public static final String LIZIZ(Uri uri) {
        String strSubstring;
        if (Build.VERSION.SDK_INT <= 27) {
            String strLIZ = LIZ(uri);
            if (strLIZ != null) {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZ, '@', 0, false, 6, (Object) null);
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ, ':', iLastIndexOf$default, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    strSubstring = strLIZ.substring(iLastIndexOf$default + 1);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                } else {
                    strSubstring = strLIZ.substring(iLastIndexOf$default + 1, iIndexOf$default);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
            } else {
                strSubstring = null;
            }
            return Uri.decode(strSubstring);
        }
        return uri.getHost();
    }
}
