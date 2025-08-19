package com.bytedance.android.ec.common.impl.sku.repository;

import X.C337970D6q;
import X.C348360DeR;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.common.impl.sku.repository.api.NewSkuApi;
import com.bytedance.android.ec.common.impl.sku.repository.dto.AddCartResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.PromotionAutoApplyCouponResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuRepository {
    public final C348360DeR LIZ = new C348360DeR();

    public final Observable<SkuInfoResponseDTO> LIZLLL(SkuParams params) throws JSONException {
        long j;
        String marketChannel;
        Intrinsics.checkNotNullParameter(params, "params");
        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToDirectCall(VisitActions.SKU_REQ_COMMON_SKU.getKey(), new ALambdaS838S0100000_7(params, 32));
        }
        C348360DeR c348360DeR = this.LIZ;
        String promotionId = params.getPromotionId();
        String productId = params.getProductId();
        String authorId = params.getAuthorId();
        String authorOpenId = params.getAuthorOpenId();
        String secAuthorId = params.getSecAuthorId();
        String roomId = params.getRoomId();
        if (params.isGroupingBuy()) {
            j = 1;
        } else {
            j = 0;
        }
        int sceneType = params.getSceneType();
        int actionType = params.getActionType();
        String receiveAddressId = params.getReceiveAddressId();
        SkuExtraData skuExtraData = params.getSkuExtraData();
        String creativeId = null;
        if (skuExtraData != null) {
            marketChannel = skuExtraData.getMarketChannel();
        } else {
            marketChannel = null;
        }
        String entranceInfo = params.getEntranceInfo();
        String combinationId = params.getCombinationId();
        String json = GsonUtil.toJson(params.getDefaultSelect());
        String selectCarId = params.getSelectCarId();
        String itemId = params.getItemId();
        String enterFrom = params.getEnterFrom();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_multi", true);
        ECAdLogExtra adLogExtra = params.getAdLogExtra();
        if (adLogExtra != null) {
            creativeId = adLogExtra.getCreativeId();
        }
        jSONObject.putOpt("creative_id", creativeId);
        jSONObject.putOpt("cps_track", params.getCpsTrack());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        String extraParams = params.getExtraParams();
        String channelId = params.getChannelId();
        Integer channelType = params.getChannelType();
        Integer heightPercent = params.getHeightPercent();
        Integer numValueOf = Integer.valueOf(ECExperiments.LJJIJLIJ());
        Integer specMode = params.getSpecMode();
        Long specModeTime = params.getSpecModeTime();
        String addressDetail = params.getAddressDetail();
        String bizCampaignType = params.getBizCampaignType();
        Integer touTiaoAppId = params.getTouTiaoAppId();
        String nGroupBuyToken = params.getNGroupBuyToken();
        c348360DeR.getClass();
        return C348360DeR.LIZJ(promotionId, productId, authorId, authorOpenId, secAuthorId, roomId, j, sceneType, actionType, 1, receiveAddressId, marketChannel, entranceInfo, combinationId, json, selectCarId, itemId, enterFrom, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, extraParams, channelId, channelType, heightPercent, numValueOf, specMode, specModeTime, addressDetail, bizCampaignType, touTiaoAppId, nGroupBuyToken);
    }

    public final Observable LIZIZ(final int i, final String productId, final String comboId, final String comboNum, final String extra, final String channelId, final String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(comboId, "comboId");
        Intrinsics.checkNotNullParameter(comboNum, "comboNum");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToDirectCall(VisitActions.SKU_REQ_ADD_CART.getKey(), new Function0<JSONObject>() { // from class: com.bytedance.android.ec.common.impl.sku.repository.SkuRepository$addShopCartNewString$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    String str2 = productId;
                    String str3 = comboId;
                    String str4 = comboNum;
                    String str5 = extra;
                    String str6 = channelId;
                    int i2 = i;
                    String str7 = str;
                    jSONObject.put("product_id", str2);
                    jSONObject.put("combo_id", str3);
                    jSONObject.put("combo_num", str4);
                    jSONObject.put(MiPushMessage.KEY_EXTRA, str5);
                    jSONObject.put("product_channel_id", str6);
                    jSONObject.put("product_channel_type", i2);
                    jSONObject.put("bcm_chain", str7);
                    return jSONObject;
                }
            });
        }
        this.LIZ.getClass();
        return C348360DeR.LIZIZ(productId, comboId, comboNum, extra, channelId, i, str, null, null);
    }

    public final Observable<PromotionAutoApplyCouponResponse> LIZJ(String productId, String shopId, long j, String str, String authorId, String secAuthorId, String str2, Integer num) {
        Observable<PromotionAutoApplyCouponResponse> observableApplyCouponAuto;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.LIZ.getClass();
        NewSkuApi.LIZ.getClass();
        NewSkuApi newSkuApi = C337970D6q.LIZIZ;
        if (newSkuApi == null || (observableApplyCouponAuto = newSkuApi.applyCouponAuto(productId, shopId, j, str, authorId, secAuthorId, str2, num)) == null) {
            Observable<PromotionAutoApplyCouponResponse> observableError = Observable.error(new Exception("SkuApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableApplyCouponAuto;
    }

    public final Observable<AddCartResponse> LIZ(final String promotionId, final String productId, final String originType, final String originId, final String comboId, final String comboNum, final String specDesc, final String deviceId, final String extra, final String authorId, final String secAuthorId, final String channelId, final int i, final String str) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(originType, "originType");
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(comboId, "comboId");
        Intrinsics.checkNotNullParameter(comboNum, "comboNum");
        Intrinsics.checkNotNullParameter(specDesc, "specDesc");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToDirectCall(VisitActions.SKU_REQ_ADD_CART.getKey(), new Function0<JSONObject>() { // from class: com.bytedance.android.ec.common.impl.sku.repository.SkuRepository$addShopCart$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    String str2 = promotionId;
                    String str3 = productId;
                    String str4 = originType;
                    String str5 = originId;
                    String str6 = comboId;
                    String str7 = comboNum;
                    String str8 = specDesc;
                    String str9 = deviceId;
                    String str10 = extra;
                    String str11 = authorId;
                    String str12 = secAuthorId;
                    String str13 = channelId;
                    int i2 = i;
                    String str14 = str;
                    jSONObject.put("campaign_id", str2);
                    jSONObject.put("product_id", str3);
                    jSONObject.put("origin_type", str4);
                    jSONObject.put("origin_id", str5);
                    jSONObject.put("combo_id", str6);
                    jSONObject.put("combo_num", str7);
                    jSONObject.put("spec_desc", str8);
                    jSONObject.put("device_id", str9);
                    jSONObject.put(MiPushMessage.KEY_EXTRA, str10);
                    jSONObject.put("author_id", str11);
                    jSONObject.put("sec_author_id", str12);
                    jSONObject.put("product_channel_id", str13);
                    jSONObject.put("product_channel_type", i2);
                    jSONObject.put("bcm_chain", str14);
                    return jSONObject;
                }
            });
        }
        this.LIZ.getClass();
        return C348360DeR.LIZ(promotionId, productId, originType, originId, comboId, comboNum, specDesc, deviceId, extra, authorId, secAuthorId, channelId, i, str, null, null);
    }
}
