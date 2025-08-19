package X;

import java.util.Calendar;
import java.util.Date;

/* renamed from: X.0JMO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JMO {
    public static int LIZ(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        int i = calendar.get(7);
        if (i == 1) {
            return 7;
        }
        return i - 1;
    }

    public static int LIZIZ(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(2);
        calendar.setTime(new Date(j));
        return calendar.get(3);
    }
}
