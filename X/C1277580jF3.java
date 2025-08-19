package X;

import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jF3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277580jF3 {
    public static int LIZ(Matcher matcher, String str, StringBuffer stringBuffer, int i, String str2) {
        int iStart = matcher.start();
        if (str != null) {
            String strSubstring = str.substring(i, iStart);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            stringBuffer.append(strSubstring);
            stringBuffer.append(str2);
            return matcher.end();
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }
}
