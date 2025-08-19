package com.bytedance.android.ec.adapter.api.net;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class NetTimingData {
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetTimingData)) {
            return false;
        }
        NetTimingData netTimingData = (NetTimingData) obj;
        return Intrinsics.areEqual(this.LIZ, netTimingData.LIZ) && Intrinsics.areEqual(this.LIZIZ, netTimingData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, netTimingData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, netTimingData.LIZLLL) && Intrinsics.areEqual(this.LJ, netTimingData.LJ) && Intrinsics.areEqual(this.LJFF, netTimingData.LJFF) && Intrinsics.areEqual(this.LJI, netTimingData.LJI) && Intrinsics.areEqual(this.LJII, netTimingData.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.LJII;
        return iHashCode7 + (l8 != null ? l8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetTimingData(netDuration=");
        sb.append(this.LIZ);
        sb.append(", parseDuration=");
        sb.append(this.LIZIZ);
        sb.append(", timingConnect=");
        sb.append(this.LIZJ);
        sb.append(", timingDNS=");
        sb.append(this.LIZLLL);
        sb.append(", timingSSL=");
        sb.append(this.LJ);
        sb.append(", timingSend=");
        sb.append(this.LJFF);
        sb.append(", timingWaiting=");
        sb.append(this.LJI);
        sb.append(", timingReceive=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public NetTimingData(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
        this.LJI = l7;
        this.LJII = l8;
    }
}
