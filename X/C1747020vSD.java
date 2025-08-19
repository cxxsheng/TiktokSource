package X;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: X.0vSD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747020vSD {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new SimpleDateFormat("HH:mm", Locale.US);
    }

    public static long LIZ() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }
}
