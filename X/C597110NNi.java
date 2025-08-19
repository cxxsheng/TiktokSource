package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0NNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597110NNi implements InterfaceC597130NNk {
    public String h;
    public int j;
    public final List<Map<String, Object>> a = new ArrayList();
    public final Map<Integer, Map<String, Object>> b = new LinkedHashMap();
    public final Map<Integer, Map<String, Object>> c = new LinkedHashMap();
    public final Map<Integer, Map<String, Object>> d = new LinkedHashMap();
    public final Map<String, Object> e = new LinkedHashMap();
    public final Map<String, Object> f = new LinkedHashMap();
    public final Map<String, Object> g = new LinkedHashMap();
    public final List<String> i = new ArrayList();

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 100;
    }

    public final Map<String, Object> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Map<String, Object> map : this.a) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(map);
            Map map2 = (Map) ((LinkedHashMap) this.b).get(Integer.valueOf(i));
            if (map2 != null) {
                linkedHashMap3.putAll(map2);
            }
            Map map3 = (Map) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
            if (map3 != null) {
                linkedHashMap3.putAll(map3);
            }
            linkedHashMap2.put("slice_item_states", ((LinkedHashMap) this.d).get(Integer.valueOf(i)));
            arrayList.add(linkedHashMap3);
            i = i2;
        }
        linkedHashMap2.put("products", arrayList);
        HashMap map4 = new HashMap();
        Map<String, Object> map5 = this.e;
        if (map5 != null) {
            map4.putAll(map5);
        }
        linkedHashMap2.put("slice_item_extra", map4);
        HashMap map6 = new HashMap();
        Map<String, Object> map7 = this.g;
        if (map7 != null) {
            map6.putAll(map7);
        }
        linkedHashMap2.put("slice_item_states", map6);
        HashMap map8 = new HashMap();
        Map<String, Object> map9 = this.f;
        if (map9 != null) {
            map8.putAll(map9);
        }
        linkedHashMap2.put("slice_actions", map8);
        linkedHashMap.put("data", linkedHashMap2);
        return linkedHashMap;
    }
}
