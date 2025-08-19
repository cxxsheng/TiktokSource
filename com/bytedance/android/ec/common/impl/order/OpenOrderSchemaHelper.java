package com.bytedance.android.ec.common.impl.order;

import com.bytedance.android.ec.common.api.order.IOpenOrderSchemaHelper;
import com.bytedance.android.ec.common.api.order.IOrderSchemaService;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.model.order.AdParams;
import com.bytedance.android.ec.model.order.OrderSchemaVO;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OpenOrderSchemaHelper implements IOpenOrderSchemaHelper {
    public static final Lazy<Map<Class<? extends IOrderSchemaService>, OpenOrderSchemaHelper>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(6));
    public final IOrderSchemaService LIZ;

    public OpenOrderSchemaHelper(IOrderSchemaService iOrderSchemaService) {
        this.LIZ = iOrderSchemaService;
    }

    public static JSONObject LIZ(JSONObject jSONObject, OrderSchemaVO orderSchemaVO) throws JSONException {
        AdParams adParams = orderSchemaVO.getAdParams();
        if (adParams == null || !StringUtilsKt.isNonNullOrEmpty(adParams.getCid()) || jSONObject == null) {
            return null;
        }
        jSONObject.put("cid", adParams.getCid());
        String logExtra = adParams.getLogExtra();
        if (logExtra != null) {
            jSONObject.put("log_extra", logExtra);
        }
        String adExtraData = adParams.getAdExtraData();
        if (adExtraData != null) {
            jSONObject.put("ad_extra_data", adExtraData);
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZIZ(java.util.Map r4, com.bytedance.android.ec.model.order.OrderSchemaVO r5) throws org.json.JSONException {
        /*
            com.bytedance.android.ec.model.order.AdParams r0 = r5.getAdParams()
            r1 = 0
            if (r0 == 0) goto L6b
            java.lang.String r3 = r0.getClickArea()
            if (r3 == 0) goto L6b
            com.bytedance.android.ec.model.order.AdParams r0 = r5.getAdParams()
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.getAdExtraData()
        L17:
            org.json.JSONObject r2 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)
            java.lang.String r0 = "ad_extra_data"
            java.lang.Object r0 = r4.get(r0)
            if (r0 != 0) goto L28
            if (r2 != 0) goto L2f
            return r1
        L26:
            r0 = r1
            goto L17
        L28:
            if (r2 != 0) goto L2f
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        L2f:
            int r1 = r3.hashCode()
            r0 = -1377687758(0xffffffffade22732, float:-2.5710632E-11)
            if (r1 == r0) goto L5d
            r0 = 3046160(0x2e7b10, float:4.26858E-39)
            if (r1 == r0) goto L52
            r0 = 93819220(0x5979154, float:1.4253357E-35)
            if (r1 != r0) goto L68
            java.lang.String r0 = "blank"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L68
            java.lang.String r1 = "live_product_button"
        L4c:
            java.lang.String r0 = "source_page"
            r2.put(r0, r1)
            return r2
        L52:
            java.lang.String r0 = "card"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L68
            java.lang.String r1 = "live_card_button"
            goto L4c
        L5d:
            java.lang.String r0 = "button"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L68
            java.lang.String r1 = "live_confirm_button"
            goto L4c
        L68:
            java.lang.String r1 = ""
            goto L4c
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.order.OpenOrderSchemaHelper.LIZIZ(java.util.Map, com.bytedance.android.ec.model.order.OrderSchemaVO):org.json.JSONObject");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, org.json.JSONObject] */
    public static JSONObject LIZJ(Map map, OrderSchemaVO orderSchemaVO) throws JSONException {
        String str;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (Intrinsics.areEqual(ProfileManager.VERSION, map.get("use_rifle"))) {
            str = "rifle_mega_object";
        } else {
            str = "mega_object";
        }
        AdParams adParams = orderSchemaVO.getAdParams();
        if (adParams != null && StringUtilsKt.isNonNullOrEmpty(adParams.getCid()) && map.get(str) == null) {
            ?? jSONObject = new JSONObject();
            jSONObject.put("cid", adParams.getCid());
            String logExtra = adParams.getLogExtra();
            if (logExtra != null) {
                jSONObject.put("log_extra", logExtra);
            }
            String adExtraData = adParams.getAdExtraData();
            if (adExtraData != null) {
                jSONObject.put("ad_extra_data", adExtraData);
            }
            objectRef.element = jSONObject;
        }
        return (JSONObject) objectRef.element;
    }

    @Override // com.bytedance.android.ec.common.api.order.IOpenOrderSchemaHelper
    public final String generateOrderSchema(String schema, OrderSchemaVO orderSchemaVo) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(schema);
        String strComboId = this.LIZ.comboId(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (strComboId != null) {
            urlBuilderV2.addOrReplaceParam("combo_id", strComboId);
        }
        String strComboNum = this.LIZ.comboNum(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (strComboNum != null) {
            urlBuilderV2.addOrReplaceParam("combo_num", strComboNum);
        }
        JSONObject jSONObjectCjInfo = this.LIZ.cjInfo(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (jSONObjectCjInfo != null) {
            urlBuilderV2.addOrReplaceParam("cj_info", jSONObjectCjInfo);
        }
        JSONObject jSONObjectEntranceInfo = this.LIZ.entranceInfo(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (jSONObjectEntranceInfo != null) {
            urlBuilderV2.addOrReplaceParam("entrance_info", jSONObjectEntranceInfo);
        }
        JSONObject jSONObjectLogData = this.LIZ.logData(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (jSONObjectLogData != null) {
            urlBuilderV2.addOrReplaceParam("log_data", jSONObjectLogData);
        }
        String strMarketingChannel = this.LIZ.marketingChannel(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (strMarketingChannel != null) {
            urlBuilderV2.addOrReplaceParam("marketing_channel", strMarketingChannel);
        }
        urlBuilderV2.addOrReplaceParam("page_init_timestamp", System.currentTimeMillis());
        Map<String, String> mapInsuranceParam = this.LIZ.insuranceParam(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (mapInsuranceParam != null) {
            urlBuilderV2.addOrReplaceParam(mapInsuranceParam);
        }
        String strPoiId = this.LIZ.poiId(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (strPoiId != null) {
            urlBuilderV2.addOrReplaceParam("poi_id", strPoiId);
        }
        String strSpellGroupId = this.LIZ.spellGroupId(null, urlBuilderV2.getMMap(), orderSchemaVo, false);
        if (strSpellGroupId != null) {
            urlBuilderV2.addOrReplaceParam("spell_group_id", strSpellGroupId);
        }
        JSONObject jSONObjectLIZJ = LIZJ(urlBuilderV2.getMMap(), orderSchemaVo);
        if (jSONObjectLIZJ != null) {
            urlBuilderV2.addOrReplaceParam("has_adinfojson", ProfileManager.VERSION);
            urlBuilderV2.addOrReplaceParam("adinfojson", jSONObjectLIZJ);
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(urlBuilderV2.getMMap(), orderSchemaVo);
        if (jSONObjectLIZIZ != null) {
            urlBuilderV2.addOrReplaceParam("ad_extra_data", jSONObjectLIZIZ);
        }
        if (!Intrinsics.areEqual(ProfileManager.VERSION, urlBuilderV2.getMMap().get("use_rifle"))) {
            str = "mega_object";
        } else {
            str = "rifle_mega_object";
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(urlBuilderV2.getMMap().get(str));
        urlBuilderV2.getMMap();
        JSONObject jSONObjectLIZ = LIZ(jSONObjectOrNull, orderSchemaVo);
        if (jSONObjectLIZ != null) {
            urlBuilderV2.addOrReplaceParam("mega_object", jSONObjectLIZ);
        }
        return urlBuilderV2.build();
    }

    @Override // com.bytedance.android.ec.common.api.order.IOpenOrderSchemaHelper
    public final String generateOrderSchemaFromSku(String schema, OrderSchemaVO orderSchemaVo) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(schema);
        JSONObject jSONObjectCjInfo = this.LIZ.cjInfo(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (jSONObjectCjInfo != null) {
            urlBuilderV2.addOrReplaceParam("cj_info", jSONObjectCjInfo);
        }
        String strComboId = this.LIZ.comboId(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (strComboId != null) {
            urlBuilderV2.addOrReplaceParam("combo_id", strComboId);
        }
        String strComboNum = this.LIZ.comboNum(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (strComboNum != null) {
            urlBuilderV2.addOrReplaceParam("combo_num", strComboNum);
        }
        JSONObject jSONObjectEntranceInfo = this.LIZ.entranceInfo(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (jSONObjectEntranceInfo != null) {
            urlBuilderV2.addOrReplaceParam("entrance_info", jSONObjectEntranceInfo);
        }
        JSONObject jSONObjectLogData = this.LIZ.logData(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (jSONObjectLogData != null) {
            urlBuilderV2.addOrReplaceParam("log_data", jSONObjectLogData);
        }
        String strMarketingChannel = this.LIZ.marketingChannel(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (strMarketingChannel != null) {
            urlBuilderV2.addOrReplaceParam("marketing_channel", strMarketingChannel);
        }
        urlBuilderV2.addOrReplaceParam("page_init_timestamp", System.currentTimeMillis());
        Map<String, String> mapInsuranceParam = this.LIZ.insuranceParam(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (mapInsuranceParam != null) {
            urlBuilderV2.addOrReplaceParam(mapInsuranceParam);
        }
        String strPoiId = this.LIZ.poiId(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (strPoiId != null) {
            urlBuilderV2.addOrReplaceParam("poi_id", strPoiId);
        }
        String strSpellGroupId = this.LIZ.spellGroupId(null, urlBuilderV2.getMMap(), orderSchemaVo, true);
        if (strSpellGroupId != null) {
            urlBuilderV2.addOrReplaceParam("spell_group_id", strSpellGroupId);
        }
        JSONObject jSONObjectLIZJ = LIZJ(urlBuilderV2.getMMap(), orderSchemaVo);
        if (jSONObjectLIZJ != null) {
            urlBuilderV2.addOrReplaceParam("has_adinfojson", ProfileManager.VERSION);
            urlBuilderV2.addOrReplaceParam("adinfojson", jSONObjectLIZJ);
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(urlBuilderV2.getMMap(), orderSchemaVo);
        if (jSONObjectLIZIZ != null) {
            urlBuilderV2.addOrReplaceParam("ad_extra_data", jSONObjectLIZIZ);
        }
        if (!Intrinsics.areEqual(ProfileManager.VERSION, urlBuilderV2.getMMap().get("use_rifle"))) {
            str = "mega_object";
        } else {
            str = "rifle_mega_object";
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(urlBuilderV2.getMMap().get(str));
        urlBuilderV2.getMMap();
        JSONObject jSONObjectLIZ = LIZ(jSONObjectOrNull, orderSchemaVo);
        if (jSONObjectLIZ != null) {
            urlBuilderV2.addOrReplaceParam("mega_object", jSONObjectLIZ);
        }
        return urlBuilderV2.build();
    }
}
