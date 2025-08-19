package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class LiveKtvLyricsSetting {

    @SerializedName("enable_local_lyric")
    public final int LIZ;

    @SerializedName("enable_ping")
    public final int LIZIZ;

    @SerializedName("ping_interval")
    public final int LIZJ;

    @SerializedName("ksong_lyric_opt")
    public final int LIZLLL;

    @SerializedName("disable_lyric_sei")
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveKtvLyricsSetting) {
            return CheckNpe.checkEqual(((LiveKtvLyricsSetting) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveKtvLyricsSetting:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getDisableLyricsSei() {
        return this.LJ;
    }

    public LiveKtvLyricsSetting() {
        this(1, 1, 3, 1, 0);
    }

    public LiveKtvLyricsSetting(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
