package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.162h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207520162h {
    public static final SimpleDateFormat LIZ;
    public static final SimpleDateFormat LIZIZ;
    public static final SimpleDateFormat LIZJ;
    public static final SimpleDateFormat LIZLLL;
    public static final SimpleDateFormat LJ;
    public static final SimpleDateFormat LJFF;
    public static final SimpleDateFormat LJI;
    public static final SimpleDateFormat LJII;
    public static final SimpleDateFormat LJIIIIZZ;
    public static final SimpleDateFormat LJIIIZ;
    public static final SimpleDateFormat LJIIJ;

    static {
        Locale locale = Locale.getDefault();
        LIZ = new SimpleDateFormat("yyyy-MM-dd", locale);
        new SimpleDateFormat("yyyy/MM/dd", locale);
        new SimpleDateFormat("yyyy-M-d", locale);
        LIZIZ = new SimpleDateFormat("yyyy年MM月dd日", locale);
        LIZJ = new SimpleDateFormat("yyyy年M月d日", locale);
        LIZLLL = new SimpleDateFormat("MM-dd", locale);
        new SimpleDateFormat("MM/dd", locale);
        new SimpleDateFormat("M-d", locale);
        LJ = new SimpleDateFormat("MM月dd日", locale);
        LJFF = new SimpleDateFormat("M月d日", locale);
        LJI = new SimpleDateFormat("HH:mm", locale);
        LJII = new SimpleDateFormat("yyyy.MM.dd", locale);
        LJIIIIZZ = new SimpleDateFormat("MM.dd", locale);
        LJIIIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm", locale);
        LJIIJ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        new SimpleDateFormat("MM月dd日", Locale.getDefault());
        new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault());
    }

    public static String LJII(long j) {
        String str;
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = LJIIIZ;
        synchronized (simpleDateFormat) {
            str = simpleDateFormat.format(date);
        }
        return str;
    }

    public static String LJFF(long j) {
        String str;
        String str2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        if (calendar.get(1) < Calendar.getInstance().get(1)) {
            SimpleDateFormat simpleDateFormat = LIZIZ;
            synchronized (simpleDateFormat) {
                str2 = simpleDateFormat.format(calendar.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat2 = LJ;
        synchronized (simpleDateFormat2) {
            str = simpleDateFormat2.format(calendar.getTime());
        }
        return str;
    }

    public static String LJI(long j) {
        String str;
        String str2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        if (calendar.get(1) < Calendar.getInstance().get(1)) {
            SimpleDateFormat simpleDateFormat = LIZ;
            synchronized (simpleDateFormat) {
                str2 = simpleDateFormat.format(calendar.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat2 = LIZLLL;
        synchronized (simpleDateFormat2) {
            str = simpleDateFormat2.format(calendar.getTime());
        }
        return str;
    }

    public static long LJIIIIZZ(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            return simpleDateFormat.parse(str).getTime() / 1000;
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.TimeUtils", "titmil1", "java/text/ParseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1L;
        }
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
        if (j >= calendar.getTimeInMillis()) {
            return context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
        }
        calendar.add(6, -1);
        long timeInMillis2 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        if (j >= timeInMillis2) {
            SimpleDateFormat simpleDateFormat = LJI;
            synchronized (simpleDateFormat) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f11bbd3));
                sb.append(simpleDateFormat.format(calendar2.getTime()));
                strRelease = StringBuilderCache.release(sb);
            }
            return strRelease;
        }
        if (timeInMillis < 345600000) {
            return context.getString(R.string.__res_0x7f1122b9, Long.valueOf(timeInMillis / 86400000));
        }
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(6, 1);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        if (j >= calendar3.getTimeInMillis()) {
            SimpleDateFormat simpleDateFormat2 = LIZLLL;
            synchronized (simpleDateFormat2) {
                str2 = simpleDateFormat2.format(calendar2.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat3 = LIZ;
        synchronized (simpleDateFormat3) {
            str = simpleDateFormat3.format(calendar2.getTime());
        }
        return str;
    }

    public static String LIZIZ(Context context, long j) {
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
        long timeInMillis2 = calendar.getTimeInMillis();
        if (j >= timeInMillis2) {
            return context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
        }
        calendar.add(6, -1);
        long timeInMillis3 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        if (j >= timeInMillis3) {
            SimpleDateFormat simpleDateFormat = LJI;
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
            SimpleDateFormat simpleDateFormat2 = LIZLLL;
            synchronized (simpleDateFormat2) {
                str2 = simpleDateFormat2.format(calendar2.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat3 = LIZ;
        synchronized (simpleDateFormat3) {
            str = simpleDateFormat3.format(calendar2.getTime());
        }
        return str;
    }

    public static String LIZJ(long j, Context context) {
        String str;
        String str2;
        String strRelease;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - j;
        if (timeInMillis <= 0) {
            return "";
        }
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
        if (j >= calendar.getTimeInMillis()) {
            return context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
        }
        calendar.add(6, -1);
        long timeInMillis2 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        if (j >= timeInMillis2) {
            SimpleDateFormat simpleDateFormat = LJI;
            synchronized (simpleDateFormat) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f11bbd3));
                sb.append(simpleDateFormat.format(calendar2.getTime()));
                strRelease = StringBuilderCache.release(sb);
            }
            return strRelease;
        }
        if (timeInMillis < 345600000) {
            return context.getString(R.string.__res_0x7f1122b9, Long.valueOf(timeInMillis / 86400000));
        }
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(6, 1);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        if (j >= calendar3.getTimeInMillis()) {
            SimpleDateFormat simpleDateFormat2 = LJIIIIZZ;
            synchronized (simpleDateFormat2) {
                str2 = simpleDateFormat2.format(calendar2.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat3 = LJII;
        synchronized (simpleDateFormat3) {
            str = simpleDateFormat3.format(calendar2.getTime());
        }
        return str;
    }

    public static String LIZLLL(long j, Context context) {
        String str;
        String str2;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - j;
        if (timeInMillis <= 0) {
            return "";
        }
        if (timeInMillis < 60000) {
            long j2 = timeInMillis / 1000;
            Object[] objArr = new Object[1];
            if (j2 == 0) {
                j2 = 1;
            }
            objArr[0] = Long.valueOf(j2);
            return context.getString(R.string.__res_0x7f118b4f, objArr);
        }
        if (timeInMillis < 3600000) {
            return context.getString(R.string.__res_0x7f118b4e, Long.valueOf(timeInMillis / 60000));
        }
        if (timeInMillis < 86400000) {
            return context.getString(R.string.__res_0x7f118b4c, Long.valueOf(timeInMillis / 3600000));
        }
        if (timeInMillis < 604800000) {
            return context.getString(R.string.__res_0x7f118b4a, Long.valueOf(timeInMillis / 86400000));
        }
        long j3 = timeInMillis - 604800000;
        if (j3 > 0 && j3 <= 86400000) {
            return context.getString(R.string.__res_0x7f118b51, 1);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(6, 0);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        if (j >= calendar2.getTimeInMillis() + 86400000) {
            SimpleDateFormat simpleDateFormat = LJ;
            synchronized (simpleDateFormat) {
                str2 = simpleDateFormat.format(calendar.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat2 = LIZIZ;
        synchronized (simpleDateFormat2) {
            str = simpleDateFormat2.format(calendar.getTime());
        }
        return str;
    }

    public static String LJ(long j, Context context) {
        String strRelease;
        String strRelease2;
        String strRelease3;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - j;
        if (timeInMillis < 60000) {
            return context.getString(R.string.just_now);
        }
        int i = 0;
        if (timeInMillis < 3600000) {
            return context.getString(R.string.minutes_ago, Long.valueOf(timeInMillis / 60000));
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        if (j >= calendar.getTimeInMillis()) {
            return context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
        }
        calendar.add(6, -1);
        long timeInMillis2 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        if (j >= timeInMillis2) {
            SimpleDateFormat simpleDateFormat = LJI;
            synchronized (simpleDateFormat) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f11bbd3));
                sb.append(" ");
                sb.append(simpleDateFormat.format(calendar2.getTime()));
                sb.append("");
                strRelease3 = StringBuilderCache.release(sb);
            }
            return strRelease3;
        }
        if (timeInMillis < 604800000) {
            Date date = new Date(j);
            String[] stringArray = context.getApplicationContext().getResources().getStringArray(R.array.__res_0x7f030023);
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTime(date);
            int i2 = calendar3.get(7) - 1;
            if (i2 >= 0) {
                i = i2;
            }
            return stringArray[i];
        }
        Calendar calendar4 = Calendar.getInstance();
        calendar4.set(6, 1);
        calendar4.set(11, 0);
        calendar4.set(12, 0);
        calendar4.set(13, 0);
        if (j >= calendar4.getTimeInMillis()) {
            SimpleDateFormat simpleDateFormat2 = LJFF;
            synchronized (simpleDateFormat2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(simpleDateFormat2.format(calendar2.getTime()));
                sb2.append("");
                strRelease2 = StringBuilderCache.release(sb2);
            }
            return strRelease2;
        }
        SimpleDateFormat simpleDateFormat3 = LIZJ;
        synchronized (simpleDateFormat3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(simpleDateFormat3.format(calendar2.getTime()));
            sb3.append("");
            strRelease = StringBuilderCache.release(sb3);
        }
        return strRelease;
    }
}
