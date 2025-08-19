package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DMW, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DMW {
    public static C0DMU LIZ(CommentParams param) throws JSONException {
        String pageName;
        String commentEntrance;
        String sourcePage;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        Iterator<String> itKeys;
        Set<Map.Entry<String, Object>> setEntrySet;
        String string;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Intrinsics.checkNotNullParameter(param, "param");
        C0DMU c0dmu = new C0DMU();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> baseLogParams = param.getBaseLogParams();
        String searchId = null;
        if (baseLogParams != null && (setEntrySet = baseLogParams.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object value5 = entry.getValue();
                if (value5 != null && (string = value5.toString()) != null && C337620D5h.LIZJ(string)) {
                    if (((String) entry.getKey()).equals("entrance_info")) {
                        Object key = entry.getKey();
                        JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(string);
                        if (jSONObjectLJIJI2 != null) {
                            Map<String, Object> baseLogParams2 = param.getBaseLogParams();
                            if (baseLogParams2 != null && baseLogParams2.containsKey("commodity_type")) {
                                Map<String, Object> baseLogParams3 = param.getBaseLogParams();
                                if (baseLogParams3 != null) {
                                    value4 = MapsKt__MapsKt.getValue(baseLogParams3, "commodity_type");
                                } else {
                                    value4 = null;
                                }
                                jSONObjectLJIJI2.put("commodity_type", String.valueOf(value4));
                            }
                            Map<String, Object> baseLogParams4 = param.getBaseLogParams();
                            if (baseLogParams4 != null && baseLogParams4.containsKey("product_id")) {
                                Map<String, Object> baseLogParams5 = param.getBaseLogParams();
                                if (baseLogParams5 != null) {
                                    value3 = MapsKt__MapsKt.getValue(baseLogParams5, "product_id");
                                } else {
                                    value3 = null;
                                }
                                jSONObjectLJIJI2.put("product_id", String.valueOf(value3));
                            }
                            Map<String, Object> baseLogParams6 = param.getBaseLogParams();
                            if (baseLogParams6 != null && baseLogParams6.containsKey("commodity_id")) {
                                Map<String, Object> baseLogParams7 = param.getBaseLogParams();
                                if (baseLogParams7 != null) {
                                    value2 = MapsKt__MapsKt.getValue(baseLogParams7, "commodity_id");
                                } else {
                                    value2 = null;
                                }
                                jSONObjectLJIJI2.put("commodity_id", String.valueOf(value2));
                            }
                            Map<String, Object> baseLogParams8 = param.getBaseLogParams();
                            if (baseLogParams8 != null && baseLogParams8.containsKey("source_page")) {
                                Map<String, Object> baseLogParams9 = param.getBaseLogParams();
                                if (baseLogParams9 != null) {
                                    value = MapsKt__MapsKt.getValue(baseLogParams9, "source_page");
                                } else {
                                    value = null;
                                }
                                jSONObjectLJIJI2.put("source_page", String.valueOf(value));
                            }
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI2);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        }
                        linkedHashMap.put(key, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    } else {
                        linkedHashMap.put(entry.getKey(), string);
                    }
                }
            }
        }
        c0dmu.LIZ.putAll(linkedHashMap);
        CommentLogParams logParams = param.getLogParams();
        if (logParams != null && (entranceInfo = logParams.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null && (itKeys = jSONObjectLJIJI.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                C0DMU.LIZIZ(c0dmu, next, jSONObjectLJIJI.optString(next));
            }
        }
        String pageName2 = param.getPageName();
        if (pageName2 != null && C337620D5h.LIZJ(pageName2)) {
            pageName = param.getPageName();
        } else {
            pageName = "comment_card";
        }
        C0DMU.LIZIZ(c0dmu, "page_name", pageName);
        C0DMU.LIZIZ(c0dmu, "product_id", param.getProductId());
        C0DMU.LIZIZ(c0dmu, "shop_id", param.getShopId());
        C0DMN.LIZ.getClass();
        C0DMU.LIZIZ(c0dmu, "comment_module", C0DMN.LIZIZ);
        C0DMU.LIZIZ(c0dmu, "with_same_comment", C0DMN.LIZJ);
        CommentLogParams logParams2 = param.getLogParams();
        if (logParams2 != null) {
            commentEntrance = logParams2.getCommentEntrance();
        } else {
            commentEntrance = null;
        }
        if (Intrinsics.areEqual(commentEntrance, "product_detail")) {
            if (param.getEnterClickTagItem().getId() == 1) {
                commentEntrance = "comment_detail";
            } else {
                commentEntrance = "comment_tag";
            }
        }
        C0DMU.LIZIZ(c0dmu, "comment_entrance", commentEntrance);
        C15UM c15um = C15UM.LIZ;
        CommentLogParams logParams3 = param.getLogParams();
        if (logParams3 != null) {
            sourcePage = logParams3.getSourcePage();
        } else {
            sourcePage = null;
        }
        c15um.getClass();
        if (TextUtils.equals(sourcePage, "search_result_card")) {
            searchId = C2399551Ipq.LIZIZ.getSearchId("ecommerce");
        }
        C0DMU.LIZIZ(c0dmu, "search_id", searchId);
        C0DMU.LIZIZ(c0dmu, "author_id", param.getAuthorId());
        C0DMU.LIZIZ(c0dmu, "top_comment_ids", String.valueOf(param.getTopCommentIds()));
        return c0dmu;
    }
}
