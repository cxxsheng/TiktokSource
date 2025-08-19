package com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RealTimeChorusDownloadOptConfig {

    @SerializedName("drop_network_check")
    public boolean dropNetworkCheck;

    @SerializedName("enable_optimize")
    public boolean enableOptimize;

    @SerializedName("good_network_level_list")
    public Integer[] goodNetworkLevelList;

    @SerializedName("music_duration")
    public int musicDuration;

    @SerializedName("use_parallel_strategy")
    public boolean useParallelStrategy;

    public final RealTimeChorusDownloadOptConfig copy(boolean z, Integer[] numArr, int i, boolean z2, boolean z3) {
        return new RealTimeChorusDownloadOptConfig(z, numArr, i, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealTimeChorusDownloadOptConfig)) {
            return false;
        }
        RealTimeChorusDownloadOptConfig realTimeChorusDownloadOptConfig = (RealTimeChorusDownloadOptConfig) obj;
        return this.enableOptimize == realTimeChorusDownloadOptConfig.enableOptimize && Intrinsics.areEqual(this.goodNetworkLevelList, realTimeChorusDownloadOptConfig.goodNetworkLevelList) && this.musicDuration == realTimeChorusDownloadOptConfig.musicDuration && this.useParallelStrategy == realTimeChorusDownloadOptConfig.useParallelStrategy && this.dropNetworkCheck == realTimeChorusDownloadOptConfig.dropNetworkCheck;
    }

    public int hashCode() {
        int i = (this.enableOptimize ? 1231 : 1237) * 31;
        Integer[] numArr = this.goodNetworkLevelList;
        return ((((((i + (numArr == null ? 0 : Arrays.hashCode(numArr))) * 31) + this.musicDuration) * 31) + (this.useParallelStrategy ? 1231 : 1237)) * 31) + (this.dropNetworkCheck ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RealTimeChorusDownloadOptConfig(enableOptimize=");
        sb.append(this.enableOptimize);
        sb.append(", goodNetworkLevelList=");
        sb.append(Arrays.toString(this.goodNetworkLevelList));
        sb.append(", musicDuration=");
        sb.append(this.musicDuration);
        sb.append(", useParallelStrategy=");
        sb.append(this.useParallelStrategy);
        sb.append(", dropNetworkCheck=");
        sb.append(this.dropNetworkCheck);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getDropNetworkCheck() {
        return this.dropNetworkCheck;
    }

    public final boolean getEnableOptimize() {
        return this.enableOptimize;
    }

    public final Integer[] getGoodNetworkLevelList() {
        return this.goodNetworkLevelList;
    }

    public final int getMusicDuration() {
        return this.musicDuration;
    }

    public final boolean getUseParallelStrategy() {
        return this.useParallelStrategy;
    }

    public RealTimeChorusDownloadOptConfig() {
        this(true, new Integer[]{0, 5, 6, 7, 8}, 350, true, true);
    }

    public final void setDropNetworkCheck(boolean z) {
        this.dropNetworkCheck = z;
    }

    public final void setEnableOptimize(boolean z) {
        this.enableOptimize = z;
    }

    public final void setGoodNetworkLevelList(Integer[] numArr) {
        this.goodNetworkLevelList = numArr;
    }

    public final void setMusicDuration(int i) {
        this.musicDuration = i;
    }

    public final void setUseParallelStrategy(boolean z) {
        this.useParallelStrategy = z;
    }

    public RealTimeChorusDownloadOptConfig(boolean z, Integer[] numArr, int i, boolean z2, boolean z3) {
        this.enableOptimize = z;
        this.goodNetworkLevelList = numArr;
        this.musicDuration = i;
        this.useParallelStrategy = z2;
        this.dropNetworkCheck = z3;
    }
}
