package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class ToolBarButtonEntranceConfig {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ToolBarButtonEntranceConfig) {
            return CheckNpe.checkEqual(((ToolBarButtonEntranceConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToolBarButtonEntranceConfig:%s", LIZ());
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public ToolBarButtonEntranceConfig(boolean z) {
        this.LIZ = z;
    }
}
