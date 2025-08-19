package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.SequenceStatisticsCenter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TO, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TO {
    public static final int LIZJ(String str) {
        int i = 0;
        if (str != null) {
            try {
                i = Integer.parseInt(str);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.seq.ut.ExtKt", "saftint3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public static final int LIZ(int i, Map<Integer, Integer> map) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.isEmpty()) {
            return i;
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(map.keySet());
        if (i <= ((Number) listSorted.get(0)).intValue()) {
            Integer num = map.get(listSorted.get(0));
            if (num != null) {
                return num.intValue();
            }
            return i;
        }
        if (i >= ((Number) listSorted.get(listSorted.size() - 1)).intValue()) {
            Integer num2 = map.get(listSorted.get(listSorted.size() - 1));
            if (num2 != null) {
                return num2.intValue();
            }
            return i;
        }
        int i2 = 0;
        for (Object obj : listSorted) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int iIntValue3 = ((Number) obj).intValue();
            if (i2 < listSorted.size() - 1) {
                Integer num3 = map.get(Integer.valueOf(iIntValue3));
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = 0;
                }
                int iIntValue4 = ((Number) listSorted.get(i3)).intValue();
                Integer num4 = map.get(Integer.valueOf(iIntValue4));
                if (num4 != null) {
                    iIntValue2 = num4.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (iIntValue3 <= i && i < iIntValue4) {
                    return iIntValue + (((i - iIntValue3) * (iIntValue2 - iIntValue)) / (iIntValue4 - iIntValue3));
                }
            }
            i2 = i3;
        }
        return i;
    }

    public static final C03TP LIZIZ(C03TP oldSequence, C03TP newSequence) {
        Object objLIZ;
        Object objLIZ2;
        Intrinsics.checkNotNullParameter(C03TP.LJII, "<this>");
        Intrinsics.checkNotNullParameter(oldSequence, "oldSequence");
        Intrinsics.checkNotNullParameter(newSequence, "newSequence");
        String strLJ = oldSequence.LJ();
        long jLJII = oldSequence.LJII();
        long jLJI = oldSequence.LJI() + newSequence.LJI();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapLIZIZ = oldSequence.LIZIZ();
        Map<String, Object> mapLIZIZ2 = newSequence.LIZIZ();
        for (Object obj : SetsKt___SetsKt.plus((Set) mapLIZIZ.keySet(), (Iterable) mapLIZIZ2.keySet())) {
            C036U c036u = SequenceStatisticsCenter.f.get(obj);
            if (c036u != null && (objLIZ2 = c036u.LIZ(mapLIZIZ.get(obj), mapLIZIZ2.get(obj))) != null) {
                linkedHashMap.put(obj, objLIZ2);
            }
        }
        int iLJIIIIZZ = oldSequence.LJIIIIZZ() | newSequence.LJIIIIZZ();
        String strLIZLLL = newSequence.LIZLLL();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> mapLIZJ = oldSequence.LIZJ();
        Map<String, Object> mapLIZJ2 = newSequence.LIZJ();
        for (Object obj2 : SetsKt___SetsKt.plus((Set) mapLIZJ.keySet(), (Iterable) mapLIZJ2.keySet())) {
            C036U c036u2 = SequenceStatisticsCenter.f.get(obj2);
            if (c036u2 != null && (objLIZ = c036u2.LIZ(mapLIZJ.get(obj2), mapLIZJ2.get(obj2))) != null) {
                linkedHashMap2.put(obj2, objLIZ);
            }
        }
        return new C03TP(strLJ, jLJII, jLJI, linkedHashMap, iLJIIIIZZ, strLIZLLL, linkedHashMap2);
    }
}
