package X;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Locale;

/* renamed from: X.0amL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952260amL {
    public static String LIZ(Double d) {
        DecimalFormat decimalFormat = new DecimalFormat("#.#");
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        return decimalFormat.format(d);
    }

    public static String LIZIZ(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }
}
