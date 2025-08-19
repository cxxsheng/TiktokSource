package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189240gwZ {
    public static final /* synthetic */ C1189240gwZ LIZ = new C1189240gwZ();

    public static HashMap LIZ(C1189250gwa params) {
        String str;
        C1189230gwY c1189230gwY;
        String uri;
        int iIntValue;
        Integer height;
        Integer width;
        Intrinsics.checkNotNullParameter(params, "params");
        Pair[] pairArr = new Pair[15];
        pairArr[0] = TuplesKt.to("_client_request_rank", Integer.valueOf(params.LIZ));
        pairArr[1] = TuplesKt.to("keyword", params.LIZIZ);
        pairArr[2] = TuplesKt.to("enter_from", params.LIZLLL);
        pairArr[3] = TuplesKt.to("cursor", 0);
        pairArr[4] = TuplesKt.to("ai_page_type", "ai_chat");
        pairArr[5] = TuplesKt.to("search_scene", "douyin_search");
        pairArr[6] = TuplesKt.to("token", "search");
        pairArr[7] = TuplesKt.to("search_channel", "aweme_ai_chat");
        pairArr[8] = TuplesKt.to("ai_chat_message_use_lynx", 1);
        pairArr[9] = TuplesKt.to("ai_chat_message_use_native", Integer.valueOf(C1189260gwb.LIZ ? 1 : 0));
        pairArr[10] = TuplesKt.to("need_integration_card", 1);
        pairArr[11] = TuplesKt.to("is_new_framework_v2", Integer.valueOf(C942103fU.LIZ ? 1 : 0));
        pairArr[12] = TuplesKt.to("is_hubble_use_sse", Integer.valueOf(C867790XuI.LIZ() ? 1 : 0));
        pairArr[13] = TuplesKt.to("is_new_search_history_framework", Integer.valueOf(C3183015e.LIZ() ? 1 : 0));
        if (C228900nk.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[14] = TuplesKt.to("need_follow_up_input_copilot", str);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (StringExtKt.isNotNullOrEmpty(params.LJ)) {
            String str2 = params.LJ;
            Intrinsics.checkNotNull(str2);
            mapHashMapOf.put("client_server_extra", str2);
        }
        String str3 = params.LJII;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            mapHashMapOf.put("ai_search_enter_from_group_id", str3);
        }
        String str4 = params.LJIIIIZZ;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            mapHashMapOf.put("enter_from_second", str4);
        }
        C1200360hEV c1200360hEV = params.LJIIIZ;
        if (c1200360hEV != null) {
            UrlModel urlModel = c1200360hEV.LIZIZ;
            if (urlModel == null || (uri = urlModel.getUri()) == null) {
                uri = "";
            }
            mapHashMapOf.put("image_uri", uri);
            UrlModel urlModel2 = c1200360hEV.LIZIZ;
            int iIntValue2 = 120;
            if (urlModel2 != null && (width = urlModel2.getWidth()) != null) {
                iIntValue = width.intValue();
            } else {
                iIntValue = 120;
            }
            mapHashMapOf.put("image_width", Integer.valueOf(iIntValue));
            UrlModel urlModel3 = c1200360hEV.LIZIZ;
            if (urlModel3 != null && (height = urlModel3.getHeight()) != null) {
                iIntValue2 = height.intValue();
            }
            mapHashMapOf.put("image_height", Integer.valueOf(iIntValue2));
        }
        if (C099T.LIZ() && (c1189230gwY = params.LJIIJ) != null) {
            mapHashMapOf.put("enable_ai_search_deep_think", Boolean.valueOf(c1189230gwY.LIZ));
            mapHashMapOf.put("ai_search_deep_think_model_name", c1189230gwY.LIZIZ);
            mapHashMapOf.put("ai_search_deep_think_network_mode", Integer.valueOf(c1189230gwY.LIZJ));
        }
        Map<String, Object> map = params.LJFF;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                mapHashMapOf.put(entry.getKey(), entry.getValue());
            }
        }
        String str5 = params.LJIIJJI;
        if (str5 != null) {
            mapHashMapOf.put("external_content_id", str5);
        }
        if (C227900na.LIZ) {
            mapHashMapOf.put("biz_config_priority_in_deep_mode", 1);
        }
        String str6 = params.LIZJ;
        if (str6 != null && str6.length() != 0) {
            mapHashMapOf.put("search_source", str6);
        }
        return mapHashMapOf;
    }
}
