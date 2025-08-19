package com.bytedance.android.ad.rewarded.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes26.dex */
public final class MigrateSifConfig {

    @SerializedName("enable_sif_h5")
    public final boolean LIZ;

    @SerializedName("enable_sif_lynx")
    public final boolean LIZIZ;

    @SerializedName("enable_sif_embed")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MigrateSifConfig) {
            return CheckNpe.checkEqual(((MigrateSifConfig) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MigrateSifConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean getEnableSifH5() {
        return this.LIZ;
    }

    public MigrateSifConfig() {
        this(false, false, false);
    }

    public MigrateSifConfig(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
