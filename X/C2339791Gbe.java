package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339791Gbe {
    public ArrayList<Object> LIZ = new ArrayList<>();
    public ArrayList<Object> LIZIZ = new ArrayList<>();
    public HashSet<String> LIZJ = new HashSet<>();
    public final String LIZLLL = "LiveLocalLifeDataInteractionCenter";
    public List<Object> LJ = new ArrayList();
    public List<Object> LJFF = new ArrayList();
    public Set<String> LJI = new HashSet();
    public final C2243891ClM LJII;
    public final C2243891ClM LJIIIIZZ;

    public final void LIZJ() {
        ArrayList<Object> arrayList = this.LIZ;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<Object> arrayList2 = this.LIZIZ;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        HashSet<String> hashSet = this.LIZJ;
        if (hashSet != null) {
            hashSet.clear();
        }
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.LJII);
        MsgCenter.LJII(this.LJIIIIZZ);
        List<Object> list = this.LJ;
        if (list != null) {
            list.clear();
        }
        List<Object> list2 = this.LJFF;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        Set<String> set = this.LJI;
        if (set != null) {
            ((HashSet) set).clear();
        }
    }

    public C2339791Gbe() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("data_name", "short_touch_coupon_center_list");
        this.LJII = new C2243891ClM("live_life_listen_data", linkedHashMap, new C0JY8() { // from class: X.1Gbb
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Object obj;
                Map map3;
                ArrayList arrayList;
                String strLJFF;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                ArrayList arrayList2 = null;
                String strLJFF2 = null;
                if (map != null) {
                    obj = map.get("data");
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    map3 = (Map) obj;
                } else {
                    map3 = null;
                }
                Type type = new TypeToken<List<? extends Object>>() { // from class: X.01ls
                }.getType();
                Gson gsonLIZ = C345680Da7.LIZ();
                try {
                    C2339791Gbe c2339791Gbe = this.LIZ;
                    if (gsonLIZ != null) {
                        if (map3 == null) {
                            strLJFF = null;
                        } else {
                            strLJFF = C02MG.LJFF(map3, "coupon_list");
                        }
                        arrayList = (ArrayList) GsonProtectorUtils.fromJson(gsonLIZ, strLJFF, type);
                    } else {
                        arrayList = null;
                    }
                    c2339791Gbe.LJ = arrayList;
                    if (gsonLIZ != null) {
                        if (map3 != null) {
                            strLJFF2 = C02MG.LJFF(map3, "invalid_coupon_list");
                        }
                        arrayList2 = (ArrayList) GsonProtectorUtils.fromJson(gsonLIZ, strLJFF2, type);
                    }
                    this.LIZ.LIZIZ(arrayList2);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.car.LiveLocalLifeDataInteractionCenter$couponInfoSubscriberV2$2", "orec1me", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                }
            }
        });
        this.LJIIIIZZ = new C2243891ClM("short_touch_coupon_center_invalid_list", null, new C0JY8() { // from class: X.1Gba
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                String strLJFF;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                ArrayList arrayList = null;
                String strLJFF2 = null;
                if (map != null) {
                    strLJFF = C02MG.LJFF(map, "from");
                } else {
                    strLJFF = null;
                }
                if (Intrinsics.areEqual(strLJFF, "lynx")) {
                    Type type = new TypeToken<List<? extends Object>>() { // from class: X.01lr
                    }.getType();
                    Gson gsonLIZ = C345680Da7.LIZ();
                    if (gsonLIZ != null) {
                        if (map != null) {
                            try {
                                strLJFF2 = C02MG.LJFF(map, "coupon_collected_list");
                            } catch (JsonSyntaxException e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.l.car.LiveLocalLifeDataInteractionCenter$collectedCouponInfoSubscriberV2$1", "orec1me", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                return;
                            }
                        }
                        arrayList = (ArrayList) GsonProtectorUtils.fromJson(gsonLIZ, strLJFF2, type);
                    }
                    this.LIZ.LIZIZ(arrayList);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(List<? extends Object> list) {
        HashMap map;
        Object obj;
        HashSet<String> hashSet;
        HashMap map2;
        Object obj2;
        HashSet<String> hashSet2;
        ArrayList<Object> arrayList;
        if (list != null && (!list.isEmpty())) {
            if (this.LIZIZ != null && (!r0.isEmpty())) {
                for (Object obj3 : list) {
                    if ((obj3 instanceof HashMap) && (map2 = (HashMap) obj3) != null && (obj2 = map2.get("coupon_id")) != null && (hashSet2 = this.LIZJ) != 0 && hashSet2.add(obj2) && (arrayList = this.LIZIZ) != null) {
                        arrayList.add(obj3);
                    }
                }
                return;
            }
            ArrayList<Object> arrayList2 = new ArrayList<>();
            arrayList2.addAll(list);
            this.LIZIZ = arrayList2;
            this.LIZJ = new HashSet<>();
            for (Object obj4 : list) {
                if ((obj4 instanceof HashMap) && (map = (HashMap) obj4) != null && (obj = map.get("coupon_id")) != null && (hashSet = this.LIZJ) != 0) {
                    hashSet.add(obj);
                }
            }
        }
    }

    public final void LIZIZ(List<? extends Object> list) {
        Object obj;
        Object obj2;
        Set<String> set;
        Map map;
        HashMap map2;
        Object obj3;
        Object obj4;
        Set<String> set2;
        List<Object> list2;
        Map map3;
        HashMap map4;
        if (list != null && !list.isEmpty()) {
            if (this.LJFF != null && (!r0.isEmpty())) {
                for (Object obj5 : list) {
                    if ((obj5 instanceof HashMap) && (map4 = (HashMap) obj5) != null) {
                        obj3 = map4.get("collect_base_info");
                    } else {
                        obj3 = null;
                    }
                    if ((obj3 instanceof Map) && (map3 = (Map) obj3) != null) {
                        obj4 = map3.get("coupon_id");
                    } else {
                        obj4 = null;
                    }
                    if ((obj4 instanceof String) && obj4 != null && (set2 = this.LJI) != null && ((HashSet) set2).add(obj4) && (list2 = this.LJFF) != null) {
                        ((ArrayList) list2).add(obj5);
                    }
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            this.LJFF = arrayList;
            this.LJI = new HashSet();
            for (Object obj6 : list) {
                if ((obj6 instanceof HashMap) && (map2 = (HashMap) obj6) != null) {
                    obj = map2.get("collect_base_info");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map = (Map) obj) != null) {
                    obj2 = map.get("coupon_id");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof String) && obj2 != null && (set = this.LJI) != null) {
                    ((HashSet) set).add(obj2);
                }
            }
        }
    }
}
