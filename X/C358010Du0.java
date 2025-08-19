package X;

import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Du0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358010Du0 {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;
    public final Integer LJIILJJIL;
    public final Integer LJIILL;
    public final Integer LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C358010Du0)) {
            return false;
        }
        C358010Du0 c358010Du0 = (C358010Du0) obj;
        return Intrinsics.areEqual(this.LIZ, c358010Du0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c358010Du0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c358010Du0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c358010Du0.LIZLLL) && Intrinsics.areEqual(this.LJ, c358010Du0.LJ) && Intrinsics.areEqual(this.LJFF, c358010Du0.LJFF) && Intrinsics.areEqual(this.LJI, c358010Du0.LJI) && Intrinsics.areEqual(this.LJII, c358010Du0.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c358010Du0.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c358010Du0.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c358010Du0.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c358010Du0.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c358010Du0.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c358010Du0.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c358010Du0.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c358010Du0.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c358010Du0.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num8 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.LJIILLIIL;
        return iHashCode16 + (num12 != null ? num12.hashCode() : 0);
    }

    public final String toString() {
        return "Dimension(path=" + this.LIZ + ", method=" + this.LIZIZ + ", code=" + this.LIZJ + ", receivedBytes=" + this.LIZLLL + ", sentBytes=" + this.LJ + ", socketReused=" + this.LJFF + ", connectionInfo=" + this.LJI + ", netThreadPriority=" + this.LJII + ", ttnetVersion=" + this.LJIIIIZZ + ", priorityLevel=" + this.LJIIIZ + ", requestCompressType=" + this.LJIIJ + ", responseCompressType=" + this.LJIIJJI + ", downlinkThroughput=" + this.LJIIL + ", effectiveNetType=" + this.LJIILIIL + ", httpRtt=" + this.LJIILJJIL + ", tcpRtt=" + this.LJIILL + ", realNetType=" + this.LJIILLIIL + ')';
    }

    public final Map<String, Object> LIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LIZ), TuplesKt.to("method", this.LIZIZ), TuplesKt.to("code", this.LIZJ), TuplesKt.to("received_bytes", this.LIZLLL), TuplesKt.to("sent_bytes", this.LJ), TuplesKt.to("socket_reused", this.LJFF), TuplesKt.to("connection_info", this.LJI), TuplesKt.to("net_thread_priority", this.LJII), TuplesKt.to("ttnet_version", this.LJIIIIZZ), TuplesKt.to("priority_level", this.LJIIIZ), TuplesKt.to("request_compress_type", this.LJIIJ), TuplesKt.to("response_compress_type", this.LJIIJJI), TuplesKt.to("downlink_throughput", this.LJIIL), TuplesKt.to("effective_net_type", this.LJIILIIL), TuplesKt.to("http_rtt", this.LJIILJJIL), TuplesKt.to("tcp_rtt", this.LJIILL), TuplesKt.to("real_net_type", this.LJIILLIIL));
    }

    public C358010Du0(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str3, Integer num7, String str4, String str5, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
        this.LJFF = num4;
        this.LJI = num5;
        this.LJII = num6;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = num7;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = num8;
        this.LJIILIIL = num9;
        this.LJIILJJIL = num10;
        this.LJIILL = num11;
        this.LJIILLIIL = num12;
    }
}
