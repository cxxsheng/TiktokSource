package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: X.0MBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568630MBu {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar.setTime(new Date(C1315250kDo.LIZIZ()));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static boolean LIZIZ() {
        long jLIZIZ = C1315250kDo.LIZIZ();
        Date date = new Date(jLIZIZ);
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar.setTime(date);
        int i = calendar.get(11);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNowBetween6And22 ");
        sb.append(jLIZIZ);
        sb.append(' ');
        sb.append(i);
        CrashlyticsWrapper.log("TimeUtils", StringBuilderCache.release(sb));
        if (i > 21 || i < 6) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(long j) {
        Date date = new Date(C1315250kDo.LIZIZ());
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar.setTime(date);
        Date date2 = new Date(j);
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar2.setTime(date2);
        if (calendar2.get(1) == calendar.get(1) && calendar2.get(6) == calendar.get(6)) {
            return true;
        }
        return false;
    }
}
