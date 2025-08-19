package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.15fP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20618415fP implements InterfaceC1298960jnX {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;

    @Override // X.InterfaceC1298960jnX
    public final Map<String, Object> LIZ() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("t_page_route_start", Long.valueOf(this.LIZ)), TuplesKt.to("t_request_start_pack", Long.valueOf(this.LIZIZ)), TuplesKt.to("t_request_end_pack", Long.valueOf(this.LIZJ)), TuplesKt.to("t_request_start_feed", Long.valueOf(this.LIZLLL)), TuplesKt.to("t_request_end_feed", Long.valueOf(this.LJ)), TuplesKt.to("t_page_cache_show", Long.valueOf(this.LJFF)), TuplesKt.to("t_first_card_show", Long.valueOf(this.LJI)), TuplesKt.to("t_page_show", Long.valueOf(this.LJII)));
    }

    @Override // X.InterfaceC1298960jnX
    public final void LIZIZ(long j) {
        this.LJII = j;
    }

    @Override // X.InterfaceC1298960jnX
    public final void LIZJ(long j) {
        this.LJI = j;
    }

    @Override // X.InterfaceC1298960jnX
    public final void LIZLLL(long j) {
        this.LIZJ = j;
    }

    @Override // X.InterfaceC1298960jnX
    public final void LJ(long j) {
        this.LJFF = j;
    }
}
