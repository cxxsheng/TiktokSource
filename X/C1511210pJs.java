package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0pJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511210pJs {
    public static void LIZ(String uniqueKey, Map data) {
        List listListOf;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<Map<String, String>> mutableLiveData;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelNl1;
        Map<Integer, Map<String, String>> linkedHashMap;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Map<String, Object> mapLIZLLL = null;
        Object obj = data.get("page_type");
        if (TypeIntrinsics.isMutableList(obj)) {
            listListOf = (List) obj;
        } else {
            listListOf = null;
        }
        if (listListOf == null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(1);
        }
        Map<String, Object> mapLIZLLL2 = C02MG.LIZLLL(data, "request_params");
        if (mapLIZLLL2 != null) {
            mapLIZLLL = C02MG.LIZLLL(mapLIZLLL2, "time");
            Map<String, Object> mapLIZLLL3 = C02MG.LIZLLL(mapLIZLLL2, "shelf");
            Map<String, Object> mapLIZLLL4 = C02MG.LIZLLL(mapLIZLLL2, "room");
            if (mapLIZLLL4 != null && !mapLIZLLL4.isEmpty()) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
                if (liveLocalLifeViewModelLIZ == null || (linkedHashMap = liveLocalLifeViewModelLIZ.z) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Map<String, String> linkedHashMap2 = linkedHashMap.get(Integer.valueOf(iIntValue));
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap<>();
                    }
                    for (Map.Entry<String, Object> entry : mapLIZLLL4.entrySet()) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue().toString());
                    }
                    linkedHashMap.put(Integer.valueOf(iIntValue), linkedHashMap2);
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(LiveLocalLifeViewModel.f8018O);
                if (liveLocalLifeViewModelLIZ2 != null) {
                    liveLocalLifeViewModelLIZ2.z = linkedHashMap;
                }
            }
            if (mapLIZLLL3 != null && !mapLIZLLL3.isEmpty()) {
                Iterator it2 = listListOf.iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(uniqueKey);
                    if (liveLocalLifeViewModelLIZ3 != null && (liveGoodsShelvesViewModelNl1 = liveLocalLifeViewModelLIZ3.nl1(Integer.valueOf(iIntValue2))) != null) {
                        Map<String, String> linkedHashMap3 = liveGoodsShelvesViewModelNl1.x;
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap<>();
                        }
                        for (Map.Entry<String, Object> entry2 : mapLIZLLL3.entrySet()) {
                            linkedHashMap3.put(entry2.getKey(), entry2.getValue().toString());
                        }
                        liveGoodsShelvesViewModelNl1.x = linkedHashMap3;
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        if (mapLIZLLL != null) {
            for (Map.Entry<String, Object> entry3 : mapLIZLLL.entrySet()) {
                linkedHashMap4.put(entry3.getKey(), entry3.getValue().toString());
            }
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(LiveLocalLifeViewModel.f8018O);
        if (liveLocalLifeViewModelLIZ4 != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ4.dl1(1)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.n) != null) {
            mutableLiveData.setValue(linkedHashMap4);
        }
    }
}
