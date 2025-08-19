package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.order.IOpenOrderSchemaHelper;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.hybrid.ab.HybridSettingKey;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.WebEventUtil;
import com.bytedance.android.ec.model.ButtonType;
import com.bytedance.android.ec.model.ButtonTypeKt;
import com.bytedance.android.ec.model.BuyButtonParamsKt;
import com.bytedance.android.ec.model.ClickButtonParam;
import com.bytedance.android.ec.model.SingleClickParam;
import com.bytedance.android.ec.model.order.OrderSchemaVO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D9Z, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9Z {
    public static final /* synthetic */ int LJIJJ = 0;
    public final C0DPR LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final List<PromotionDiscountLabel> LJIJ;
    public final List<C0DPH> LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D9Z)) {
            return false;
        }
        C0D9Z c0d9z = (C0D9Z) obj;
        return Intrinsics.areEqual(this.LIZ, c0d9z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d9z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d9z.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d9z.LIZLLL) && Intrinsics.areEqual(this.LJ, c0d9z.LJ) && Intrinsics.areEqual(this.LJFF, c0d9z.LJFF) && Intrinsics.areEqual(this.LJI, c0d9z.LJI) && Intrinsics.areEqual(this.LJII, c0d9z.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0d9z.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0d9z.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0d9z.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0d9z.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0d9z.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0d9z.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0d9z.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0d9z.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0d9z.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0d9z.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c0d9z.LJIJ) && Intrinsics.areEqual(this.LJIJI, c0d9z.LJIJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        String str4 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILJJIL;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILL;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIZILJ;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<PromotionDiscountLabel> list = this.LJIJ;
        return ((iHashCode12 + (list != null ? list.hashCode() : 0)) * 31) + this.LJIJI.hashCode();
    }

    public final String toString() {
        return "ShoppingPurchaseButtonModel(presenter=" + this.LIZ + ", name=" + this.LIZIZ + ", schema=" + this.LIZJ + ", productId=" + this.LIZLLL + ", promotionId=" + this.LJ + ", shopId=" + this.LJFF + ", authorId=" + this.LJI + ", secAuthorId=" + this.LJII + ", groupId=" + this.LJIIIIZZ + ", marketingChannel=" + this.LJIIIZ + ", roomId=" + this.LJIIJ + ", itemId=" + this.LJIIJJI + ", metaParams=" + this.LJIIL + ", entranceInfo=" + this.LJIILIIL + ", promotionSource=" + this.LJIILJJIL + ", enterFrom=" + this.LJIILL + ", logExtra=" + this.LJIILLIIL + ", trackAdditions=" + this.LJIIZILJ + ", discountLabels=" + this.LJIJ + ", buttonModelList=" + this.LJIJI + ')';
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZIZ(java.lang.String r6) {
        /*
            if (r6 == 0) goto L29
            int r0 = r6.length()
            if (r0 <= 0) goto Lf
            r0 = 1
        L9:
            if (r0 != 0) goto Lc
            r6 = 0
        Lc:
            if (r6 == 0) goto L29
            goto L11
        Lf:
            r0 = 0
            goto L9
        L11:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L17
            r5.<init>(r6)     // Catch: org.json.JSONException -> L17
            goto L2e
        L17:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.w.buy2.sho98"
            java.lang.String r0 = "gjsonob"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto L2e
        L29:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
        L2e:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Iterator r3 = r5.keys()
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        L3c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r1 = r5.optString(r2)
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.put(r2, r1)
            goto L3c
        L55:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D9Z.LIZIZ(java.lang.String):java.util.Map");
    }

    public static String LIZ(ClickButtonParam param, int i) throws JSONException {
        String h5Url;
        Boolean boolValueOf;
        String strGenerateOrderSchema;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object objSubstring;
        JSONObject jSONObject;
        boolean z;
        Long longOrNull;
        IOpenOrderSchemaHelper openOrderSchemaHelper;
        ButtonType buttonType;
        PromotionProductLink links;
        Intrinsics.checkNotNullParameter(param, "param");
        SingleClickParam singleClickParam = (SingleClickParam) CollectionsKt___CollectionsKt.getOrNull(param.getSingleClickParams(), i);
        if (singleClickParam != null && (links = singleClickParam.getLinks()) != null) {
            h5Url = links.getH5Url();
        } else {
            h5Url = null;
        }
        SingleClickParam singleClickParam2 = (SingleClickParam) CollectionsKt___CollectionsKt.getOrNull(param.getSingleClickParams(), i);
        if (singleClickParam2 != null && (buttonType = singleClickParam2.getButtonType()) != null) {
            boolValueOf = Boolean.valueOf(ButtonTypeKt.isMatchPurchase(buttonType));
        } else {
            boolValueOf = null;
        }
        String str = "toString(...)";
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            Uri.Builder builderBuildUpon = Uri.parse(h5Url).buildUpon();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("entrance_info", EcomBcmTracker.appendEntranceInfo((PageFinder) null, param.getEntranceInfo()));
            builderBuildUpon.appendQueryParameter("mega_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (h5Url == null) {
            return "";
        }
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService == null || (openOrderSchemaHelper = iECCommonService.getOpenOrderSchemaHelper(C0D9Y.class, AFLambdaS303S0000000_7.get$arr$(718))) == null || (strGenerateOrderSchema = openOrderSchemaHelper.generateOrderSchema(h5Url, new OrderSchemaVO(null, null, null, true, null, i, param, null, null))) == null) {
            strGenerateOrderSchema = "";
        }
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_JSON_DEAL_DURATION, null);
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "type", "entrance_info");
        commerceMonitorManager.setCategory(strCreateDurationMonitor, Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
        commerceMonitorManager.setExtraLog(strCreateDurationMonitor, "url", h5Url);
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.DEAL_DURATION, null);
        JSONObject jSONObject3 = new JSONObject(param.getEntranceInfo());
        SingleClickParam singleButtonParam = BuyButtonParamsKt.getSingleButtonParam(param, i);
        jSONObject3.put("source_3d", param.getEnterFrom());
        jSONObject3.put("auto_coupon", singleButtonParam.getApplyCoupon() ? 1 : 0);
        jSONObject3.put("coupon_id", singleButtonParam.getApplyCouponIds());
        if (!singleButtonParam.getNeedCheckSku()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject3.put("with_sku", obj);
        jSONObject3.put("commodity_id", param.getPromotionId());
        jSONObject3.put("commodity_type", param.getPromotionSource());
        jSONObject3.put("product_id", param.getProductId());
        if (ButtonTypeKt.isSecKillProduct(singleButtonParam.getButtonType())) {
            if (singleButtonParam.isInSecKillActivity()) {
                obj2 = "seckill";
            } else {
                obj2 = "pre_seckill";
            }
        } else {
            obj2 = null;
        }
        jSONObject3.put("product_activity_type", obj2);
        SingleClickParam singleButtonParam2 = BuyButtonParamsKt.getSingleButtonParam(param, i);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("auto_coupon", singleButtonParam2.getApplyCoupon() ? 1 : 0);
        jSONObject4.put("coupon_id", singleButtonParam2.getApplyCouponIds());
        List<PromotionDiscountLabel> discountLabels = param.getDiscountLabels();
        if (discountLabels != null && (!discountLabels.isEmpty())) {
            int type = discountLabels.get(0).getType();
            if (type != 2) {
                if (type != 3) {
                    obj3 = "0";
                } else {
                    obj3 = "2";
                }
            } else {
                obj3 = ProfileManager.VERSION;
            }
        } else {
            obj3 = null;
        }
        jSONObject4.put("cash_rebate", obj3);
        if (!singleButtonParam2.getNeedCheckSku()) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        jSONObject4.put("with_sku", obj4);
        if (!ButtonTypeKt.isGroupBuy(singleButtonParam2.getButtonType())) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        jSONObject4.put("is_groupbuying", obj5);
        jSONObject4.put("is_explain_apply", StringExtensionsKt.toJSONObject(param.getEntranceInfo()).optString("is_explain_apply", "0"));
        jSONObject4.put("author_id", param.getAuthorId());
        jSONObject4.put("item_id", param.getItemId());
        List<PromotionDiscountLabel> discountLabels2 = param.getDiscountLabels();
        StringBuilder sb = new StringBuilder();
        if (discountLabels2 != null) {
            for (PromotionDiscountLabel promotionDiscountLabel : discountLabels2) {
                if (promotionDiscountLabel.getType() == 1 && promotionDiscountLabel.getId() != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(promotionDiscountLabel.getId());
                    sb2.append(',');
                    sb.append(StringBuilderCache.release(sb2));
                }
            }
        }
        if (sb.length() == 0) {
            objSubstring = sb.toString();
        } else {
            objSubstring = sb.substring(0, sb.length() - 1);
            str = "substring(...)";
        }
        Intrinsics.checkNotNullExpressionValue(objSubstring, str);
        jSONObject4.put("coupon_id", objSubstring);
        if (!BuyNowPerformanceOpt.LJII()) {
            jSONObject = new JSONObject();
            jSONObject.put("biometric_params", ProfileManager.VERSION);
            jSONObject.put("is_jailbreak", C347850Ddc.LIZJ());
            jSONObject.put("cj_sdk", C347850Ddc.LIZLLL());
            jSONObject.put("bio_type", C347850Ddc.LIZ());
        } else {
            jSONObject = null;
        }
        if (Uri.parse(h5Url).getQueryParameter("rifle_mega_object") != null) {
            z = true;
        } else {
            z = false;
        }
        ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
        String strReplaceOrAppendUriParameter = eCUrlUtil.replaceOrAppendUriParameter(eCUrlUtil.replaceOrAppendUriParameter(h5Url, "entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)), "log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
        if (jSONObject != null) {
            strReplaceOrAppendUriParameter = eCUrlUtil.replaceOrAppendUriParameter(strReplaceOrAppendUriParameter, "cj_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        CommerceMonitorManager commerceMonitorManager2 = CommerceMonitorManager.INSTANCE;
        commerceMonitorManager2.stopMetricDurationMonitor(strCreateDurationMonitor, MetricNames.DEAL_DURATION);
        commerceMonitorManager2.reportAndRemoveDurationMonitor(strCreateDurationMonitor);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        String groupId = param.getGroupId();
        if (groupId != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(groupId);
        } else {
            longOrNull = null;
        }
        String strLIZ = C0D0H.LIZ(strReplaceOrAppendUriParameter, null, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, longOrNull, z);
        String strAppendScreenOrientationParamsFromV3EventAdditions = WebEventUtil.appendScreenOrientationParamsFromV3EventAdditions(strLIZ, "log_data", null);
        if (strAppendScreenOrientationParamsFromV3EventAdditions != null) {
            strLIZ = strAppendScreenOrientationParamsFromV3EventAdditions;
        }
        String marketingChannel = param.getMarketingChannel();
        if (marketingChannel == null) {
            marketingChannel = "";
        }
        String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(strLIZ, "marketing_channel", marketingChannel);
        C335400Cyd.LIZ.getClass();
        C0D9O c0d9o = new C0D9O();
        c0d9o.a = strGenerateOrderSchema;
        c0d9o.b = strReplaceOrAppend;
        c0d9o.c = "3d";
        c0d9o.post(null, null);
        if (HybridSettingKey.getAB_ORDER_SCHEMA_OPTIMIZE() == 1 && strGenerateOrderSchema.length() > 0) {
            return strGenerateOrderSchema;
        }
        return strReplaceOrAppend;
    }

    public C0D9Z(C0DPR presenter, String str, String str2, String productId, String promotionId, String shopId, String authorId, String secAuthorId, String str3, String marketingChannel, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<PromotionDiscountLabel> list, List<C0DPH> buttonModelList) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(marketingChannel, "marketingChannel");
        Intrinsics.checkNotNullParameter(buttonModelList, "buttonModelList");
        this.LIZ = presenter;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = productId;
        this.LJ = promotionId;
        this.LJFF = shopId;
        this.LJI = authorId;
        this.LJII = secAuthorId;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = marketingChannel;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = str6;
        this.LJIILIIL = str7;
        this.LJIILJJIL = str8;
        this.LJIILL = str9;
        this.LJIILLIIL = str10;
        this.LJIIZILJ = str11;
        this.LJIJ = list;
        this.LJIJI = buttonModelList;
    }
}
