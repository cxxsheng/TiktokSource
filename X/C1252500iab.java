package X;

import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0iab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252500iab {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(long j, long j2) {
        if (Math.abs(j - j2) < TimeUnit.DAYS.toMillis(1L)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j2);
            if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
