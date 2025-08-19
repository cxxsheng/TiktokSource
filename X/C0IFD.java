package X;

import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* renamed from: X.0IFD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IFD {
    public static boolean LIZIZ() {
        String language;
        String language2 = Locale.CHINESE.getLanguage();
        Locale localeLIZ = LIZ();
        if (localeLIZ == null) {
            language = "";
        } else {
            language = localeLIZ.getLanguage();
        }
        return TextUtils.equals(language2, language);
    }

    public static Locale LIZ() {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1740710vI2.LIZJ().getResources().getConfiguration().getLocales().get(0);
        }
        return C1740710vI2.LIZJ().getResources().getConfiguration().locale;
    }
}
