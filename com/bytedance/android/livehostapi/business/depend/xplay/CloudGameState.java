package com.bytedance.android.livehostapi.business.depend.xplay;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CloudGameState {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloudGameState) {
            return CheckNpe.checkEqual(((CloudGameState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloudGameState:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean isPodReconnect() {
        return this.LJII;
    }

    public CloudGameState(String initLogId, String codecType, String core, String roomId, String businessParams, String mergeStreamToken, String podRtcUserId, boolean z) {
        Intrinsics.checkNotNullParameter(initLogId, "initLogId");
        Intrinsics.checkNotNullParameter(codecType, "codecType");
        Intrinsics.checkNotNullParameter(core, "core");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(businessParams, "businessParams");
        Intrinsics.checkNotNullParameter(mergeStreamToken, "mergeStreamToken");
        Intrinsics.checkNotNullParameter(podRtcUserId, "podRtcUserId");
        this.LIZ = initLogId;
        this.LIZIZ = codecType;
        this.LIZJ = core;
        this.LIZLLL = roomId;
        this.LJ = businessParams;
        this.LJFF = mergeStreamToken;
        this.LJI = podRtcUserId;
        this.LJII = z;
    }
}
