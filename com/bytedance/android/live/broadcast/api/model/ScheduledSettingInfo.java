package com.bytedance.android.live.broadcast.api.model;

import X.C1448720nh5;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ScheduledSettingInfo implements Serializable {
    public static final C1448720nh5 Companion = new Object() { // from class: X.0nh5
    };

    @SerializedName("scheduled_days")
    public int anchorScheduledDays;

    @SerializedName("scheduled_time")
    public String anchorScheduledTime;

    @SerializedName("scheduled_master_switch")
    public boolean masterSwitch;

    @SerializedName("scheduled_notice_switch_display")
    public int noticeSwitchDisplay;

    @SerializedName("scheduled_profile_switch")
    public boolean profileSwitch;

    @SerializedName("scheduled_notice_switch")
    public int pushSwitch;

    @SerializedName("scheduled_time_text")
    public String scheduledTimeWords;

    public final ScheduledSettingInfo copy(boolean z, boolean z2, int i, String str, int i2, int i3, String str2) {
        return new ScheduledSettingInfo(z, z2, i, str, i2, i3, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScheduledSettingInfo)) {
            return false;
        }
        ScheduledSettingInfo scheduledSettingInfo = (ScheduledSettingInfo) obj;
        return this.masterSwitch == scheduledSettingInfo.masterSwitch && this.profileSwitch == scheduledSettingInfo.profileSwitch && this.pushSwitch == scheduledSettingInfo.pushSwitch && Intrinsics.areEqual(this.anchorScheduledTime, scheduledSettingInfo.anchorScheduledTime) && this.anchorScheduledDays == scheduledSettingInfo.anchorScheduledDays && this.noticeSwitchDisplay == scheduledSettingInfo.noticeSwitchDisplay && Intrinsics.areEqual(this.scheduledTimeWords, scheduledSettingInfo.scheduledTimeWords);
    }

    public int hashCode() {
        int i = (((((this.masterSwitch ? 1231 : 1237) * 31) + (this.profileSwitch ? 1231 : 1237)) * 31) + this.pushSwitch) * 31;
        String str = this.anchorScheduledTime;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.anchorScheduledDays) * 31) + this.noticeSwitchDisplay) * 31;
        String str2 = this.scheduledTimeWords;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScheduledSettingInfo(masterSwitch=");
        sb.append(this.masterSwitch);
        sb.append(", profileSwitch=");
        sb.append(this.profileSwitch);
        sb.append(", pushSwitch=");
        sb.append(this.pushSwitch);
        sb.append(", anchorScheduledTime=");
        sb.append(this.anchorScheduledTime);
        sb.append(", anchorScheduledDays=");
        sb.append(this.anchorScheduledDays);
        sb.append(", noticeSwitchDisplay=");
        sb.append(this.noticeSwitchDisplay);
        sb.append(", scheduledTimeWords=");
        sb.append(this.scheduledTimeWords);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAnchorScheduledDays() {
        return this.anchorScheduledDays;
    }

    public final String getAnchorScheduledTime() {
        return this.anchorScheduledTime;
    }

    public final boolean getMasterSwitch() {
        return this.masterSwitch;
    }

    public final int getNoticeSwitchDisplay() {
        return this.noticeSwitchDisplay;
    }

    public final boolean getProfileSwitch() {
        return this.profileSwitch;
    }

    public final int getPushSwitch() {
        return this.pushSwitch;
    }

    public final String getScheduledTimeWords() {
        return this.scheduledTimeWords;
    }

    public ScheduledSettingInfo() {
        this(false, false, 0, null, 0, 0, null);
    }

    public final void setAnchorScheduledDays(int i) {
        this.anchorScheduledDays = i;
    }

    public final void setAnchorScheduledTime(String str) {
        this.anchorScheduledTime = str;
    }

    public final void setMasterSwitch(boolean z) {
        this.masterSwitch = z;
    }

    public final void setNoticeSwitchDisplay(int i) {
        this.noticeSwitchDisplay = i;
    }

    public final void setProfileSwitch(boolean z) {
        this.profileSwitch = z;
    }

    public final void setPushSwitch(int i) {
        this.pushSwitch = i;
    }

    public final void setScheduledTimeWords(String str) {
        this.scheduledTimeWords = str;
    }

    @JvmStatic
    public static final ScheduledSettingInfo from(ScheduledSettingInfo scheduledSettingInfo) {
        Companion.getClass();
        ScheduledSettingInfo scheduledSettingInfo2 = new ScheduledSettingInfo(false, false, 0, null, 0, 0, null);
        if (scheduledSettingInfo != null) {
            scheduledSettingInfo2.setMasterSwitch(scheduledSettingInfo.getMasterSwitch());
            scheduledSettingInfo2.setProfileSwitch(scheduledSettingInfo.getProfileSwitch());
            scheduledSettingInfo2.setPushSwitch(scheduledSettingInfo.getPushSwitch());
            scheduledSettingInfo2.setAnchorScheduledTime(scheduledSettingInfo.getAnchorScheduledTime());
            scheduledSettingInfo2.setAnchorScheduledDays(scheduledSettingInfo.getAnchorScheduledDays());
            scheduledSettingInfo2.setScheduledTimeWords(scheduledSettingInfo.getScheduledTimeWords());
            scheduledSettingInfo2.setNoticeSwitchDisplay(scheduledSettingInfo.getNoticeSwitchDisplay());
        }
        return scheduledSettingInfo2;
    }

    public ScheduledSettingInfo(boolean z, boolean z2, int i, String str, int i2, int i3, String str2) {
        this.masterSwitch = z;
        this.profileSwitch = z2;
        this.pushSwitch = i;
        this.anchorScheduledTime = str;
        this.anchorScheduledDays = i2;
        this.noticeSwitchDisplay = i3;
        this.scheduledTimeWords = str2;
    }
}
