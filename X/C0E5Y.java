package X;

import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.Facade;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0E5Y, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E5Y {
    public static YataProtocol LIZ(Map map) {
        Facade facade;
        List mutableList;
        NodeData nodeData;
        Map mapLJFF;
        Map mapLJFF2;
        C0E5Z c0e5z;
        ArrayList arrayList;
        C363060E5d c363060E5dLIZ;
        Map mapLJFF3;
        Map map2 = (Map) map.get("facade");
        if (map2 != null) {
            String str = (String) map2.get("root");
            List list = (List) map2.get("popup_root_list");
            Map map3 = (Map) map2.get("structure");
            if (map3 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map3.size()));
                for (Map.Entry entry : map3.entrySet()) {
                    Object key = entry.getKey();
                    List mutableList2 = (List) entry.getValue();
                    if (!TypeIntrinsics.isMutableList(mutableList2)) {
                        mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList2);
                    }
                    linkedHashMap.put(key, mutableList2);
                }
                mapLJFF3 = C02GR.LJFF(linkedHashMap);
            } else {
                mapLJFF3 = null;
            }
            facade = new Facade(str, list, mapLJFF3);
        } else {
            facade = null;
        }
        List<Map> list2 = (List) map.get("container");
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Map map4 : list2) {
                if (map4 != null) {
                    arrayList2.add(new C363290E6a((List) map4.get("type"), (String) map4.get("container_type"), (String) map4.get("container_name"), (String) map4.get("url"), (String) map4.get("version")));
                }
            }
            boolean zIsMutableList = TypeIntrinsics.isMutableList(arrayList2);
            mutableList = arrayList2;
            if (!zIsMutableList) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            }
        } else {
            mutableList = null;
        }
        Map map5 = (Map) map.get("data");
        if (map5 != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map5.size()));
            for (Map.Entry entry2 : map5.entrySet()) {
                Object key2 = entry2.getKey();
                Map map6 = (Map) entry2.getValue();
                if (map6 != null) {
                    Map map7 = (Map) map6.get("fields");
                    if (map7 != null) {
                        mapLJFF = C02GR.LJFF(map7);
                    } else {
                        mapLJFF = null;
                    }
                    Map map8 = (Map) map6.get("events");
                    if (map8 != null) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map8.size()));
                        for (Map.Entry entry3 : map8.entrySet()) {
                            Object key3 = entry3.getKey();
                            List<Map> list3 = (List) entry3.getValue();
                            if (list3 != null) {
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                for (Map map9 : list3) {
                                    if (map9 != null) {
                                        c363060E5dLIZ = C0E5X.LIZ(map9);
                                    } else {
                                        c363060E5dLIZ = null;
                                    }
                                    arrayList.add(c363060E5dLIZ);
                                }
                            } else {
                                arrayList = null;
                            }
                            linkedHashMap3.put(key3, arrayList);
                        }
                        mapLJFF2 = C02GR.LJFF(linkedHashMap3);
                    } else {
                        mapLJFF2 = null;
                    }
                    Map map10 = (Map) map6.get("features");
                    if (map10 != null) {
                        c0e5z = new C0E5Z((Boolean) map10.get("extend_block"), (String) map10.get("node_name"), (String) map10.get("type"), (String) map10.get("position"), (Boolean) map10.get("is_async_host"), (Boolean) map10.get("is_passive_change"), (String) map10.get("collection_params"), (Map) map10.get("dynamic_features"), (String) map10.get("placeholder_type"));
                    } else {
                        c0e5z = null;
                    }
                    nodeData = new NodeData(mapLJFF, mapLJFF2, c0e5z);
                } else {
                    nodeData = null;
                }
                linkedHashMap2.put(key2, nodeData);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                if (entry4.getValue() != null) {
                    linkedHashMap4.put(entry4.getKey(), entry4.getValue());
                }
            }
            Map mapLJFF4 = C02GR.LJFF(linkedHashMap4);
            if (mapLJFF4 != null) {
                return new YataProtocol(facade, mutableList, TypeIntrinsics.asMutableMap(mapLJFF4), (Map) map.get("linkage"), (Map) map.get("global"), (Map) map.get("end_point"), (Boolean) map.get("reload"), (Boolean) map.get("clear"));
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, com.bytedance.android.ec.yata.common.protocol.data.NodeData>");
    }
}
