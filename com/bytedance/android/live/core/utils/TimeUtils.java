package com.bytedance.android.live.core.utils;

import X.C1621630sBy;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes27.dex */
public class TimeUtils {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");

    public static long currentTimeMillis() {
        return System.nanoTime() / 1000000;
    }

    static {
        new SimpleDateFormat("MM月dd日");
        new SimpleDateFormat("HH:mm:ss");
    }

    public static String formatLiveRoomOpTime(long j) {
        return LIZIZ.format(new Date(j));
    }

    public static boolean isToday(long j) {
        SimpleDateFormat simpleDateFormat = LIZ;
        return simpleDateFormat.format(new Date(j)).equals(simpleDateFormat.format(new Date()));
    }

    public static String formatLiveDuration(int i) {
        return String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i / 3600000), Integer.valueOf((i % 3600000) / 60000), Integer.valueOf((i % 60000) / 1000));
    }

    public static String formatVideoDuration(int i) {
        int i2 = i / 3600000;
        int i3 = (i % 3600000) / 60000;
        int i4 = (i % 60000) / 1000;
        if (i2 == 0) {
            return String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static String formatChineseDurationString(long j) {
        if (j < 0) {
            return "";
        }
        int i = (int) (j / 86400000);
        long j2 = j % 86400000;
        int i2 = (int) (j2 / 3600000);
        long j3 = j2 % 3600000;
        int i3 = (int) (j3 / 60000);
        int i4 = (int) ((j3 % 60000) / 1000);
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(i);
            sb.append(C1621630sBy.LJIILIIL(R.plurals.__res_0x7f100020, i));
        }
        if (i > 0 || i2 > 0) {
            sb.append(String.format(Locale.ROOT, "%02d", Integer.valueOf(i2)));
            sb.append(C1621630sBy.LJIILIIL(R.plurals.__res_0x7f100021, i2));
        }
        Locale locale = Locale.ROOT;
        sb.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        sb.append(C1621630sBy.LJIILIIL(R.plurals.__res_0x7f100022, i3));
        sb.append(String.format(locale, "%02d", Integer.valueOf(i4)));
        sb.append(C1621630sBy.LJIILIIL(R.plurals.__res_0x7f100024, i4));
        return sb.toString();
    }

    public static boolean isToday(long j, long j2) {
        SimpleDateFormat simpleDateFormat = LIZ;
        return simpleDateFormat.format(new Date(j)).equals(simpleDateFormat.format(new Date(j2)));
    }

    public static String getTimeDescription(Context context, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis <= 60000) {
            return context.getString(R.string.__res_0x7f11945c);
        }
        if (jCurrentTimeMillis <= 3600000) {
            int i = (int) (jCurrentTimeMillis / 60000);
            return context.getResources().getQuantityString(R.plurals.__res_0x7f10001f, i, Integer.valueOf(i));
        }
        if (jCurrentTimeMillis <= 86400000) {
            int i2 = (int) (jCurrentTimeMillis / 3600000);
            return context.getResources().getQuantityString(R.plurals.__res_0x7f10001d, i2, Integer.valueOf(i2));
        }
        return LIZ.format(new Date(j));
    }

    public static String getTimeDescription(Context context, long j, long j2) {
        long j3 = j2 - j;
        if (j3 <= 60000) {
            return context.getString(R.string.__res_0x7f11945c);
        }
        if (j3 <= 3600000) {
            int i = (int) (j3 / 60000);
            return context.getResources().getQuantityString(R.plurals.__res_0x7f10001f, i, Integer.valueOf(i));
        }
        if (j3 <= 86400000) {
            int i2 = (int) (j3 / 3600000);
            return context.getResources().getQuantityString(R.plurals.__res_0x7f10001d, i2, Integer.valueOf(i2));
        }
        return LIZ.format(new Date(j));
    }
}
