package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468590IJa {
    public static boolean LIZ(String str) {
        if (str != null) {
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "Locale.ROOT");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String strSubstringAfterLast = StringsKt__StringsKt.substringAfterLast(lowerCase, '.', "");
            if (strSubstringAfterLast.length() != 0) {
                Set<String> set = C0IJX.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('.');
                sb.append(strSubstringAfterLast);
                if (set.contains(StringBuilderCache.release(sb))) {
                    for (String str2 : C0IJX.LJFF) {
                        if (StringsKt__StringsKt.contains((CharSequence) lowerCase, (CharSequence) str2, true)) {
                            return true;
                        }
                    }
                    if (C468620IJd.LIZIZ() && StringsKt__StringsKt.contains((CharSequence) lowerCase, (CharSequence) "/dcim/camera/", true)) {
                        for (String str3 : C0IJX.LJ) {
                            if (StringsKt__StringsKt.contains((CharSequence) lowerCase, (CharSequence) str3, true)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
