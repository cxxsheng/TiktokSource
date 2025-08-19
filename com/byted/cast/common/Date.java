package com.byted.cast.common;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes47.dex */
public class Date {
    public static final String[] MONTH_STRING = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    public static final String[] WEEK_STRING = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    public Calendar cal;

    public Calendar getCalendar() {
        return this.cal;
    }

    public static final Date getInstance() {
        return new Date(Calendar.getInstance(TimeZone.getTimeZone("GMT")));
    }

    public static final Date getLocalInstance() {
        return new Date(Calendar.getInstance());
    }

    public int getHour() {
        return getCalendar().get(11);
    }

    public int getMinute() {
        return getCalendar().get(12);
    }

    public int getSecond() {
        return getCalendar().get(13);
    }

    public String getTimeString() {
        String str;
        Calendar calendar = getCalendar();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(toDateString(calendar.get(11)));
        if (calendar.get(13) % 2 == 0) {
            str = com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR;
        } else {
            str = " ";
        }
        sb.append(str);
        sb.append(toDateString(calendar.get(12)));
        return StringBuilderCache.release(sb);
    }

    public String getDateString() {
        Calendar calendar = getCalendar();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(toWeekString(calendar.get(7)));
        sb.append(", ");
        sb.append(toTimeString(calendar.get(5)));
        sb.append(" ");
        sb.append(toMonthString(calendar.get(2)));
        sb.append(" ");
        sb.append(Integer.toString(calendar.get(1)));
        sb.append(" ");
        sb.append(toTimeString(calendar.get(11)));
        sb.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        sb.append(toTimeString(calendar.get(12)));
        sb.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        sb.append(toTimeString(calendar.get(13)));
        sb.append(" GMT");
        return StringBuilderCache.release(sb);
    }

    public Date(Calendar calendar) {
        this.cal = calendar;
    }

    public static final String toMonthString(int i) {
        if (i >= 0 && i < 12) {
            return MONTH_STRING[i];
        }
        return "";
    }

    public static final String toWeekString(int i) {
        int i2 = i - 1;
        if (i2 >= 0 && i2 < 7) {
            return WEEK_STRING[i2];
        }
        return "";
    }

    public static final String toDateString(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0");
            sb.append(Integer.toString(i));
            return StringBuilderCache.release(sb);
        }
        return Integer.toString(i);
    }

    public static final String toTimeString(int i) {
        String strRelease = "";
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append("0");
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(Integer.toString(i));
        return StringBuilderCache.release(sb2);
    }
}
