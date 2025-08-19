package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class PreviewAutoEnterConfig {

    @SerializedName("count_down_seconds")
    public int countDownSeconds;

    @SerializedName("frequency_count")
    public int frequencyCount;

    @SerializedName("no_auto_enter_days")
    public int noAutoEnterDays;

    @SerializedName("no_auto_enter_hours")
    public int noAutoEnterHours;

    @SerializedName("play_time_seconds")
    public int playTimeSeconds;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.playTimeSeconds), Integer.valueOf(this.countDownSeconds), Integer.valueOf(this.noAutoEnterHours), Integer.valueOf(this.frequencyCount), Integer.valueOf(this.noAutoEnterDays)};
    }

    public final PreviewAutoEnterConfig copy(int i, int i2, int i3, int i4, int i5) {
        return new PreviewAutoEnterConfig(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreviewAutoEnterConfig) {
            return CheckNpe.checkEqual(((PreviewAutoEnterConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreviewAutoEnterConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getCountDownSeconds() {
        return this.countDownSeconds;
    }

    public final int getFrequencyCount() {
        return this.frequencyCount;
    }

    public final int getNoAutoEnterDays() {
        return this.noAutoEnterDays;
    }

    public final int getNoAutoEnterHours() {
        return this.noAutoEnterHours;
    }

    public final int getPlayTimeSeconds() {
        return this.playTimeSeconds;
    }

    public PreviewAutoEnterConfig() {
        this(10, 5, 24, 20, 5);
    }

    public final void setCountDownSeconds(int i) {
        this.countDownSeconds = i;
    }

    public final void setFrequencyCount(int i) {
        this.frequencyCount = i;
    }

    public final void setNoAutoEnterDays(int i) {
        this.noAutoEnterDays = i;
    }

    public final void setNoAutoEnterHours(int i) {
        this.noAutoEnterHours = i;
    }

    public final void setPlayTimeSeconds(int i) {
        this.playTimeSeconds = i;
    }

    public PreviewAutoEnterConfig(int i, int i2, int i3, int i4, int i5) {
        this.playTimeSeconds = i;
        this.countDownSeconds = i2;
        this.noAutoEnterHours = i3;
        this.frequencyCount = i4;
        this.noAutoEnterDays = i5;
    }
}
