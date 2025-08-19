package X;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WTM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WTM {
    public static final C1280730jK8 LIZ = new ThreadLocal<DateFormat>() { // from class: X.0jK8
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
            simpleDateFormat.setTimeZone(timeZone);
            return simpleDateFormat;
        }
    };

    public static final String LIZ(Date date) {
        DateFormat dateFormat = LIZ.get();
        if (dateFormat != null) {
            String str = dateFormat.format(date);
            Intrinsics.checkExpressionValueIsNotNull(str, "dateFormat.format(date)");
            return str;
        }
        throw new IllegalStateException("Unable to find valid dateformatter");
    }
}
