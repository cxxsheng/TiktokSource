package Y;

import X.C0D9W;
import X.C0DA7;
import X.C0DAJ;
import X.C0DE8;
import X.C330200CqF;
import X.C339620DCz;
import X.C340800DHn;
import X.InterfaceC330220CqH;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabelKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS0S1500000_7 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1500000_7 aCallableS0S1500000_7) throws JSONException {
        String strOptString;
        String str;
        String str2;
        String str3;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        JSONObject jSONObjectOrNull;
        C340800DHn c340800DHn = new C340800DHn(aCallableS0S1500000_7.s0);
        c340800DHn.a = ((C0DE8) aCallableS0S1500000_7.l2).LJIJJ;
        String entranceInfo = ((AnchorV3Param) aCallableS0S1500000_7.l3).getEntranceInfo();
        String productId = null;
        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("carrier_source");
        } else {
            strOptString = null;
        }
        c340800DHn.f = strOptString;
        c340800DHn.d = ((AnchorV3Param) aCallableS0S1500000_7.l3).getRequestParam().getItemId();
        c340800DHn.b = "product_flow_page";
        C0DE8 c0de8 = (C0DE8) aCallableS0S1500000_7.l2;
        if (c0de8.LJIJJLI) {
            str = "guess_you_like_product";
        } else {
            str = null;
        }
        c340800DHn.e = str;
        Promotion promotionLJFF = c0de8.LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        }
        c340800DHn.c = productId;
        C0DE8 c0de82 = (C0DE8) aCallableS0S1500000_7.l2;
        if (c0de82.LJIJJLI) {
            str2 = "product_card";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        c340800DHn.g = str2;
        c340800DHn.h = c0de82.LJJIIJZLJL;
        c340800DHn.i = String.valueOf(C0DAJ.LJFF(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c340800DHn.j = String.valueOf(C0DAJ.LJIIJ(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c340800DHn.k = String.valueOf(C0DAJ.LJIIIZ(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c340800DHn.l = String.valueOf(C0DAJ.LJI(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        JSONObject jSONObject = new JSONObject();
        String strRelease = "";
        if (Intrinsics.areEqual(aCallableS0S1500000_7.s0, "click_wish_button")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            if (((C0DE8) aCallableS0S1500000_7.l2).LJIJJLI) {
                str3 = "c3865.d90626";
            } else {
                str3 = "c4701.d43041";
            }
            sb.append(str3);
            strRelease = StringBuilderCache.release(sb);
        }
        Fragment fragment = ((ProductCardViewModel) aCallableS0S1500000_7.l5).LJIIJ;
        if (fragment != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(fragment);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams(strRelease, pageFinderVia).entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        c340800DHn.appendParam(StringExtensionsKt.toMap(jSONObject));
        InflowFullProductTracker.LIZ.getClass();
        c340800DHn.appendParam(InflowFullProductTracker.LIZLLL());
        c340800DHn.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S1500000_7.l1, InflowFullProductTracker.LIZLLL()));
        c340800DHn.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c340800DHn.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c340800DHn.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S1500000_7.l1).LIZIZ()));
        c340800DHn.appendParam(InflowFullProductTracker.LJ());
        return c340800DHn;
    }

    public static final Object call$1(ACallableS0S1500000_7 aCallableS0S1500000_7) throws JSONException {
        String strOptString;
        String str;
        String str2;
        String str3;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        JSONObject jSONObjectOrNull;
        C340800DHn c340800DHn = new C340800DHn(aCallableS0S1500000_7.s0);
        c340800DHn.a = ((C0DE8) aCallableS0S1500000_7.l2).LJIJJ;
        String entranceInfo = ((AnchorV3Param) aCallableS0S1500000_7.l3).getEntranceInfo();
        String productId = null;
        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("carrier_source");
        } else {
            strOptString = null;
        }
        c340800DHn.f = strOptString;
        c340800DHn.d = ((AnchorV3Param) aCallableS0S1500000_7.l3).getRequestParam().getItemId();
        c340800DHn.b = "product_flow_page";
        C0DE8 c0de8 = (C0DE8) aCallableS0S1500000_7.l2;
        if (c0de8.LJIJJLI) {
            str = "guess_you_like_product";
        } else {
            str = null;
        }
        c340800DHn.e = str;
        Promotion promotionLJFF = c0de8.LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        }
        c340800DHn.c = productId;
        C0DE8 c0de82 = (C0DE8) aCallableS0S1500000_7.l2;
        if (c0de82.LJIJJLI) {
            str2 = "product_card";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        c340800DHn.g = str2;
        c340800DHn.h = c0de82.LJJIIJZLJL;
        c340800DHn.i = String.valueOf(C0DAJ.LJFF(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c340800DHn.j = String.valueOf(C0DAJ.LJIIJ(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c340800DHn.k = String.valueOf(C0DAJ.LJIIIZ(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c340800DHn.l = String.valueOf(C0DAJ.LJI(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        JSONObject jSONObject = new JSONObject();
        String strRelease = "";
        if (Intrinsics.areEqual(aCallableS0S1500000_7.s0, "click_wish_button")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            if (((C0DE8) aCallableS0S1500000_7.l2).LJIJJLI) {
                str3 = "c3865.d90626";
            } else {
                str3 = "c4701.d43041";
            }
            sb.append(str3);
            strRelease = StringBuilderCache.release(sb);
        }
        Fragment fragment = ((ProductCardViewModel) aCallableS0S1500000_7.l5).LJIIJ;
        if (fragment != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(fragment);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams(strRelease, pageFinderVia).entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        c340800DHn.appendParam(StringExtensionsKt.toMap(jSONObject));
        InflowFullProductTracker.LIZ.getClass();
        c340800DHn.appendParam(InflowFullProductTracker.LIZLLL());
        c340800DHn.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S1500000_7.l1, InflowFullProductTracker.LIZLLL()));
        c340800DHn.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c340800DHn.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c340800DHn.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S1500000_7.l1).LIZIZ()));
        c340800DHn.appendParam(InflowFullProductTracker.LJ());
        return c340800DHn;
    }

    public static final Object call$2(ACallableS0S1500000_7 aCallableS0S1500000_7) {
        String adExtraData;
        String str;
        PromotionDiscountLabel promotionDiscountLabel;
        String id;
        String creativeId;
        String shopId;
        String productId;
        String str2;
        JSONObject jSONObjectOrNull;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel2;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels2;
        C0DA7 c0da7 = new C0DA7();
        c0da7.b = ((AnchorV3Param) aCallableS0S1500000_7.l2).getSearchId();
        ECAdLogExtra adLogExtra = ((AnchorV3Param) aCallableS0S1500000_7.l2).getAdLogExtra();
        String str3 = null;
        if (adLogExtra != null) {
            adExtraData = adLogExtra.getAdExtraData();
        } else {
            adExtraData = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(adExtraData)) {
            c0da7.a = adExtraData;
        }
        if (((ProductCardViewModel) aCallableS0S1500000_7.l3).LJIILIIL) {
            str = "full_screen";
        } else {
            str = "half_screen";
        }
        c0da7.e = str;
        PromotionProductPrivilegesStruct privilegeInfo = ((PromotionProductStruct) aCallableS0S1500000_7.l4).getPrivilegeInfo();
        if (privilegeInfo != null && (coupons2 = privilegeInfo.getCoupons()) != null && (discountLabels2 = coupons2.getDiscountLabels()) != null) {
            promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels2);
        } else {
            promotionDiscountLabel = null;
        }
        c0da7.d = String.valueOf(PromotionDiscountLabelKt.getCashRebate(promotionDiscountLabel));
        PromotionProductPrivilegesStruct privilegeInfo2 = ((PromotionProductStruct) aCallableS0S1500000_7.l4).getPrivilegeInfo();
        if (privilegeInfo2 != null && (coupons = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && (promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
            id = promotionDiscountLabel2.getId();
        } else {
            id = null;
        }
        c0da7.c = id;
        ECAdLogExtra adLogExtra2 = ((AnchorV3Param) aCallableS0S1500000_7.l2).getAdLogExtra();
        if (adLogExtra2 != null) {
            creativeId = adLogExtra2.getCreativeId();
        } else {
            creativeId = null;
        }
        c0da7.f = creativeId;
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aCallableS0S1500000_7.l4).getExtraInfo();
        if (extraInfo != null) {
            shopId = extraInfo.getShopId();
        } else {
            shopId = null;
        }
        c0da7.g = shopId;
        c0da7.h = C0D9W.LJIILL((PromotionProductStruct) aCallableS0S1500000_7.l4);
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS0S1500000_7.l4).getBaseInfo();
        if (baseInfo != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c0da7.l = productId;
        boolean z = ((C0DE8) aCallableS0S1500000_7.l5).LJIJJLI;
        if (z) {
            str2 = "product_card";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        c0da7.k = str2;
        if (z) {
            str3 = "guess_you_like_product";
        }
        c0da7.f1481m = str3;
        String entranceInfo = ((AnchorV3Param) aCallableS0S1500000_7.l2).getEntranceInfo();
        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            c0da7.i = jSONObjectOrNull.optString("search_params");
            c0da7.j = jSONObjectOrNull.optString("previous_page");
        }
        C0DE8 c0de8 = (C0DE8) aCallableS0S1500000_7.l5;
        if (c0de8.LJIJJLI) {
            c0da7.s = "product";
        } else {
            c0da7.s = UGCMonitor.TYPE_VIDEO;
        }
        c0da7.n = c0de8.LJJIIJZLJL;
        c0da7.o = String.valueOf(C0DAJ.LJFF(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c0da7.p = String.valueOf(C0DAJ.LJIIJ(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c0da7.q = String.valueOf(C0DAJ.LJIIIZ(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c0da7.r = String.valueOf(C0DAJ.LJI(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        String str4 = aCallableS0S1500000_7.s0;
        if (str4 != null && StringUtilsKt.takeIfNotEmpty(str4) != null) {
            String str5 = aCallableS0S1500000_7.s0;
            InterfaceC330220CqH.LIZ.getClass();
            c0da7.appendParam("btm_id", str5, C330200CqF.LIZIZ);
        }
        InflowFullProductTracker.LIZ.getClass();
        c0da7.appendParam(InflowFullProductTracker.LIZLLL());
        c0da7.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S1500000_7.l1, InflowFullProductTracker.LIZLLL()));
        c0da7.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0da7.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0da7.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S1500000_7.l1).LIZIZ()));
        c0da7.appendParam(InflowFullProductTracker.LJ());
        return c0da7;
    }

    public static final Object call$3(ACallableS0S1500000_7 aCallableS0S1500000_7) {
        String adExtraData;
        String str;
        PromotionDiscountLabel promotionDiscountLabel;
        String id;
        String creativeId;
        String shopId;
        String productId;
        String str2;
        JSONObject jSONObjectOrNull;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel2;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels2;
        C0DA7 c0da7 = new C0DA7();
        c0da7.b = ((AnchorV3Param) aCallableS0S1500000_7.l2).getSearchId();
        ECAdLogExtra adLogExtra = ((AnchorV3Param) aCallableS0S1500000_7.l2).getAdLogExtra();
        String str3 = null;
        if (adLogExtra != null) {
            adExtraData = adLogExtra.getAdExtraData();
        } else {
            adExtraData = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(adExtraData)) {
            c0da7.a = adExtraData;
        }
        if (((ProductCardViewModel) aCallableS0S1500000_7.l3).LJIILIIL) {
            str = "full_screen";
        } else {
            str = "half_screen";
        }
        c0da7.e = str;
        PromotionProductPrivilegesStruct privilegeInfo = ((PromotionProductStruct) aCallableS0S1500000_7.l4).getPrivilegeInfo();
        if (privilegeInfo != null && (coupons2 = privilegeInfo.getCoupons()) != null && (discountLabels2 = coupons2.getDiscountLabels()) != null) {
            promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels2);
        } else {
            promotionDiscountLabel = null;
        }
        c0da7.d = String.valueOf(PromotionDiscountLabelKt.getCashRebate(promotionDiscountLabel));
        PromotionProductPrivilegesStruct privilegeInfo2 = ((PromotionProductStruct) aCallableS0S1500000_7.l4).getPrivilegeInfo();
        if (privilegeInfo2 != null && (coupons = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && (promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
            id = promotionDiscountLabel2.getId();
        } else {
            id = null;
        }
        c0da7.c = id;
        ECAdLogExtra adLogExtra2 = ((AnchorV3Param) aCallableS0S1500000_7.l2).getAdLogExtra();
        if (adLogExtra2 != null) {
            creativeId = adLogExtra2.getCreativeId();
        } else {
            creativeId = null;
        }
        c0da7.f = creativeId;
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aCallableS0S1500000_7.l4).getExtraInfo();
        if (extraInfo != null) {
            shopId = extraInfo.getShopId();
        } else {
            shopId = null;
        }
        c0da7.g = shopId;
        c0da7.h = C0D9W.LJIILL((PromotionProductStruct) aCallableS0S1500000_7.l4);
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS0S1500000_7.l4).getBaseInfo();
        if (baseInfo != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c0da7.l = productId;
        boolean z = ((C0DE8) aCallableS0S1500000_7.l5).LJIJJLI;
        if (z) {
            str2 = "product_card";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        c0da7.k = str2;
        if (z) {
            str3 = "guess_you_like_product";
        }
        c0da7.f1481m = str3;
        String entranceInfo = ((AnchorV3Param) aCallableS0S1500000_7.l2).getEntranceInfo();
        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            c0da7.i = jSONObjectOrNull.optString("search_params");
            c0da7.j = jSONObjectOrNull.optString("previous_page");
        }
        C0DE8 c0de8 = (C0DE8) aCallableS0S1500000_7.l5;
        if (c0de8.LJIJJLI) {
            c0da7.s = "product";
        } else {
            c0da7.s = UGCMonitor.TYPE_VIDEO;
        }
        c0da7.n = c0de8.LJJIIJZLJL;
        c0da7.o = String.valueOf(C0DAJ.LJFF(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c0da7.p = String.valueOf(C0DAJ.LJIIJ(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c0da7.q = String.valueOf(C0DAJ.LJIIIZ(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        c0da7.r = String.valueOf(C0DAJ.LJI(((PromotionProductStruct) aCallableS0S1500000_7.l4).getProductPrice()));
        String str4 = aCallableS0S1500000_7.s0;
        if (str4 != null && StringUtilsKt.takeIfNotEmpty(str4) != null) {
            String str5 = aCallableS0S1500000_7.s0;
            InterfaceC330220CqH.LIZ.getClass();
            c0da7.appendParam("btm_id", str5, C330200CqF.LIZIZ);
        }
        InflowFullProductTracker.LIZ.getClass();
        c0da7.appendParam(InflowFullProductTracker.LIZLLL());
        c0da7.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S1500000_7.l1, InflowFullProductTracker.LIZLLL()));
        c0da7.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0da7.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0da7.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S1500000_7.l1).LIZIZ()));
        c0da7.appendParam(InflowFullProductTracker.LJ());
        return c0da7;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS0S1500000_7(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r2, com.bytedance.android.shopping.anchorv3.AnchorV3Param r3, X.C339620DCz r4, com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel r5, X.C0DE8 r6, java.lang.String r7, int r8) {
        /*
            r1 = this;
            r1.$t = r8
            switch(r8) {
                case 0: goto L16;
                case 1: goto L16;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l1 = r4
            r0.l2 = r3
            r0.l3 = r5
            r0.l4 = r2
            r0.l5 = r6
            r0.s0 = r7
        L12:
            r0.<init>()
            return
        L16:
            r0 = r1
            r0.l1 = r4
            r0.s0 = r7
            r0.l2 = r6
            r0.l3 = r3
            r0.l4 = r2
            r0.l5 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S1500000_7.<init>(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, com.bytedance.android.shopping.anchorv3.AnchorV3Param, X.0DCz, com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel, X.0DE8, java.lang.String, int):void");
    }
}
