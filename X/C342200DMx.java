package X;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import com.bytedance.android.ec.model.response.anchorv3.SalesInfoStruct;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCardUser;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.android.shopping.model.FeedCardRecReason;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342200DMx extends C342210DMy {
    public final Set<FeedCard> b = new LinkedHashSet();
    public final Set<MixedFeedCard> c = new LinkedHashSet();

    public final boolean LJ(FeedCard feedCard) {
        if (feedCard != null && !this.b.contains(feedCard)) {
            this.b.add(feedCard);
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ(int i) {
        doEventAction("ecom_card_slide_down", TuplesKt.to("inflow_order", Integer.valueOf(i)));
    }

    public final void LJIIIZ(int i) {
        doEventAction("ecom_card_slide_up", TuplesKt.to("inflow_order", Integer.valueOf(i)));
    }

    public final void LJIIJJI(BtmItemBuilder btmItemBuilder) {
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inflow_order", 0), TuplesKt.to("list_type", "big_card"));
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("show_cart_entrance", mapMutableMapOf);
    }

    public final void LJIIZILJ(int i, BtmItemBuilder btmItemBuilder) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("inflow_order", Integer.valueOf(i));
        C342290DNg.LIZIZ(linkedHashMap, btmItemBuilder);
        LIZIZ("show_ecom_inflow_card", linkedHashMap);
    }

    public final void LJIJI(long j, String str) {
        doEventAction("ecom_product_inflow_stay_time", TuplesKt.to("duration", Long.valueOf(j)), TuplesKt.to("product_id", str));
    }

    public final void LJIIJ(int i, BtmItemBuilder btmItemBuilder) {
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inflow_order", Integer.valueOf(i)), TuplesKt.to("list_type", "big_card"));
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("click_cart_entrance", mapMutableMapOf);
    }

    public final void LJIJ(FeedCard feedCard, BtmItemBuilder btmItemBuilder) {
        if (feedCard != null && feedCard.getLive() != null) {
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", "order_center"), TuplesKt.to("enter_method", "inflow"), TuplesKt.to("inflow_order", -1));
            C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
            LIZIZ("livesdk_live_show", mapMutableMapOf);
        }
    }

    public final void LJIILLIIL(int i, String str, BtmItemBuilder btmItemBuilder) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("inflow_order", Integer.valueOf(i));
        linkedHashMap.put("click_area", str);
        C342290DNg.LIZIZ(linkedHashMap, btmItemBuilder);
        LIZIZ("click_ecom_inflow_card", linkedHashMap);
    }

    public final void LJII(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[3];
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[1] = TuplesKt.to("request_id", strLIZ);
        pairArr[2] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("show_add_to_cart", mapMutableMapOf);
    }

    public final void LJIIL(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[3];
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[1] = TuplesKt.to("request_id", strLIZ);
        pairArr[2] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("click_wish_button", mapMutableMapOf);
        LJIILLIIL(i, "收藏", btmItemBuilder);
    }

    public final void LJIILIIL(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String strLIZ;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        C342030DMg respExtra;
        Pair[] pairArr = new Pair[3];
        String productId = null;
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        } else {
            strLIZ = null;
        }
        pairArr[0] = TuplesKt.to("request_id", strLIZ);
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        pairArr[2] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("show_wish_button", mapMutableMapOf);
    }

    public final void LJIILJJIL(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[3];
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[1] = TuplesKt.to("request_id", strLIZ);
        pairArr[2] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("click_comment_button", mapMutableMapOf);
        LJIILLIIL(i, "看评价", btmItemBuilder);
    }

    public final void LJIILL(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[3];
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[1] = TuplesKt.to("request_id", strLIZ);
        pairArr[2] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("show_comment_button", mapMutableMapOf);
    }

    public final void LJJI(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[2] = TuplesKt.to("request_id", strLIZ);
        pairArr[3] = TuplesKt.to("share_content", "product_detail");
        pairArr[4] = TuplesKt.to("share_action_type", "click");
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("ecom_share_button_click", mapMutableMapOf);
        LJIILLIIL(i, "分享", btmItemBuilder);
    }

    public final void LJJIFFI(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[3];
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[1] = TuplesKt.to("request_id", strLIZ);
        pairArr[2] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("ecom_share_button_show", mapMutableMapOf);
    }

    public final void LJJIII(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[3];
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[1] = TuplesKt.to("request_id", strLIZ);
        pairArr[2] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("click_store_entrance", mapMutableMapOf);
        LJIILLIIL(i, "进店", btmItemBuilder);
    }

    public final void LJJIIJ(int i, BtmItemBuilder btmItemBuilder, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[2] = TuplesKt.to("request_id", strLIZ);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("show_store_entrance", mapMutableMapOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(int r12, com.bytedance.android.btm.api.model.BtmItemBuilder r13, com.bytedance.android.shopping.inflow.product.model.FeedCard r14) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C342200DMx.LJJ(int, com.bytedance.android.btm.api.model.BtmItemBuilder, com.bytedance.android.shopping.inflow.product.model.FeedCard):void");
    }

    public final void LJJII(int i, int i2, boolean z, BtmItemBuilder btmItemBuilder) {
        String str;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("item_order", Integer.valueOf(i));
        pairArr[1] = TuplesKt.to("inflow_order", Integer.valueOf(i2));
        if (z) {
            str = "default";
        } else {
            str = "slide";
        }
        pairArr[2] = TuplesKt.to("slide_type", str);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("slide_product_big_picture", mapMutableMapOf);
    }

    public final void LJFF(int i, BtmItemBuilder btmItemBuilder, JSONObject jSONObject, FeedCard feedCard) {
        String productId;
        C342030DMg respExtra;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        String strLIZ = null;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        if (feedCard != null && (respExtra = feedCard.getRespExtra()) != null) {
            strLIZ = respExtra.LIZ();
        }
        pairArr[2] = TuplesKt.to("request_id", strLIZ);
        pairArr[3] = TuplesKt.to("entrance_info", jSONObject);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
        LIZIZ("click_add_to_cart", mapMutableMapOf);
        LJIILLIIL(i, "加购", btmItemBuilder);
    }

    public final void LJIJJ(FeedCard feedCard, InFeedParams inFeedParams, int i, BtmItemBuilder btmItemBuilder) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String sourcePage;
        String recommendInfo;
        String strLIZ;
        String typeName;
        String iconName;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        String status;
        FeedCardRecReason recReason;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            String productId = null;
            if (inFeedParams != null) {
                sourcePage = inFeedParams.getSourcePage();
            } else {
                sourcePage = null;
            }
            String str = "";
            if (sourcePage == null) {
                sourcePage = "";
            }
            FeedCardProduct product3 = feedCard.getProduct();
            if (product3 != null) {
                recommendInfo = product3.getRecommendInfo();
            } else {
                recommendInfo = null;
            }
            C342030DMg respExtra = feedCard.getRespExtra();
            if (respExtra != null) {
                strLIZ = respExtra.LIZ();
            } else {
                strLIZ = null;
            }
            FeedCardProduct product4 = feedCard.getProduct();
            if (product4 != null && (recReason = product4.getRecReason()) != null) {
                typeName = recReason.getTypeName();
            } else {
                typeName = null;
            }
            FeedCardProduct product5 = feedCard.getProduct();
            if (product5 != null) {
                iconName = product5.getIconName();
            } else {
                iconName = null;
            }
            Pair[] pairArr = new Pair[11];
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            }
            pairArr[0] = TuplesKt.to("product_id", productId);
            pairArr[1] = TuplesKt.to("recommend_info", recommendInfo);
            pairArr[2] = TuplesKt.to("request_id", strLIZ);
            pairArr[3] = TuplesKt.to("reason_type", typeName);
            pairArr[4] = TuplesKt.to("inflow_order", String.valueOf(i));
            pairArr[5] = TuplesKt.to("with_coupon", C338630D9e.LIZIZ(product2));
            pairArr[6] = TuplesKt.to("label_name", iconName);
            pairArr[7] = TuplesKt.to("ecom_type", "product");
            pairArr[8] = TuplesKt.to("carrier_type", "full_screen_card");
            pairArr[9] = TuplesKt.to("product_source_page", sourcePage);
            PromotionProductPrivilegesStruct privilegeInfo = product2.getPrivilegeInfo();
            if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null && (status = PromotionDepositPresaleActivityKt.getStatus(depositPresaleActivity)) != null) {
                str = status;
            }
            pairArr[10] = TuplesKt.to("campaign_sub_type", str);
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
            LIZIZ("presell_reserve_success_click", mapMutableMapOf);
        }
    }

    public final void LJIJJLI(FeedCard feedCard, InFeedParams inFeedParams, int i, BtmItemBuilder btmItemBuilder) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String sourcePage;
        String recommendInfo;
        String strLIZ;
        String typeName;
        String iconName;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        String status;
        FeedCardRecReason recReason;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            String productId = null;
            if (inFeedParams != null) {
                sourcePage = inFeedParams.getSourcePage();
            } else {
                sourcePage = null;
            }
            String str = "";
            if (sourcePage == null) {
                sourcePage = "";
            }
            FeedCardProduct product3 = feedCard.getProduct();
            if (product3 != null) {
                recommendInfo = product3.getRecommendInfo();
            } else {
                recommendInfo = null;
            }
            C342030DMg respExtra = feedCard.getRespExtra();
            if (respExtra != null) {
                strLIZ = respExtra.LIZ();
            } else {
                strLIZ = null;
            }
            FeedCardProduct product4 = feedCard.getProduct();
            if (product4 != null && (recReason = product4.getRecReason()) != null) {
                typeName = recReason.getTypeName();
            } else {
                typeName = null;
            }
            FeedCardProduct product5 = feedCard.getProduct();
            if (product5 != null) {
                iconName = product5.getIconName();
            } else {
                iconName = null;
            }
            Pair[] pairArr = new Pair[11];
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            }
            pairArr[0] = TuplesKt.to("product_id", productId);
            pairArr[1] = TuplesKt.to("recommend_info", recommendInfo);
            pairArr[2] = TuplesKt.to("request_id", strLIZ);
            pairArr[3] = TuplesKt.to("reason_type", typeName);
            pairArr[4] = TuplesKt.to("inflow_order", String.valueOf(i));
            pairArr[5] = TuplesKt.to("with_coupon", C338630D9e.LIZIZ(product2));
            pairArr[6] = TuplesKt.to("label_name", iconName);
            pairArr[7] = TuplesKt.to("ecom_type", "product");
            pairArr[8] = TuplesKt.to("carrier_type", "full_screen_card");
            pairArr[9] = TuplesKt.to("product_source_page", sourcePage);
            PromotionProductPrivilegesStruct privilegeInfo = product2.getPrivilegeInfo();
            if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null && (status = PromotionDepositPresaleActivityKt.getStatus(depositPresaleActivity)) != null) {
                str = status;
            }
            pairArr[10] = TuplesKt.to("campaign_sub_type", str);
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
            LIZIZ("presell_reserve_success_show", mapMutableMapOf);
        }
    }

    public final void LJIL(FeedCard feedCard, int i, boolean z, String str, BtmItemBuilder btmItemBuilder) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String recommendInfo;
        String strLIZ;
        String typeName;
        String str2;
        String str3;
        String productId;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String promotionId;
        Integer promotionSource;
        SalesInfoStruct salesInfo;
        Integer type;
        C341330DJo c341330DJoLIZLLL;
        JSONObject jSONObject;
        PromotionProductActivitiesStruct activities;
        PromotionSubsidizedActivity subsidizedActivity;
        Integer type2;
        FeedCardRecReason recReason;
        String clickArea = str;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            FeedCardProduct product3 = feedCard.getProduct();
            String str4 = null;
            if (product3 != null) {
                recommendInfo = product3.getRecommendInfo();
            } else {
                recommendInfo = null;
            }
            C342030DMg respExtra = feedCard.getRespExtra();
            if (respExtra != null) {
                strLIZ = respExtra.LIZ();
            } else {
                strLIZ = null;
            }
            FeedCardProduct product4 = feedCard.getProduct();
            if (product4 != null && (recReason = product4.getRecReason()) != null) {
                typeName = recReason.getTypeName();
            } else {
                typeName = null;
            }
            PromotionProductPrivilegesStruct privilegeInfo = product2.getPrivilegeInfo();
            int i2 = 0;
            if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (subsidizedActivity = activities.getSubsidizedActivity()) != null && (type2 = subsidizedActivity.getType()) != null && type2.intValue() == 1) {
                str2 = "explosive_subsidy";
            } else {
                str2 = null;
            }
            if (z) {
                str3 = "full_screen_card";
            } else {
                str3 = null;
            }
            Pair[] pairArr = new Pair[14];
            pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            pairArr[1] = TuplesKt.to("product_id", productId);
            C0DQ7 productV2 = feedCard.getProductV2();
            if (productV2 != null && (c341330DJoLIZLLL = productV2.LIZLLL()) != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(c341330DJoLIZLLL)) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            pairArr[2] = TuplesKt.to("price_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            pairArr[3] = TuplesKt.to("recommend_info", recommendInfo);
            pairArr[4] = TuplesKt.to("request_id", strLIZ);
            pairArr[5] = TuplesKt.to("reason_type", typeName);
            PromotionProductBaseStruct baseInfo2 = product2.getBaseInfo();
            if (baseInfo2 != null) {
                promotionId = baseInfo2.getPromotionId();
            } else {
                promotionId = null;
            }
            pairArr[6] = TuplesKt.to("commodity_id", promotionId);
            PromotionProductBaseStruct baseInfo3 = product2.getBaseInfo();
            if (baseInfo3 != null) {
                promotionSource = baseInfo3.getPromotionSource();
            } else {
                promotionSource = null;
            }
            pairArr[7] = TuplesKt.to("commodity_type", promotionSource);
            pairArr[8] = TuplesKt.to("promotion_message_bar", C338690D9k.LIZ(product2));
            PromotionProductBaseStruct baseInfo4 = product2.getBaseInfo();
            if (baseInfo4 != null && (salesInfo = baseInfo4.getSalesInfo()) != null && (type = salesInfo.getType()) != null) {
                int iIntValue = type.intValue();
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        str4 = "repeat";
                    }
                } else {
                    str4 = "sales";
                }
            }
            pairArr[9] = TuplesKt.to("num_label_type", str4);
            pairArr[10] = TuplesKt.to("subside_type", str2);
            pairArr[11] = TuplesKt.to("carrier_type", str3);
            pairArr[12] = TuplesKt.to("list_type", "big_card");
            FeedCardUser user = feedCard.getUser();
            if (user != null && user.isLive()) {
                i2 = 1;
            }
            pairArr[13] = TuplesKt.to("is_live_product", Integer.valueOf(i2));
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
            LIZIZ("click_product", mapMutableMapOf);
            if (z) {
                clickArea = "立即购买";
            }
            LJIILLIIL(i, clickArea, btmItemBuilder);
        }
    }
}
