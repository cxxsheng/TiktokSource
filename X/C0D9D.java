package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.ProductTaxStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionCrossBorderStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionIPActivity;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionShoppingGuideItemStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.LubanParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D9D, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9D {
    /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZJ(com.bytedance.android.shopping.anchorv3.AnchorV3Param r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D9D.LIZJ(com.bytedance.android.shopping.anchorv3.AnchorV3Param):org.json.JSONObject");
    }

    public static JSONObject LIZIZ(PromotionProductStruct promotionProductStruct, AnchorV3Param anchorV3Param) throws JSONException {
        String promotionId;
        String productId;
        String authorId;
        String secAuthorId;
        ActivityVO activityVOLIZJ;
        boolean z;
        PromotionProductPriceStruct productPrice;
        int activityType;
        PromotionIPActivity ipActivity;
        boolean zIsSoldOut;
        boolean z2;
        String str;
        String strM331getRequestAdditions;
        boolean z3;
        JSONObject jSONObject;
        Object objCreateFailure;
        PromotionProductExtraStruct extraInfo;
        List<PromotionShoppingGuideItemStruct> shoppingGuideAttr;
        String taxDescribe;
        PromotionProductBaseStruct baseInfo;
        ProductTaxStruct taxInfo;
        PromotionProductExtraStruct extraInfo2;
        PromotionCrossBorderStruct crossborderInfo;
        String pageId;
        AnchorV3PromotionRequestParam requestParam;
        PromotionProductBaseStruct baseInfo2;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionProductBaseStruct baseInfo3;
        PromotionProductBaseStruct baseInfo4;
        PromotionProductPriceStruct productPrice2;
        PromotionDiscountPrice discountPrice;
        Long minPrice;
        PromotionProductPrivilegesStruct privilegeInfo2;
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (promotionProductStruct != null && (privilegeInfo2 = promotionProductStruct.getPrivilegeInfo()) != null) {
                jSONObject2.put("data", FastJSONObject.anyToJSONObject(privilegeInfo2));
            }
            if (promotionProductStruct != null && (productPrice2 = promotionProductStruct.getProductPrice()) != null && (discountPrice = productPrice2.getDiscountPrice()) != null && (minPrice = discountPrice.getMinPrice()) != null) {
                jSONObject2.put("discount_price", minPrice.longValue());
            }
            Object obj = null;
            if (promotionProductStruct != null && (baseInfo4 = promotionProductStruct.getBaseInfo()) != null) {
                promotionId = baseInfo4.getPromotionId();
            } else {
                promotionId = null;
            }
            jSONObject2.put("promotion_id", promotionId);
            if (promotionProductStruct != null && (baseInfo3 = promotionProductStruct.getBaseInfo()) != null) {
                productId = baseInfo3.getProductId();
            } else {
                productId = null;
            }
            jSONObject2.put("product_id", productId);
            if (anchorV3Param != null) {
                authorId = anchorV3Param.getAuthorId();
            } else {
                authorId = null;
            }
            jSONObject2.put("author_id", authorId);
            if (anchorV3Param != null) {
                secAuthorId = anchorV3Param.getSecAuthorId();
            } else {
                secAuthorId = null;
            }
            jSONObject2.put("sec_author_id", secAuthorId);
            jSONObject2.put("raw_data", FastJSONObject.anyToJSONObject(promotionProductStruct));
            jSONObject2.put("log_data", LIZJ(anchorV3Param));
            if (promotionProductStruct != null) {
                activityVOLIZJ = C339470DCk.LIZJ(promotionProductStruct);
            } else {
                activityVOLIZJ = null;
            }
            if (activityVOLIZJ != null && System.currentTimeMillis() / 1000 < activityVOLIZJ.getStartTime()) {
                z = true;
            } else {
                z = false;
            }
            if (promotionProductStruct != null) {
                productPrice = promotionProductStruct.getProductPrice();
            } else {
                productPrice = null;
            }
            if (activityVOLIZJ != null) {
                activityType = activityVOLIZJ.getActivityType();
            } else {
                activityType = -1;
            }
            if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null) {
                ipActivity = activities.getIpActivity();
            } else {
                ipActivity = null;
            }
            if (promotionProductStruct == null || (baseInfo2 = promotionProductStruct.getBaseInfo()) == null) {
                zIsSoldOut = false;
            } else {
                zIsSoldOut = baseInfo2.isSoldOut();
            }
            jSONObject2.put("min_price", C0DAJ.LJII(productPrice, activityType, z, ipActivity, zIsSoldOut));
            if (anchorV3Param != null && anchorV3Param.isFullScreen()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                str = "full_screen";
            } else {
                str = "half_screen";
            }
            jSONObject2.put("page_type", str);
            jSONObject2.put("coupon_discount", true);
            if (anchorV3Param != null && (requestParam = anchorV3Param.getRequestParam()) != null) {
                strM331getRequestAdditions = requestParam.m331getRequestAdditions();
            } else {
                strM331getRequestAdditions = null;
            }
            jSONObject2.put("request_additions", strM331getRequestAdditions);
            if (anchorV3Param != null && anchorV3Param.isLuban()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                jSONObject2.put("is_luban", 1);
                LubanParam lubanParam = anchorV3Param.getRequestParam().getLubanParam();
                if (lubanParam != null) {
                    pageId = lubanParam.getPageId();
                } else {
                    pageId = null;
                }
                jSONObject2.put("page_id", pageId);
            } else {
                jSONObject2.put("is_luban", 0);
            }
            if (promotionProductStruct == null || (extraInfo2 = promotionProductStruct.getExtraInfo()) == null || (crossborderInfo = extraInfo2.getCrossborderInfo()) == null || (jSONObject = FastJSONObject.anyToJSONObject(crossborderInfo)) == null) {
                jSONObject = new JSONObject();
            }
            try {
                if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null && (taxInfo = baseInfo.getTaxInfo()) != null) {
                    taxDescribe = taxInfo.getTaxDescribe();
                } else {
                    taxDescribe = null;
                }
                objCreateFailure = new JSONObject(taxDescribe);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ut.eca2", "gen1bulind", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            JSONObject jSONObject3 = (JSONObject) obj;
            if (jSONObject3 != null) {
                jSONObject.put("tax_describe", jSONObject3);
            }
            jSONObject2.put("crossborder_data", jSONObject);
            if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && (shoppingGuideAttr = extraInfo.getShoppingGuideAttr()) != null) {
                jSONObject2.put("shopping_guide_attr", new JSONArray(new Gson().toJson(shoppingGuideAttr)));
                return jSONObject2;
            }
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ut.eca2", "gen1bulind", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return new JSONObject();
        }
    }

    public static void LIZ(String key, String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        if (str != null) {
            jSONObject.put(key, c330210CqG.LIZ(str));
        }
    }
}
