package X;

import O.O;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813260VoX {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");

    public static final String LIZ(String str) {
        if (str != null && str.length() != 0) {
            if (str.length() < 30) {
                return "*****";
            }
            new StringBuilder();
            String strSubstring = str.substring(0, 10);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strSubstring2 = str.substring(str.length() - 10, str.length());
            Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return O.C(strSubstring, "*****", strSubstring2);
        }
        return String.valueOf(str);
    }
}
