package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECSalePointCarouselData implements Serializable {

    @SerializedName("carousel_time")
    public final long carouselTime;

    @SerializedName("data")
    public final List<ECCarouselData> data;

    @SerializedName("left_icon")
    public final ECUrlModel leftIcon;

    public final ECSalePointCarouselData copy(long j, List<ECCarouselData> list, ECUrlModel eCUrlModel) {
        return new ECSalePointCarouselData(j, list, eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECSalePointCarouselData)) {
            return false;
        }
        ECSalePointCarouselData eCSalePointCarouselData = (ECSalePointCarouselData) obj;
        return this.carouselTime == eCSalePointCarouselData.carouselTime && Intrinsics.areEqual(this.data, eCSalePointCarouselData.data) && Intrinsics.areEqual(this.leftIcon, eCSalePointCarouselData.leftIcon);
    }

    public int hashCode() {
        long j = this.carouselTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<ECCarouselData> list = this.data;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.leftIcon;
        return iHashCode + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSalePointCarouselData(carouselTime=");
        sb.append(this.carouselTime);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", leftIcon=");
        sb.append(this.leftIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCarouselTime() {
        return this.carouselTime;
    }

    public final List<ECCarouselData> getData() {
        return this.data;
    }

    public final ECUrlModel getLeftIcon() {
        return this.leftIcon;
    }

    public ECSalePointCarouselData() {
        this(0L, null, null);
    }

    public ECSalePointCarouselData(long j, List<ECCarouselData> list, ECUrlModel eCUrlModel) {
        this.carouselTime = j;
        this.data = list;
        this.leftIcon = eCUrlModel;
    }
}
