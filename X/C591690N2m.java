package X;

import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.CardOnShowMonitorAbility;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoBigCard;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0N2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591690N2m {
    public static final void LIZ(Map map, NativeVideoCard nativeVideoCard) {
        String resourceId;
        String productId;
        CommonData.Extra extra;
        String strRcPriorityFromProduct;
        CommonData.Product product;
        CommonData.CardCommon cardCommon;
        map.put("outflow_order", String.valueOf(ToolsKt.LJFF(nativeVideoCard)));
        VideoCardData videoCardData = nativeVideoCard.W;
        String str = "";
        if (videoCardData == null || (cardCommon = videoCardData.getCardCommon()) == null || (resourceId = cardCommon.getResourceId()) == null) {
            resourceId = "";
        }
        map.put("resource_id", resourceId);
        VideoCardData videoCardData2 = nativeVideoCard.W;
        if (videoCardData2 == null || (product = videoCardData2.getProduct()) == null || (productId = product.getProductId()) == null) {
            productId = "";
        }
        map.put("product_id", productId);
        map.put("tab_id", ToolsKt.LJIILL(nativeVideoCard));
        map.put("tab_name", ToolsKt.LJIILLIIL(nativeVideoCard));
        VideoCardData videoCardData3 = nativeVideoCard.W;
        if (videoCardData3 != null && (strRcPriorityFromProduct = videoCardData3.rcPriorityFromProduct()) != null) {
            str = strRcPriorityFromProduct;
        }
        map.put("recommend_info", str);
        map.put("request_id", ToolsKt.LJIIJ(nativeVideoCard));
        VideoCardData videoCardData4 = nativeVideoCard.W;
        if (videoCardData4 != null && (extra = videoCardData4.getExtra()) != null && Intrinsics.areEqual(extra.isLifeCard(), Boolean.TRUE)) {
            map.put("is_life", ProfileManager.VERSION);
        }
        ToolsKt.LJJIII(nativeVideoCard.getItemData(), map);
    }

    public static final void LIZLLL(NativeVideoCard nativeVideoCard, String str) {
        String itemId;
        C589820My1 c589820My1;
        String str2;
        VideoCardData.Video video;
        ECTrackDataVO trackData;
        List<ECExposureDataVO> list;
        CardOnShowMonitorAbility cardOnShowMonitorAbility;
        Intrinsics.checkNotNullParameter(nativeVideoCard, "<this>");
        ECHybridListItemVO itemData = nativeVideoCard.getItemData();
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (list = trackData.e) != null && !list.isEmpty()) {
            AbilityManager abilityManager = nativeVideoCard.getAbilityManager();
            if (abilityManager != null && (cardOnShowMonitorAbility = (CardOnShowMonitorAbility) abilityManager.getAbility(CardOnShowMonitorAbility.class)) != null) {
                cardOnShowMonitorAbility.HC(nativeVideoCard, ToolsKt.LJFF(nativeVideoCard), null, null);
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("ecom_type", UGCMonitor.TYPE_VIDEO);
        VideoCardData videoCardData = nativeVideoCard.W;
        if (videoCardData == null || (video = videoCardData.getVideo()) == null || (itemId = video.getItemId()) == null) {
            itemId = "";
        }
        linkedHashMap.put("group_id", itemId);
        linkedHashMap.put("btm_index", Integer.valueOf(ToolsKt.LJFF(nativeVideoCard) + 1));
        linkedHashMap.put("is_other_channel", "effective_ad");
        linkedHashMap.put("ecom_type_second", UGCMonitor.TYPE_VIDEO);
        linkedHashMap.put("bcm_description", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", UGCMonitor.TYPE_VIDEO)));
        ECHybridListItemVO itemData2 = nativeVideoCard.getItemData();
        if (itemData2 != null && (c589820My1 = itemData2.C) != null && (str2 = c589820My1.d) != null) {
            linkedHashMap.put("session_id", str2);
        }
        LIZ(linkedHashMap, nativeVideoCard);
        ToolsKt.LJIJJLI(nativeVideoCard, "click_ecom_card", str, linkedHashMap, new JSONObject().put("type", UGCMonitor.TYPE_VIDEO));
    }

    public static final void LJ(NativeVideoCard nativeVideoCard, String str) {
        String itemId;
        String id;
        String strRcPriorityFromProduct;
        String promotionId;
        CommonData.Product product;
        Integer commodityType;
        CommonData.Product product2;
        CommonData.User user;
        CommonData.User user2;
        VideoCardData.Video video;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str2 = ProfileManager.VERSION;
        linkedHashMap.put("is_auto_play", ProfileManager.VERSION);
        linkedHashMap.put("ecom_entrance_form", "cover_card");
        linkedHashMap.put("entrance_type", UGCMonitor.TYPE_VIDEO);
        VideoCardData videoCardData = nativeVideoCard.W;
        if (videoCardData == null || (video = videoCardData.getVideo()) == null || (itemId = video.getItemId()) == null) {
            itemId = "";
        }
        linkedHashMap.put("group_id", itemId);
        VideoCardData videoCardData2 = nativeVideoCard.W;
        if (videoCardData2 == null || (user2 = videoCardData2.getUser()) == null || (id = user2.getId()) == null) {
            id = "";
        }
        linkedHashMap.put("author_id", id);
        VideoCardData videoCardData3 = nativeVideoCard.W;
        if (videoCardData3 == null || (strRcPriorityFromProduct = videoCardData3.rcPriorityFromProduct()) == null) {
            strRcPriorityFromProduct = "";
        }
        linkedHashMap.put("recommend_info", strRcPriorityFromProduct);
        VideoCardData videoCardData4 = nativeVideoCard.W;
        int iIntValue = 0;
        if (videoCardData4 == null || (user = videoCardData4.getUser()) == null || !Intrinsics.areEqual(user.isFollowed(), Boolean.TRUE)) {
            str2 = "0";
        }
        linkedHashMap.put("follow_status", str2);
        VideoCardData videoCardData5 = nativeVideoCard.W;
        if (videoCardData5 == null || (product2 = videoCardData5.getProduct()) == null || (promotionId = product2.getPromotionId()) == null) {
            promotionId = "";
        }
        linkedHashMap.put("commodity_id", promotionId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        VideoCardData videoCardData6 = nativeVideoCard.W;
        if (videoCardData6 != null && (product = videoCardData6.getProduct()) != null && (commodityType = product.getCommodityType()) != null) {
            iIntValue = commodityType.intValue();
        }
        sb.append(iIntValue);
        linkedHashMap.put("commodity_type", StringBuilderCache.release(sb));
        LIZ(linkedHashMap, nativeVideoCard);
        ToolsKt.LJIJJLI(nativeVideoCard, str, null, linkedHashMap, null);
    }

    public static void LIZIZ(NativeVideoBigCard nativeVideoBigCard, int i, int i2, String errorMsg, int i3) throws JSONException {
        int i4;
        String id;
        String itemId;
        CommonData.Product product;
        String productId;
        VideoCardData.Video video;
        VideoCardData.Video video2;
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        String str = "";
        if ((i3 & 4) != 0) {
            errorMsg = "";
        }
        if ((i3 & 8) != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        Intrinsics.checkNotNullParameter(nativeVideoBigCard, "<this>");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        C0NFK c0nfk = C0NFK.LIZ;
        String str2 = nativeVideoBigCard.A;
        c0nfk.getClass();
        C0NFK.LJ(str2, jSONObject);
        jSONObject.put("type", "PLAYER_RESULT_LOG");
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("log_id", ToolsKt.LJIIJ(nativeVideoBigCard));
        if (i == 2) {
            jSONObject.put("error_msg", errorMsg);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("play_result", i);
        jSONObject2.put("t_start_time", nativeVideoBigCard.B);
        jSONObject2.put("t_first_frame_time", nativeVideoBigCard.C);
        jSONObject2.put("player_type", UGCMonitor.TYPE_VIDEO);
        VideoCardData videoCardData = nativeVideoBigCard.y;
        if (videoCardData == null || (video2 = videoCardData.getVideo()) == null || (id = video2.getId()) == null) {
            id = "";
        }
        jSONObject2.put("vid", id);
        VideoCardData videoCardData2 = nativeVideoBigCard.y;
        if (videoCardData2 == null || (video = videoCardData2.getVideo()) == null || (itemId = video.getItemId()) == null) {
            itemId = "";
        }
        jSONObject2.put("video_item_id", itemId);
        VideoCardData videoCardData3 = nativeVideoBigCard.y;
        if (videoCardData3 != null && (product = videoCardData3.getProduct()) != null && (productId = product.getProductId()) != null) {
            str = productId;
        }
        jSONObject2.put("product_id", str);
        jSONObject2.put("is_demotion", i4);
        if (i == 2) {
            jSONObject2.put("error_code", i2);
        }
        jSONObject.put("detail", jSONObject2);
        C589050Mwm.LIZIZ(C589050Mwm.LIZ, jSONObject, nativeVideoBigCard.p, false, 12);
    }

    public static void LIZJ(NativeVideoCard nativeVideoCard, int i, int i2, String errorMsg, int i3, int i4) {
        String id;
        String itemId;
        CommonData.Product product;
        String productId;
        VideoCardData.Video video;
        VideoCardData.Video video2;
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
        Intrinsics.checkNotNullParameter(nativeVideoCard, "<this>");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "PLAYER_RESULT_LOG");
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("log_id", ToolsKt.LJIIJ(nativeVideoCard));
        if (i == 2) {
            jSONObject.put("error_msg", errorMsg);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("play_result", i);
        jSONObject2.put("t_start_time", nativeVideoCard.P0);
        jSONObject2.put("t_first_frame_time", nativeVideoCard.V0);
        jSONObject2.put("player_type", UGCMonitor.TYPE_VIDEO);
        VideoCardData videoCardData = nativeVideoCard.W;
        if (videoCardData == null || (video2 = videoCardData.getVideo()) == null || (id = video2.getId()) == null) {
            id = "";
        }
        jSONObject2.put("vid", id);
        VideoCardData videoCardData2 = nativeVideoCard.W;
        if (videoCardData2 == null || (video = videoCardData2.getVideo()) == null || (itemId = video.getItemId()) == null) {
            itemId = "";
        }
        jSONObject2.put("video_item_id", itemId);
        VideoCardData videoCardData3 = nativeVideoCard.W;
        if (videoCardData3 != null && (product = videoCardData3.getProduct()) != null && (productId = product.getProductId()) != null) {
            str = productId;
        }
        jSONObject2.put("product_id", str);
        jSONObject2.put("is_demotion", i3);
        jSONObject2.putOpt("page_name", nativeVideoCard.v);
        jSONObject2.putOpt("enter_from", nativeVideoCard.w);
        if (i == 2) {
            jSONObject2.put("error_code", i2);
        }
        jSONObject.put("detail", jSONObject2);
        C589050Mwm.LIZIZ(C589050Mwm.LIZ, jSONObject, nativeVideoCard.r, false, 12);
    }
}
