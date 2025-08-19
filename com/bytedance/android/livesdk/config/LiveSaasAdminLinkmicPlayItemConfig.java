package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveSaasAdminLinkmicPlayItemConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveSaasAdminLinkmicPlayItemConfig) {
            return CheckNpe.checkEqual(((LiveSaasAdminLinkmicPlayItemConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveSaasAdminLinkmicPlayItemConfig:%s,%s", LIZ());
    }

    public final String getSchema() {
        return this.LIZIZ;
    }

    public LiveSaasAdminLinkmicPlayItemConfig() {
        this(false, "");
    }

    public LiveSaasAdminLinkmicPlayItemConfig(boolean z, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = z;
        this.LIZIZ = schema;
    }
}
