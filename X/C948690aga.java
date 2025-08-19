package X;

import O.O;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948690aga {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Calendar LIZ;

    public final int LIZ() {
        return this.LIZ.get(5);
    }

    public final int LIZIZ() {
        return this.LIZ.get(1);
    }

    public final int LJ() {
        return this.LIZ.get(2);
    }

    public final int LIZJ() {
        return this.LIZ.get(11);
    }

    public final int LIZLLL() {
        return this.LIZ.get(12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C948690aga() {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance()");
        this(calendar);
    }

    public final String toString() {
        Locale locale = Locale.ENGLISH;
        String str = new SimpleDateFormat("EEE MMM dd yyyy HH:mm:ss", locale).format(this.LIZ.getTime());
        String displayName = this.LIZ.getTimeZone().getDisplayName(false, 1, locale);
        TimeZone timeZone = this.LIZ.getTimeZone();
        int rawOffset = timeZone.getRawOffset() + timeZone.getDSTSavings();
        String str2 = String.format("GMT%+03d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(rawOffset / 3600000), Integer.valueOf((rawOffset % 3600000) / 60000)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        new StringBuilder();
        return O.C(str, " ", str2, " (", displayName, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C948690aga(double d) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis((long) d);
        this(calendar);
    }

    public C948690aga(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        this.LIZ = calendar;
    }
}
