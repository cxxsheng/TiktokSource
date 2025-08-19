package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Du1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358020Du1 {
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Long LJIIIIZZ;
    public final Long LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C358020Du1)) {
            return false;
        }
        C358020Du1 c358020Du1 = (C358020Du1) obj;
        return Intrinsics.areEqual(this.LIZ, c358020Du1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c358020Du1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c358020Du1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c358020Du1.LIZLLL) && Intrinsics.areEqual(this.LJ, c358020Du1.LJ) && Intrinsics.areEqual(this.LJFF, c358020Du1.LJFF) && Intrinsics.areEqual(this.LJI, c358020Du1.LJI) && Intrinsics.areEqual(this.LJII, c358020Du1.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c358020Du1.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c358020Du1.LJIIIZ);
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
        int iHashCode8 = (iHashCode7 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.LJIIIZ;
        return iHashCode9 + (l10 != null ? l10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeStamp(startTime=");
        sb.append(this.LIZ);
        sb.append(", createStreamStart=");
        sb.append(this.LIZIZ);
        sb.append(", createStreamFinish=");
        sb.append(this.LIZJ);
        sb.append(", requestSentTime=");
        sb.append(this.LIZLLL);
        sb.append(", responseRecvTime=");
        sb.append(this.LJ);
        sb.append(", endTime=");
        sb.append(this.LJFF);
        sb.append(", ecNetRequestStart=");
        sb.append(this.LJI);
        sb.append(", ecNetRequestEnd=");
        sb.append(this.LJII);
        sb.append(", appLevelRequestStart=");
        sb.append(this.LJIIIIZZ);
        sb.append(", beforeAllInterceptors=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("start_time", this.LIZ), TuplesKt.to("create_stream_start", this.LIZIZ), TuplesKt.to("create_stream_finish", this.LIZJ), TuplesKt.to("request_sent_time", this.LIZLLL), TuplesKt.to("response_recv_time", this.LJ), TuplesKt.to("end_time", this.LJFF), TuplesKt.to("ec_net_request_start", this.LJI), TuplesKt.to("ec_net_request_end", this.LJII), TuplesKt.to("app_level_request_start", this.LJIIIIZZ), TuplesKt.to("before_all_interceptors", this.LJIIIZ));
    }

    public C358020Du1(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
        this.LJI = l7;
        this.LJII = l8;
        this.LJIIIIZZ = l9;
        this.LJIIIZ = l10;
    }
}
