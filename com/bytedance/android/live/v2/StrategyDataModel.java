package com.bytedance.android.live.v2;

import X.C948920agx;
import X.C950140aiv;
import X.C950180aiz;
import X.C950360ajH;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StrategyDataModel {
    public Map<String, ArrayList<C950180aiz>> LIZ = new LinkedHashMap();
    public ArrayList<C950180aiz> LIZIZ;

    public static C950180aiz LIZ(Map map) {
        Object objLIZ = C950140aiv.LIZ(map, "fa_list");
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableMap<kotlin.String, kotlin.Any>>");
        ArrayList arrayListLJII = C948920agx.LJII((ArrayList) objLIZ, AFLambdaS380S0000000_22.get$arr$(65));
        Object objLIZ2 = C950140aiv.LIZ(map, "ch_list");
        Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableMap<kotlin.String, kotlin.Any>>");
        return new C950180aiz(map, arrayListLJII, C948920agx.LJII((ArrayList) objLIZ2, AFLambdaS380S0000000_22.get$arr$(64)));
    }

    public StrategyDataModel(String str, Map map, ArrayList arrayList) {
        ArrayList<C950180aiz> arrayListLJIIJJI = C948920agx.LJIIJJI(new C950180aiz[0]);
        Intrinsics.checkNotNullParameter(arrayListLJIIJJI, "<set-?>");
        this.LIZIZ = arrayListLJIIJJI;
        if (map != null) {
            ArrayList arrayList2 = new ArrayList(map.keySet());
            for (int i = 0; i < arrayList2.size(); i++) {
                Object obj = arrayList2.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                String str2 = (String) obj;
                Object objLIZ = C950140aiv.LIZ(map, str2);
                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableMap<kotlin.String, kotlin.Any>>");
                ArrayList arrayList3 = (ArrayList) objLIZ;
                Map<String, ArrayList<C950180aiz>> map2 = this.LIZ;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ab_info");
                    map2 = null;
                }
                C950360ajH.LJ(map2, str2, C948920agx.LJII(arrayList3, new ALambdaS906S0100000_22(this, 136)));
            }
        }
        if (arrayList != null) {
            ArrayList<C950180aiz> arrayListLJII = C948920agx.LJII(arrayList, new ALambdaS906S0100000_22(this, 137));
            Intrinsics.checkNotNullParameter(arrayListLJII, "<set-?>");
            this.LIZIZ = arrayListLJII;
        }
    }
}
