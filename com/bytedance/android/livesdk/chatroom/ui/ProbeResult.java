package com.bytedance.android.livesdk.chatroom.ui;

import com.bytedance.android.livesdk.chatroom.utils.VideoProbeConvertUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ProbeResult {
    public final ProbeState LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProbeResult) {
            return CheckNpe.checkEqual(((ProbeResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProbeResult:%s,%s", LIZ());
    }

    public final String getProbeRecommendResolution() {
        return this.LIZIZ;
    }

    public final ProbeState getState() {
        return this.LIZ;
    }

    public final String deviceResolution() {
        String str = VideoProbeConvertUtil.Companion.getMap().get(this.LIZIZ);
        if (str == null) {
            return this.LIZIZ;
        }
        return str;
    }

    public ProbeResult(ProbeState state, String probeRecommendResolution) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(probeRecommendResolution, "probeRecommendResolution");
        this.LIZ = state;
        this.LIZIZ = probeRecommendResolution;
    }
}
