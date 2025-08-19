package X;

import android.icu.util.ULocale;
import java.util.Locale;

/* renamed from: X.0jj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1296240jj9 {
    public static ULocale LIZ(Object obj) {
        return ULocale.addLikelySubtags((ULocale) obj);
    }

    public static ULocale LIZIZ(Locale locale) {
        return ULocale.forLocale(locale);
    }

    public static String LIZJ(Object obj) {
        return ((ULocale) obj).getScript();
    }
}
