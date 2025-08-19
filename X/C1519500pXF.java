package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519500pXF {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Long LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final Long LJIIIZ;
    public final Long LJIIJ;
    public final Long LJIIJJI;
    public final Long LJIIL;
    public final Integer LJIILIIL;
    public final Long LJIILJJIL;
    public final Long LJIILL;
    public final Long LJIILLIIL;
    public final Long LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1519500pXF)) {
            return false;
        }
        C1519500pXF c1519500pXF = (C1519500pXF) obj;
        return Intrinsics.areEqual(this.LIZ, c1519500pXF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1519500pXF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1519500pXF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1519500pXF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1519500pXF.LJ) && Intrinsics.areEqual(this.LJFF, c1519500pXF.LJFF) && Intrinsics.areEqual(this.LJI, c1519500pXF.LJI) && Intrinsics.areEqual(this.LJII, c1519500pXF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1519500pXF.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1519500pXF.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1519500pXF.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1519500pXF.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1519500pXF.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1519500pXF.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1519500pXF.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1519500pXF.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1519500pXF.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1519500pXF.LJIIZILJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Long l = this.LJI;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Integer num3 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l6 = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.LJIILLIIL;
        int iHashCode16 = (iHashCode15 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.LJIIZILJ;
        return iHashCode16 + (l9 != null ? l9.hashCode() : 0);
    }

    public final String toString() {
        return "MonitorModel(method=" + this.LIZ + ", code=" + this.LIZIZ + ", appID=" + this.LIZJ + ", channel=" + this.LIZLLL + ", containerType=" + this.LJ + ", protocolVersion=" + this.LJFF + ", duration=" + this.LJI + ", url=" + this.LJII + ", request_data_length=" + this.LJIIIIZZ + ", request_send_timestamp=" + this.LJIIIZ + ", request_receive_timestamp=" + this.LJIIJ + ", request_decode_duration=" + this.LJIIJJI + ", request_duration=" + this.LJIIL + ", response_data_length=" + this.LJIILIIL + ", response_encode_duration=" + this.LJIILJJIL + ", response_send_timestamp=" + this.LJIILL + ", response_receive_timestamp=" + this.LJIILLIIL + ", response_duration=" + this.LJIIZILJ + ')';
    }

    public C1519500pXF(String str, String str2, String str3, String str4, String protocolVersion, Long l, String str5, Integer num, Long l2, Long l3, Long l4, Long l5, Integer num2, Long l6) {
        Intrinsics.checkNotNullParameter(protocolVersion, "protocolVersion");
        this.LIZ = str;
        this.LIZIZ = null;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = protocolVersion;
        this.LJI = l;
        this.LJII = str5;
        this.LJIIIIZZ = num;
        this.LJIIIZ = l2;
        this.LJIIJ = l3;
        this.LJIIJJI = l4;
        this.LJIIL = l5;
        this.LJIILIIL = num2;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = l6;
        this.LJIIZILJ = null;
    }
}
