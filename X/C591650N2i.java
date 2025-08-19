package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.Extra;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.FlexibleNativeCardData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.Product;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591650N2i {
    public static final Map<String, Object> LIZ(BaseViewHolder baseViewHolder) {
        String productId;
        Extra extra;
        Product product;
        String roomId;
        String id;
        CommonData.CardCommon cardCommon;
        CommonData.Product product2;
        CommonData.User user;
        LiveCardData.Live live;
        String resourceId;
        ECTrackDataVO trackData;
        Map<String, ? extends Object> map;
        String itemId;
        CommonData.Product product3;
        VideoCardData.Video video;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        String recommendInfo = null;
        if (baseViewHolder instanceof NativeVideoCard) {
            NativeVideoCard nativeVideoCard = (NativeVideoCard) baseViewHolder;
            VideoCardData videoCardData = nativeVideoCard.W;
            if (videoCardData == null || (video = videoCardData.getVideo()) == null || (itemId = video.getItemId()) == null) {
                itemId = "";
            }
            linkedHashMap.put("groupId", itemId);
            linkedHashMap.put("ecomType", UGCMonitor.TYPE_VIDEO);
            VideoCardData videoCardData2 = nativeVideoCard.W;
            if (videoCardData2 != null && (product3 = videoCardData2.getProduct()) != null) {
                productId = product3.getProductId();
            } else {
                productId = null;
            }
            VideoCardData videoCardData3 = nativeVideoCard.W;
            if (videoCardData3 != null) {
                recommendInfo = videoCardData3.rcPriorityFromProduct();
            }
            VideoCardData videoCardData4 = nativeVideoCard.W;
            if (videoCardData4 != null) {
                cardCommon = videoCardData4.getCardCommon();
                if (cardCommon != null || (resourceId = cardCommon.getResourceId()) == null) {
                }
            }
            resourceId = "";
        } else {
            if (baseViewHolder instanceof C591710N2o) {
                C591710N2o c591710N2o = (C591710N2o) baseViewHolder;
                LiveCardData liveCardData = c591710N2o.y;
                if (liveCardData == null || (live = liveCardData.getLive()) == null || (roomId = live.getRoomId()) == null) {
                    roomId = "";
                }
                linkedHashMap.put("roomId", roomId);
                LiveCardData liveCardData2 = c591710N2o.y;
                if (liveCardData2 == null || (user = liveCardData2.getUser()) == null || (id = user.getId()) == null) {
                    id = "";
                }
                linkedHashMap.put("anchorId", id);
                linkedHashMap.put("ecomType", "live");
                LiveCardData liveCardData3 = c591710N2o.y;
                if (liveCardData3 != null && (product2 = liveCardData3.getProduct()) != null) {
                    productId = product2.getProductId();
                } else {
                    productId = null;
                }
                LiveCardData liveCardData4 = c591710N2o.y;
                if (liveCardData4 != null) {
                    recommendInfo = liveCardData4.rcPriorityFromProduct();
                }
                LiveCardData liveCardData5 = c591710N2o.y;
                if (liveCardData5 != null) {
                    cardCommon = liveCardData5.getCardCommon();
                    if (cardCommon != null) {
                    }
                }
            } else if (baseViewHolder instanceof C0N1M) {
                linkedHashMap.put("ecomType", "product");
                ECMallFlexibleNativeCard eCMallFlexibleNativeCard = (ECMallFlexibleNativeCard) baseViewHolder;
                FlexibleNativeCardData flexibleNativeCardData = eCMallFlexibleNativeCard.f7171t;
                if (flexibleNativeCardData == null || (product = flexibleNativeCardData.getProduct()) == null || (productId = product.getProductId()) == null) {
                    productId = "";
                }
                FlexibleNativeCardData flexibleNativeCardData2 = eCMallFlexibleNativeCard.f7171t;
                if (flexibleNativeCardData2 == null || (extra = flexibleNativeCardData2.getExtra()) == null || (recommendInfo = extra.getRecommendInfo()) == null) {
                    recommendInfo = "";
                }
            } else {
                productId = null;
            }
            resourceId = "";
        }
        linkedHashMap.put("resourceId", resourceId);
        if (productId == null) {
            productId = "";
        }
        linkedHashMap.put("productId", productId);
        if (recommendInfo != null) {
            str = recommendInfo;
        }
        linkedHashMap.put("recommendInfo", str);
        linkedHashMap.put("index", Integer.valueOf(ToolsKt.LJFF(baseViewHolder)));
        linkedHashMap.put("logId", ToolsKt.LJIIJ(baseViewHolder));
        linkedHashMap.put("tabId", ToolsKt.LJIILL(baseViewHolder));
        linkedHashMap.put("tabName", ToolsKt.LJIILLIIL(baseViewHolder));
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (map = trackData.f) != null) {
            linkedHashMap.putAll(map);
        }
        return linkedHashMap;
    }

    public static final Map<String, Object> LIZIZ(BaseViewHolder baseViewHolder, FeedbackData feedbackData) {
        String productId;
        int size;
        Extra extra;
        Product product;
        FeedbackData.NegFeedbackElement type2;
        Integer firstPageLimit;
        FeedbackData.NegFeedbackElement type22;
        List<FeedbackData.Item> items;
        int size2;
        String roomId;
        String id;
        CommonData.CardCommon cardCommon;
        CommonData.Product product2;
        CommonData.User user;
        LiveCardData.Live live;
        FeedbackData.NegFeedbackElement type1;
        Integer firstPageLimit2;
        FeedbackData.NegFeedbackElement type12;
        List<FeedbackData.Item> items2;
        String resourceId;
        ECTrackDataVO trackData;
        Map<String, ? extends Object> map;
        int size3;
        String itemId;
        CommonData.Product product3;
        VideoCardData.Video video;
        FeedbackData.NegFeedbackElement type4;
        Integer firstPageLimit3;
        FeedbackData.NegFeedbackElement type42;
        List<FeedbackData.Item> items3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = baseViewHolder instanceof NativeVideoCard;
        String str = ProfileManager.VERSION;
        String str2 = "";
        int iIntValue = 0;
        String recommendInfo = null;
        if (z) {
            FeedbackData.NegFeedbackStyles negFeedbackStyles = feedbackData.getNegFeedbackStyles();
            if (negFeedbackStyles != null && (type42 = negFeedbackStyles.getType4()) != null && (items3 = type42.getItems()) != null) {
                size3 = items3.size();
            } else {
                size3 = 0;
            }
            FeedbackData.NegFeedbackStyles negFeedbackStyles2 = feedbackData.getNegFeedbackStyles();
            if (negFeedbackStyles2 != null && (type4 = negFeedbackStyles2.getType4()) != null && (firstPageLimit3 = type4.getFirstPageLimit()) != null) {
                iIntValue = firstPageLimit3.intValue();
            }
            if (size3 <= iIntValue) {
                str = "0";
            }
            linkedHashMap.put("with_more", str);
            NativeVideoCard nativeVideoCard = (NativeVideoCard) baseViewHolder;
            VideoCardData videoCardData = nativeVideoCard.W;
            if (videoCardData == null || (video = videoCardData.getVideo()) == null || (itemId = video.getItemId()) == null) {
                itemId = "";
            }
            linkedHashMap.put("group_id", itemId);
            linkedHashMap.put("ecom_type", UGCMonitor.TYPE_VIDEO);
            VideoCardData videoCardData2 = nativeVideoCard.W;
            if (videoCardData2 != null && (product3 = videoCardData2.getProduct()) != null) {
                productId = product3.getProductId();
            } else {
                productId = null;
            }
            VideoCardData videoCardData3 = nativeVideoCard.W;
            if (videoCardData3 != null) {
                recommendInfo = videoCardData3.rcPriorityFromProduct();
            }
            VideoCardData videoCardData4 = nativeVideoCard.W;
            if (videoCardData4 != null) {
                cardCommon = videoCardData4.getCardCommon();
                if (cardCommon != null || (resourceId = cardCommon.getResourceId()) == null) {
                }
            }
            resourceId = "";
        } else {
            if (baseViewHolder instanceof C591710N2o) {
                FeedbackData.NegFeedbackStyles negFeedbackStyles3 = feedbackData.getNegFeedbackStyles();
                if (negFeedbackStyles3 != null && (type12 = negFeedbackStyles3.getType1()) != null && (items2 = type12.getItems()) != null) {
                    size2 = items2.size();
                } else {
                    size2 = 0;
                }
                FeedbackData.NegFeedbackStyles negFeedbackStyles4 = feedbackData.getNegFeedbackStyles();
                if (negFeedbackStyles4 != null && (type1 = negFeedbackStyles4.getType1()) != null && (firstPageLimit2 = type1.getFirstPageLimit()) != null) {
                    iIntValue = firstPageLimit2.intValue();
                }
                if (size2 <= iIntValue) {
                    str = "0";
                }
                linkedHashMap.put("with_more", str);
                C591710N2o c591710N2o = (C591710N2o) baseViewHolder;
                LiveCardData liveCardData = c591710N2o.y;
                if (liveCardData == null || (live = liveCardData.getLive()) == null || (roomId = live.getRoomId()) == null) {
                    roomId = "";
                }
                linkedHashMap.put("room_id", roomId);
                LiveCardData liveCardData2 = c591710N2o.y;
                if (liveCardData2 == null || (user = liveCardData2.getUser()) == null || (id = user.getId()) == null) {
                    id = "";
                }
                linkedHashMap.put("anchor_id", id);
                linkedHashMap.put("ecom_type", "live");
                LiveCardData liveCardData3 = c591710N2o.y;
                if (liveCardData3 != null && (product2 = liveCardData3.getProduct()) != null) {
                    productId = product2.getProductId();
                } else {
                    productId = null;
                }
                LiveCardData liveCardData4 = c591710N2o.y;
                if (liveCardData4 != null) {
                    recommendInfo = liveCardData4.rcPriorityFromProduct();
                }
                LiveCardData liveCardData5 = c591710N2o.y;
                if (liveCardData5 != null) {
                    cardCommon = liveCardData5.getCardCommon();
                    if (cardCommon != null) {
                    }
                }
            } else if (baseViewHolder instanceof C0N1M) {
                linkedHashMap.put("ecom_type", "product");
                FeedbackData.NegFeedbackStyles negFeedbackStyles5 = feedbackData.getNegFeedbackStyles();
                if (negFeedbackStyles5 != null && (type22 = negFeedbackStyles5.getType2()) != null && (items = type22.getItems()) != null) {
                    size = items.size();
                } else {
                    size = 0;
                }
                FeedbackData.NegFeedbackStyles negFeedbackStyles6 = feedbackData.getNegFeedbackStyles();
                if (negFeedbackStyles6 != null && (type2 = negFeedbackStyles6.getType2()) != null && (firstPageLimit = type2.getFirstPageLimit()) != null) {
                    iIntValue = firstPageLimit.intValue();
                }
                if (size <= iIntValue) {
                    str = "0";
                }
                linkedHashMap.put("with_more", str);
                ECMallFlexibleNativeCard eCMallFlexibleNativeCard = (ECMallFlexibleNativeCard) baseViewHolder;
                FlexibleNativeCardData flexibleNativeCardData = eCMallFlexibleNativeCard.f7171t;
                if (flexibleNativeCardData == null || (product = flexibleNativeCardData.getProduct()) == null || (productId = product.getProductId()) == null) {
                    productId = "";
                }
                FlexibleNativeCardData flexibleNativeCardData2 = eCMallFlexibleNativeCard.f7171t;
                if (flexibleNativeCardData2 == null || (extra = flexibleNativeCardData2.getExtra()) == null || (recommendInfo = extra.getRecommendInfo()) == null) {
                    recommendInfo = "";
                }
            } else {
                productId = null;
            }
            resourceId = "";
        }
        linkedHashMap.put("resource_id", resourceId);
        if (productId == null) {
            productId = "";
        }
        linkedHashMap.put("product_id", productId);
        if (recommendInfo != null) {
            str2 = recommendInfo;
        }
        linkedHashMap.put("recommend_info", str2);
        linkedHashMap.put("enter_method", "long_press");
        linkedHashMap.put("outflow_order", Integer.valueOf(ToolsKt.LJFF(baseViewHolder)));
        linkedHashMap.put("btm_index", Integer.valueOf(ToolsKt.LJFF(baseViewHolder) + 1));
        linkedHashMap.put("request_id", ToolsKt.LJIIJ(baseViewHolder));
        linkedHashMap.put("tab_id", ToolsKt.LJIILL(baseViewHolder));
        linkedHashMap.put("tab_name", ToolsKt.LJIILLIIL(baseViewHolder));
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (map = trackData.f) != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        return linkedHashMap;
    }

    public static final void LIZLLL(BaseViewHolder baseViewHolder, FeedbackData feedbackData, String closeType) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Map<String, Object> mapLIZIZ = LIZIZ(baseViewHolder, feedbackData);
        mapLIZIZ.put("close_type", closeType);
        ToolsKt.LJIJJLI(baseViewHolder, "close_ecom_dislike", null, mapLIZIZ, null);
    }

    public static final void LIZJ(BaseViewHolder baseViewHolder, FeedbackData feedbackData, String clickArea, FeedbackData.Item item) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Map<String, Object> mapLIZIZ = LIZIZ(baseViewHolder, feedbackData);
        mapLIZIZ.put("click_area", clickArea);
        if (item != null && item.getType() != null) {
            mapLIZIZ.put("confirm_content", item.getType().toString());
            String text = item.getText();
            if (text == null) {
                text = "";
            }
            mapLIZIZ.put("confirm_content_text", text);
        }
        ToolsKt.LJIJJLI(baseViewHolder, "click_ecom_dislike", "c9582.d09069", mapLIZIZ, null);
    }
}
