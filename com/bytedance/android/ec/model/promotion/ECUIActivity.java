package com.bytedance.android.ec.model.promotion;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECUIActivity implements Serializable {
    public final String activityBanner;
    public final String activityBannerLandscape;
    public final String activityBannerSmall;
    public final String activityIcon;
    public final long activityId;
    public final long activityType;

    public final ECUIActivity copy(String str, long j, long j2, String str2, String str3, String str4) {
        return new ECUIActivity(str, j, j2, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECUIActivity)) {
            return false;
        }
        ECUIActivity eCUIActivity = (ECUIActivity) obj;
        return Intrinsics.areEqual(this.activityIcon, eCUIActivity.activityIcon) && this.activityType == eCUIActivity.activityType && this.activityId == eCUIActivity.activityId && Intrinsics.areEqual(this.activityBanner, eCUIActivity.activityBanner) && Intrinsics.areEqual(this.activityBannerLandscape, eCUIActivity.activityBannerLandscape) && Intrinsics.areEqual(this.activityBannerSmall, eCUIActivity.activityBannerSmall);
    }

    public int hashCode() {
        String str = this.activityIcon;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.activityType;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.activityId;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.activityBanner;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.activityBannerLandscape;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.activityBannerSmall;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECUIActivity(activityIcon=");
        sb.append(this.activityIcon);
        sb.append(", activityType=");
        sb.append(this.activityType);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(", activityBanner=");
        sb.append(this.activityBanner);
        sb.append(", activityBannerLandscape=");
        sb.append(this.activityBannerLandscape);
        sb.append(", activityBannerSmall=");
        sb.append(this.activityBannerSmall);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityBanner() {
        return this.activityBanner;
    }

    public final String getActivityBannerLandscape() {
        return this.activityBannerLandscape;
    }

    public final String getActivityBannerSmall() {
        return this.activityBannerSmall;
    }

    public final String getActivityIcon() {
        return this.activityIcon;
    }

    public final long getActivityId() {
        return this.activityId;
    }

    public final long getActivityType() {
        return this.activityType;
    }

    public ECUIActivity() {
        this(null, 0L, 0L, null, null, null);
    }

    public ECUIActivity(String str, long j, long j2, String str2, String str3, String str4) {
        this.activityIcon = str;
        this.activityType = j;
        this.activityId = j2;
        this.activityBanner = str2;
        this.activityBannerLandscape = str3;
        this.activityBannerSmall = str4;
    }
}
