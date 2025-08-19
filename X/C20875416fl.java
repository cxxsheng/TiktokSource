package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.16fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20875416fl {
    public final InterfaceC20901816k1 LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public int LJFF = 2;
    public long LJI;

    public static String LIZ() {
        InterfaceC1646250spg interfaceC1646250spg;
        String strLIZIZ;
        C0IQG<?> c0iqgLIZIZ = C20878116gC.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        if (!(c0iqgLIZIZ instanceof InterfaceC1646250spg) || (interfaceC1646250spg = (InterfaceC1646250spg) c0iqgLIZIZ) == null || (strLIZIZ = interfaceC1646250spg.LIZIZ()) == null) {
            return "";
        }
        return strLIZIZ;
    }

    public C20875416fl(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LIZIZ(int i, Long l, String str) {
        Long lValueOf;
        String strValueOf;
        C20903816kL c20903816kLN;
        C20900016jj c20900016jjS0;
        String strLIZ;
        String strLJII;
        C20903816kL c20903816kLN2;
        InterfaceC20875316fk interfaceC20875316fkE0;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20875316fk interfaceC20875316fkE02;
        Map<String, String> mapGV;
        C20900016jj c20900016jjS02;
        C20880916ge c20880916geLLLLZLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLJ = null;
        if (l == null || (strValueOf = l.toString()) == null) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
            if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
                lValueOf = Long.valueOf(c20903816kLN.LIZJ());
            } else {
                lValueOf = null;
            }
            strValueOf = String.valueOf(lValueOf);
        }
        linkedHashMap.put("channel_id", strValueOf);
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
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("live_source", str);
        linkedHashMap.put("linkmic_scene", String.valueOf(i));
        InterfaceC20901816k1 interfaceC20901816k14 = this.LIZ;
        if (interfaceC20901816k14 != null && (c20880916geLLLLZLL = interfaceC20901816k14.LLLLZLL()) != null) {
            strLJ = c20880916geLLLLZLL.LJ();
        }
        linkedHashMap.put("user_id", String.valueOf(strLJ));
        InterfaceC20901816k1 interfaceC20901816k15 = this.LIZ;
        if (interfaceC20901816k15 == null || (c20900016jjS02 = interfaceC20901816k15.s0()) == null) {
            strLJII = "";
        } else {
            strLJII = c20900016jjS02.LJII();
        }
        linkedHashMap.put("layout_type", strLJII);
        InterfaceC20901816k1 interfaceC20901816k16 = this.LIZ;
        if (interfaceC20901816k16 != null && (interfaceC20875316fkE0 = interfaceC20901816k16.E0()) != null && interfaceC20875316fkE0.fW() == IProfitGameStatusMessage.GameStatus.BizStart.ordinal() && (interfaceC20901816k1 = this.LIZ) != null && (interfaceC20875316fkE02 = interfaceC20901816k1.E0()) != null && (mapGV = interfaceC20875316fkE02.GV()) != null) {
            for (Object obj : mapGV.keySet()) {
                String str2 = mapGV.get(obj);
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put(obj, str2);
            }
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        InterfaceC20901816k1 interfaceC20901816k17 = this.LIZ;
        if (interfaceC20901816k17 != null && (c20903816kLN2 = interfaceC20901816k17.N()) != null) {
            c20903816kLN2.LJIIL(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_live_play", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
