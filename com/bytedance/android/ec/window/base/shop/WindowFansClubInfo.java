package com.bytedance.android.ec.window.base.shop;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowFansClubInfo implements Serializable {

    @SerializedName("fans_config")
    public WindowFansClubBubbleConfig fansClubBubbleConfig;

    @SerializedName("fans_club_coupon_config")
    public WindowFollowGiftConfig fansClubCouponConfig;

    @SerializedName("fans_club_level")
    public Integer fansClubLevel;

    @SerializedName("fans_club_url")
    public String fansClubUrl;

    @SerializedName("join_status")
    public boolean joinStatus;

    @SerializedName("open_fans_club")
    public boolean openFansClub;

    public final WindowFansClubInfo copy(boolean z, boolean z2, Integer num, String str, WindowFansClubBubbleConfig windowFansClubBubbleConfig, WindowFollowGiftConfig windowFollowGiftConfig) {
        return new WindowFansClubInfo(z, z2, num, str, windowFansClubBubbleConfig, windowFollowGiftConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowFansClubInfo)) {
            return false;
        }
        WindowFansClubInfo windowFansClubInfo = (WindowFansClubInfo) obj;
        return this.openFansClub == windowFansClubInfo.openFansClub && this.joinStatus == windowFansClubInfo.joinStatus && Intrinsics.areEqual(this.fansClubLevel, windowFansClubInfo.fansClubLevel) && Intrinsics.areEqual(this.fansClubUrl, windowFansClubInfo.fansClubUrl) && Intrinsics.areEqual(this.fansClubBubbleConfig, windowFansClubInfo.fansClubBubbleConfig) && Intrinsics.areEqual(this.fansClubCouponConfig, windowFansClubInfo.fansClubCouponConfig);
    }

    public int hashCode() {
        int i = (((this.openFansClub ? 1231 : 1237) * 31) + (this.joinStatus ? 1231 : 1237)) * 31;
        Integer num = this.fansClubLevel;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.fansClubUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        WindowFansClubBubbleConfig windowFansClubBubbleConfig = this.fansClubBubbleConfig;
        int iHashCode3 = (iHashCode2 + (windowFansClubBubbleConfig == null ? 0 : windowFansClubBubbleConfig.hashCode())) * 31;
        WindowFollowGiftConfig windowFollowGiftConfig = this.fansClubCouponConfig;
        return iHashCode3 + (windowFollowGiftConfig != null ? windowFollowGiftConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowFansClubInfo(openFansClub=");
        sb.append(this.openFansClub);
        sb.append(", joinStatus=");
        sb.append(this.joinStatus);
        sb.append(", fansClubLevel=");
        sb.append(this.fansClubLevel);
        sb.append(", fansClubUrl=");
        sb.append(this.fansClubUrl);
        sb.append(", fansClubBubbleConfig=");
        sb.append(this.fansClubBubbleConfig);
        sb.append(", fansClubCouponConfig=");
        sb.append(this.fansClubCouponConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final WindowFansClubBubbleConfig getFansClubBubbleConfig() {
        return this.fansClubBubbleConfig;
    }

    public final WindowFollowGiftConfig getFansClubCouponConfig() {
        return this.fansClubCouponConfig;
    }

    public final Integer getFansClubLevel() {
        return this.fansClubLevel;
    }

    public final String getFansClubUrl() {
        return this.fansClubUrl;
    }

    public final boolean getJoinStatus() {
        return this.joinStatus;
    }

    public final boolean getOpenFansClub() {
        return this.openFansClub;
    }

    public WindowFansClubInfo() {
        this(false, false, null, null, null, null);
    }

    public final void setFansClubBubbleConfig(WindowFansClubBubbleConfig windowFansClubBubbleConfig) {
        this.fansClubBubbleConfig = windowFansClubBubbleConfig;
    }

    public final void setFansClubCouponConfig(WindowFollowGiftConfig windowFollowGiftConfig) {
        this.fansClubCouponConfig = windowFollowGiftConfig;
    }

    public final void setFansClubLevel(Integer num) {
        this.fansClubLevel = num;
    }

    public final void setFansClubUrl(String str) {
        this.fansClubUrl = str;
    }

    public final void setJoinStatus(boolean z) {
        this.joinStatus = z;
    }

    public final void setOpenFansClub(boolean z) {
        this.openFansClub = z;
    }

    public WindowFansClubInfo(boolean z, boolean z2, Integer num, String str, WindowFansClubBubbleConfig windowFansClubBubbleConfig, WindowFollowGiftConfig windowFollowGiftConfig) {
        this.openFansClub = z;
        this.joinStatus = z2;
        this.fansClubLevel = num;
        this.fansClubUrl = str;
        this.fansClubBubbleConfig = windowFansClubBubbleConfig;
        this.fansClubCouponConfig = windowFollowGiftConfig;
    }
}
