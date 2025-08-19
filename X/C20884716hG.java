package X;

import Y.AObjectS24S0000000_15;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.monitor.PKLoadSource;
import com.bytedance.android.live.revlink.impl.monitor.SeiType;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.16hG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20884716hG {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public long LJIJJLI;
    public boolean LJIL;
    public Boolean LJJ;
    public boolean LJJI;
    public SeiType LJIILJJIL = SeiType.NormalSei;
    public PKLoadSource LJIJJ = PKLoadSource.RoomEnter;
    public final Lazy LJJIFFI = LazyKt__LazyJVMKt.lazy(new AObjectS24S0000000_15(2));

    public final void LIZJ() {
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LJII = 0L;
        this.LJIIIZ = 0L;
        this.LJIIJ = 0L;
        this.LJIIJJI = 0L;
        this.LJIIL = 0L;
        this.LJIILIIL = 0L;
        this.LJIILJJIL = SeiType.NormalSei;
        this.LJIILL = 0L;
        this.LJIJ = false;
        this.LJIJI = false;
        this.LJIJJ = PKLoadSource.RoomEnter;
        this.LJIJJLI = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJIILLIIL = 0L;
        this.LJIIZILJ = 0L;
        this.LJIL = false;
        this.LJJ = Boolean.FALSE;
    }

    public final void LJ() {
        long jLongValue;
        boolean z;
        C20875916fq c20875916fqJ2;
        String str;
        NextLiveData<Long> nextLiveDataLJJIJ;
        Long value;
        if (this.LJIIJ > 0 && this.LJIILIIL > 0 && this.LJIILL > 0) {
            if (((Boolean) this.LJJIFFI.getValue()).booleanValue() && this.LJIIL <= 0) {
                return;
            }
            long j = this.LJI;
            long j2 = j - this.LJFF;
            long j3 = this.LJII;
            long j4 = j3 - j;
            long j5 = this.LJIIIZ;
            long j6 = j5 - j3;
            long j7 = this.LJIIJ;
            long j8 = j7 - j5;
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(j7, this.LJIILIIL), this.LJIILL);
            long j9 = jCoerceAtLeast - this.LJIIIZ;
            long jCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(this.LJIIL, jCoerceAtLeast) - this.LJIIIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC20896516jA interfaceC20896516jA = this.LIZ;
            if (interfaceC20896516jA != null && (nextLiveDataLJJIJ = interfaceC20896516jA.LJJIJ()) != null && (value = nextLiveDataLJJIJ.getValue()) != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("load_duration", String.valueOf(jCurrentTimeMillis - jLongValue));
            linkedHashMap.put("link_interaction_gap_duration", String.valueOf(j2));
            linkedHashMap.put("link_widget_load_duration", String.valueOf(j4));
            linkedHashMap.put("pk_link_gap_duration", String.valueOf(j6));
            linkedHashMap.put("pk_widget_load_duration", String.valueOf(j8));
            linkedHashMap.put("battle_stats_api_duration", String.valueOf(this.LJIILLIIL));
            linkedHashMap.put("battle_stats_callback_duration", String.valueOf(this.LJIIZILJ));
            linkedHashMap.put("total_load_duration", String.valueOf(j9));
            linkedHashMap.put("total_load_duration_lynx", String.valueOf(jCoerceAtLeast2));
            linkedHashMap.put("has_first_sei", String.valueOf(this.LJIJ));
            if (this.LJIILJJIL == SeiType.FirstSei) {
                z = true;
            } else {
                z = false;
            }
            linkedHashMap.put("first_sei_valid", String.valueOf(z));
            linkedHashMap.put("first_sei_type", String.valueOf(this.LJIILJJIL.ordinal()));
            linkedHashMap.put("enter_source", this.LJIJJ.toString());
            linkedHashMap.put("battle_api_failed", String.valueOf(this.LJIJI));
            linkedHashMap.put("error_code", String.valueOf(this.LJIJJLI));
            linkedHashMap.put("hit_cache", String.valueOf(this.LJIL));
            linkedHashMap.put("hit_view_cache", String.valueOf(this.LJJ));
            linkedHashMap.put("cache_from_register", String.valueOf(this.LJJI));
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            if (interfaceC20901816k1 != null && (c20875916fqJ2 = interfaceC20901816k1.j2()) != null) {
                if (c20875916fqJ2.cl1().getValue().booleanValue()) {
                    str = "true";
                } else {
                    InterfaceC20887716hk value2 = c20875916fqJ2.bl1().getValue();
                    if (value2 != null && value2.ka()) {
                        str = "live";
                    } else {
                        str = "false";
                    }
                }
                linkedHashMap.put("app_background", str);
                linkedHashMap.put("inner_feed_length", String.valueOf(c20875916fqJ2.i));
            }
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
            if (interfaceC20901816k12 != null && interfaceC20901816k12.B0() != null) {
                MultiEnterRoomTracer.LIZJ(this.LIZLLL, this.LJFF, "duration_from_p0_to_rev", linkedHashMap);
            }
            InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
            if (interfaceC20901816k13 != null && interfaceC20901816k13.B0() != null) {
                MultiEnterRoomTracer.LIZJ(this.LIZJ, jCoerceAtLeast, "duration_from_start_room", linkedHashMap);
            }
            InterfaceC20901816k1 interfaceC20901816k14 = this.LIZIZ;
            if (interfaceC20901816k14 != null && interfaceC20901816k14.B0() != null) {
                MultiEnterRoomTracer.LIZJ(this.LIZLLL, jCoerceAtLeast, "duration_from_load_p0", linkedHashMap);
            }
            InterfaceC20901816k1 interfaceC20901816k15 = this.LIZIZ;
            if (interfaceC20901816k15 != null && interfaceC20901816k15.B0() != null) {
                MultiEnterRoomTracer.LIZJ(this.LJ, jCoerceAtLeast, "duration_from_load_p1", linkedHashMap);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pk_enter_room request=");
            sb.append(this.LJIILLIIL);
            sb.append("ms dataCache=");
            sb.append(this.LJIL);
            sb.append(" viewCache=");
            sb.append(this.LJJ);
            sb.append(" totalDuration=");
            sb.append(j9);
            sb.append("ms");
            C21223317um.LJ("PkEnterRoomTracer", StringBuilderCache.release(sb), null);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_load_duration", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                LIZJ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public final void LIZLLL(IRoom iRoom) {
        IRoomLinkExt iRoomLinkExt;
        if (iRoom != null && (iRoomLinkExt = (IRoomLinkExt) iRoom.castTo(IRoomLinkExt.class)) != null && iRoomLinkExt.getLinkMicInfo() != null) {
            this.LJII = System.currentTimeMillis();
        } else {
            LIZJ();
        }
    }

    public C20884716hG(InterfaceC20896516jA interfaceC20896516jA, C20900616jp c20900616jp) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = c20900616jp;
    }

    public final void LIZIZ(int i, long j) {
        if (i != PkDoubleAudienceDataContext.BattleStatsFromType.PKingInRoom.ordinal()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIILLIIL = j;
        this.LJIIZILJ = 0L;
        this.LJIILL = jCurrentTimeMillis;
        this.LJIJI = true;
        LJ();
    }

    public final void LIZ(int i, long j) {
        if (i == PkDoubleAudienceDataContext.BattleStatsFromType.PKingInRoom.ordinal() && this.LJIILL == 0) {
            this.LJIILL = System.currentTimeMillis();
            this.LJIIZILJ = j;
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            if (interfaceC20901816k1 != null) {
                interfaceC20901816k1.S2();
            }
            LJ();
        }
    }
}
