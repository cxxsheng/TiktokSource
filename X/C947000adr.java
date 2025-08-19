package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0adr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947000adr {
    public long LIZ = System.currentTimeMillis();
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public final String LIZ() {
        return String.valueOf(System.currentTimeMillis() - this.LIZ);
    }

    public final void LIZJ() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "radical_card_render"), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public final void LIZLLL() {
        if (!this.LIZJ) {
            this.LIZJ = true;
            MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "recommend_cover_render"), TuplesKt.to("costtime", LIZ())), new Object[0]);
        }
    }

    public final void LJ() {
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "recommend_render"), TuplesKt.to("costtime", LIZ())), new Object[0]);
        }
    }

    public final void LJFF() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "render_norequest"), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public final void LJI() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "request_end"), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public final void LJII() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "request_receive_relax"), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public final void LJIIIIZZ() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "request_start"), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public final void LJIILIIL() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "topview_render"), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public static void LIZIZ(long j) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "relax_init"), TuplesKt.to("costtime", String.valueOf(j))), new Object[0]);
    }

    public final void LJIIIZ(long j) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "self_define_component_render_end"), TuplesKt.to("cardType", String.valueOf(j)), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public final void LJIIJ(long j) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "self_define_component_render_create"), TuplesKt.to("cardType", String.valueOf(j)), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public final void LJIIJJI(long j) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "self_define_component_draw"), TuplesKt.to("cardType", String.valueOf(j)), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }

    public final void LJIIL(long j) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_endlive_audience_relax_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "self_define_component_render"), TuplesKt.to("cardType", String.valueOf(j)), TuplesKt.to("costtime", LIZ())), new Object[0]);
    }
}
