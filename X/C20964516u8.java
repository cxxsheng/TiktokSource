package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20964516u8 {
    public final InterfaceC20901816k1 LIZ;

    public final C20881916go LIZLLL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.K1();
        }
        return null;
    }

    public final String LJIIJJI() {
        if (C20866916eO.LIZ(LIZLLL()).LIZJ) {
            return "2";
        }
        return ProfileManager.VERSION;
    }

    public final String LIZJ() {
        InterfaceC20964616u9 interfaceC20964616u9O1;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20964616u9O1 = interfaceC20901816k1.O1()) != null) {
            long jQd = interfaceC20964616u9O1.Qd();
            if (jQd > 0) {
                return String.valueOf(C20867316eS.LIZ(jQd) / 1000);
            }
            return "0";
        }
        return "0";
    }

    public final String LJ() {
        InterfaceC20964616u9 interfaceC20964616u9O1;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20964616u9O1 = interfaceC20901816k1.O1()) != null) {
            long jE4 = interfaceC20964616u9O1.E4();
            if (jE4 > 0) {
                return String.valueOf(C20867316eS.LIZ(jE4) / 1000);
            }
            return "0";
        }
        return "0";
    }

    public static void LJIIJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_npk_matching_speedup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public C20964516u8(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final String LJIIIIZZ(boolean z) {
        InterfaceC20964616u9 interfaceC20964616u9O1;
        if (!z) {
            return "0";
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            interfaceC20964616u9O1 = interfaceC20901816k1.O1();
        } else {
            interfaceC20964616u9O1 = null;
        }
        if (C20964716uA.LIZ(interfaceC20964616u9O1)) {
            return "2";
        }
        return ProfileManager.VERSION;
    }

    public final void LJIIIZ(int i) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C20964416u7.LJI(i)) {
            str = "team_double";
        } else {
            str = "link_double";
        }
        linkedHashMap.put("match_type", str);
        linkedHashMap.put("match_time", LIZJ());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_npk_matching_speedup", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZ(int i) {
        String str;
        InterfaceC1702406ep<InterfaceC20964616u9> interfaceC1702406epGl1;
        InterfaceC20964616u9 value;
        Map<String, String> logMap;
        C20900016jj c20900016jjS0;
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("is_reinvite", "0");
        c1148680ft9.LIZ("match_time", LIZJ());
        c1148680ft9.LIZ("speedup_status", LJIIJJI());
        c1148680ft9.LIZ("match_type", C20964416u7.LJIIIIZZ(i));
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        C20926216nx c20926216nxLLLIILIL = null;
        if (interfaceC20901816k1 != null) {
            c20926216nxLLLIILIL = interfaceC20901816k1.LLLIILIL();
        }
        String strLJIIZILJ = "";
        if (c20926216nxLLLIILIL == null || (str = c20926216nxLLLIILIL.LIZIZ) == null) {
            str = "";
        }
        c1148680ft9.LIZ("source", str);
        c1148680ft9.LIZ("anchor_connect_status", "2");
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null && (c20900016jjS0 = interfaceC20901816k12.s0()) != null) {
            strLJIIZILJ = c20900016jjS0.LJIIZILJ();
        }
        c1148680ft9.LIZ("room_status", strLJIIZILJ);
        C20881916go c20881916goLIZLLL = LIZLLL();
        if (c20881916goLIZLLL != null && (interfaceC1702406epGl1 = c20881916goLIZLLL.gl1()) != null && (value = interfaceC1702406epGl1.getValue()) != null && (logMap = value.getLogMap()) != null) {
            c1148680ft9.LIZIZ(logMap);
        }
        C20948816rb.LJFF(c1148680ft9, LIZLLL());
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        new C20935816pV(c210257179oQR).LIZIZ(300);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_match_cancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZIZ(int i) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("speedup_status", LJIIJJI());
        AbstractC20964916uC abstractC20964916uCLIZ = C20866916eO.LIZ(LIZLLL());
        if (abstractC20964916uCLIZ.LIZ && !abstractC20964916uCLIZ.LIZLLL) {
            str = "inviter";
        } else if (abstractC20964916uCLIZ instanceof C20965216uF) {
            str = "follow";
        } else {
            str = "";
        }
        linkedHashMap.put("anchor_type", str);
        if (C20964416u7.LJI(i)) {
            str2 = "team_double";
        } else if (C20964416u7.LIZJ(i)) {
            str2 = "triple";
        } else {
            str2 = "link_double";
        }
        linkedHashMap.put("match_type", str2);
        linkedHashMap.put("match_time", LIZJ());
        linkedHashMap.put("speedup_time", LJ());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_npk_matching_cancel", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJI(int i, boolean z) {
        C20921316nA c20921316nAC2;
        String strLIZLLL;
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            c20921316nAC2 = interfaceC20901816k1.c2();
        } else {
            c20921316nAC2 = null;
        }
        String str3 = "";
        if (c20921316nAC2 == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = c20921316nAC2.LIZLLL();
        }
        linkedHashMap.put("follow_anchor_id", strLIZLLL);
        AbstractC20964916uC abstractC20964916uCLIZ = C20866916eO.LIZ(LIZLLL());
        if (abstractC20964916uCLIZ.LIZ && !abstractC20964916uCLIZ.LIZLLL) {
            str3 = "inviter";
        } else if (abstractC20964916uCLIZ instanceof C20965216uF) {
            str3 = "follow";
        }
        linkedHashMap.put("anchor_type", str3);
        if (C20964416u7.LJI(i)) {
            str = "team_double";
        } else if (C20964416u7.LIZJ(i)) {
            str = "triple";
        } else {
            str = "link_double";
        }
        linkedHashMap.put("match_type", str);
        linkedHashMap.put("match_time", LIZJ());
        linkedHashMap.put("speedup_time", LJ());
        if (z) {
            str2 = "2";
        } else {
            str2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("speedup_status", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_npk_matching_failure", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJII(int i, AutoMatchSource source) {
        String strLJIIZILJ;
        String str;
        InterfaceC1702406ep<InterfaceC20964616u9> interfaceC1702406epGl1;
        InterfaceC20964616u9 value;
        Map<String, String> logMap;
        C20900016jj c20900016jjS0;
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("match_type", C20964416u7.LJIIIIZZ(i));
        linkedHashMap.put("match_time", LIZJ());
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20900016jjS0 = interfaceC20901816k1.s0()) != null) {
            strLJIIZILJ = c20900016jjS0.LJIIZILJ();
        } else {
            strLJIIZILJ = "";
        }
        linkedHashMap.put("room_status", strLJIIZILJ);
        linkedHashMap.put("speedup_status", LJIIJJI());
        if (C20964416u7.LIZJ(i)) {
            str = "0";
        } else {
            str = "2";
        }
        linkedHashMap.put("anchor_connect_status", str);
        if (i == 11) {
            linkedHashMap.put("room_status", "nlink_waiting");
            linkedHashMap.put("match_type", "nlink_waiting");
        }
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, C20965416uH.LIZ(source));
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        C20881916go c20881916goLIZLLL = LIZLLL();
        if (c20881916goLIZLLL != null && (interfaceC1702406epGl1 = c20881916goLIZLLL.gl1()) != null && (value = interfaceC1702406epGl1.getValue()) != null && (logMap = value.getLogMap()) != null) {
            c1148680ft9.LIZIZ(logMap);
        }
        C20948816rb.LJFF(c1148680ft9, LIZLLL());
        c1148680ft9.LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_match_fail_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJFF(C20964516u8 c20964516u8, int i, String anchorType, boolean z, boolean z2, boolean z3, IBattleAttachedInfo iBattleAttachedInfo, int i2) {
        C20902216k5 c20902216k5A2;
        boolean z4;
        String str;
        C20902216k5 c20902216k5A22;
        Object obj;
        String str2;
        String str3;
        InterfaceC20919816mv interfaceC20919816mvLLLLZIL;
        String requestId;
        C20900016jj c20900016jjS0;
        IBattleAttachedInfo iBattleAttachedInfo2 = iBattleAttachedInfo;
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            z3 = false;
        }
        String strLIZJ = null;
        if ((i2 & 32) != 0) {
            iBattleAttachedInfo2 = null;
        }
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = c20964516u8.LIZ;
        if (interfaceC20901816k1 != null) {
            c20902216k5A2 = interfaceC20901816k1.A2();
        } else {
            c20902216k5A2 = null;
        }
        if (c20902216k5A2 != null && c20902216k5A2.LJFF()) {
            z4 = true;
        } else {
            z4 = false;
        }
        String str4 = "connection";
        if (z4) {
            str = "pk";
        } else {
            InterfaceC20901816k1 interfaceC20901816k12 = c20964516u8.LIZ;
            if (interfaceC20901816k12 != null && (c20902216k5A22 = interfaceC20901816k12.A2()) != null && c20902216k5A22.LJ()) {
                str = "connection";
            } else {
                str = "live";
            }
        }
        linkedHashMap.put("from_room_status", str);
        String str5 = "0";
        if (!z3) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("if_strategy_invite", obj);
        linkedHashMap.put("anchor_type", anchorType);
        if (C20964416u7.LJI(i)) {
            str2 = "team_double";
        } else if (C20964416u7.LIZJ(i)) {
            str2 = "triple";
        } else if (i == 9) {
            str2 = "single_link";
        } else if (i != 10 && i != 11) {
            str2 = "link_double";
        } else {
            str2 = "triple_link";
        }
        linkedHashMap.put("match_type", str2);
        switch (i) {
            case 9:
            case 10:
                linkedHashMap.put("success_type", "1v1");
                break;
            case 11:
                linkedHashMap.put("success_type", "2v2");
                break;
        }
        linkedHashMap.put("match_time", c20964516u8.LIZJ());
        if (z) {
            str3 = "2";
        } else {
            str3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("speedup_status", str3);
        linkedHashMap.put("speedup_time", c20964516u8.LJ());
        if (z2) {
            str5 = ProfileManager.VERSION;
        }
        linkedHashMap.put("trigger_source", str5);
        InterfaceC20901816k1 interfaceC20901816k13 = c20964516u8.LIZ;
        if (interfaceC20901816k13 != null && (c20900016jjS0 = interfaceC20901816k13.s0()) != null) {
            strLIZJ = c20900016jjS0.LIZJ();
        }
        String str6 = "";
        if (i != 4 && i != 9 && i != 10) {
            if (strLIZJ == null) {
                strLIZJ = "";
            } else if (StringsKt__StringsKt.isBlank(strLIZJ)) {
                strLIZJ = "random_pk";
            }
        } else {
            strLIZJ = "random_link";
        }
        linkedHashMap.put("connection_type", strLIZJ);
        if (i == 1 || i == 3) {
            str6 = "random_pk";
        } else if (i != 4) {
            if (i != 6) {
                if (i == 7) {
                    str6 = "random_individual";
                }
            } else {
                str6 = "random_npk";
            }
        } else {
            str6 = "random_nlink";
        }
        linkedHashMap.put("connection_sub_type", str6);
        if (i != 4) {
            if (i != 6) {
                str4 = "routine_pk";
            } else {
                str4 = "team_pk";
            }
        }
        linkedHashMap.put("invite_mode", str4);
        linkedHashMap.put("invitee_list", "random");
        InterfaceC20901816k1 interfaceC20901816k14 = c20964516u8.LIZ;
        if (interfaceC20901816k14 != null && (interfaceC20919816mvLLLLZIL = interfaceC20901816k14.LLLLZIL()) != null && (requestId = interfaceC20919816mvLLLLZIL.getRequestId()) != null) {
            linkedHashMap.put("request_id", requestId);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(linkedHashMap);
        C20948816rb.LJI(c1148680ft9, iBattleAttachedInfo2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_match_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
