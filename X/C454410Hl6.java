package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: X.0Hl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454410Hl6 {
    public static final SimpleDateFormat LIZ;
    public static final SimpleDateFormat LIZIZ;
    public static final SimpleDateFormat LIZJ;

    static {
        Locale locale = Locale.getDefault();
        LIZ = new SimpleDateFormat("HH:mm", locale);
        LIZIZ = new SimpleDateFormat("yyyy.MM.dd", locale);
        LIZJ = new SimpleDateFormat("MM.dd", locale);
    }

    public static String LIZ(long j, Context context) {
        String str;
        String str2;
        String strRelease;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - j;
        if (timeInMillis < 60000) {
            return context.getString(R.string.just_now);
        }
        if (timeInMillis < 3600000) {
            return context.getString(R.string.minutes_ago, Long.valueOf(timeInMillis / 60000));
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        if (j >= timeInMillis2) {
            return context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
        }
        calendar.add(6, -1);
        long timeInMillis3 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        if (j >= timeInMillis3) {
            SimpleDateFormat simpleDateFormat = LIZ;
            synchronized (simpleDateFormat) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f11bbd3));
                sb.append(simpleDateFormat.format(calendar2.getTime()));
                strRelease = StringBuilderCache.release(sb);
            }
            return strRelease;
        }
        calendar.add(6, -2);
        if (j >= calendar.getTimeInMillis()) {
            return context.getString(R.string.__res_0x7f1122b9, Long.valueOf(((timeInMillis2 - j) / 86400000) + 1));
        }
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(6, 0);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        if (j >= calendar3.getTimeInMillis()) {
            SimpleDateFormat simpleDateFormat2 = LIZJ;
            synchronized (simpleDateFormat2) {
                str2 = simpleDateFormat2.format(calendar2.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat3 = LIZIZ;
        synchronized (simpleDateFormat3) {
            str = simpleDateFormat3.format(calendar2.getTime());
        }
        return str;
    }
}
