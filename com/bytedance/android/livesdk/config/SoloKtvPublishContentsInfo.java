package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SoloKtvPublishContentsInfo {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SoloKtvPublishContentsInfo) {
            return CheckNpe.checkEqual(((SoloKtvPublishContentsInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SoloKtvPublishContentsInfo:%s,%s", LIZ());
    }

    public final String getKey() {
        return this.LIZ;
    }

    public final String getValue() {
        return this.LIZIZ;
    }

    public SoloKtvPublishContentsInfo(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = key;
        this.LIZIZ = value;
    }
}
