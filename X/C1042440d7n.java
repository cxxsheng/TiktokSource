package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.0d7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042440d7n {
    public static long LIZ() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        Keva keva = C1044690dBQ.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("COMMENT_BURY_GUIDE_HAS_SHOWN");
        sb.append(str);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }
}
