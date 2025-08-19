package X;

import android.text.format.DateFormat;
import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: X.0GiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427190GiI {
    public static String LIZ(long j) {
        if (j <= 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(j);
        return DateFormat.format("yyyy-MM-dd hh:mm:ss a", calendar).toString();
    }
}
