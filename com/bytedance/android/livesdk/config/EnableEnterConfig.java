package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class EnableEnterConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enter_merge")
    public final String LIZIZ;

    @SerializedName("enter_type")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EnableEnterConfig) {
            return CheckNpe.checkEqual(((EnableEnterConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnableEnterConfig:%s,%s,%s", LIZ());
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final String getEnterMerge() {
        return this.LIZIZ;
    }

    public final String getEnterType() {
        return this.LIZJ;
    }

    public EnableEnterConfig() {
        this(false, "", "");
    }

    public EnableEnterConfig(boolean z, String enterMerge, String enterType) {
        Intrinsics.checkNotNullParameter(enterMerge, "enterMerge");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        this.LIZ = z;
        this.LIZIZ = enterMerge;
        this.LIZJ = enterType;
    }
}
