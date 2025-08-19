package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207490hQ0 {
    public static final void LIZIZ(SearchAiPageClickEvent event, AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (aiContainerScene == AiContainerScene.VISION_GENERAL_AI) {
            event.LJLJLLL("general_search_scan");
        } else {
            event.LJLJLLL("ai_chat");
        }
    }

    public static final void LIZJ(Map<String, Object> map, AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (aiContainerScene == AiContainerScene.VISION_GENERAL_AI) {
            map.put("page_name", "general_search_scan");
        } else {
            map.put("page_name", "ai_chat");
        }
    }

    public static final void LIZLLL(Map map, AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (aiContainerScene == AiContainerScene.AI_ORIGINAL_PAGE) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object obj = linkedHashMap.get("search_id");
            if (obj != null) {
                map.put("original_search_id", obj);
            }
            Object obj2 = linkedHashMap.get("search_keyword");
            if (obj2 != null) {
                map.put("original_search_keyword", obj2);
            }
            Object obj3 = linkedHashMap.get("search_result_id");
            if (obj3 != null) {
                map.put("original_search_result_id", obj3);
            }
            map.put("search_scene", "ai_chat_original_page");
            map.remove("search_id");
            map.remove("search_keyword");
            map.remove("search_result_id");
        }
    }

    public static final void LJ(C1207240hPb cardParams, Map map) {
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cardParams, "cardParams");
        JSONObject jSONObject = cardParams.p;
        AiContainerScene aiContainerScene = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("root_impr_id");
        } else {
            strOptString = null;
        }
        if (strOptString != null && strOptString.length() != 0) {
            map.put("impr_id", strOptString);
        }
        JSONObject jSONObject2 = cardParams.p;
        if (jSONObject2 != null && (strOptString2 = jSONObject2.optString("root_search_id")) != null && strOptString2.length() != 0) {
            map.put("search_id", strOptString2);
        }
        C896600Yzf c896600Yzf = cardParams.e;
        if (c896600Yzf != null) {
            aiContainerScene = c896600Yzf.LIZIZ;
        }
        LIZLLL(map, aiContainerScene);
    }

    public static final Map<String, Object> LIZ(Map<String, ? extends Object> map, AiContainerScene aiContainerScene) {
        List list;
        Object obj;
        String string;
        String string2;
        Map map2;
        Map map3;
        List list2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj2 = map.get("enter_from");
        if (obj2 != null) {
            linkedHashMap.put("enter_from", obj2);
        }
        Object obj3 = map.get("enter_method");
        if (obj3 != null) {
            linkedHashMap.put("enter_method", obj3);
        }
        Object obj4 = map.get("impr_id");
        if (obj4 != null) {
            linkedHashMap.put("impr_id", obj4);
        }
        Object obj5 = map.get("search_id");
        if (obj5 != null) {
            linkedHashMap.put("search_id", obj5);
        }
        Object obj6 = map.get("search_type");
        if (obj6 != null) {
            linkedHashMap.put("search_type", obj6);
        }
        Object obj7 = map.get("log_pb");
        if (obj7 != null) {
            linkedHashMap.put("log_pb", obj7);
        }
        Object obj8 = map.get("rank");
        if (obj8 != null) {
            linkedHashMap.put("rank", obj8);
        }
        Object obj9 = map.get("enter_from_second");
        if (obj9 != null) {
            linkedHashMap.put("enter_from_second", obj9);
        }
        Object obj10 = map.get("search_keyword");
        if (obj10 != null) {
            linkedHashMap.put("search_keyword", obj10);
        }
        Object obj11 = map.get("search_result_id");
        if (obj11 != null) {
            linkedHashMap.put("search_result_id", obj11);
        }
        Object obj12 = map.get("group_id");
        if (obj12 != null) {
            linkedHashMap.put("group_id", obj12);
        }
        Object obj13 = map.get("sub_result");
        Object obj14 = null;
        if (obj13 instanceof List) {
            list = (List) obj13;
        } else {
            list = null;
        }
        if (list != null) {
            obj = list.get(0);
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            Object obj15 = map2.get("aladdin_rank");
            if (obj15 != null) {
                linkedHashMap.put("aladdin_rank", obj15);
            }
            Object obj16 = map2.get("list_item_id");
            if (obj16 != null) {
                linkedHashMap.put("list_item_id", obj16);
            }
            Object obj17 = map2.get("list_result_type");
            if (obj17 != null) {
                linkedHashMap.put("list_result_type", obj17);
            }
            Object obj18 = map2.get("second_sub_result");
            if ((obj18 instanceof List) && (list2 = (List) obj18) != null) {
                obj14 = list2.get(0);
            }
            if ((obj14 instanceof Map) && (map3 = (Map) obj14) != null) {
                Object obj19 = map3.get("search_third_item_id");
                if (obj19 != null) {
                    linkedHashMap.put("search_third_item_id", obj19);
                }
                Object obj20 = map3.get("entity_type");
                if (obj20 != null) {
                    linkedHashMap.put("entity_type", obj20);
                }
            }
        }
        Object obj21 = map.get("token_type");
        if (obj21 != null) {
            linkedHashMap.put("token_type", obj21);
        }
        LIZJ(linkedHashMap, aiContainerScene);
        linkedHashMap.put("is_aladdin", ProfileManager.VERSION);
        Object obj22 = map.get("root_impr_id");
        if (obj22 != null && (string2 = obj22.toString()) != null && string2.length() != 0) {
            linkedHashMap.put("impr_id", string2);
        }
        Object obj23 = map.get("root_search_id");
        if (obj23 != null && (string = obj23.toString()) != null && string.length() != 0 && string != null) {
            linkedHashMap.put("search_id", string);
        }
        return linkedHashMap;
    }
}
