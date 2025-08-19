package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class KtvRoomGuestVideoConfig {

    @SerializedName("fps")
    public final int LIZ;

    @SerializedName("resolution_width")
    public final int LIZIZ;

    @SerializedName("resolution_height")
    public final int LIZJ;

    @SerializedName("camera_video_width")
    public final int LIZLLL;

    @SerializedName("camera_video_height")
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KtvRoomGuestVideoConfig) {
            return CheckNpe.checkEqual(((KtvRoomGuestVideoConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvRoomGuestVideoConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getCameraVideoHeight() {
        return this.LJ;
    }

    public final int getCameraVideoWidth() {
        return this.LIZLLL;
    }

    public final int getFps() {
        return this.LIZ;
    }

    public final int getResolutionHeight() {
        return this.LIZJ;
    }

    public final int getResolutionWidth() {
        return this.LIZIZ;
    }

    public KtvRoomGuestVideoConfig() {
        this(15, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W, 540);
    }

    public KtvRoomGuestVideoConfig(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
