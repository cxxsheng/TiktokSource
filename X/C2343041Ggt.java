package X;

import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.MiniCardExtra;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.PoiInfo;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ggt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343041Ggt {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(String str) {
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1;
        String enterFromMerge;
        String roomId;
        String anchorId;
        String enterMethod;
        String actionType;
        String clickMethod;
        String searchParams;
        String searchId;
        String searchResultId;
        String searchId2;
        String searchParams2;
        String clickMethod2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str);
        String searchResultId2 = null;
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
        } else {
            liveLocalLifeRoomInfoIl1 = null;
        }
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
        pairArr[1] = TuplesKt.to("entrance_form", "life_live");
        pairArr[2] = TuplesKt.to("industry_type", "groupbuy");
        if (liveLocalLifeRoomInfoIl1 != null) {
            enterFromMerge = liveLocalLifeRoomInfoIl1.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        pairArr[3] = TuplesKt.to("enter_from_merge", enterFromMerge);
        if (liveLocalLifeRoomInfoIl1 != null) {
            roomId = liveLocalLifeRoomInfoIl1.getRoomId();
        } else {
            roomId = null;
        }
        pairArr[4] = TuplesKt.to("room_id", roomId);
        if (liveLocalLifeRoomInfoIl1 != null) {
            anchorId = liveLocalLifeRoomInfoIl1.getAnchorId();
        } else {
            anchorId = null;
        }
        pairArr[5] = TuplesKt.to("anchor_id", anchorId);
        if (liveLocalLifeRoomInfoIl1 != null) {
            enterMethod = liveLocalLifeRoomInfoIl1.getEnterMethod();
        } else {
            enterMethod = null;
        }
        pairArr[6] = TuplesKt.to("live_enter_method", enterMethod);
        if (liveLocalLifeRoomInfoIl1 != null) {
            actionType = liveLocalLifeRoomInfoIl1.getActionType();
        } else {
            actionType = null;
        }
        pairArr[7] = TuplesKt.to("live_action_type", actionType);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (liveLocalLifeRoomInfoIl1 != null) {
            clickMethod = liveLocalLifeRoomInfoIl1.getClickMethod();
        } else {
            clickMethod = null;
        }
        if (loaderUtil.isNotNullOrEmpty(clickMethod)) {
            if (liveLocalLifeRoomInfoIl1 != null) {
                clickMethod2 = liveLocalLifeRoomInfoIl1.getClickMethod();
            } else {
                clickMethod2 = null;
            }
            mapMutableMapOf.put("click_method", clickMethod2);
        }
        if (liveLocalLifeRoomInfoIl1 != null) {
            searchParams = liveLocalLifeRoomInfoIl1.getSearchParams();
        } else {
            searchParams = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(searchParams)) {
            if (liveLocalLifeRoomInfoIl1 != null) {
                searchParams2 = liveLocalLifeRoomInfoIl1.getSearchParams();
            } else {
                searchParams2 = null;
            }
            mapMutableMapOf.put("search_params", searchParams2);
        }
        if (liveLocalLifeRoomInfoIl1 != null) {
            searchId = liveLocalLifeRoomInfoIl1.getSearchId();
        } else {
            searchId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(searchId)) {
            if (liveLocalLifeRoomInfoIl1 != null) {
                searchId2 = liveLocalLifeRoomInfoIl1.getSearchId();
            } else {
                searchId2 = null;
            }
            mapMutableMapOf.put("search_id", searchId2);
        }
        if (liveLocalLifeRoomInfoIl1 != null) {
            searchResultId = liveLocalLifeRoomInfoIl1.getSearchResultId();
        } else {
            searchResultId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(searchResultId)) {
            if (liveLocalLifeRoomInfoIl1 != null) {
                searchResultId2 = liveLocalLifeRoomInfoIl1.getSearchResultId();
            }
            mapMutableMapOf.put("search_result_id", searchResultId2);
        }
        return mapMutableMapOf;
    }

    public static void LIZIZ(String uniqueKey, String eventName, C2343151Gh4 c2343151Gh4, String str, C2341311Ge6 c2341311Ge6) {
        Integer numLJIJI;
        String strLIZJ;
        String strLIZLLL;
        String string;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (c2343151Gh4 != null && (numLJIJI = c2343151Gh4.LJIJI()) != null && numLJIJI.intValue() == 20) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(LIZ(uniqueKey));
            if (c2341311Ge6 != null) {
                strLIZJ = c2341311Ge6.LIZJ();
            } else {
                strLIZJ = null;
            }
            linkedHashMap.put("mp_id", strLIZJ);
            if (c2341311Ge6 != null) {
                strLIZLLL = c2341311Ge6.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            linkedHashMap.put("mp_name", strLIZLLL);
            linkedHashMap.put("enter_position", "live_popup_card");
            linkedHashMap.put("product_id", c2343151Gh4.LJIILLIIL());
            linkedHashMap.put("spu_id", c2343151Gh4.LJIILLIIL());
            if (str != null) {
                linkedHashMap.put("from_position", str);
            }
            Map<String, Object> mapLJJIJLIJ = c2343151Gh4.LJJIJLIJ();
            if (mapLJJIJLIJ != null) {
                for (Map.Entry<String, Object> entry : mapLJJIJLIJ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    linkedHashMap.put(key, string);
                }
            }
            C1002310c54.LIZJ(eventName, MapsKt__MapsKt.toMap(linkedHashMap));
        }
    }

    public static void LIZJ(String uniqueKey, String eventName, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow, String str) {
        String app_id;
        String app_name;
        PoiInfo poi;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        if (liveGoodsShelvesCard != null && liveGoodsShelvesCard.getLive_card_type() == 20) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(LIZ(uniqueKey));
            MiniCardExtra mini_card_extra = liveGoodsShelvesCard.getMini_card_extra();
            String poiId = null;
            if (mini_card_extra != null) {
                app_id = mini_card_extra.getApp_id();
            } else {
                app_id = null;
            }
            linkedHashMap.put("mp_id", app_id);
            MiniCardExtra mini_card_extra2 = liveGoodsShelvesCard.getMini_card_extra();
            if (mini_card_extra2 != null) {
                app_name = mini_card_extra2.getApp_name();
            } else {
                app_name = null;
            }
            linkedHashMap.put("mp_name", app_name);
            linkedHashMap.put("enter_position", "shelf_card");
            linkedHashMap.put("product_id", liveGoodsShelvesCard.getComponent_id());
            linkedHashMap.put("spu_id", liveGoodsShelvesCard.getComponent_id());
            linkedHashMap.put("order", String.valueOf(liveGoodsShelvesCard.getLocalOrder()));
            linkedHashMap.put("is_poi_show", isPoiShow);
            LiveLocalLifeCardData card_data = liveGoodsShelvesCard.getCard_data();
            if (card_data != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            }
            linkedHashMap.put("poi_id", poiId);
            if (str != null) {
                linkedHashMap.put("from_position", str);
            }
            C1002310c54.LIZJ(eventName, MapsKt__MapsKt.toMap(linkedHashMap));
        }
    }
}
