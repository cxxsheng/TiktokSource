package X;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.0dj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065550dj4 {
    public static final SimpleDateFormat LIZ;
    public static final SimpleDateFormat LIZIZ;
    public static final SimpleDateFormat LIZJ;

    static {
        Locale locale = Locale.getDefault();
        LIZ = new SimpleDateFormat("yyyy-MM-dd", locale);
        new SimpleDateFormat("yyyy年MM月dd日", locale);
        LIZIZ = new SimpleDateFormat("MM-dd", locale);
        new SimpleDateFormat("MM月dd日", locale);
        LIZJ = new SimpleDateFormat("HH:mm", locale);
        new SimpleDateFormat("yyyy.MM.dd", locale);
        new SimpleDateFormat("MM.dd", locale);
        new SimpleDateFormat("yyyy-MM-dd HH:mm", locale);
    }
}
