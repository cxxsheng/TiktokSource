package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042160d7L {
    public static final SimpleDateFormat LIZ;
    public static final SimpleDateFormat LIZIZ;
    public static final SimpleDateFormat LIZJ;

    static {
        Locale locale = Locale.getDefault();
        new SimpleDateFormat("yyyy-MM-dd", locale);
        LIZ = new SimpleDateFormat("MM-dd", locale);
        LIZIZ = new SimpleDateFormat("HH:mm", locale);
        new SimpleDateFormat("MM月dd日", locale);
        new SimpleDateFormat("yyyy年MM月dd日", locale);
        LIZJ = new SimpleDateFormat("yyyy年", locale);
    }

    @JvmStatic
    public static final String LIZ(long j, Context context) {
        String str;
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - j;
        if (timeInMillis < 60000) {
            return context.getString(R.string.just_now);
        }
        if (timeInMillis < 3600000) {
            return context.getString(R.string.just_now);
        }
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        if (j >= calendar.getTimeInMillis()) {
            return context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
        }
        calendar.add(6, -1);
        long timeInMillis2 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        calendar2.setTimeInMillis(j);
        if (j >= timeInMillis2) {
            synchronized (LIZIZ) {
                string = context.getString(R.string.__res_0x7f11bbd3);
            }
            return string;
        }
        if (timeInMillis < 345600000) {
            return context.getString(R.string.__res_0x7f1122b9, Long.valueOf(timeInMillis / 86400000));
        }
        Calendar calendar3 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar3, "getInstance(...)");
        calendar3.set(6, 1);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        if (j >= calendar3.getTimeInMillis()) {
            SimpleDateFormat simpleDateFormat = LIZ;
            synchronized (simpleDateFormat) {
                str2 = simpleDateFormat.format(calendar2.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat2 = LIZJ;
        synchronized (simpleDateFormat2) {
            str = simpleDateFormat2.format(calendar2.getTime());
        }
        return str;
    }
}
