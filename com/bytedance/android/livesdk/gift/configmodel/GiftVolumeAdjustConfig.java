package com.bytedance.android.livesdk.gift.configmodel;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class GiftVolumeAdjustConfig {

    @SerializedName("default_volume_range_left_dB")
    public final int leftDB;

    @SerializedName("max_dB")
    public final int maxDB;

    @SerializedName("max_volume")
    public final float maxVolume;

    @SerializedName("min_dB")
    public final int minDB;

    @SerializedName("min_volume")
    public final float minVolume;

    @SerializedName("default_volume_range_right_dB")
    public final int rightDB;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.minDB), Integer.valueOf(this.maxDB), Integer.valueOf(this.leftDB), Integer.valueOf(this.rightDB), Float.valueOf(this.minVolume), Float.valueOf(this.maxVolume)};
    }

    public final GiftVolumeAdjustConfig copy(int i, int i2, int i3, int i4, float f, float f2) {
        return new GiftVolumeAdjustConfig(i, i2, i3, i4, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GiftVolumeAdjustConfig) {
            return CheckNpe.checkEqual(((GiftVolumeAdjustConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GiftVolumeAdjustConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getLeftDB() {
        return this.leftDB;
    }

    public final int getMaxDB() {
        return this.maxDB;
    }

    public final float getMaxVolume() {
        return this.maxVolume;
    }

    public final int getMinDB() {
        return this.minDB;
    }

    public final float getMinVolume() {
        return this.minVolume;
    }

    public final int getRightDB() {
        return this.rightDB;
    }

    public GiftVolumeAdjustConfig() {
        this(-40, -8, -25, -20, 0.5f, 2.0f);
    }

    public GiftVolumeAdjustConfig(int i, int i2, int i3, int i4, float f, float f2) {
        this.minDB = i;
        this.maxDB = i2;
        this.leftDB = i3;
        this.rightDB = i4;
        this.minVolume = f;
        this.maxVolume = f2;
    }
}
