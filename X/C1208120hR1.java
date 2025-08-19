package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.module.OperationType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0hR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208120hR1 implements InterfaceC1208760hS3<C1207240hPb<C1208190hR8>, C1208870hSE> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1208760hS3
    public final Object LIZ(Object obj) {
        String strLIZ;
        String strLIZ2;
        String strLIZIZ;
        String strOptString;
        String strOptString2;
        String strOptString3;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        C1208140hR3 c1208140hR3LIZIZ;
        C1208140hR3 c1208140hR3LIZIZ2;
        List<OperationType> listLIZJ;
        C1208140hR3 c1208140hR3LIZIZ3;
        List<String> listLIZJ2;
        C1208140hR3 c1208140hR3LIZIZ4;
        C777400UUt c777400UUtLIZLLL;
        Integer numLIZ;
        C1208140hR3 c1208140hR3LIZIZ5;
        C320260CaD c320260CaDLJ;
        C1207240hPb sourceModel = (C1207240hPb) obj;
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        C1208190hR8 c1208190hR8 = (C1208190hR8) sourceModel.c;
        AiContainerScene aiContainerScene = null;
        if (c1208190hR8 != null && (c1208140hR3LIZIZ5 = c1208190hR8.LIZIZ()) != null && (c320260CaDLJ = c1208140hR3LIZIZ5.LJ()) != null) {
            strLIZ = c320260CaDLJ.LIZ();
        } else {
            strLIZ = null;
        }
        if (strLIZ == null || strLIZ.length() == 0) {
            strLIZ = "aweme://lynxview_popup/?channel=morphling_high&bundle=search_ai_feedback%2Findex%2Ftemplate.js&group=morphling_high&dynamic=3&enable_prefetch=1&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_high%2Fsearch_ai_feedback%2Findex%2Ftemplate.js&alasrc=undefined&close_by_gesture=0&container_bg_color=ffffff&container_bgcolor=00000000&disable_outside_click_close=0&do_not_remove_card_after_feedback=0&doc_type=105&enable_new_feedback_ui=2&experimental_adjust_pan=1&experimental_fix_status_bar=1&fid=200010&forbidden_anim=1&hide_loading=1&hide_nav_bar=1&hide_status_bar=1&fid=200010&forbidden_anim=1&gravity=bottom&height=420&hide_loading=1&hide_nav_bar=1&hide_status_bar=1&initialquestionnum=6&is_aladdin=1&loading_bgcolor=00000000&keyboard_adjust=0&loader_name=forest&loading_bgcolor=00000000&log_pb=%7B%22impr_id%22%3A%2220241221145827CE82F80825F147ABACA7%22%7D&mask_bg_color=00000057&object_id=undefined&object_owner=undefined&object_type=undefined&popuptype=panel&radius=20&radius_use_dp=1&search_content_type=single_content&search_id=20241221145827CE82F80825F147ABACA7&search_keyword=%E6%B5%B7%E6%B0%B4%E5%80%92%E7%81%8C%E7%9A%84%E6%83%85%E5%86%B5%E6%98%AF%E5%90%A6%E4%BC%9A%E8%B6%8A%E6%9D%A5%E8%B6%8A%E4%B8%A5%E9%87%8D&search_result_id=3573754617&search_score=0&should_full_screen=1&use_popover=1";
        }
        String strLIZ3 = sourceModel.LIZ();
        if (strLIZ3 == null) {
            strLIZ3 = "";
        }
        InterfaceC1208200hR9 interfaceC1208200hR9 = sourceModel.k;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!C1203120hIx.LIZ) {
            linkedHashSet.add(OperationType.VOICE);
        }
        if (!C901220ZGz.LIZ) {
            linkedHashSet.add(OperationType.SHARE);
        }
        C1208190hR8 c1208190hR82 = (C1208190hR8) sourceModel.c;
        if (c1208190hR82 != null && (c1208140hR3LIZIZ4 = c1208190hR82.LIZIZ()) != null && (c777400UUtLIZLLL = c1208140hR3LIZIZ4.LIZLLL()) != null && (numLIZ = c777400UUtLIZLLL.LIZ()) != null && numLIZ.intValue() == 1) {
            linkedHashSet.add(OperationType.SHARE);
            linkedHashSet.add(OperationType.VOICE);
        }
        C1208190hR8 c1208190hR83 = (C1208190hR8) sourceModel.c;
        if (c1208190hR83 != null && (c1208140hR3LIZIZ3 = c1208190hR83.LIZIZ()) != null && (listLIZJ2 = c1208140hR3LIZIZ3.LIZJ()) != null) {
            Iterator<T> it = listLIZJ2.iterator();
            while (it.hasNext()) {
                OperationType operationTypeLIZIZ = C1208860hSD.LIZIZ((String) it.next());
                if (operationTypeLIZIZ != null) {
                    linkedHashSet.add(operationTypeLIZIZ);
                }
            }
        }
        InterfaceC1208200hR9 interfaceC1208200hR92 = sourceModel.k;
        if (interfaceC1208200hR92 != null && (listLIZJ = interfaceC1208200hR92.LIZJ()) != null) {
            Iterator<T> it2 = listLIZJ.iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(it2.next());
            }
        }
        C1208190hR8 c1208190hR84 = (C1208190hR8) sourceModel.c;
        if (c1208190hR84 != null && (c1208140hR3LIZIZ2 = c1208190hR84.LIZIZ()) != null) {
            strLIZ2 = c1208140hR3LIZIZ2.LIZ();
        } else {
            strLIZ2 = null;
        }
        C1208190hR8 c1208190hR85 = (C1208190hR8) sourceModel.c;
        if (c1208190hR85 != null && (c1208140hR3LIZIZ = c1208190hR85.LIZIZ()) != null) {
            strLIZIZ = c1208140hR3LIZIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject = sourceModel.p;
        if (jSONObject != null && (strOptString8 = jSONObject.optString("enter_from")) != null) {
            linkedHashMap.put("enter_from", strOptString8);
        }
        JSONObject jSONObject2 = sourceModel.p;
        if (jSONObject2 != null && (strOptString7 = jSONObject2.optString("impr_id")) != null) {
            linkedHashMap.put("impr_id", strOptString7);
        }
        JSONObject jSONObject3 = sourceModel.p;
        if (jSONObject3 != null && (strOptString6 = jSONObject3.optString("log_pb")) != null) {
            linkedHashMap.put("log_pb", strOptString6);
        }
        JSONObject jSONObject4 = sourceModel.p;
        if (jSONObject4 != null && (strOptString5 = jSONObject4.optString("enter_from_second")) != null) {
            linkedHashMap.put("enter_from_second", strOptString5);
        }
        JSONObject jSONObject5 = sourceModel.p;
        if (jSONObject5 != null && (strOptString4 = jSONObject5.optString("group_id")) != null) {
            linkedHashMap.put("group_id", strOptString4);
        }
        JSONObject jSONObject6 = sourceModel.p;
        if (jSONObject6 != null && (jSONArrayOptJSONArray = jSONObject6.optJSONArray("sub_result")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
            String strOptString9 = jSONObjectOptJSONObject.optString("list_result_type");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
            linkedHashMap.put("list_result_type", strOptString9);
            String strOptString10 = jSONObjectOptJSONObject.optString("list_item_id");
            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
            linkedHashMap.put("list_item_id", strOptString10);
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("second_sub_result");
            if (jSONArrayOptJSONArray2 != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) != null) {
                String strOptString11 = jSONObjectOptJSONObject2.optString("search_third_item_id");
                Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                linkedHashMap.put("search_third_item_id", strOptString11);
                String strOptString12 = jSONObjectOptJSONObject2.optString("entity_type");
                Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                linkedHashMap.put("entity_type", strOptString12);
            }
        }
        JSONObject jSONObject7 = sourceModel.p;
        if (jSONObject7 != null && (strOptString3 = jSONObject7.optString("token_type")) != null) {
            linkedHashMap.put("token_type", strOptString3);
        }
        JSONObject jSONObject8 = sourceModel.p;
        if (jSONObject8 != null && (strOptString2 = jSONObject8.optString("search_keyword")) != null) {
            linkedHashMap.put("search_keyword", strOptString2);
        }
        String strLIZ4 = sourceModel.LIZ();
        if (strLIZ4 != null) {
            linkedHashMap.put("search_id", strLIZ4);
        }
        C896600Yzf c896600Yzf = sourceModel.e;
        if (c896600Yzf != null) {
            aiContainerScene = c896600Yzf.LIZIZ;
        }
        C1207490hQ0.LIZJ(linkedHashMap, aiContainerScene);
        JSONObject jSONObject9 = sourceModel.p;
        if (jSONObject9 != null && (strOptString = jSONObject9.optString("search_result_id")) != null) {
            linkedHashMap.put("search_result_id", strOptString);
        }
        linkedHashMap.put("is_aladdin", ProfileManager.VERSION);
        linkedHashMap.put("rank", "0");
        C1207490hQ0.LJ(sourceModel, linkedHashMap);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(sourceModel.b);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1128.b91781.c853845", pageFinderVia);
        InterfaceC1208540hRh interfaceC1208540hRh = sourceModel.l;
        PageFinder pageFinderVia2 = PageFinder.via(sourceModel.b);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        return new C1208870hSE(strLIZ3, strLIZ, interfaceC1208200hR9, true, linkedHashSet, strLIZ2, strLIZIZ, linkedHashMap, mapCreateReportParams, btmSDK.createReportParams("a1128.b91781.c853845.d52804", pageFinderVia2), interfaceC1208540hRh, null, 2048);
    }
}
