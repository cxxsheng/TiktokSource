package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635830sYs implements C07VH {
    public final Map<Integer, Map<Long, C0CVQ>> a = new LinkedHashMap();
    public final Map<Integer, Map<Long, C1635850sYu>> b = new LinkedHashMap();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        if (!C1646450sq0.LJIIL().LIZ()) {
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) this.a).entrySet()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                Integer num = ((C0CVQ) entry2.getValue()).LIZ;
                if (num != null) {
                    linkedHashMap.put(String.valueOf(((Number) entry2.getKey()).longValue()), String.valueOf(num.intValue()));
                }
                Integer num2 = ((C0CVQ) entry2.getValue()).LIZIZ;
                if (num2 != null) {
                    linkedHashMap2.put(String.valueOf(((Number) entry2.getKey()).longValue()), String.valueOf(num2.intValue()));
                }
            }
            int iIntValue = ((Number) entry.getKey()).intValue();
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            String json2 = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap2);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            Pair[] pairArr = {TuplesKt.to("gift_tab", String.valueOf(iIntValue)), TuplesKt.to("gift_show_info", json), TuplesKt.to("gift_show_info_head", json2)};
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            MapsKt__MapsKt.putAll(linkedHashMap3, pairArr);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap3);
            C20936016pX c20936016pX = new C20936016pX();
            C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            new C20924216nd(c1611370rvQYP0);
            ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_show_aggregation", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        for (Map.Entry entry3 : ((LinkedHashMap) this.b).entrySet()) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            LinkedHashMap linkedHashMap8 = new LinkedHashMap();
            LinkedHashMap linkedHashMap9 = new LinkedHashMap();
            for (Map.Entry entry4 : ((Map) entry3.getValue()).entrySet()) {
                C1635840sYt c1635840sYt = ((C1635850sYu) entry4.getValue()).LIZIZ;
                if (c1635840sYt != null) {
                    linkedHashMap4.put(String.valueOf(((Number) entry4.getKey()).longValue()), String.valueOf(c1635840sYt.LIZ));
                    linkedHashMap6.put(String.valueOf(((Number) entry4.getKey()).longValue()), String.valueOf(c1635840sYt.LIZIZ));
                    linkedHashMap8.put(String.valueOf(((Number) entry4.getKey()).longValue()), String.valueOf(c1635840sYt.LIZJ));
                }
                C1635840sYt c1635840sYt2 = ((C1635850sYu) entry4.getValue()).LIZ;
                if (c1635840sYt2 != null) {
                    linkedHashMap5.put(String.valueOf(((Number) entry4.getKey()).longValue()), String.valueOf(c1635840sYt2.LIZ));
                    linkedHashMap7.put(String.valueOf(((Number) entry4.getKey()).longValue()), String.valueOf(c1635840sYt2.LIZIZ));
                    linkedHashMap9.put(String.valueOf(((Number) entry4.getKey()).longValue()), String.valueOf(c1635840sYt2.LIZJ));
                }
            }
            int iIntValue2 = ((Number) entry3.getKey()).intValue();
            String json3 = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap4);
            Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
            String json4 = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap5);
            Intrinsics.checkNotNullExpressionValue(json4, "toJson(...)");
            String json5 = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap6);
            Intrinsics.checkNotNullExpressionValue(json5, "toJson(...)");
            String json6 = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap7);
            Intrinsics.checkNotNullExpressionValue(json6, "toJson(...)");
            String json7 = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap8);
            Intrinsics.checkNotNullExpressionValue(json7, "toJson(...)");
            String json8 = GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap9);
            Intrinsics.checkNotNullExpressionValue(json8, "toJson(...)");
            Pair[] pairArr2 = {TuplesKt.to("gift_tab", String.valueOf(iIntValue2)), TuplesKt.to("gift_send_pv_info", json3), TuplesKt.to("gift_send_pv_info_head", json4), TuplesKt.to("gift_send_count_info", json5), TuplesKt.to("gift_send_count_info_head", json6), TuplesKt.to("gift_send_diamond_info", json7), TuplesKt.to("gift_send_diamond_info_head", json8)};
            LinkedHashMap linkedHashMap10 = new LinkedHashMap();
            MapsKt__MapsKt.putAll(linkedHashMap10, pairArr2);
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(linkedHashMap10);
            C20936016pX c20936016pX2 = new C20936016pX();
            C1611370rvQ c1611370rvQYP02 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            new C20924216nd(c1611370rvQYP02);
            ((ArrayList) c20936016pX2.LIZ).add(c1611370rvQYP02.LIZ);
            c20936016pX2.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
            RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_gift_send_aggregation", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }
}
