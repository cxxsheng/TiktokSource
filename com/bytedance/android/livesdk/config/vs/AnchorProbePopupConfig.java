package com.bytedance.android.livesdk.config.vs;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class AnchorProbePopupConfig {
    public final int LIZ;
    public final long LIZIZ;

    public final AnchorProbePopupConfig copy(int i, long j) {
        return new AnchorProbePopupConfig(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnchorProbePopupConfig) {
            return CheckNpe.checkEqual(((AnchorProbePopupConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AnchorProbePopupConfig:%s,%s", getObjects());
    }

    public final int getPopupTimes() {
        return this.LIZ;
    }

    public final long getPopupTimestamp() {
        return this.LIZIZ;
    }

    public AnchorProbePopupConfig() {
        this(0, 0L);
    }

    public AnchorProbePopupConfig(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
