package com.bytedance.android.livehostapi.foundation.depend;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class TTNetNetworkQuality {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TTNetNetworkQuality) {
            return CheckNpe.checkEqual(((TTNetNetworkQuality) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TTNetNetworkQuality:%s,%s,%s", LIZ());
    }

    public final int getDownstreamThroughput() {
        return this.LIZJ;
    }

    public final int getHttpRtt() {
        return this.LIZ;
    }

    public final int getTransportRtt() {
        return this.LIZIZ;
    }

    public TTNetNetworkQuality() {
        this(-1, -1, -1);
    }

    public TTNetNetworkQuality(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
