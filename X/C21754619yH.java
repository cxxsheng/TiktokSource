package X;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.19yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21754619yH {
    public static final SimpleDateFormat LIZ;
    public static final SimpleDateFormat LIZIZ;
    public static final SimpleDateFormat LIZJ;
    public static final SimpleDateFormat LIZLLL;
    public static final SimpleDateFormat LJ;

    static {
        Locale locale = Locale.ENGLISH;
        LIZ = new SimpleDateFormat("mm:ss", locale);
        LIZIZ = new SimpleDateFormat("HH:mm:ss", locale);
        LIZJ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", locale);
        LIZLLL = new SimpleDateFormat("yyyy", locale);
        LJ = new SimpleDateFormat("yyyy-MM-dd", locale);
    }

    public static String LIZ(int i, long j) {
        SimpleDateFormat simpleDateFormat;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            simpleDateFormat = LIZJ;
                        } else {
                            simpleDateFormat = LJ;
                        }
                    } else {
                        simpleDateFormat = LIZLLL;
                    }
                } else {
                    simpleDateFormat = LIZ;
                }
            } else {
                simpleDateFormat = LIZIZ;
            }
        } else {
            simpleDateFormat = LIZJ;
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        String str = simpleDateFormat.format(Long.valueOf(j));
        if (str == null) {
            return "";
        }
        return str;
    }
}
