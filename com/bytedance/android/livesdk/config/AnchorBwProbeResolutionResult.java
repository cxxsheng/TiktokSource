package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorBwProbeResolutionResult {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;

    public final AnchorBwProbeResolutionResult copy(String lastProbeResolution, int i, long j, int i2) {
        Intrinsics.checkNotNullParameter(lastProbeResolution, "lastProbeResolution");
        return new AnchorBwProbeResolutionResult(lastProbeResolution, i, j, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnchorBwProbeResolutionResult) {
            return CheckNpe.checkEqual(((AnchorBwProbeResolutionResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AnchorBwProbeResolutionResult:%s,%s,%s,%s", getObjects());
    }

    public final int getExpireTime() {
        return this.LIZLLL;
    }

    public final String getLastProbeResolution() {
        return this.LIZ;
    }

    public final int getProbeTimes() {
        return this.LIZIZ;
    }

    public final long getProbeTimestamp() {
        return this.LIZJ;
    }

    public AnchorBwProbeResolutionResult() {
        this("", 0, 0L, 0);
    }

    public AnchorBwProbeResolutionResult(String lastProbeResolution, int i, long j, int i2) {
        Intrinsics.checkNotNullParameter(lastProbeResolution, "lastProbeResolution");
        this.LIZ = lastProbeResolution;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = i2;
    }
}
