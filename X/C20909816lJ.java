package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.16lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20909816lJ {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public final C20909516lG LIZJ;
    public boolean LIZLLL;

    public final Map<String, String> LIZ() {
        Map<String, Long> mapEmptyMap;
        C20880916ge c20880916geLLLLZLL;
        C20910916lU c20910916lUT2;
        C20909616lH c20909616lH;
        Map<String, String> mapLIZ = this.LIZJ.LIZ();
        mapLIZ.put("battle_mode", "team_pk");
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        String strLJ = null;
        if (interfaceC20901816k1 == null || (c20910916lUT2 = interfaceC20901816k1.t2()) == null || (c20909616lH = c20910916lUT2.e) == null || (mapEmptyMap = c20909616lH.LJIIJ) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (c20880916geLLLLZLL = interfaceC20901816k12.LLLLZLL()) != null) {
            strLJ = c20880916geLLLLZLL.LJ();
        }
        Pair pairLIZ = C01VQ.LIZ(strLJ, mapEmptyMap);
        List list = (List) pairLIZ.getFirst();
        List list2 = (List) pairLIZ.getSecond();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(list.size());
        sb.append('V');
        sb.append(list2.size());
        mapLIZ.put("team_type", StringBuilderCache.release(sb));
        return mapLIZ;
    }

    public final void LIZIZ(boolean z) {
        Map<String, Long> mapEmptyMap;
        C20880916ge c20880916geLLLLZLL;
        C20910916lU c20910916lUT2;
        C20909616lH c20909616lH;
        if (z && !this.LIZLLL) {
            this.LIZLLL = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(LIZ());
            linkedHashMap.putAll(this.LIZJ.LIZIZ());
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            String strLJ = null;
            if (interfaceC20901816k1 == null || (c20910916lUT2 = interfaceC20901816k1.t2()) == null || (c20909616lH = c20910916lUT2.e) == null || (mapEmptyMap = c20909616lH.LJIIJ) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
            if (interfaceC20901816k12 != null && (c20880916geLLLLZLL = interfaceC20901816k12.LLLLZLL()) != null) {
                strLJ = c20880916geLLLLZLL.LJ();
            }
            Pair pairLIZ = C01VQ.LIZ(strLJ, mapEmptyMap);
            List list = (List) pairLIZ.getFirst();
            List list2 = (List) pairLIZ.getSecond();
            linkedHashMap.put("team_pk_a_anchor_cnt", String.valueOf(list.size()));
            linkedHashMap.put("team_pk_b_anchor_cnt", String.valueOf(list2.size()));
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_end", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public C20909816lJ(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = interfaceC20901816k1;
        this.LIZJ = new C20909516lG(interfaceC20901816k1, interfaceC1487320ohL);
    }
}
