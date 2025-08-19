package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16n5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20920816n5 {
    public final InterfaceC20901816k1 LIZ;

    public final C20903816kL LJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.N();
        }
        return null;
    }

    public final void LJFF() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pop_choice", "cancel");
        linkedHashMap.put("battle_mode", "individual_pk");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ = LJ();
        if (c20903816kLLJ != null) {
            c20903816kLLJ.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_invite_page_cancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public C20920816n5(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LIZ(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action", action);
        linkedHashMap.put("pk_anchor_cnt", String.valueOf(2));
        linkedHashMap.put("connection_anchor_cnt", String.valueOf(2));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ = LJ();
        if (c20903816kLLJ != null) {
            c20903816kLLJ.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_oncemore_invited_page_choice", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZLLL(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_success", String.valueOf(i));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ = LJ();
        if (c20903816kLLJ != null) {
            c20903816kLLJ.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_game_panel_npk_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJI(String choice) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("battle_mode", "individual_pk");
        linkedHashMap.put("pop_choice", choice);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ = LJ();
        if (c20903816kLLJ != null) {
            c20903816kLLJ.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_invite_page_choice", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJII(int i, Integer num, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_success", String.valueOf(i));
        if (str != null) {
            linkedHashMap.put("npk_invite_page_source", str);
        }
        linkedHashMap.put("battle_mode", str2);
        if (num != null) {
            linkedHashMap.put("pk_anchor_cnt", String.valueOf(num.intValue()));
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ = LJ();
        if (c20903816kLLJ != null) {
            c20903816kLLJ.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_invite_page_npk_start", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJIIIIZZ(boolean z, int i, int i2, PlayMode playMode) {
        Long lValueOf;
        String str;
        String str2;
        String str3;
        C20926216nx c20926216nxLLLIILIL;
        C20903316kG c20903316kGLLLIIII;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20903816kL c20903816kLLJ = LJ();
        Long lValueOf2 = null;
        if (c20903816kLLJ != null) {
            lValueOf = Long.valueOf(c20903816kLLJ.LIZJ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20903316kGLLLIIII = interfaceC20901816k1.LLLIIII()) != null) {
            lValueOf2 = Long.valueOf(c20903316kGLLLIIII.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_success", str);
        linkedHashMap.put("connection_anchor_cnt", String.valueOf(i));
        if (z) {
            linkedHashMap.put("pk_anchor_cnt", String.valueOf(i2));
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 == null || (c20926216nxLLLIILIL = interfaceC20901816k12.LLLIILIL()) == null || (str2 = c20926216nxLLLIILIL.LIZIZ) == null) {
            str2 = "";
        }
        linkedHashMap.put("source", str2);
        linkedHashMap.put("is_oncemore", "0");
        if (playMode == PlayMode.PERSONAL_PK) {
            str3 = "individual_pk";
        } else {
            str3 = "team_pk";
        }
        linkedHashMap.put("battle_mode", str3);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ2 = LJ();
        if (c20903816kLLJ2 != null) {
            c20903816kLLJ2.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_gameplay_banner_npk_start", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZJ(int i, int i2, Integer num, Integer num2, String battleMode) {
        Intrinsics.checkNotNullParameter(battleMode, "battleMode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pk_anchor_cnt", String.valueOf(i2));
        linkedHashMap.put("connection_anchor_cnt", String.valueOf(i));
        linkedHashMap.put("battle_mode", battleMode);
        if (num != null) {
            linkedHashMap.put("team_pk_a_anchor_cnt", String.valueOf(num.intValue()));
        }
        if (num2 != null) {
            linkedHashMap.put("team_pk_b_anchor_cnt", String.valueOf(num2.intValue()));
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ = LJ();
        if (c20903816kLLJ != null) {
            c20903816kLLJ.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_oncemore_invited_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZIZ(String action, int i, Integer num, Integer num2, String battleMode, int i2) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(battleMode, "battleMode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action", action);
        linkedHashMap.put("pk_anchor_cnt", String.valueOf(i2));
        linkedHashMap.put("connection_anchor_cnt", String.valueOf(i));
        linkedHashMap.put("battle_mode", battleMode);
        if (num != null) {
            linkedHashMap.put("team_pk_a_anchor_cnt", String.valueOf(num.intValue()));
        }
        if (num2 != null) {
            linkedHashMap.put("team_pk_b_anchor_cnt", String.valueOf(num2.intValue()));
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ = LJ();
        if (c20903816kLLJ != null) {
            c20903816kLLJ.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_oncemore_invited_page_choice", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
