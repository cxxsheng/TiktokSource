package X;

import com.GlobalProxyLancet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02R4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02R4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(internal|external)(/\\w+?/[$$.*|\\w+].+?.*)").matcher(path).find()) {
            return false;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "$$", false, 2, (Object) null) || StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null).size() >= 4) {
            return true;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"$$"}, false, 0, 6, (Object) null);
        if (listSplit$default == null || listSplit$default.isEmpty() || listSplit$default.size() > 2) {
            return false;
        }
        String str = (String) listSplit$default.get(1);
        if ((!StringsKt__StringsJVMKt.startsWith$default(str, "^", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "$", false, 2, null)) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".*", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\.", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\[", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\(", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\{", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "^", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "$", false, 2, (Object) null)) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '*') {
                i++;
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            if (str.charAt(i4) == '+') {
                i3++;
            }
        }
        int i5 = 0;
        for (int i6 = 0; i6 < str.length(); i6++) {
            if (str.charAt(i6) == '?') {
                i5++;
            }
        }
        if (i > 2 || i3 > 1 || i5 > 1 || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "[ - ]", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
