package X;

import java.util.GregorianCalendar;

/* renamed from: X.18R1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18R1 {
    public static final long LIZ(long j) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j);
        return new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5), gregorianCalendar.get(11), gregorianCalendar.get(12), 0).getTimeInMillis();
    }
}
