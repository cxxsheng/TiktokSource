package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qe6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562190qe6 {
    public static final C1562190qe6 LIZIZ = new C1562190qe6();
    public static final ConcurrentHashMap<String, Pattern> LIZ = new ConcurrentHashMap<>();

    public static String LIZ(String str) {
        if (str.length() <= 0 || StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null) != str.length() - 1) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - 1);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
