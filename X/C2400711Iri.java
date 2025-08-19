package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Iri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400711Iri {

    @SerializedName("page_net_start_ts")
    public Long LIZ;

    @SerializedName("page_net_cost")
    public Long LIZIZ;

    @Expose
    public transient C2400701Irh LIZJ;

    @SerializedName("page_net_resp_code")
    public Integer LIZLLL;

    @SerializedName("page_net_resp_message")
    public String LJ;

    @SerializedName("page_net_dns_cost")
    public Long LJFF;

    @SerializedName("page_net_ssl_cost")
    public Long LJI;

    @SerializedName("page_net_send_cost")
    public Long LJII;

    @SerializedName("page_net_wait_cost")
    public Long LJIIIIZZ;

    @SerializedName("page_net_receive_cost")
    public Long LJIIIZ;

    @SerializedName("page_net_receive_byte_count")
    public Long LJIIJ;

    @SerializedName("page_net_send_byte_count")
    public Long LJIIJJI;

    @SerializedName("page_net_rtt_cost")
    public Long LJIIL;

    @SerializedName("page_net_proxy_cost")
    public Long LJIILIIL;

    @SerializedName("page_net_ttfb_cost")
    public Long LJIILJJIL;

    @SerializedName("page_net_tcp_cost")
    public Long LJIILL;

    @SerializedName("page_net_header_recv_cost")
    public Long LJIILLIIL;

    @SerializedName("page_net_body_recv_cost")
    public Long LJIIZILJ;

    @SerializedName("page_net_socket_reused")
    public Boolean LJIJ;

    @SerializedName("page_net_connection_info")
    public Integer LJIJI;

    @SerializedName("page_net_duration_cost")
    public Long LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2400711Iri)) {
            return false;
        }
        C2400711Iri c2400711Iri = (C2400711Iri) obj;
        return Intrinsics.areEqual(this.LIZ, c2400711Iri.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2400711Iri.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoPageRequestTimingInfo(pageNetStartTs=");
        sb.append(this.LIZ);
        sb.append(", pageNetCost=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C2400711Iri() {
        this(Long.valueOf(System.currentTimeMillis()), null);
    }

    public final void LIZJ(Long l) {
        this.LIZIZ = l;
    }

    public final void LIZIZ(C2400701Irh c2400701Irh) {
        this.LIZJ = c2400701Irh;
        if (c2400701Irh != null) {
            this.LJFF = Long.valueOf(c2400701Irh.LIZJ());
            this.LJI = Long.valueOf(c2400701Irh.LJIIL());
            this.LJII = Long.valueOf(c2400701Irh.LJIIJ());
            this.LJIIIIZZ = Long.valueOf(c2400701Irh.LJIILL());
            this.LJIIIZ = Long.valueOf(c2400701Irh.LJFF());
            this.LJIIJ = Long.valueOf(c2400701Irh.LJI());
            this.LJIIJJI = Long.valueOf(c2400701Irh.LJIIJJI());
            this.LJIJJ = Long.valueOf(c2400701Irh.LJIILJJIL());
            this.LJIILJJIL = Long.valueOf(c2400701Irh.LJIILL());
            this.LJIJ = Boolean.valueOf(c2400701Irh.LJIILLIIL());
            this.LJIILIIL = c2400701Irh.LJ();
            this.LJIILL = c2400701Irh.LJIILIIL();
            this.LJIIL = c2400701Irh.LJIIIZ();
            this.LJIILLIIL = c2400701Irh.LIZLLL();
            this.LJIIZILJ = c2400701Irh.LIZ();
            this.LJIJI = c2400701Irh.LIZIZ();
            this.LIZLLL = c2400701Irh.LJII();
            this.LJ = c2400701Irh.LJIIIIZZ();
        }
    }

    public C2400711Iri(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
