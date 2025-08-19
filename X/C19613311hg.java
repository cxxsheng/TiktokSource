package X;

import com.bytedance.android.gamecp.common.track.GPCommonFilterName;
import com.bytedance.android.gamecp.common.track.filter.GameInfoFilter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19613311hg {
    public static HashMap LIZIZ(HashMap paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        HashMap map = new HashMap();
        for (Map.Entry entry : paramsMap.entrySet()) {
            GPCommonFilterName gPCommonFilterName = (GPCommonFilterName) entry.getKey();
            Map paramMap = (Map) entry.getValue();
            Intrinsics.checkNotNullParameter(paramMap, "paramMap");
            if (gPCommonFilterName != null) {
                GPCommonFilterName.Companion.getClass();
                C19605011gL c19605011gLLIZ = LIZ(gPCommonFilterName, paramMap);
                if (c19605011gLLIZ != null) {
                    map.put(gPCommonFilterName, c19605011gLLIZ);
                }
            }
        }
        return map;
    }

    public static HashMap LIZJ(Map paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        HashMap map = new HashMap();
        for (Map.Entry entry : ((HashMap) paramsMap).entrySet()) {
            Object paramFilterName = entry.getKey();
            Map paramMap = (Map) entry.getValue();
            Intrinsics.checkNotNullParameter(paramFilterName, "paramFilterName");
            Intrinsics.checkNotNullParameter(paramMap, "paramMap");
            GPCommonFilterName[] gPCommonFilterNameArrValues = GPCommonFilterName.values();
            int length = gPCommonFilterNameArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    GPCommonFilterName gPCommonFilterName = gPCommonFilterNameArrValues[i];
                    if (Intrinsics.areEqual(gPCommonFilterName.getValue(), paramFilterName)) {
                        GPCommonFilterName.Companion.getClass();
                        C19605011gL c19605011gLLIZ = LIZ(gPCommonFilterName, paramMap);
                        if (c19605011gLLIZ != null) {
                            map.put(gPCommonFilterName, c19605011gLLIZ);
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
        return map;
    }

    public static C19605011gL LIZ(GPCommonFilterName paramFilterName, Map paramMap) {
        C19605011gL gameInfoFilter;
        Intrinsics.checkNotNullParameter(paramFilterName, "paramFilterName");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        int i = C19613411hh.LIZ[paramFilterName.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        gameInfoFilter = new C19605011gL<C19697011vB>() { // from class: X.11gr
                        };
                    } else {
                        gameInfoFilter = new C19608111gq();
                    }
                } else {
                    gameInfoFilter = new C19604811gJ();
                }
            } else {
                gameInfoFilter = new C19604711gI();
            }
        } else {
            gameInfoFilter = new GameInfoFilter();
        }
        gameInfoFilter.LIZ.putAll(new HashMap(paramMap));
        return gameInfoFilter;
    }
}
