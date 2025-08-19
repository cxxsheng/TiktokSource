package X;

import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1Gep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341761Gep implements Cloneable {
    public final String a;
    public final C1GSS b;
    public final int c;
    public final int d;
    public final LiveGoodsShelvesResponse e;
    public final String f;
    public Map<String, Object> g;
    public final int h;
    public volatile List<Map<String, Object>> i;
    public List<LiveGoodsShelvesCard> j;
    public List<Map<String, Object>> k;
    public List<C2342471Gfy> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4897m;

    public final Map<String, Object> LIZJ() {
        Map<String, Object> map = this.g;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("originServerData");
        return null;
    }

    public final List<Map<String, Object>> LIZIZ() {
        Object obj = LIZJ().get("card_list");
        if (TypeIntrinsics.isMutableList(obj)) {
            return (List) obj;
        }
        return null;
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C2341761Gep clone() {
        C2341761Gep c2341761Gep = new C2341761Gep(this.a, this.b, this.c, this.d, this.e, this.f);
        Map<String, Object> mapLIZJ = LIZJ();
        Intrinsics.checkNotNullParameter(mapLIZJ, "<set-?>");
        c2341761Gep.g = mapLIZJ;
        c2341761Gep.k = this.k;
        c2341761Gep.i = this.i;
        c2341761Gep.j = this.j;
        c2341761Gep.l = this.l;
        c2341761Gep.f4897m = true;
        return c2341761Gep;
    }

    public final void LJIIIIZZ() {
        this.l.clear();
        List<Map<String, Object>> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            int i = 0;
            for (Object obj : listLIZIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                this.l.add(new C2342471Gfy(this.j.get(i), (Map) obj, (Map) CollectionsKt___CollectionsKt.getOrNull(this.i, i)));
                i = i2;
            }
        }
    }

    public final void LJII() {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        Object next;
        Map mapLJ;
        if (this.k.size() > 0 && (liveGoodsShelvesResponse = this.e) != null && liveGoodsShelvesResponse.getOffset() == 0) {
            Iterator<T> it = this.k.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Map) next).get("is_showing"), Boolean.TRUE)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map map = (Map) next;
            if (map != null) {
                Map mapLJ2 = C02MG.LJ("native_data", map);
                if (mapLJ2 != null) {
                    mapLJ2.put("is_top_item", Boolean.TRUE);
                }
                Object obj = map.get("card_atmosphere");
                if (obj != null && (mapLJ = C02MG.LJ("card_data", map)) != null) {
                    mapLJ.put("card_atmosphere", obj);
                }
                map.remove("card_atmosphere");
            }
        }
    }

    public final void LJFF(int i) {
        boolean z;
        int iLIZ;
        int offset;
        long jLongValue;
        int iIntValue;
        String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        List<LiveGoodsShelvesCard> card_list;
        if (this.f4897m) {
            return;
        }
        this.f4897m = true;
        if (this.a.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.g = new LinkedHashMap();
            return;
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.e;
        if (liveGoodsShelvesResponse != null) {
            iLIZ = liveGoodsShelvesResponse.getSelectedTabId();
        } else {
            Lazy lazy = ShelfDefaultTabManager.LIZ;
            iLIZ = ShelfDefaultTabManager.LIZ(null);
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = this.e;
        if (liveGoodsShelvesResponse2 != null && (card_list = liveGoodsShelvesResponse2.getCard_list()) != null) {
            int i2 = 0;
            for (Object obj : card_list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LiveGoodsShelvesCard liveGoodsShelvesCard = (LiveGoodsShelvesCard) obj;
                liveGoodsShelvesCard.setLocalOrder(this.e.getOffset() + i2 + 1);
                liveGoodsShelvesCard.setRequest_id(this.e.getRequest_id());
                this.j.add(liveGoodsShelvesCard);
                i2 = i3;
            }
        }
        Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
        Type typeToken = new TypeToken<Map<String, Object>>() { // from class: X.01lu
        }.getType();
        String str2 = this.a;
        Intrinsics.checkNotNullExpressionValue(typeToken, "typeToken");
        Map<String, Object> linkedHashMap = (Map) C2322031Fo6.LIZ(gsonLIZJ, str2, typeToken, new LinkedHashMap(), "LiveGoodsShelvesLynxDSLResponse#originServerData");
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.g = linkedHashMap;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        List<Map<String, Object>> listLIZIZ = LIZIZ();
        if (listLIZIZ == null) {
            return;
        }
        int i4 = 0;
        for (Object obj2 : listLIZIZ) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Map<String, Object> map = (Map) obj2;
            this.k.add(map);
            String strLJFF = C02MG.LJFF(map, "card_data");
            LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = this.e;
            if (liveGoodsShelvesResponse3 != null) {
                offset = liveGoodsShelvesResponse3.getOffset();
            } else {
                offset = 0;
            }
            int i6 = offset + i4 + 1;
            if (strLJFF != null && strLJFF.length() != 0) {
                Object objLIZ = C2322031Fo6.LIZ(gsonLIZJ, strLJFF, typeToken, new LinkedHashMap(), "LiveGoodsShelvesLynxDSLResponse#init_card_data");
                Object linkedHashMap2 = objLIZ;
                if (objLIZ == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                map.put("card_data", linkedHashMap2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("origin_index", Integer.valueOf(i6));
            Long lLIZJ = C02MG.LIZJ("server_time", LIZJ());
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap3.put("server_time", Long.valueOf(jLongValue));
            Integer numLIZIZ = C02MG.LIZIZ("live_room_type", LIZJ());
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 0;
            }
            linkedHashMap3.put("live_room_type", Integer.valueOf(iIntValue));
            linkedHashMap3.put("native_time", Long.valueOf(jCurrentTimeMillis));
            linkedHashMap3.put("page_type", Integer.valueOf(this.h));
            linkedHashMap3.put("track_data", C2340481Gcl.LJFF(this.f));
            linkedHashMap3.put("shelf_action_type", Integer.valueOf(this.c));
            linkedHashMap3.put("shelf_data_type", Integer.valueOf(this.d));
            linkedHashMap3.put("shelf_id", String.valueOf(this.h));
            linkedHashMap3.put("is_location_enabled", Integer.valueOf(LiveLifeSaaSUtil.LJFF().isLocationEnabled() ? 1 : 0));
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.f);
            if (liveLocalLifeViewModelLIZ == null || (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) == null || (str = liveGoodsShelvesViewModelDl1.z) == null) {
                str = "";
            }
            linkedHashMap3.put("btm_page_id", str);
            linkedHashMap3.put("tab_id", Integer.valueOf(iLIZ));
            linkedHashMap3.put("room_unique_key", this.f);
            map.put("native_data", linkedHashMap3);
            Map<String, Object> mapLIZLLL = C02MG.LIZLLL(LIZJ(), "lynx_common_data");
            if (mapLIZLLL != null) {
                map.put("lynx_common_data", mapLIZLLL);
            }
            map.put("native_list_index", Integer.valueOf(i6 - 1));
            i4 = i5;
        }
    }

    public C2341761Gep(String liveGoodsShelvesRawData, C1GSS couponMigrationInfo, int i, int i2, LiveGoodsShelvesResponse liveGoodsShelvesResponse, String uniqueKey) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesRawData, "liveGoodsShelvesRawData");
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = liveGoodsShelvesRawData;
        this.b = couponMigrationInfo;
        this.c = i;
        this.d = i2;
        this.e = liveGoodsShelvesResponse;
        this.f = uniqueKey;
        int i3 = 2;
        if (!Intrinsics.areEqual((Object) couponMigrationInfo.LIZIZ, (Object) 2)) {
            i3 = 3;
            if (!Intrinsics.areEqual((Object) couponMigrationInfo.LIZIZ, (Object) 3)) {
                i3 = 1;
            }
        }
        this.h = i3;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
    }
}
