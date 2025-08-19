package com.bytedance.android.ec.core.utils;

import android.content.Context;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UICountDown {
    public static final Companion Companion = new Companion();
    public int day;
    public String dayString;
    public String detailString;
    public int hour;
    public String hourString;
    public int minute;
    public String minuteString;
    public int second;
    public String secondString;
    public String tenSecondString;

    @JvmStatic
    public static final UICountDown getCountDown(Context context, long j, boolean z) {
        return Companion.getCountDown(context, j, z);
    }

    public final int getDay() {
        return this.day;
    }

    public final String getDayString() {
        return this.dayString;
    }

    public final String getDetailString() {
        return this.detailString;
    }

    public final int getHour() {
        return this.hour;
    }

    public final String getHourString() {
        return this.hourString;
    }

    public final int getMinute() {
        return this.minute;
    }

    public final String getMinuteString() {
        return this.minuteString;
    }

    public final int getSecond() {
        return this.second;
    }

    public final String getSecondString() {
        return this.secondString;
    }

    public final String getTenSecondString() {
        return this.tenSecondString;
    }

    public final void setDay(int i) {
        this.day = i;
    }

    public final void setDayString(String str) {
        this.dayString = str;
    }

    public final void setDetailString(String str) {
        this.detailString = str;
    }

    public final void setHour(int i) {
        this.hour = i;
    }

    public final void setHourString(String str) {
        this.hourString = str;
    }

    public final void setMinute(int i) {
        this.minute = i;
    }

    public final void setMinuteString(String str) {
        this.minuteString = str;
    }

    public final void setSecond(int i) {
        this.second = i;
    }

    public final void setSecondString(String str) {
        this.secondString = str;
    }

    public final void setTenSecondString(String str) {
        this.tenSecondString = str;
    }

    public static final class Companion {
        @JvmStatic
        public final UICountDown getCountDown(Context context, long j, boolean z) {
            String strValueOf;
            String strValueOf2;
            String strValueOf3;
            String strString;
            Intrinsics.checkNotNullParameter(context, "context");
            UICountDown uICountDown = new UICountDown();
            String strValueOf4 = null;
            if (j > 0) {
                int i = (((int) j) % 1000) / 100;
                long j2 = j / 1000;
                int i2 = ((int) j2) % 60;
                long j3 = 60;
                long j4 = j2 / j3;
                int i3 = ((int) j4) % 60;
                int i4 = (int) (j4 / j3);
                int i5 = i4 % 24;
                int i6 = i4 / 24;
                uICountDown.setDay(i6);
                uICountDown.setHour(i5);
                uICountDown.setMinute(i3);
                uICountDown.setSecond(i2);
                if (i6 > 0) {
                    strValueOf4 = String.valueOf(i6);
                }
                uICountDown.setDayString(strValueOf4);
                if (i5 < 10) {
                    strValueOf = PluginResourcesKt.string(context, R.string.__res_0x7f11830c, Integer.valueOf(i5));
                } else {
                    strValueOf = String.valueOf(i5);
                }
                uICountDown.setHourString(strValueOf);
                if (i3 < 10) {
                    strValueOf2 = PluginResourcesKt.string(context, R.string.__res_0x7f11830c, Integer.valueOf(i3));
                } else {
                    strValueOf2 = String.valueOf(i3);
                }
                uICountDown.setMinuteString(strValueOf2);
                if (i2 < 10) {
                    strValueOf3 = PluginResourcesKt.string(context, R.string.__res_0x7f11830c, Integer.valueOf(i2));
                } else {
                    strValueOf3 = String.valueOf(i2);
                }
                uICountDown.setSecondString(strValueOf3);
                uICountDown.setTenSecondString(String.valueOf(i));
                if (i6 > 0) {
                    strString = PluginResourcesKt.string(context, R.string.__res_0x7f118308, Integer.valueOf(i6), uICountDown.getHourString(), uICountDown.getMinuteString(), uICountDown.getSecondString());
                } else if (z) {
                    strString = PluginResourcesKt.string(context, R.string.__res_0x7f11830b, uICountDown.getHourString(), uICountDown.getMinuteString(), uICountDown.getSecondString(), uICountDown.getTenSecondString());
                } else {
                    strString = PluginResourcesKt.string(context, R.string.__res_0x7f11830a, uICountDown.getHourString(), uICountDown.getMinuteString(), uICountDown.getSecondString());
                }
                uICountDown.setDetailString(strString);
                return uICountDown;
            }
            uICountDown.setDay(0);
            uICountDown.setHour(0);
            uICountDown.setMinute(0);
            uICountDown.setSecond(0);
            uICountDown.setDayString(null);
            uICountDown.setHourString(PluginResourcesKt.string(context, R.string.__res_0x7f118309));
            uICountDown.setMinuteString(PluginResourcesKt.string(context, R.string.__res_0x7f118309));
            uICountDown.setSecondString(PluginResourcesKt.string(context, R.string.__res_0x7f118309));
            return uICountDown;
        }
    }
}
