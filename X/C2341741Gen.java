package X;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1Gen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341741Gen implements Cloneable {
    public final String a;
    public final C1GS9 b;
    public final int c;
    public final int d;
    public final LiveGoodsShelvesResponse e;
    public final String f;
    public Map<String, Object> g;
    public final int h;
    public volatile List<Map<String, Object>> i;
    public List<LiveGoodsShelvesCard> j;
    public List<Map<String, Object>> k;
    public List<C2342481Gfz> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4896m;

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
    public final C2341741Gen clone() {
        C2341741Gen c2341741Gen = new C2341741Gen(this.a, this.b, this.c, this.d, this.e, this.f);
        Map<String, Object> mapLIZJ = LIZJ();
        Intrinsics.checkNotNullParameter(mapLIZJ, "<set-?>");
        c2341741Gen.g = mapLIZJ;
        c2341741Gen.k = this.k;
        c2341741Gen.i = this.i;
        c2341741Gen.j = this.j;
        c2341741Gen.l = this.l;
        c2341741Gen.f4896m = true;
        return c2341741Gen;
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
                this.l.add(new C2342481Gfz(this.j.get(i), (Map) obj, (Map) CollectionsKt___CollectionsKt.getOrNull(this.i, i)));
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
                Map mapLJ2 = C513001sT.LJ("native_data", map);
                if (mapLJ2 != null) {
                    mapLJ2.put("is_top_item", Boolean.TRUE);
                }
                Object obj = map.get("card_atmosphere");
                if (obj != null && (mapLJ = C513001sT.LJ("card_data", map)) != null) {
                    mapLJ.put("card_atmosphere", obj);
                }
                map.remove("card_atmosphere");
            }
        }
    }

    public final void LJFF(int i, int i2) {
        boolean z;
        int offset;
        long jLongValue;
        int iIntValue;
        String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        List<LiveGoodsShelvesCard> card_list;
        if (this.f4896m) {
            return;
        }
        this.f4896m = true;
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
        if (liveGoodsShelvesResponse != null && (card_list = liveGoodsShelvesResponse.getCard_list()) != null) {
            int i3 = 0;
            for (Object obj : card_list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LiveGoodsShelvesCard liveGoodsShelvesCard = (LiveGoodsShelvesCard) obj;
                liveGoodsShelvesCard.setLocalOrder(this.e.getOffset() + i3 + 1);
                liveGoodsShelvesCard.setRequest_id(this.e.getRequest_id());
                this.j.add(liveGoodsShelvesCard);
                i3 = i4;
            }
        }
        Gson gson = GsonProvider.CC.get().getGson();
        Type type = new TypeToken<Map<String, Object>>() { // from class: X.01nz
        }.getType();
        Intrinsics.checkNotNull(gson);
        String str2 = this.a;
        Intrinsics.checkNotNull(type);
        Map<String, Object> linkedHashMap = (Map) C2322041Fo7.LIZ(gson, str2, type, new LinkedHashMap(), "LiveGoodsShelvesLynxDSLResponse#originServerData");
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.g = linkedHashMap;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        List<Map<String, Object>> listLIZIZ = LIZIZ();
        if (listLIZIZ == null) {
            return;
        }
        int i5 = 0;
        for (Object obj2 : listLIZIZ) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Map<String, Object> map = (Map) obj2;
            this.k.add(map);
            String strLJFF = C513001sT.LJFF(map, "card_data");
            LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = this.e;
            if (liveGoodsShelvesResponse2 != null) {
                offset = liveGoodsShelvesResponse2.getOffset();
            } else {
                offset = 0;
            }
            int i7 = offset + i5 + 1;
            if (strLJFF != null && strLJFF.length() != 0) {
                Object objLIZ = C2322041Fo7.LIZ(gson, strLJFF, type, new LinkedHashMap(), "LiveGoodsShelvesLynxDSLResponse#init_card_data");
                Object linkedHashMap2 = objLIZ;
                if (objLIZ == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                map.put("card_data", linkedHashMap2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("origin_index", Integer.valueOf(i7));
            Long lLIZJ = C513001sT.LIZJ("server_time", LIZJ());
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap3.put("server_time", Long.valueOf(jLongValue));
            Integer numLIZIZ = C513001sT.LIZIZ("live_room_type", LIZJ());
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 0;
            }
            linkedHashMap3.put("live_room_type", Integer.valueOf(iIntValue));
            linkedHashMap3.put("native_time", Long.valueOf(jCurrentTimeMillis));
            linkedHashMap3.put("page_type", Integer.valueOf(this.h));
            linkedHashMap3.put("track_data", LiveLocalLifeUtil.LJII(this.f));
            linkedHashMap3.put("shelf_action_type", Integer.valueOf(this.c));
            linkedHashMap3.put("shelf_data_type", Integer.valueOf(this.d));
            linkedHashMap3.put("shelf_id", String.valueOf(this.h));
            linkedHashMap3.put("is_location_enabled", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.f);
            if (liveLocalLifeViewModelLIZ == null || (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) == null || (str = liveGoodsShelvesViewModelDl1.z) == null) {
                str = "";
            }
            linkedHashMap3.put("btm_page_id", str);
            linkedHashMap3.put("tab_id", Integer.valueOf(i2));
            linkedHashMap3.put("room_unique_key", this.f);
            map.put("native_data", linkedHashMap3);
            Map<String, Object> mapLIZLLL = C513001sT.LIZLLL(LIZJ(), "lynx_common_data");
            if (mapLIZLLL != null) {
                map.put("lynx_common_data", mapLIZLLL);
            }
            map.put("native_list_index", Integer.valueOf(i7 - 1));
            i5 = i6;
        }
    }

    public C2341741Gen(String liveGoodsShelvesRawData, C1GS9 couponMigrationInfo, int i, int i2, LiveGoodsShelvesResponse liveGoodsShelvesResponse, String uniqueKey) {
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
