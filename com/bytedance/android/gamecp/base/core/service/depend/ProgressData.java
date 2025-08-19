package com.bytedance.android.gamecp.base.core.service.depend;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ProgressData {
    public String disguisedOptProgress;
    public int disguisedProgress;
    public String downloadRedeemText;
    public boolean enableDisguisedProgress;
    public final float lastRealSpeed;
    public final int progress;
    public final int progressTransformed;
    public final long realCurrentBytes;
    public final String speed;
    public final String speedTransformed;
    public final long totalBytes;

    public final ProgressData copy(int i, String speed, int i2, String speedTransformed, int i3, long j, long j2, float f, String downloadRedeemText, String disguisedOptProgress, boolean z) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(speedTransformed, "speedTransformed");
        Intrinsics.checkNotNullParameter(downloadRedeemText, "downloadRedeemText");
        Intrinsics.checkNotNullParameter(disguisedOptProgress, "disguisedOptProgress");
        return new ProgressData(i, speed, i2, speedTransformed, i3, j, j2, f, downloadRedeemText, disguisedOptProgress, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgressData)) {
            return false;
        }
        ProgressData progressData = (ProgressData) obj;
        return this.progress == progressData.progress && Intrinsics.areEqual(this.speed, progressData.speed) && this.progressTransformed == progressData.progressTransformed && Intrinsics.areEqual(this.speedTransformed, progressData.speedTransformed) && this.disguisedProgress == progressData.disguisedProgress && this.realCurrentBytes == progressData.realCurrentBytes && this.totalBytes == progressData.totalBytes && Float.compare(this.lastRealSpeed, progressData.lastRealSpeed) == 0 && Intrinsics.areEqual(this.downloadRedeemText, progressData.downloadRedeemText) && Intrinsics.areEqual(this.disguisedOptProgress, progressData.disguisedOptProgress) && this.enableDisguisedProgress == progressData.enableDisguisedProgress;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.progress * 31) + this.speed.hashCode()) * 31) + this.progressTransformed) * 31) + this.speedTransformed.hashCode()) * 31) + this.disguisedProgress) * 31;
        long j = this.realCurrentBytes;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.totalBytes;
        return ((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.lastRealSpeed)) * 31) + this.downloadRedeemText.hashCode()) * 31) + this.disguisedOptProgress.hashCode()) * 31) + (this.enableDisguisedProgress ? 1231 : 1237);
    }

    public final String getDisguisedOptProgress() {
        return this.disguisedOptProgress;
    }

    public final int getDisguisedProgress() {
        return this.disguisedProgress;
    }

    public final String getDownloadRedeemText() {
        return this.downloadRedeemText;
    }

    public final boolean getEnableDisguisedProgress() {
        return this.enableDisguisedProgress;
    }

    public final float getLastRealSpeed() {
        return this.lastRealSpeed;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getProgressTransformed() {
        return this.progressTransformed;
    }

    public final long getRealCurrentBytes() {
        return this.realCurrentBytes;
    }

    public final String getSpeed() {
        return this.speed;
    }

    public final String getSpeedTransformed() {
        return this.speedTransformed;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public ProgressData() {
        this(0, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", false);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{progress=");
        sb.append(this.progress);
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append(", lastRealSpeed=");
        sb.append(this.lastRealSpeed);
        sb.append(", progressTransformed=");
        sb.append(this.progressTransformed);
        sb.append(",speedTransformed=");
        sb.append(this.speedTransformed);
        sb.append(", disguisedProgress=");
        sb.append(this.disguisedProgress);
        sb.append("},downloadRedeemText=");
        sb.append(this.downloadRedeemText);
        return StringBuilderCache.release(sb);
    }

    public final void setDisguisedProgress(int i) {
        this.disguisedProgress = i;
    }

    public final void setEnableDisguisedProgress(boolean z) {
        this.enableDisguisedProgress = z;
    }

    public final void setDisguisedOptProgress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.disguisedOptProgress = str;
    }

    public final void setDownloadRedeemText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadRedeemText = str;
    }

    public ProgressData(int i, String speed, int i2, String speedTransformed, int i3, long j, long j2, float f, String downloadRedeemText, String disguisedOptProgress, boolean z) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(speedTransformed, "speedTransformed");
        Intrinsics.checkNotNullParameter(downloadRedeemText, "downloadRedeemText");
        Intrinsics.checkNotNullParameter(disguisedOptProgress, "disguisedOptProgress");
        this.progress = i;
        this.speed = speed;
        this.progressTransformed = i2;
        this.speedTransformed = speedTransformed;
        this.disguisedProgress = i3;
        this.realCurrentBytes = j;
        this.totalBytes = j2;
        this.lastRealSpeed = f;
        this.downloadRedeemText = downloadRedeemText;
        this.disguisedOptProgress = disguisedOptProgress;
        this.enableDisguisedProgress = z;
    }
}
