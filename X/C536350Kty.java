package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Kty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536350Kty {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(CharSequence str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() == 0) {
            return true;
        }
        return false;
    }

    public static String LIZIZ(String str) {
        int iLastIndexOf$default;
        if (str == null || (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null)) <= 0) {
            return "";
        }
        String strSubstring = str.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean LIZ(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence != null && charSequence2 != null) {
            String str = (String) charSequence;
            int length = str.length();
            String str2 = (String) charSequence2;
            if (length == str2.length()) {
                if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
                    return Intrinsics.areEqual(charSequence, charSequence2);
                }
                for (int i = 0; i < length; i++) {
                    if (str.charAt(i) != str2.charAt(i)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }
}
