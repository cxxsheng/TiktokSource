package X;

import java.util.Locale;
import java.util.regex.Matcher;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0iX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250290iX2 {
    public static C1250020iWb LIZ(String str) {
        String lowerCase;
        String lowerCase2;
        C1250020iWb c1250020iWb = null;
        if (str != null) {
            Matcher matcher = C1250020iWb.LIZLLL.matcher(str);
            if (!matcher.lookingAt()) {
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                Locale locale = Locale.US;
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
                lowerCase = strGroup.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            String strGroup2 = matcher.group(2);
            if (strGroup2 != null) {
                Locale locale2 = Locale.US;
                Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.US");
                lowerCase2 = strGroup2.toLowerCase(locale2);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase2 = null;
            }
            Matcher matcher2 = C1250020iWb.LJ.matcher(str);
            int iEnd = matcher.end();
            String str2 = null;
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    return null;
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 != null && StringsKt__StringsJVMKt.equals(strGroup3, "charset", true)) {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 != null) {
                        if (StringsKt__StringsJVMKt.startsWith$default(strGroup4, "'", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strGroup4, "'", false, 2, null) && strGroup4.length() > 2) {
                            strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                            Intrinsics.checkExpressionValueIsNotNull(strGroup4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        }
                    } else {
                        strGroup4 = matcher2.group(3);
                        if (strGroup4 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                    if (str2 != null && !StringsKt__StringsJVMKt.equals(strGroup4, str2, true)) {
                        return null;
                    }
                    iEnd = matcher2.end();
                    str2 = strGroup4;
                } else {
                    iEnd = matcher2.end();
                }
            }
            if (lowerCase == null) {
                lowerCase = "";
            }
            if (lowerCase2 == null) {
                lowerCase2 = "";
            }
            c1250020iWb = new C1250020iWb(str, lowerCase, lowerCase2);
        }
        return c1250020iWb;
    }
}
