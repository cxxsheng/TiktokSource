package com.bytedance.android.ec.core.order;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class OrderSkeletonMonitorConfig implements Serializable {

    @SerializedName("inspectionMaxCount")
    public final int maxMonitorCount;

    @SerializedName("on")
    public final boolean on;

    @SerializedName("renderIntervalThreshold")
    public final int renderIntervalThreshold;

    @SerializedName("renderIntervalThreshold")
    public final int revertIntervalThreshold;

    @SerializedName("inspectionDuration")
    public final int singleTimerDuration;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.on), Integer.valueOf(this.maxMonitorCount), Integer.valueOf(this.singleTimerDuration), Integer.valueOf(this.renderIntervalThreshold), Integer.valueOf(this.revertIntervalThreshold)};
    }

    public final OrderSkeletonMonitorConfig copy(boolean z, int i, int i2, int i3, int i4) {
        return new OrderSkeletonMonitorConfig(z, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OrderSkeletonMonitorConfig) {
            return CheckNpe.checkEqual(((OrderSkeletonMonitorConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OrderSkeletonMonitorConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getMaxMonitorCount() {
        return this.maxMonitorCount;
    }

    public final boolean getOn() {
        return this.on;
    }

    public final int getRenderIntervalThreshold() {
        return this.renderIntervalThreshold;
    }

    public final int getRevertIntervalThreshold() {
        return this.revertIntervalThreshold;
    }

    public final int getSingleTimerDuration() {
        return this.singleTimerDuration;
    }

    public OrderSkeletonMonitorConfig() {
        this(true, 3, 5000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 5000);
    }

    public OrderSkeletonMonitorConfig(boolean z, int i, int i2, int i3, int i4) {
        this.on = z;
        this.maxMonitorCount = i;
        this.singleTimerDuration = i2;
        this.renderIntervalThreshold = i3;
        this.revertIntervalThreshold = i4;
    }
}
