package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20955616sh {
    public static final /* synthetic */ int LJIILL = 0;
    public final InterfaceC20901816k1 LIZ;
    public int LIZLLL;
    public long LJ;
    public int LJFF;
    public float LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public int LJI = -1;

    public final String LIZ() {
        C20900116jk c20900116jkI;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        C20900116jk c20900116jkI2 = null;
        if (interfaceC20901816k1 != null) {
            c20900116jkI2 = interfaceC20901816k1.i();
        }
        if (c20900116jkI2 != null && c20900116jkI2.LIZLLL()) {
            return "pve_participate";
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null && (c20900116jkI = interfaceC20901816k12.i()) != null && c20900116jkI.LIZJ()) {
            return "pk_participate";
        }
        return "link_participate";
    }

    public final void LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20899316jc c20899316jcA0;
        if (this.LJ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
        if (jCurrentTimeMillis > 0 && (interfaceC20901816k1 = this.LIZ) != null && (c20899316jcA0 = interfaceC20901816k1.a0()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("current_scene", String.valueOf(0));
            linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
            c20899316jcA0.LJII("linking_invite_panel_load", linkedHashMap);
        }
        this.LJ = -1L;
    }

    public final void LJ() {
        C20899316jc c20899316jcA0;
        if (this.LIZJ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        this.LJFF = 0;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            c20899316jcA0 = interfaceC20901816k1.a0();
        } else {
            c20899316jcA0 = null;
        }
        if (c20899316jcA0 != null) {
            c20899316jcA0.LJII("linking_invite_panel_open", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("last_show_interval", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("last_show_type", String.valueOf(this.LJIILJJIL)), TuplesKt.to("current_scene", String.valueOf(0))));
        }
        this.LJIILJJIL = 1;
        if (this.LJIIIZ) {
            this.LJIIIZ = false;
            if (this.LJIIIIZZ) {
                this.LJIIL++;
            } else {
                this.LJIILIIL++;
            }
        }
        this.LIZJ = System.currentTimeMillis();
    }

    public C20955616sh(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LIZIZ(int i) {
        C20899316jc c20899316jcA0;
        if (this.LIZIZ <= 0) {
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            c20899316jcA0 = interfaceC20901816k1.a0();
        } else {
            c20899316jcA0 = null;
        }
        if (c20899316jcA0 != null) {
            c20899316jcA0.LJII("linking_invite_panel_first_trigger", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.LIZIZ)), TuplesKt.to("count", String.valueOf(this.LIZLLL)), TuplesKt.to("position", String.valueOf(i))));
        }
        this.LIZIZ = -1L;
        this.LIZLLL = 0;
    }

    public final void LJI(String inviteMode) {
        String strLIZ;
        C20900016jj c20900016jjS0;
        C20893516ig c20893516igU2;
        C20900016jj c20900016jjS02;
        Intrinsics.checkNotNullParameter(inviteMode, "inviteMode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        Long lValueOf = null;
        if (interfaceC20901816k1 == null || (c20900016jjS02 = interfaceC20901816k1.s0()) == null || (strLIZ = c20900016jjS02.LIZ()) == null) {
            strLIZ = "";
        }
        linkedHashMap.put("connection_anchor_cnt", strLIZ);
        linkedHashMap.put("source", LIZ());
        linkedHashMap.put("invite_mode", inviteMode);
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null && (c20893516igU2 = interfaceC20901816k12.u2()) != null) {
            lValueOf = Long.valueOf(c20893516igU2.LIZ());
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
        if (interfaceC20901816k13 != null && (c20900016jjS0 = interfaceC20901816k13.s0()) != null) {
            c20900016jjS0.LJIILLIIL(linkedHashMap);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJFF(int i, boolean z) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
                        if (anonymousClass1701.LJFF().getEnable() && anonymousClass1701.LJFF().getConsumeResult()) {
                            if (this.LJIIIZ) {
                                this.LJIIIZ = false;
                                if (this.LJIIIIZZ) {
                                    this.LJIIL++;
                                } else {
                                    this.LJIILIIL++;
                                }
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("prediction_count", String.valueOf(this.LJIIJJI + this.LJIIJ));
                            linkedHashMap.put("need_open_count", String.valueOf(this.LJIIJ));
                            linkedHashMap.put("need_open_true_count", String.valueOf(this.LJIIL));
                            linkedHashMap.put("not_open_count", String.valueOf(this.LJIIJJI));
                            linkedHashMap.put("not_open_true_count", String.valueOf(this.LJIILIIL));
                            C1148580fsz c1148580fsz = new C1148580fsz();
                            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                            C20936016pX c20936016pX = new C20936016pX();
                            c20936016pX.LIZIZ(LogCommon.ROOM);
                            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                            ScopeManager.LIZ.getClass();
                            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                            if (objLJFF != null) {
                                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_interact_cache_predict", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                        }
                        return;
                    }
                    return;
                }
                if (z) {
                    this.LJIIJ++;
                } else {
                    this.LJIIJJI++;
                }
                this.LJIIIZ = true;
                return;
            }
            this.LJIILJJIL = 2;
            this.LIZJ = System.currentTimeMillis();
            return;
        }
        this.LJIILJJIL = 0;
        this.LIZJ = System.currentTimeMillis();
    }

    public final void LIZLLL(int i, int i2, long j) {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20899316jc c20899316jcA0;
        if (j >= 0 && (interfaceC20901816k1 = this.LIZ) != null && (c20899316jcA0 = interfaceC20901816k1.a0()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("current_scene", String.valueOf(i));
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        int i3 = this.LJI;
                        if (i3 >= 0) {
                            linkedHashMap.put("count", String.valueOf(i3));
                            this.LJI = -1;
                        }
                        if ((this.LJFF & 2) == 2) {
                            linkedHashMap.put("status", ProfileManager.VERSION);
                            this.LJFF &= -3;
                        }
                    }
                } else {
                    linkedHashMap.put("ratio", String.valueOf(this.LJII));
                    if ((this.LJFF & 4) == 4) {
                        linkedHashMap.put("status", ProfileManager.VERSION);
                        this.LJFF &= -5;
                    }
                }
            } else if ((this.LJFF & 1) == 1) {
                linkedHashMap.put("status", ProfileManager.VERSION);
                this.LJFF &= -2;
            }
            linkedHashMap.put("position", String.valueOf(i2));
            linkedHashMap.put("duration", String.valueOf(j));
            c20899316jcA0.LJII("linking_invite_panel_piece_load", linkedHashMap);
        }
    }
}
