package X;

import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.order.UltimateBuySingleSkuParams;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0DgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349610DgS {
    public final IOrderSchema LIZ;
    public final UltimateBuySingleSkuParams LIZIZ;
    public final String LIZJ;
    public final List<PromotionBenefitLabel> LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final Long LJII;
    public final Boolean LJIIIIZZ;
    public final SkuParams LJIIIZ;

    public final Map<String, Object> LIZ() {
        String detailUrl;
        String string;
        Boolean boolValueOf;
        Pair[] pairArr = new Pair[1];
        Pair[] pairArr2 = new Pair[3];
        Pair[] pairArr3 = new Pair[5];
        String strValueOf = String.valueOf(this.LJIIIZ.getActionType());
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type kotlin.String");
        pairArr3[0] = TuplesKt.to("action_type", strValueOf);
        String strValueOf2 = String.valueOf(this.LJIIIZ.getSceneType());
        Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type kotlin.String");
        pairArr3[1] = TuplesKt.to("scene_type", strValueOf2);
        List<PromotionBenefitLabel> benefitLabels = this.LJIIIZ.getBenefitLabels();
        String str = null;
        if (!(benefitLabels instanceof List)) {
            benefitLabels = null;
        }
        pairArr3[2] = TuplesKt.to("coupon_tags", benefitLabels);
        pairArr3[3] = TuplesKt.to("live_product_raw_data", this.LIZJ);
        if (BuyNowPerformanceOpt.LIZ()) {
            detailUrl = null;
        } else {
            detailUrl = this.LJIIIZ.getDetailUrl();
        }
        pairArr3[4] = TuplesKt.to("detail_url", detailUrl);
        pairArr2[0] = TuplesKt.to("biz_context", MapsKt__MapsKt.mapOf(pairArr3));
        Pair[] pairArr4 = new Pair[8];
        String str2 = this.LJI;
        str2.toString();
        pairArr4[0] = TuplesKt.to("default_spec_id", str2);
        pairArr4[1] = TuplesKt.to("default_count", this.LJII);
        pairArr4[2] = TuplesKt.to("disable_server_specs_default_select", this.LJIIIIZZ);
        Integer specMode = this.LJIIIZ.getSpecMode();
        if (!(specMode instanceof Integer)) {
            specMode = null;
        }
        pairArr4[3] = TuplesKt.to("spec_mode", specMode);
        Long specModeTime = this.LJIIIZ.getSpecModeTime();
        if (specModeTime != null) {
            string = specModeTime.toString();
        } else {
            string = null;
        }
        if (!(string instanceof String)) {
            string = null;
        }
        pairArr4[4] = TuplesKt.to("spec_mode_time", string);
        pairArr4[5] = TuplesKt.to("panel_width", Integer.valueOf(C350050DhA.LIZIZ()));
        pairArr4[6] = TuplesKt.to("panel_height", Integer.valueOf(C350050DhA.LIZ()));
        if (BuyNowPerformanceOpt.LIZ()) {
            boolValueOf = Boolean.valueOf(StringUtilsKt.isNonNullOrEmpty(this.LJIIIZ.getDetailUrl()));
        } else {
            boolValueOf = null;
        }
        pairArr4[7] = TuplesKt.to("show_detail_entrance", boolValueOf);
        pairArr2[1] = TuplesKt.to("client_params", MapsKt__MapsKt.mapOf(pairArr4));
        String enterFrom = this.LJIIIZ.getEnterFrom();
        if (enterFrom instanceof String) {
            str = enterFrom;
        }
        pairArr2[2] = TuplesKt.to("chain_info", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", str)));
        pairArr[0] = TuplesKt.to("sku_schema_param", MapsKt__MapsKt.mutableMapOf(pairArr2));
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(MapsKt__MapsKt.emptyMap());
        return mapMutableMapOf;
    }

    public C349610DgS(IOrderSchema orderParams, UltimateBuySingleSkuParams ultimateBuySkuParamForSingle) {
        int iIntValue;
        float fFloatValue;
        Integer intOrNull;
        String str;
        Intrinsics.checkNotNullParameter(orderParams, "orderParams");
        Intrinsics.checkNotNullParameter(ultimateBuySkuParamForSingle, "ultimateBuySkuParamForSingle");
        this.LIZ = orderParams;
        this.LIZIZ = ultimateBuySkuParamForSingle;
        this.LIZJ = ultimateBuySkuParamForSingle.getLiveProductRawData();
        List<PromotionBenefitLabel> benefitLabels = ultimateBuySkuParamForSingle.getBenefitLabels();
        ArrayList arrayList = null;
        if (benefitLabels != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : benefitLabels) {
                Map<String, String> extra = ((PromotionBenefitLabel) obj).getExtra();
                if (extra != null) {
                    str = extra.get("pass_through");
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((PromotionBenefitLabel) it.next()).createClone());
            }
        }
        this.LIZLLL = arrayList;
        this.LJ = 1;
        int sceneType = this.LIZIZ.getSceneType();
        this.LJFF = sceneType;
        String promotionId = this.LIZIZ.getPromotionId();
        String eventSessionId = this.LIZIZ.getEventSessionId();
        String detailUrl = this.LIZIZ.getDetailUrl();
        String enterFrom = this.LIZIZ.getEnterFrom();
        this.LJI = GsonUtil.toJson(this.LIZIZ.getDefaultSpecIds());
        this.LJII = this.LIZIZ.getDefaultCount();
        this.LJIIIIZZ = this.LIZIZ.getDisableServerSpecsDefaultSelect();
        Float maskAlpha = this.LIZIZ.getMaskAlpha();
        String queryParam = this.LIZ.getQueryParam("height_percent");
        if (queryParam != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 73;
        }
        String queryParam2 = this.LIZ.getQueryParam("id");
        if (maskAlpha != null) {
            fFloatValue = maskAlpha.floatValue();
        } else {
            fFloatValue = 0.5f;
        }
        this.LJIIIZ = new SkuParams(null, null, null, Boolean.FALSE, null, -1, null, null, null, false, false, "", 0, false, queryParam2, promotionId, null, true, null, null, "", "", "", null, null, false, 1, sceneType, null, null, 0, detailUrl, arrayList, null, null, null, 0, enterFrom, null, null, null, 0, null, null, null, null, false, 0, null, null, 0, null, Integer.valueOf(iIntValue), null, fFloatValue, null, null, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), null, "", null, 0L, "UltimateBuySkuParamForSingle.generateSkuParams", null, null, null, null, null, false, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, 0, false, null, "", "", false, null, null, eventSessionId, null, null, null, null, null);
    }
}
