package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LynxPageConfig {

    @SerializedName("lynx_scheme")
    public String LIZ;

    @SerializedName("lynx_url")
    public String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final String component1() {
        return this.LIZ;
    }

    public final String component2() {
        return this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LynxPageConfig) {
            return CheckNpe.checkEqual(((LynxPageConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxPageConfig:%s,%s", LIZ());
    }

    public LynxPageConfig() {
        this("", "");
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public LynxPageConfig(String lynxScheme, String lynxUrl) {
        Intrinsics.checkNotNullParameter(lynxScheme, "lynxScheme");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        this.LIZ = lynxScheme;
        this.LIZIZ = lynxUrl;
    }
}
