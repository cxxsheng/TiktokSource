package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20875216fj {
    public final InterfaceC20901816k1 LIZ;

    public C20875216fj(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LIZ(long j, String pkSource, String inviteMode) {
        Long lValueOf;
        C20900016jj c20900016jjS0;
        String strLIZ;
        String strLJII;
        C20903816kL c20903816kLN;
        InterfaceC20875316fk interfaceC20875316fkE0;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20875316fk interfaceC20875316fkE02;
        Map<String, String> mapGV;
        C20900016jj c20900016jjS02;
        C20880916ge c20880916geLLLLZLL;
        C20903816kL c20903816kLN2;
        Intrinsics.checkNotNullParameter(pkSource, "pkSource");
        Intrinsics.checkNotNullParameter(inviteMode, "inviteMode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        String strLJ = null;
        if (interfaceC20901816k12 != null && (c20903816kLN2 = interfaceC20901816k12.N()) != null) {
            lValueOf = Long.valueOf(c20903816kLN2.LIZJ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        linkedHashMap.put("live_source", pkSource);
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
        if (interfaceC20901816k13 != null) {
            c20900016jjS0 = interfaceC20901816k13.s0();
        } else {
            c20900016jjS0 = null;
        }
        if (c20900016jjS0 == null || (strLIZ = c20900016jjS0.LIZ()) == null) {
            strLIZ = "";
        }
        linkedHashMap.put("anchor_connect_status", strLIZ);
        InterfaceC20901816k1 interfaceC20901816k14 = this.LIZ;
        if (interfaceC20901816k14 != null && (c20880916geLLLLZLL = interfaceC20901816k14.LLLLZLL()) != null) {
            strLJ = c20880916geLLLLZLL.LJ();
        }
        linkedHashMap.put("user_id", String.valueOf(strLJ));
        linkedHashMap.put("invite_mode", inviteMode);
        InterfaceC20901816k1 interfaceC20901816k15 = this.LIZ;
        if (interfaceC20901816k15 == null || (c20900016jjS02 = interfaceC20901816k15.s0()) == null) {
            strLJII = "";
        } else {
            strLJII = c20900016jjS02.LJII();
        }
        linkedHashMap.put("layout_type", strLJII);
        linkedHashMap.put("pk_id", String.valueOf(j));
        InterfaceC20901816k1 interfaceC20901816k16 = this.LIZ;
        if (interfaceC20901816k16 != null && (interfaceC20875316fkE0 = interfaceC20901816k16.E0()) != null && interfaceC20875316fkE0.fW() == IProfitGameStatusMessage.GameStatus.BizStart.ordinal() && (interfaceC20901816k1 = this.LIZ) != null && (interfaceC20875316fkE02 = interfaceC20901816k1.E0()) != null && (mapGV = interfaceC20875316fkE02.GV()) != null) {
            for (Object obj : mapGV.keySet()) {
                String str = mapGV.get(obj);
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put(obj, str);
            }
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        InterfaceC20901816k1 interfaceC20901816k17 = this.LIZ;
        if (interfaceC20901816k17 != null && (c20903816kLN = interfaceC20901816k17.N()) != null) {
            c20903816kLN.LJIIL(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_live_play", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZIZ(int i, String inviteMode, long j, String liveSource, long j2) {
        InterfaceC20912116lg interfaceC20912116lgU1;
        Integer numValueOf;
        Integer numValueOf2;
        String strValueOf;
        C20875416fl c20875416flK0;
        C20900016jj c20900016jjS0;
        String strLIZIZ;
        String strLJ;
        C20903816kL c20903816kLN;
        InterfaceC20875316fk interfaceC20875316fkE0;
        Map<String, String> mapGV;
        InterfaceC20875316fk interfaceC20875316fkE02;
        String string;
        C20903316kG c20903316kGLLLIIII;
        C20880916ge c20880916geLLLLZLL;
        String str;
        C20903316kG c20903316kGLLLIIII2;
        Intrinsics.checkNotNullParameter(inviteMode, "inviteMode");
        Intrinsics.checkNotNullParameter(liveSource, "liveSource");
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        Long lValueOf = null;
        if (interfaceC20901816k1 != null) {
            interfaceC20912116lgU1 = interfaceC20901816k1.U1();
        } else {
            interfaceC20912116lgU1 = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("watch_pk_duration", String.valueOf(j / 1000));
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null && (c20903316kGLLLIIII2 = interfaceC20901816k12.LLLIIII()) != null) {
            numValueOf = Integer.valueOf(c20903316kGLLLIIII2.LIZ());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("pk_time", String.valueOf(numValueOf));
        if (interfaceC20912116lgU1 != null) {
            if (interfaceC20912116lgU1.oz0()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_oncemore", str);
        }
        linkedHashMap.put("channel_id", String.valueOf(j2));
        if (i == 1) {
            strValueOf = "2";
        } else {
            InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
            if (interfaceC20901816k13 != null && (c20875416flK0 = interfaceC20901816k13.k0()) != null) {
                numValueOf2 = Integer.valueOf(c20875416flK0.LJFF);
            } else {
                numValueOf2 = null;
            }
            strValueOf = String.valueOf(numValueOf2);
        }
        linkedHashMap.put("anchor_connect_status", strValueOf);
        linkedHashMap.put("invite_mode", inviteMode);
        InterfaceC20901816k1 interfaceC20901816k14 = this.LIZ;
        if (interfaceC20901816k14 != null) {
            c20900016jjS0 = interfaceC20901816k14.s0();
        } else {
            c20900016jjS0 = null;
        }
        String str2 = "";
        if (c20900016jjS0 == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = c20900016jjS0.LIZIZ();
        }
        linkedHashMap.put("connection_sub_type", strLIZIZ);
        linkedHashMap.put("live_source", liveSource);
        InterfaceC20901816k1 interfaceC20901816k15 = this.LIZ;
        if (interfaceC20901816k15 != null && (c20880916geLLLLZLL = interfaceC20901816k15.LLLLZLL()) != null) {
            strLJ = c20880916geLLLLZLL.LJ();
        } else {
            strLJ = null;
        }
        linkedHashMap.put("user_id", String.valueOf(strLJ));
        InterfaceC20901816k1 interfaceC20901816k16 = this.LIZ;
        if (interfaceC20901816k16 != null && (c20903316kGLLLIIII = interfaceC20901816k16.LLLIIII()) != null) {
            lValueOf = Long.valueOf(c20903316kGLLLIIII.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf));
        InterfaceC20901816k1 interfaceC20901816k17 = this.LIZ;
        if (interfaceC20901816k17 != null && (interfaceC20875316fkE0 = interfaceC20901816k17.E0()) != null && (mapGV = interfaceC20875316fkE0.GV()) != null && (true ^ mapGV.isEmpty())) {
            for (Object obj : mapGV.keySet()) {
                linkedHashMap.put(obj, String.valueOf(mapGV.get(obj)));
            }
            InterfaceC20901816k1 interfaceC20901816k18 = this.LIZ;
            if (interfaceC20901816k18 != null && (interfaceC20875316fkE02 = interfaceC20901816k18.E0()) != null && (string = Long.valueOf(interfaceC20875316fkE02.getWatchDuration()).toString()) != null) {
                str2 = string;
            }
            linkedHashMap.put("link_game_name_duration", str2);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        InterfaceC20901816k1 interfaceC20901816k19 = this.LIZ;
        if (interfaceC20901816k19 != null && (c20903816kLN = interfaceC20901816k19.N()) != null) {
            c20903816kLN.LJIIL(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_watch_duration", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
