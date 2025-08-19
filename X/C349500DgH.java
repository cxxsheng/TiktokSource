package X;

import android.net.Uri;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0DgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349500DgH {
    public final Uri LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final long LJIIIZ;
    public final boolean LJIIJ;
    public final Float LJIIJJI;
    public final int LJIIL;
    public final List<PromotionBenefitLabel> LJIILIIL;
    public final SkuParams LJIILJJIL;

    public final Map<String, Object> LIZ() {
        String detailUrl;
        String string;
        Boolean boolValueOf;
        Pair[] pairArr = new Pair[1];
        Pair[] pairArr2 = new Pair[3];
        Pair[] pairArr3 = new Pair[5];
        String strValueOf = String.valueOf(this.LJIILJJIL.getActionType());
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type kotlin.String");
        pairArr3[0] = TuplesKt.to("action_type", strValueOf);
        String strValueOf2 = String.valueOf(this.LJIILJJIL.getSceneType());
        Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type kotlin.String");
        pairArr3[1] = TuplesKt.to("scene_type", strValueOf2);
        List<PromotionBenefitLabel> benefitLabels = this.LJIILJJIL.getBenefitLabels();
        String str = null;
        if (!(benefitLabels instanceof List)) {
            benefitLabels = null;
        }
        pairArr3[2] = TuplesKt.to("coupon_tags", benefitLabels);
        pairArr3[3] = TuplesKt.to("live_product_raw_data", this.LIZLLL);
        if (BuyNowPerformanceOpt.LIZ()) {
            detailUrl = null;
        } else {
            detailUrl = this.LJIILJJIL.getDetailUrl();
        }
        pairArr3[4] = TuplesKt.to("detail_url", detailUrl);
        pairArr2[0] = TuplesKt.to("biz_context", MapsKt__MapsKt.mapOf(pairArr3));
        Pair[] pairArr4 = new Pair[8];
        pairArr4[0] = TuplesKt.to("default_spec_id", this.LJIIIIZZ);
        pairArr4[1] = TuplesKt.to("default_count", Long.valueOf(this.LJIIIZ));
        pairArr4[2] = TuplesKt.to("disable_server_specs_default_select", Boolean.valueOf(this.LJIIJ));
        Integer specMode = this.LJIILJJIL.getSpecMode();
        if (!(specMode instanceof Integer)) {
            specMode = null;
        }
        pairArr4[3] = TuplesKt.to("spec_mode", specMode);
        Long specModeTime = this.LJIILJJIL.getSpecModeTime();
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
            boolValueOf = Boolean.valueOf(StringUtilsKt.isNonNullOrEmpty(this.LJIILJJIL.getDetailUrl()));
        } else {
            boolValueOf = null;
        }
        pairArr4[7] = TuplesKt.to("show_detail_entrance", boolValueOf);
        pairArr2[1] = TuplesKt.to("client_params", MapsKt__MapsKt.mapOf(pairArr4));
        String enterFrom = this.LJIILJJIL.getEnterFrom();
        if (enterFrom instanceof String) {
            str = enterFrom;
        }
        pairArr2[2] = TuplesKt.to("chain_info", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", str)));
        pairArr[0] = TuplesKt.to("sku_schema_param", MapsKt__MapsKt.mutableMapOf(pairArr2));
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(MapsKt__MapsKt.emptyMap());
        return mapMutableMapOf;
    }

    public C349500DgH(Uri uri) {
        JSONObject jSONObjectOrNull;
        int iIntValue;
        int iIntValue2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        Float floatOrNull;
        int iIntValue3;
        List<PromotionBenefitLabel> listEmptyList;
        float fFloatValue;
        Integer intOrNull;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        Integer intOrNull2;
        String strOptString11;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "sku_params_ultimate");
        String strOptString12 = null;
        if (queryParameterSafely != null) {
            jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(queryParameterSafely);
        } else {
            jSONObjectOrNull = null;
        }
        if (jSONObjectOrNull != null && (strOptString11 = jSONObjectOrNull.optString("action_type", ProfileManager.VERSION)) != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString11)) != null) {
            iIntValue = intOrNull3.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZIZ = iIntValue;
        if (jSONObjectOrNull != null && (strOptString10 = jSONObjectOrNull.optString("scene_type", "0")) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString10)) != null) {
            iIntValue2 = intOrNull2.intValue();
        } else {
            iIntValue2 = 0;
        }
        this.LIZJ = iIntValue2;
        if (jSONObjectOrNull != null) {
            strOptString = jSONObjectOrNull.optString("live_product_raw_data", "");
        } else {
            strOptString = null;
        }
        this.LIZLLL = strOptString;
        this.LJ = (jSONObjectOrNull == null || (strOptString9 = jSONObjectOrNull.optString("promotion_id", "")) == null) ? "" : strOptString9;
        this.LJFF = (jSONObjectOrNull == null || (strOptString8 = jSONObjectOrNull.optString("event_session_id", "")) == null) ? "" : strOptString8;
        this.LJI = (jSONObjectOrNull == null || (strOptString7 = jSONObjectOrNull.optString("detail_url", "")) == null) ? "" : strOptString7;
        if (jSONObjectOrNull != null) {
            strOptString2 = jSONObjectOrNull.optString("enter_from", "");
        } else {
            strOptString2 = null;
        }
        this.LJII = strOptString2;
        if (jSONObjectOrNull != null) {
            strOptString3 = jSONObjectOrNull.optString("default_spec_id", "");
        } else {
            strOptString3 = null;
        }
        this.LJIIIIZZ = strOptString3;
        if (jSONObjectOrNull != null) {
            strOptString4 = jSONObjectOrNull.optString("default_count", "");
        } else {
            strOptString4 = null;
        }
        this.LJIIIZ = C337620D5h.LJIJJLI(1L, strOptString4);
        if (jSONObjectOrNull != null) {
            strOptString5 = jSONObjectOrNull.optString("disable_server_specs_default_select", "false");
        } else {
            strOptString5 = null;
        }
        this.LJIIJ = C337620D5h.LJIIJJI(strOptString5, false);
        if (jSONObjectOrNull != null && (strOptString6 = jSONObjectOrNull.optString("mask_alpha", "")) != null) {
            floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString6);
        } else {
            floatOrNull = null;
        }
        this.LJIIJJI = floatOrNull;
        String queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri, "height_percent");
        if (queryParameterSafely2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameterSafely2)) != null) {
            iIntValue3 = intOrNull.intValue();
        } else {
            iIntValue3 = 73;
        }
        this.LJIIL = iIntValue3;
        if (jSONObjectOrNull != null) {
            try {
                strOptString12 = jSONObjectOrNull.optString("coupon_tags", "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.ult.ult2", "<i", "java/lang/Exception", ProfileManager.VERSION);
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        listEmptyList = GsonUtil.toList(strOptString12, PromotionBenefitLabel[].class);
        this.LJIILIIL = listEmptyList;
        int i = this.LIZIZ;
        String queryParameterSafely3 = SchemaUtilsKt.getQueryParameterSafely(this.LIZ, "id");
        String str = this.LJ;
        int i2 = this.LIZJ;
        String str2 = this.LJFF;
        String str3 = this.LJI;
        String str4 = this.LJII;
        Float f = this.LJIIJJI;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.5f;
        }
        this.LJIILJJIL = new SkuParams(null, null, null, Boolean.FALSE, null, -1, null, null, null, false, false, "", 0, false, queryParameterSafely3, str, null, true, null, null, "", "", "", null, null, false, i, i2, null, null, 0, str3, listEmptyList, null, null, null, 0, str4, null, null, null, 0, null, null, null, null, false, 0, null, null, 0, null, Integer.valueOf(this.LJIIL), null, fFloatValue, null, null, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), null, "", null, 0L, "UltimateBuySkuParamForSingle.generateSkuParams", null, null, null, null, null, false, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, 0, false, null, "", "", false, null, null, str2, null, null, null, null, null);
    }
}
