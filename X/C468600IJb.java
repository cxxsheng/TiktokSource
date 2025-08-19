package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468600IJb {
    public static boolean LIZ(String str) {
        if (str != null) {
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "Locale.ROOT");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String strSubstringAfterLast = StringsKt__StringsKt.substringAfterLast(lowerCase, '.', "");
            if (strSubstringAfterLast.length() != 0) {
                Set<String> set = C0IJY.LJFF;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('.');
                sb.append(strSubstringAfterLast);
                if (set.contains(StringBuilderCache.release(sb))) {
                    for (String str2 : C0IJY.LJ) {
                        if (StringsKt__StringsKt.contains((CharSequence) lowerCase, (CharSequence) str2, true)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
