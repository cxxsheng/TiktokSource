package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;

/* renamed from: X.0Qit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682360Qit {
    public static String LIZ() {
        Calendar calendar = Calendar.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(calendar.get(1));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(calendar.get(2));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(calendar.get(5));
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long time = calendar.getTime().getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 23);
        calendar2.set(12, 59);
        calendar2.set(13, 59);
        calendar2.set(14, 999);
        long time2 = calendar2.getTime().getTime();
        if (j <= time || j >= time2) {
            return false;
        }
        return true;
    }
}
