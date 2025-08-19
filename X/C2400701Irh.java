package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Irh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400701Irh {

    @SerializedName("page_net_resp_code")
    public Integer LIZ;

    @SerializedName("page_net_resp_message")
    public String LIZIZ;

    @SerializedName("page_net_dns_cost")
    public long LIZJ;

    @SerializedName("page_net_connect_cost")
    public long LIZLLL;

    @SerializedName("page_net_ssl_cost")
    public long LJ;

    @SerializedName("page_net_send_cost")
    public long LJFF;

    @SerializedName("page_net_receive_cost")
    public long LJI;

    @SerializedName("page_net_socket_reused")
    public boolean LJII;

    @SerializedName("page_net_ttfb_cost")
    public long LJIIIIZZ;

    @SerializedName("page_net_duration_cost")
    public long LJIIIZ;

    @SerializedName("page_net_send_byte_count")
    public long LJIIJ;

    @SerializedName("page_net_receive_byte_count")
    public long LJIIJJI;

    @SerializedName("page_net_rtt_cost")
    public Long LJIIL;

    @SerializedName("page_net_proxy_cost")
    public Long LJIILIIL;

    @SerializedName("page_net_tcp_cost")
    public Long LJIILJJIL;

    @SerializedName("page_net_header_recv_cost")
    public Long LJIILL;

    @SerializedName("page_net_body_recv_cost")
    public Long LJIILLIIL;

    @SerializedName("page_net_connection_info")
    public Integer LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2400701Irh)) {
            return false;
        }
        C2400701Irh c2400701Irh = (C2400701Irh) obj;
        return Intrinsics.areEqual(this.LIZ, c2400701Irh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2400701Irh.LIZIZ) && this.LIZJ == c2400701Irh.LIZJ && this.LIZLLL == c2400701Irh.LIZLLL && this.LJ == c2400701Irh.LJ && this.LJFF == c2400701Irh.LJFF && this.LJI == c2400701Irh.LJI && this.LJII == c2400701Irh.LJII && this.LJIIIIZZ == c2400701Irh.LJIIIIZZ && this.LJIIIZ == c2400701Irh.LJIIIZ && this.LJIIJ == c2400701Irh.LJIIJ && this.LJIIJJI == c2400701Irh.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c2400701Irh.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2400701Irh.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2400701Irh.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c2400701Irh.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c2400701Irh.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c2400701Irh.LJIIZILJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJFF;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJI;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        int i6 = this.LJII ? 1231 : 1237;
        long j6 = this.LJIIIIZZ;
        int i7 = (((i5 + i6) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.LJIIIZ;
        int i8 = (i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.LJIIJ;
        int i9 = (i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.LJIIJJI;
        int i10 = (i9 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        Long l = this.LJIIL;
        int iHashCode3 = (i10 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIILIIL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJIILJJIL;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJIILL;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJIILLIIL;
        int iHashCode7 = (iHashCode6 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Integer num2 = this.LJIIZILJ;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "HttpRequestInfo(responseCode=" + this.LIZ + ", responseMessage=" + this.LIZIZ + ", dnsTime=" + this.LIZJ + ", connectTime=" + this.LIZLLL + ", sslTime=" + this.LJ + ", sendTime=" + this.LJFF + ", receiveTime=" + this.LJI + ", isSocketReused=" + this.LJII + ", ttfbMs=" + this.LJIIIIZZ + ", totalTime=" + this.LJIIIZ + ", sentByteCount=" + this.LJIIJ + ", receivedByteCount=" + this.LJIIJJI + ", rttCost=" + this.LJIIL + ", poxyCost=" + this.LJIILIIL + ", tcpCost=" + this.LJIILJJIL + ", headerRecvCost=" + this.LJIILL + ", bodyRecvCost=" + this.LJIILLIIL + ", connectionInfo=" + this.LJIIZILJ + ')';
    }

    public final Long LIZ() {
        return this.LJIILLIIL;
    }

    public final Integer LIZIZ() {
        return this.LJIIZILJ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final Long LIZLLL() {
        return this.LJIILL;
    }

    public final Long LJ() {
        return this.LJIILIIL;
    }

    public final long LJFF() {
        return this.LJI;
    }

    public final long LJI() {
        return this.LJIIJJI;
    }

    public final Integer LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final Long LJIIIZ() {
        return this.LJIIL;
    }

    public final long LJIIJ() {
        return this.LJFF;
    }

    public final long LJIIJJI() {
        return this.LJIIJ;
    }

    public final long LJIIL() {
        return this.LJ;
    }

    public final Long LJIILIIL() {
        return this.LJIILJJIL;
    }

    public final long LJIILJJIL() {
        return this.LJIIIZ;
    }

    public final long LJIILL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIILLIIL() {
        return this.LJII;
    }

    public C2400701Irh() {
        this(null, null, 0L, 0L, 0L, 0L, 0L, false, 0L, 0L, 0L, 0L, null, null, null, null, null, null);
    }

    public final void LJIIZILJ(Long l) {
        this.LJIILLIIL = l;
    }

    public final void LJIJ(long j) {
        this.LIZLLL = j;
    }

    public final void LJIJI(Integer num) {
        this.LJIIZILJ = num;
    }

    public final void LJIJJ(long j) {
        this.LIZJ = j;
    }

    public final void LJIJJLI(Long l) {
        this.LJIILL = l;
    }

    public final void LJIL(Long l) {
        this.LJIILIIL = l;
    }

    public final void LJJ(long j) {
        this.LJI = j;
    }

    public final void LJJI(long j) {
        this.LJIIJJI = j;
    }

    public final void LJJIFFI(Integer num) {
        this.LIZ = num;
    }

    public final void LJJII(String str) {
        this.LIZIZ = str;
    }

    public final void LJJIII(Long l) {
        this.LJIIL = l;
    }

    public final void LJJIIJ(long j) {
        this.LJFF = j;
    }

    public final void LJJIIJZLJL(long j) {
        this.LJIIJ = j;
    }

    public final void LJJIIZ(boolean z) {
        this.LJII = z;
    }

    public final void LJJIIZI(long j) {
        this.LJ = j;
    }

    public final void LJJIJ(long j) {
        this.LJIIIZ = j;
    }

    public final void LJJIJIIJI(long j) {
        this.LJIIIIZZ = j;
    }

    public C2400701Irh(Integer num, String str, long j, long j2, long j3, long j4, long j5, boolean z, long j6, long j7, long j8, long j9, Long l, Long l2, Long l3, Long l4, Long l5, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = j5;
        this.LJII = z;
        this.LJIIIIZZ = j6;
        this.LJIIIZ = j7;
        this.LJIIJ = j8;
        this.LJIIJJI = j9;
        this.LJIIL = l;
        this.LJIILIIL = l2;
        this.LJIILJJIL = l3;
        this.LJIILL = l4;
        this.LJIILLIIL = l5;
        this.LJIIZILJ = num2;
    }
}
