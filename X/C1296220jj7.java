package X;

import java.util.Locale;

/* renamed from: X.0jj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1296220jj7 {
    public static final Locale[] LIZ = {new Locale("en", "XA"), new Locale("ar", "XB")};

    public static Locale LIZ(String str) {
        return Locale.forLanguageTag(str);
    }

    public static boolean LIZIZ(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return true;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage())) {
            return false;
        }
        Locale[] localeArr = LIZ;
        int length = localeArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (localeArr[i].equals(locale)) {
                    break;
                }
                i++;
            } else {
                for (Locale locale3 : LIZ) {
                    if (!locale3.equals(locale2)) {
                    }
                }
                String strLIZ = C1296230jj8.LIZ(locale);
                if (strLIZ.isEmpty()) {
                    String country = locale.getCountry();
                    if (country.isEmpty() || country.equals(locale2.getCountry())) {
                        return true;
                    }
                    return false;
                }
                return strLIZ.equals(C1296230jj8.LIZ(locale2));
            }
        }
        return false;
    }
}
