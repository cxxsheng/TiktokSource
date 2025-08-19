package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bo3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303360Bo3 {
    public static long LIZ(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTime(date);
        Integer value = new SSettingKey<Integer>() { // from class: X.04Un
        }.getValue();
        Intrinsics.checkNotNull(value);
        calendar.add(5, value.intValue());
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        return calendar.getTimeInMillis() / 1000;
    }

    public static String LIZIZ(Long l) {
        if (l != null) {
            l.longValue();
            Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
            calendar.setTimeInMillis(l.longValue() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('.');
            sb.append(i2 + 1);
            sb.append('.');
            sb.append(i3);
            return StringBuilderCache.release(sb);
        }
        return "";
    }
}
