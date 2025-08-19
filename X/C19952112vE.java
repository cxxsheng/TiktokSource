package X;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12vE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19952112vE {
    public static int LIZ;
    public static long LIZIZ;
    public static int LIZJ;
    public static long LIZLLL;
    public static int LJ;
    public static int LJFF;

    public static int LIZJ() {
        LJII();
        return LIZ;
    }

    public static int LJ() {
        LJII();
        return LJFF;
    }

    public static int LJFF() {
        LJII();
        return LJ;
    }

    public static int LJI() {
        LJII();
        int i = LJ;
        if (i == 1) {
            return 7;
        }
        int i2 = 3;
        if (i != 3) {
            int i3 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    i3 = 6;
                    if (i != 6) {
                        if (i != 7) {
                            return 1;
                        }
                    }
                }
                return i3;
            }
            return i2;
        }
        return 2;
    }

    public static int LIZLLL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZLLL > 20000) {
            LIZLLL = jCurrentTimeMillis;
            Calendar calendar = C19935912sc.LIZ;
            Intrinsics.checkNotNullExpressionValue(calendar, "<get-calendar>(...)");
            synchronized (calendar) {
                calendar.setTimeInMillis(jCurrentTimeMillis);
                LIZJ = calendar.get(12);
            }
        }
        return LIZJ;
    }

    public static void LJII() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ > 900000) {
            LIZIZ = jCurrentTimeMillis;
            Calendar calendar = C19935912sc.LIZ;
            Intrinsics.checkNotNullExpressionValue(calendar, "<get-calendar>(...)");
            synchronized (calendar) {
                calendar.setTimeInMillis(jCurrentTimeMillis);
                LIZ = calendar.get(11);
                LJ = calendar.get(7);
                LJFF = calendar.get(5);
                calendar.get(6);
            }
        }
    }

    public static String LIZ(long j) {
        String str;
        if (j <= 0) {
            return "null";
        }
        SimpleDateFormat simpleDateFormat = C19952212vF.LIZ;
        synchronized (simpleDateFormat) {
            str = simpleDateFormat.format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        return str;
    }

    public static String LIZIZ(long j) {
        String str;
        if (j <= 0) {
            return "null";
        }
        SimpleDateFormat simpleDateFormat = C19935012sT.LIZ;
        synchronized (simpleDateFormat) {
            str = simpleDateFormat.format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        return str;
    }
}
