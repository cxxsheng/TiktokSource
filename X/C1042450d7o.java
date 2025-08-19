package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042450d7o {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZJ() {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, 0);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        return calendar.getTimeInMillis();
    }

    public static String LIZ(long j) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS", Locale.getDefault()).format(Long.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static long LIZIZ(int i) {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, -i);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        return calendar.getTimeInMillis();
    }

    public static boolean LIZLLL(int i, long j) {
        boolean z;
        if (j > LIZIZ(i) && j < LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInNDays ");
        sb.append(z);
        sb.append(", current time is ");
        sb.append(LIZ(j));
        sb.append(", start time: ");
        sb.append(LIZ(LIZIZ(i)));
        sb.append(" to end time: ");
        sb.append(LIZ(LIZJ()));
        StringBuilderCache.release(sb);
        return z;
    }
}
