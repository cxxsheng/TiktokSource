package Y;

import X.C0D4L;
import X.C0D9W;
import X.C0DAJ;
import X.C0DE8;
import X.C0DHW;
import X.C0DI6;
import X.C330200CqF;
import X.C338690D9k;
import X.C338990DAo;
import X.C339470DCk;
import X.C339620DCz;
import X.C340730DHg;
import X.InterfaceC330220CqH;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabelKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLogisticsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.ClickProductPosition;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS0S4910000_7 implements Callable {
    public final int $t;
    public Object l10;
    public Object l11;
    public Object l12;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public boolean z13;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S4910000_7 aCallableS0S4910000_7) {
        String priceTrackingInfo;
        String str;
        PromotionDiscountLabel promotionDiscountLabel;
        String id;
        String str2;
        String creativeId;
        String logExtra;
        String str3;
        String shopId;
        String str4;
        Integer fastDispatch;
        Object objCreateFailure;
        String string;
        int i;
        String strJoinToString$default;
        String inflowRecommendType;
        String entranceInfo;
        List<String> tagCodeList;
        List<PromotionProductServiceStruct> services;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        JSONObject jSONObjectOrNull;
        String str5;
        String str6;
        String str7;
        String str8;
        PromotionProductLogisticsStruct logistics;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel2;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels2;
        Integer applyCoupon;
        String logExtra2;
        JSONObject jSONObjectOrNull2;
        String strJoinToString$default2 = null;
        C340730DHg c340730DHg = new C340730DHg(null);
        PromotionProductPriceStruct productPrice = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice();
        if (productPrice != null) {
            priceTrackingInfo = productPrice.getPriceTrackingInfo();
        } else {
            priceTrackingInfo = null;
        }
        c340730DHg.v1 = priceTrackingInfo;
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo != null && (logExtra2 = extraInfo.getLogExtra()) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(logExtra2)) != null) {
            String strOptString = jSONObjectOrNull2.optString("user_type");
            if (strOptString != null && StringUtilKt.isNotNullOrEmpty(strOptString)) {
                c340730DHg.p2 = strOptString;
            }
            String strOptString2 = jSONObjectOrNull2.optString("coupon_name");
            if (strOptString2 != null && StringUtilKt.isNotNullOrEmpty(strOptString2)) {
                c340730DHg.u2 = strOptString2;
            }
            String strOptString3 = jSONObjectOrNull2.optString("new_gift_type");
            if (strOptString3 != null && StringUtilKt.isNotNullOrEmpty(strOptString3)) {
                c340730DHg.v2 = strOptString3;
            }
        }
        c340730DHg.w = aCallableS0S4910000_7.s0;
        if (((ProductCardViewModel) aCallableS0S4910000_7.l6).LJIILIIL) {
            str = "full_screen";
        } else {
            str = "half_screen";
        }
        c340730DHg.u = str;
        C0D4L c0d4l = C0D4L.LIZ;
        String sourcePage = ((AnchorV3Param) aCallableS0S4910000_7.l7).getRequestParam().getSourcePage();
        c0d4l.getClass();
        c340730DHg.n = C0D4L.LIZ(sourcePage);
        c340730DHg.b = ((AnchorV3Param) aCallableS0S4910000_7.l7).getAuthorId();
        PromotionProductExtraStruct extraInfo2 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo2 != null && (applyCoupon = extraInfo2.getApplyCoupon()) != null) {
            c340730DHg.A = applyCoupon.intValue();
        }
        PromotionProductPrivilegesStruct privilegeInfo = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo != null && (coupons2 = privilegeInfo.getCoupons()) != null && (discountLabels2 = coupons2.getDiscountLabels()) != null) {
            promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels2);
        } else {
            promotionDiscountLabel = null;
        }
        c340730DHg.y = String.valueOf(PromotionDiscountLabelKt.getCashRebate(promotionDiscountLabel));
        PromotionProductPrivilegesStruct privilegeInfo2 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo2 != null && (coupons = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && (promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
            id = promotionDiscountLabel2.getId();
        } else {
            id = null;
        }
        c340730DHg.x = id;
        String str9 = "0";
        if (((AnchorV3Param) aCallableS0S4910000_7.l7).getCurrentPromotion().getProductPrice() == null) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c340730DHg.B = str2;
        c340730DHg.z = ((AnchorV3Param) aCallableS0S4910000_7.l7).getWhichAccount();
        c340730DHg.a = ((AnchorV3Param) aCallableS0S4910000_7.l7).getRequestParam().getItemId();
        ECAdLogExtra adLogExtra = ((AnchorV3Param) aCallableS0S4910000_7.l7).getAdLogExtra();
        if (adLogExtra != null) {
            creativeId = adLogExtra.getCreativeId();
        } else {
            creativeId = null;
        }
        c340730DHg.G = creativeId;
        ECAdLogExtra adLogExtra2 = ((AnchorV3Param) aCallableS0S4910000_7.l7).getAdLogExtra();
        if (adLogExtra2 != null) {
            logExtra = adLogExtra2.getLogExtra();
        } else {
            logExtra = null;
        }
        c340730DHg.D = logExtra;
        PromotionProductExtraStruct extraInfo3 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo3 != null && Intrinsics.areEqual(extraInfo3.getNeedCheck(), Boolean.FALSE)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c340730DHg.E = str3;
        InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCallableS0S4910000_7.l5;
        inflowFullProductTracker.getClass();
        if (!InflowFullProductTracker.LJI(promotionProductStruct)) {
            str9 = ProfileManager.VERSION;
        }
        c340730DHg.H = str9;
        c340730DHg.I = C0D9W.LJIIJJI((PromotionProductStruct) aCallableS0S4910000_7.l5);
        PromotionProductExtraStruct extraInfo4 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo4 != null) {
            shopId = extraInfo4.getShopId();
        } else {
            shopId = null;
        }
        c340730DHg.f1487J = shopId;
        if (InflowFullProductTracker.LJI((PromotionProductStruct) aCallableS0S4910000_7.l5)) {
            str4 = "directbuying";
        } else {
            str4 = "GROUP_BUYING";
        }
        c340730DHg.L = str4;
        c340730DHg.K = C0D9W.LIZLLL((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.N = aCallableS0S4910000_7.s1;
        c340730DHg.P = C0D9W.LJIJI((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.f1488O = C0D9W.LJIIIIZZ((PromotionProductStruct) aCallableS0S4910000_7.l5);
        PromotionProductPrivilegesStruct privilegeInfo3 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo3 != null && (logistics = privilegeInfo3.getLogistics()) != null) {
            fastDispatch = logistics.getFastDispatch();
        } else {
            fastDispatch = null;
        }
        c340730DHg.Q = fastDispatch;
        c340730DHg.T = "product_fullscreen_card";
        c340730DHg.U = aCallableS0S4910000_7.s2;
        c340730DHg.M = "product_flow_page";
        try {
            objCreateFailure = (JsonObject) new Gson().fromJson(((AnchorV3Param) aCallableS0S4910000_7.l7).getEntranceInfo(), JsonObject.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.ev.InflowFullProductTracker$reportClickProduct$$inlined$postEventWithCheck$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonObject jsonObject = (JsonObject) objCreateFailure;
        String str10 = UGCMonitor.TYPE_VIDEO;
        String str11 = "";
        if (jsonObject != null) {
            jsonObject.addProperty("display_rank", aCallableS0S4910000_7.s0);
            if (((C0DE8) aCallableS0S4910000_7.l10).LJIJJLI) {
                str7 = "product_card";
            } else {
                str7 = UGCMonitor.TYPE_VIDEO;
            }
            jsonObject.addProperty("ecom_group_type", str7);
            if (!((C0DE8) aCallableS0S4910000_7.l10).LJIJJLI) {
                str8 = "";
            } else {
                str8 = "guess_you_like_product";
            }
            jsonObject.addProperty("module_label", str8);
        }
        Map map = (Map) aCallableS0S4910000_7.l8;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (jsonObject != null) {
                    jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        if (jsonObject != null) {
            string = jsonObject.toString();
        } else {
            string = null;
        }
        c340730DHg.o = string;
        if (ECSettingKeys.getENABLE_STANDARD_TRACK_PARAMS_REFACTOR()) {
            Map<String, String> mapLJIILJJIL = ((C339620DCz) aCallableS0S4910000_7.l9).LJIILJJIL();
            if (mapLJIILJJIL == null || (str5 = mapLJIILJJIL.get("standard_track_param")) == null) {
                str5 = "";
            }
            c340730DHg.H2 = str5;
            Map<String, String> mapLJIILJJIL2 = ((C339620DCz) aCallableS0S4910000_7.l9).LJIILJJIL();
            if (mapLJIILJJIL2 == null || (str6 = mapLJIILJJIL2.get("standard_product_marketing_param")) == null) {
                str6 = "";
            }
            c340730DHg.P2 = str6;
        }
        String entranceInfo2 = ((AnchorV3Param) aCallableS0S4910000_7.l7).getEntranceInfo();
        if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
            c340730DHg.q = jSONObjectOrNull.optString("carrier_source", "");
            c340730DHg.p = jSONObjectOrNull.optString("source_method", "");
            c340730DHg.R = jSONObjectOrNull.optString("search_params", "");
            c340730DHg.s = jSONObjectOrNull.optString("previous_page", "");
            c340730DHg.b1 = jSONObjectOrNull.optString("product_source_page", "");
        }
        c340730DHg.appendParam(C0DHW.LIZIZ(((AnchorV3Param) aCallableS0S4910000_7.l7).getEntranceInfo()));
        PromotionProductPrivilegesStruct privilegeInfo4 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo4 != null && (activities = privilegeInfo4.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
            c340730DHg.f = ((AnchorV3Param) aCallableS0S4910000_7.l7).getRequestParam().getSourcePage();
            c340730DHg.f1489X = PromotionDepositPresaleActivityKt.getStatus(depositPresaleActivity);
        }
        if (Intrinsics.areEqual(aCallableS0S4910000_7.s2, ClickProductPosition.CLICK_AREA_BUTTON.getPosition())) {
            str11 = "full_screen_card";
        }
        c340730DHg.e = str11;
        PromotionProductExtraStruct extraInfo5 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo5 != null && extraInfo5.getProductVideo() != null) {
            i = 1;
        } else {
            i = 0;
        }
        c340730DHg.V = i;
        c340730DHg.f1489X = C0D9W.LJFF((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.L0 = C338690D9k.LIZ((PromotionProductStruct) aCallableS0S4910000_7.l5);
        if (((C0DE8) aCallableS0S4910000_7.l10).LJIJJLI) {
            str10 = "product";
        }
        c340730DHg.p1 = str10;
        c340730DHg.Z = C339470DCk.LIZJ((PromotionProductStruct) aCallableS0S4910000_7.l5).getActivityName();
        PromotionProductPrivilegesStruct privilegeInfo5 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo5 != null && (services = privilegeInfo5.getServices()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(services, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(188), 30, null);
        } else {
            strJoinToString$default = null;
        }
        c340730DHg.H0 = strJoinToString$default;
        Pair pairLJIILIIL = C0D9W.LJIILIIL(((AnchorV3Param) aCallableS0S4910000_7.l7).getCurrentPromotion());
        c340730DHg.V0 = (String) pairLJIILIIL.getFirst();
        c340730DHg.P0 = (String) pairLJIILIIL.getSecond();
        ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS0S4910000_7.l7).getLogExtraData();
        if (logExtraData != null) {
            inflowRecommendType = logExtraData.getInflowRecommendType();
        } else {
            inflowRecommendType = null;
        }
        c340730DHg.L1 = inflowRecommendType;
        if (Intrinsics.areEqual(((AnchorV3Param) aCallableS0S4910000_7.l7).getRequestParam().getSourcePage(), "ecom_tag")) {
            c340730DHg.v = "ecom_tag";
        }
        c340730DHg.T1 = String.valueOf(C0DAJ.LJFF(((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice()));
        c340730DHg.V1 = String.valueOf(C0DAJ.LJIIJ(((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice()));
        c340730DHg.b2 = String.valueOf(C0DAJ.LJIIIZ(((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice()));
        c340730DHg.g2 = String.valueOf(C0DAJ.LJI(((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice()));
        c340730DHg.x2 = C0DI6.LIZIZ((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.y2 = C0DI6.LIZ((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.C2 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getActivityLabel();
        PromotionProductExtraStruct extraInfo6 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo6 != null) {
            entranceInfo = extraInfo6.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        C0DHW.LIZ(c340730DHg, entranceInfo);
        String str12 = aCallableS0S4910000_7.s3;
        if (str12 != null && StringUtilsKt.takeIfNotEmpty(str12) != null) {
            String str13 = aCallableS0S4910000_7.s3;
            InterfaceC330220CqH.LIZ.getClass();
            c340730DHg.appendParam("btm_id", str13, C330200CqF.LIZIZ);
        }
        if (aCallableS0S4910000_7.z13) {
            c340730DHg.appendParam("bst_tag", BstSDK.getBstTag("video_product_list"));
        }
        Map<String, String> map2 = (Map) aCallableS0S4910000_7.l8;
        if (map2 != null) {
            c340730DHg.appendParam(map2);
        }
        PromotionProductPrivilegesStruct privilegeInfo6 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo6 != null && (tagCodeList = privilegeInfo6.getTagCodeList()) != null) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(tagCodeList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        c340730DHg.appendParam("tag_code_list", strJoinToString$default2);
        BtmModel btmModel = (BtmModel) aCallableS0S4910000_7.l11;
        if (btmModel != null) {
            c340730DHg.appendParam(C338990DAo.LIZJ(btmModel));
        }
        Map<String, String> map3 = (Map) aCallableS0S4910000_7.l12;
        if (map3 != null) {
            c340730DHg.appendParam(map3);
        }
        InflowFullProductTracker.LIZ.getClass();
        c340730DHg.appendParam(InflowFullProductTracker.LIZLLL());
        c340730DHg.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S4910000_7.l4, InflowFullProductTracker.LIZLLL()));
        c340730DHg.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c340730DHg.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c340730DHg.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S4910000_7.l4).LIZIZ()));
        c340730DHg.appendParam(InflowFullProductTracker.LJ());
        return c340730DHg;
    }

    public static final Object call$1(ACallableS0S4910000_7 aCallableS0S4910000_7) {
        String priceTrackingInfo;
        String str;
        PromotionDiscountLabel promotionDiscountLabel;
        String id;
        String str2;
        String creativeId;
        String logExtra;
        String str3;
        String shopId;
        String str4;
        Integer fastDispatch;
        Object objCreateFailure;
        String string;
        int i;
        String strJoinToString$default;
        String inflowRecommendType;
        String entranceInfo;
        List<String> tagCodeList;
        List<PromotionProductServiceStruct> services;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        JSONObject jSONObjectOrNull;
        String str5;
        String str6;
        String str7;
        String str8;
        PromotionProductLogisticsStruct logistics;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel2;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels2;
        Integer applyCoupon;
        String logExtra2;
        JSONObject jSONObjectOrNull2;
        String strJoinToString$default2 = null;
        C340730DHg c340730DHg = new C340730DHg(null);
        PromotionProductPriceStruct productPrice = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice();
        if (productPrice != null) {
            priceTrackingInfo = productPrice.getPriceTrackingInfo();
        } else {
            priceTrackingInfo = null;
        }
        c340730DHg.v1 = priceTrackingInfo;
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo != null && (logExtra2 = extraInfo.getLogExtra()) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(logExtra2)) != null) {
            String strOptString = jSONObjectOrNull2.optString("user_type");
            if (strOptString != null && StringUtilKt.isNotNullOrEmpty(strOptString)) {
                c340730DHg.p2 = strOptString;
            }
            String strOptString2 = jSONObjectOrNull2.optString("coupon_name");
            if (strOptString2 != null && StringUtilKt.isNotNullOrEmpty(strOptString2)) {
                c340730DHg.u2 = strOptString2;
            }
            String strOptString3 = jSONObjectOrNull2.optString("new_gift_type");
            if (strOptString3 != null && StringUtilKt.isNotNullOrEmpty(strOptString3)) {
                c340730DHg.v2 = strOptString3;
            }
        }
        c340730DHg.w = aCallableS0S4910000_7.s0;
        if (((ProductCardViewModel) aCallableS0S4910000_7.l6).LJIILIIL) {
            str = "full_screen";
        } else {
            str = "half_screen";
        }
        c340730DHg.u = str;
        C0D4L c0d4l = C0D4L.LIZ;
        String sourcePage = ((AnchorV3Param) aCallableS0S4910000_7.l7).getRequestParam().getSourcePage();
        c0d4l.getClass();
        c340730DHg.n = C0D4L.LIZ(sourcePage);
        c340730DHg.b = ((AnchorV3Param) aCallableS0S4910000_7.l7).getAuthorId();
        PromotionProductExtraStruct extraInfo2 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo2 != null && (applyCoupon = extraInfo2.getApplyCoupon()) != null) {
            c340730DHg.A = applyCoupon.intValue();
        }
        PromotionProductPrivilegesStruct privilegeInfo = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo != null && (coupons2 = privilegeInfo.getCoupons()) != null && (discountLabels2 = coupons2.getDiscountLabels()) != null) {
            promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels2);
        } else {
            promotionDiscountLabel = null;
        }
        c340730DHg.y = String.valueOf(PromotionDiscountLabelKt.getCashRebate(promotionDiscountLabel));
        PromotionProductPrivilegesStruct privilegeInfo2 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo2 != null && (coupons = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && (promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
            id = promotionDiscountLabel2.getId();
        } else {
            id = null;
        }
        c340730DHg.x = id;
        String str9 = "0";
        if (((AnchorV3Param) aCallableS0S4910000_7.l7).getCurrentPromotion().getProductPrice() == null) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c340730DHg.B = str2;
        c340730DHg.z = ((AnchorV3Param) aCallableS0S4910000_7.l7).getWhichAccount();
        c340730DHg.a = ((AnchorV3Param) aCallableS0S4910000_7.l7).getRequestParam().getItemId();
        ECAdLogExtra adLogExtra = ((AnchorV3Param) aCallableS0S4910000_7.l7).getAdLogExtra();
        if (adLogExtra != null) {
            creativeId = adLogExtra.getCreativeId();
        } else {
            creativeId = null;
        }
        c340730DHg.G = creativeId;
        ECAdLogExtra adLogExtra2 = ((AnchorV3Param) aCallableS0S4910000_7.l7).getAdLogExtra();
        if (adLogExtra2 != null) {
            logExtra = adLogExtra2.getLogExtra();
        } else {
            logExtra = null;
        }
        c340730DHg.D = logExtra;
        PromotionProductExtraStruct extraInfo3 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo3 != null && Intrinsics.areEqual(extraInfo3.getNeedCheck(), Boolean.FALSE)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c340730DHg.E = str3;
        InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCallableS0S4910000_7.l5;
        inflowFullProductTracker.getClass();
        if (!InflowFullProductTracker.LJI(promotionProductStruct)) {
            str9 = ProfileManager.VERSION;
        }
        c340730DHg.H = str9;
        c340730DHg.I = C0D9W.LJIIJJI((PromotionProductStruct) aCallableS0S4910000_7.l5);
        PromotionProductExtraStruct extraInfo4 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo4 != null) {
            shopId = extraInfo4.getShopId();
        } else {
            shopId = null;
        }
        c340730DHg.f1487J = shopId;
        if (InflowFullProductTracker.LJI((PromotionProductStruct) aCallableS0S4910000_7.l5)) {
            str4 = "directbuying";
        } else {
            str4 = "GROUP_BUYING";
        }
        c340730DHg.L = str4;
        c340730DHg.K = C0D9W.LIZLLL((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.N = aCallableS0S4910000_7.s1;
        c340730DHg.P = C0D9W.LJIJI((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.f1488O = C0D9W.LJIIIIZZ((PromotionProductStruct) aCallableS0S4910000_7.l5);
        PromotionProductPrivilegesStruct privilegeInfo3 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo3 != null && (logistics = privilegeInfo3.getLogistics()) != null) {
            fastDispatch = logistics.getFastDispatch();
        } else {
            fastDispatch = null;
        }
        c340730DHg.Q = fastDispatch;
        c340730DHg.T = "product_fullscreen_card";
        c340730DHg.U = aCallableS0S4910000_7.s2;
        c340730DHg.M = "product_flow_page";
        try {
            objCreateFailure = (JsonObject) new Gson().fromJson(((AnchorV3Param) aCallableS0S4910000_7.l7).getEntranceInfo(), JsonObject.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.ev.InflowFullProductTracker$reportClickProduct$$inlined$postEventWithCheck$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonObject jsonObject = (JsonObject) objCreateFailure;
        String str10 = UGCMonitor.TYPE_VIDEO;
        String str11 = "";
        if (jsonObject != null) {
            jsonObject.addProperty("display_rank", aCallableS0S4910000_7.s0);
            if (((C0DE8) aCallableS0S4910000_7.l10).LJIJJLI) {
                str7 = "product_card";
            } else {
                str7 = UGCMonitor.TYPE_VIDEO;
            }
            jsonObject.addProperty("ecom_group_type", str7);
            if (!((C0DE8) aCallableS0S4910000_7.l10).LJIJJLI) {
                str8 = "";
            } else {
                str8 = "guess_you_like_product";
            }
            jsonObject.addProperty("module_label", str8);
        }
        Map map = (Map) aCallableS0S4910000_7.l8;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (jsonObject != null) {
                    jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        if (jsonObject != null) {
            string = jsonObject.toString();
        } else {
            string = null;
        }
        c340730DHg.o = string;
        if (ECSettingKeys.getENABLE_STANDARD_TRACK_PARAMS_REFACTOR()) {
            Map<String, String> mapLJIILJJIL = ((C339620DCz) aCallableS0S4910000_7.l9).LJIILJJIL();
            if (mapLJIILJJIL == null || (str5 = mapLJIILJJIL.get("standard_track_param")) == null) {
                str5 = "";
            }
            c340730DHg.H2 = str5;
            Map<String, String> mapLJIILJJIL2 = ((C339620DCz) aCallableS0S4910000_7.l9).LJIILJJIL();
            if (mapLJIILJJIL2 == null || (str6 = mapLJIILJJIL2.get("standard_product_marketing_param")) == null) {
                str6 = "";
            }
            c340730DHg.P2 = str6;
        }
        String entranceInfo2 = ((AnchorV3Param) aCallableS0S4910000_7.l7).getEntranceInfo();
        if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
            c340730DHg.q = jSONObjectOrNull.optString("carrier_source", "");
            c340730DHg.p = jSONObjectOrNull.optString("source_method", "");
            c340730DHg.R = jSONObjectOrNull.optString("search_params", "");
            c340730DHg.s = jSONObjectOrNull.optString("previous_page", "");
            c340730DHg.b1 = jSONObjectOrNull.optString("product_source_page", "");
        }
        c340730DHg.appendParam(C0DHW.LIZIZ(((AnchorV3Param) aCallableS0S4910000_7.l7).getEntranceInfo()));
        PromotionProductPrivilegesStruct privilegeInfo4 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo4 != null && (activities = privilegeInfo4.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
            c340730DHg.f = ((AnchorV3Param) aCallableS0S4910000_7.l7).getRequestParam().getSourcePage();
            c340730DHg.f1489X = PromotionDepositPresaleActivityKt.getStatus(depositPresaleActivity);
        }
        if (Intrinsics.areEqual(aCallableS0S4910000_7.s2, ClickProductPosition.CLICK_AREA_BUTTON.getPosition())) {
            str11 = "full_screen_card";
        }
        c340730DHg.e = str11;
        PromotionProductExtraStruct extraInfo5 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo5 != null && extraInfo5.getProductVideo() != null) {
            i = 1;
        } else {
            i = 0;
        }
        c340730DHg.V = i;
        c340730DHg.f1489X = C0D9W.LJFF((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.L0 = C338690D9k.LIZ((PromotionProductStruct) aCallableS0S4910000_7.l5);
        if (((C0DE8) aCallableS0S4910000_7.l10).LJIJJLI) {
            str10 = "product";
        }
        c340730DHg.p1 = str10;
        c340730DHg.Z = C339470DCk.LIZJ((PromotionProductStruct) aCallableS0S4910000_7.l5).getActivityName();
        PromotionProductPrivilegesStruct privilegeInfo5 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo5 != null && (services = privilegeInfo5.getServices()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(services, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(188), 30, null);
        } else {
            strJoinToString$default = null;
        }
        c340730DHg.H0 = strJoinToString$default;
        Pair pairLJIILIIL = C0D9W.LJIILIIL(((AnchorV3Param) aCallableS0S4910000_7.l7).getCurrentPromotion());
        c340730DHg.V0 = (String) pairLJIILIIL.getFirst();
        c340730DHg.P0 = (String) pairLJIILIIL.getSecond();
        ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS0S4910000_7.l7).getLogExtraData();
        if (logExtraData != null) {
            inflowRecommendType = logExtraData.getInflowRecommendType();
        } else {
            inflowRecommendType = null;
        }
        c340730DHg.L1 = inflowRecommendType;
        if (Intrinsics.areEqual(((AnchorV3Param) aCallableS0S4910000_7.l7).getRequestParam().getSourcePage(), "ecom_tag")) {
            c340730DHg.v = "ecom_tag";
        }
        c340730DHg.T1 = String.valueOf(C0DAJ.LJFF(((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice()));
        c340730DHg.V1 = String.valueOf(C0DAJ.LJIIJ(((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice()));
        c340730DHg.b2 = String.valueOf(C0DAJ.LJIIIZ(((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice()));
        c340730DHg.g2 = String.valueOf(C0DAJ.LJI(((PromotionProductStruct) aCallableS0S4910000_7.l5).getProductPrice()));
        c340730DHg.x2 = C0DI6.LIZIZ((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.y2 = C0DI6.LIZ((PromotionProductStruct) aCallableS0S4910000_7.l5);
        c340730DHg.C2 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getActivityLabel();
        PromotionProductExtraStruct extraInfo6 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getExtraInfo();
        if (extraInfo6 != null) {
            entranceInfo = extraInfo6.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        C0DHW.LIZ(c340730DHg, entranceInfo);
        String str12 = aCallableS0S4910000_7.s3;
        if (str12 != null && StringUtilsKt.takeIfNotEmpty(str12) != null) {
            String str13 = aCallableS0S4910000_7.s3;
            InterfaceC330220CqH.LIZ.getClass();
            c340730DHg.appendParam("btm_id", str13, C330200CqF.LIZIZ);
        }
        if (aCallableS0S4910000_7.z13) {
            c340730DHg.appendParam("bst_tag", BstSDK.getBstTag("video_product_list"));
        }
        Map<String, String> map2 = (Map) aCallableS0S4910000_7.l8;
        if (map2 != null) {
            c340730DHg.appendParam(map2);
        }
        PromotionProductPrivilegesStruct privilegeInfo6 = ((PromotionProductStruct) aCallableS0S4910000_7.l5).getPrivilegeInfo();
        if (privilegeInfo6 != null && (tagCodeList = privilegeInfo6.getTagCodeList()) != null) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(tagCodeList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        c340730DHg.appendParam("tag_code_list", strJoinToString$default2);
        BtmModel btmModel = (BtmModel) aCallableS0S4910000_7.l11;
        if (btmModel != null) {
            c340730DHg.appendParam(C338990DAo.LIZJ(btmModel));
        }
        Map<String, String> map3 = (Map) aCallableS0S4910000_7.l12;
        if (map3 != null) {
            c340730DHg.appendParam(map3);
        }
        InflowFullProductTracker.LIZ.getClass();
        c340730DHg.appendParam(InflowFullProductTracker.LIZLLL());
        c340730DHg.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S4910000_7.l4, InflowFullProductTracker.LIZLLL()));
        c340730DHg.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c340730DHg.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c340730DHg.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S4910000_7.l4).LIZIZ()));
        c340730DHg.appendParam(InflowFullProductTracker.LJ());
        return c340730DHg;
    }

    public ACallableS0S4910000_7(C339620DCz c339620DCz, PromotionProductStruct promotionProductStruct, String str, ProductCardViewModel productCardViewModel, AnchorV3Param anchorV3Param, String str2, String str3, Map map, C339620DCz c339620DCz2, C0DE8 c0de8, String str4, boolean z, BtmModel btmModel, Map map2, int i) {
        this.$t = i;
        this.l4 = c339620DCz;
        this.l5 = promotionProductStruct;
        this.s0 = str;
        this.l6 = productCardViewModel;
        this.l7 = anchorV3Param;
        this.s1 = str2;
        this.s2 = str3;
        this.l8 = map;
        this.l9 = c339620DCz2;
        this.l10 = c0de8;
        this.s3 = str4;
        this.z13 = z;
        this.l11 = btmModel;
        this.l12 = map2;
    }
}
