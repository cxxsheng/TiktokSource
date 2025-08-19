package X;

import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveBigCard;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0N2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591700N2n {
    public static final void LJ(C591710N2o c591710N2o, String str, boolean z) {
        String str2;
        String roomId;
        String productId;
        CommonData.Product product;
        LiveCardData.Live live;
        Intrinsics.checkNotNullParameter(c591710N2o, "<this>");
        if (!z) {
            str2 = "show_live_mini";
        } else {
            str2 = "click_live_mini";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("ecom_type", "live");
        linkedHashMap.put("component_id", "82");
        linkedHashMap.put("module_name", "承接卡片");
        LiveCardData liveCardData = c591710N2o.y;
        if (liveCardData == null || (live = liveCardData.getLive()) == null || (roomId = live.getRoomId()) == null) {
            roomId = "";
        }
        linkedHashMap.put("room_id", roomId);
        LiveCardData liveCardData2 = c591710N2o.y;
        if (liveCardData2 == null || (product = liveCardData2.getProduct()) == null || (productId = product.getProductId()) == null) {
            productId = "";
        }
        linkedHashMap.put("product_id", productId);
        if (z) {
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("click_area", str);
        }
        ToolsKt.LJIJJLI(c591710N2o, str2, "c0697.d53208", linkedHashMap, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0428  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard r27, boolean r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C591700N2n.LIZLLL(com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard, boolean, java.lang.String):void");
    }

    public static void LIZ(BaseViewHolder baseViewHolder, LiveCardData liveCardData, VideoCardData videoCardData, int i) {
        String str;
        String id;
        String productId;
        String roomId;
        String productId2;
        if ((i & 1) != 0) {
            liveCardData = null;
        }
        if ((i & 2) != 0) {
            videoCardData = null;
        }
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("ecom_type", "live");
        linkedHashMap.put("component_id", "80");
        linkedHashMap.put("module_name", "承接卡片");
        if (liveCardData == null) {
            str = "";
        } else {
            LiveCardData.Live live = liveCardData.getLive();
            if (live == null || (roomId = live.getRoomId()) == null) {
                roomId = "";
            }
            linkedHashMap.put("room_id", roomId);
            CommonData.Product product = liveCardData.getProduct();
            if (product == null || (productId2 = product.getProductId()) == null) {
                productId2 = "";
            }
            linkedHashMap.put("product_id", productId2);
            str = "c9582.d6936";
        }
        if (videoCardData != null) {
            VideoCardData.Video video = videoCardData.getVideo();
            if (video == null || (id = video.getId()) == null) {
                id = "";
            }
            linkedHashMap.put("video_id", id);
            CommonData.Product product2 = videoCardData.getProduct();
            if (product2 == null || (productId = product2.getProductId()) == null) {
                productId = "";
            }
            linkedHashMap.put("product_id", productId);
            str = "c9582.d3197";
        }
        linkedHashMap.put("click_area", "");
        ToolsKt.LJIJJLI(baseViewHolder, "click_insert_card", str, linkedHashMap, null);
    }

    public static void LIZIZ(C591710N2o c591710N2o, int i, int i2, String errorMsg, int i3, int i4) {
        String roomId;
        CommonData.Product product;
        String productId;
        LiveCardData.Live live;
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        String str = "";
        if ((i4 & 4) != 0) {
            errorMsg = "";
        }
        if ((i4 & 8) != 0) {
            i3 = 1;
        }
        Intrinsics.checkNotNullParameter(c591710N2o, "<this>");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "PLAYER_RESULT_LOG");
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        if (i == 2) {
            jSONObject.put("error_msg", errorMsg);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("play_result", i);
        jSONObject2.putOpt("t_state_change_time", c591710N2o.C);
        jSONObject2.put("t_start_time", c591710N2o.D);
        jSONObject2.put("t_first_frame_time", c591710N2o.E);
        jSONObject2.put("player_type", "live");
        LiveCardData liveCardData = c591710N2o.y;
        if (liveCardData == null || (live = liveCardData.getLive()) == null || (roomId = live.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject2.put("room_id", roomId);
        LiveCardData liveCardData2 = c591710N2o.y;
        if (liveCardData2 != null && (product = liveCardData2.getProduct()) != null && (productId = product.getProductId()) != null) {
            str = productId;
        }
        jSONObject2.put("product_id", str);
        jSONObject2.put("is_demotion", i3);
        jSONObject2.putOpt("page_name", c591710N2o.v);
        jSONObject2.putOpt("enter_from", c591710N2o.w);
        if (i == 2) {
            jSONObject2.put("error_code", i2);
        }
        jSONObject.put("detail", jSONObject2);
        jSONObject.put("log_id", ToolsKt.LJIIJ(c591710N2o));
        C589050Mwm.LIZIZ(C589050Mwm.LIZ, jSONObject, c591710N2o.s, false, 12);
    }

    public static void LIZJ(NativeLiveBigCard nativeLiveBigCard, int i, int i2, String errorMsg, int i3, int i4) {
        String roomId;
        CommonData.Product product;
        String productId;
        LiveCardData.Live live;
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        String str = "";
        if ((i4 & 4) != 0) {
            errorMsg = "";
        }
        if ((i4 & 8) != 0) {
            i3 = 1;
        }
        Intrinsics.checkNotNullParameter(nativeLiveBigCard, "<this>");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "PLAYER_RESULT_LOG");
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        if (i == 2) {
            jSONObject.put("error_msg", errorMsg);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("play_result", i);
        jSONObject2.putOpt("t_state_change_time", nativeLiveBigCard.C);
        jSONObject2.put("t_start_time", nativeLiveBigCard.D);
        jSONObject2.put("t_first_frame_time", nativeLiveBigCard.E);
        jSONObject2.put("player_type", "live");
        LiveCardData liveCardData = nativeLiveBigCard.y;
        if (liveCardData == null || (live = liveCardData.getLive()) == null || (roomId = live.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject2.put("room_id", roomId);
        LiveCardData liveCardData2 = nativeLiveBigCard.y;
        if (liveCardData2 != null && (product = liveCardData2.getProduct()) != null && (productId = product.getProductId()) != null) {
            str = productId;
        }
        jSONObject2.put("product_id", str);
        jSONObject2.put("is_demotion", i3);
        if (i == 2) {
            jSONObject2.put("error_code", i2);
        }
        jSONObject.put("detail", jSONObject2);
        jSONObject.put("log_id", ToolsKt.LJIIJ(nativeLiveBigCard));
        C0NFK c0nfk = C0NFK.LIZ;
        String str2 = nativeLiveBigCard.P;
        c0nfk.getClass();
        C0NFK.LJ(str2, jSONObject);
        C589050Mwm.LIZIZ(C589050Mwm.LIZ, jSONObject, nativeLiveBigCard.s, false, 12);
    }
}
