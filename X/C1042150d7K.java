package X;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.0d7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042150d7K {
    public static final SimpleDateFormat LIZ;
    public static final SimpleDateFormat LIZIZ;
    public static final SimpleDateFormat LIZJ;

    static {
        Locale locale = Locale.getDefault();
        LIZ = new SimpleDateFormat("yyyy-MM-dd", locale);
        LIZIZ = new SimpleDateFormat("MM-dd", locale);
        LIZJ = new SimpleDateFormat("HH:mm", locale);
    }
}
