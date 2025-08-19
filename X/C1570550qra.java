package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570550qra {
    @JvmStatic
    public static String LIZ() {
        String strRelease;
        Locale currentSystemLocale = LocaleBusinessUtils.getCurrentSystemLocale();
        String script = currentSystemLocale.getScript();
        String country = currentSystemLocale.getCountry();
        if (Intrinsics.areEqual(currentSystemLocale.getLanguage(), "zh") && ((script == null || script.length() == 0) && (Intrinsics.areEqual("TW", country) || Intrinsics.areEqual("HK", country) || Intrinsics.areEqual("MO", country)))) {
            script = "Hant";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentSystemLocale.getLanguage());
        Intrinsics.checkNotNull(script);
        if (script.length() == 0) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('-');
            sb2.append(script);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }
}
