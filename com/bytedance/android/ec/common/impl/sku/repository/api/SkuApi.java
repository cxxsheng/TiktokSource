package com.bytedance.android.ec.common.impl.sku.repository.api;

import X.C348370DeS;
import com.bytedance.android.ec.common.impl.sku.repository.dto.AddCartResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.CommonSkusUpdateResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInstallmentItemResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface SkuApi {
    public static final C348370DeS LIZ = C348370DeS.LIZ;

    @FormUrlEncoded
    @POST("https://ec.snssdk.com/cart/cartAdd")
    Observable<AddCartResponse> addShopCart(@Query("ecom_page_type") String str, @Field("campaign_id") String str2, @Field("product_id") String str3, @Field("origin_type") String str4, @Field("origin_id") String str5, @Field("combo_id") String str6, @Field("combo_num") String str7, @Field("spec_desc") String str8, @Field("device_id") String str9, @Field(MiPushMessage.KEY_EXTRA) String str10, @Field("author_id") String str11, @Field("sec_author_id") String str12, @Field("product_channel_id") String str13, @Field("product_channel_type") int i, @Field("bcm_chain") String str14, @Field("custom_property_list") String str15, @Field("sale_package_list") String str16);

    @FormUrlEncoded
    @POST("https://ec.snssdk.com/cart/cartAdd_new")
    Observable<String> addShopCartNewString(@Field("product_id") String str, @Field("combo_id") String str2, @Field("combo_num") String str3, @Field(MiPushMessage.KEY_EXTRA) String str4, @Field("product_channel_id") String str5, @Field("product_channel_type") int i, @Field("bcm_chain") String str6, @Field("custom_property_list") String str7, @Field("sale_package_list") String str8);

    @GET("https://lianmengapi.snssdk.com/live/promotion/checkpaynotification/")
    Observable<SkuCheckPayNotificationResponse> checkPayNotification(@Query("promotion_ids") String str, @Query("author_id") String str2, @Query("sec_author_id") String str3);

    @FormUrlEncoded
    @POST("https://lianmengapi.snssdk.com/live/promotion/skucheck/")
    Observable<Object> checkPromotionSkuInLive(@Field("promotion_id") String str, @Field("product_id") String str2, @Field("sku_id") String str3, @Field("buy_num") long j, @Field("author_id") String str4, @Field("author_open_id") String str5, @Field("sec_author_id") String str6, @Field("room_id") String str7, @Field("entrance_info") String str8, @Field("channel_id") String str9, @Field("channel_type") Integer num);

    @GET("https://lianmengapi.snssdk.com/live/promotion/checkskupaynotification/")
    Observable<SkuCheckPayNotificationResponse> checkSkuPayNotification(@Query("promotion_id") String str, @Query("sku_id") String str2, @Query("author_id") String str3, @Query("sec_author_id") String str4);

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/ecom/common_skus/update/")
    Observable<CommonSkusUpdateResponse> commonSkuUpdate(@Field("selected_num") long j, @Field("param") String str);

    @FormUrlEncoded
    @POST("https://lianmengapi.snssdk.com/live/promotion/common_skus/")
    Observable<SkuInfoResponseDTO> getSkuInfo(@Field("promotion_id") String str, @Field("product_id") String str2, @Field("author_id") String str3, @Field("author_open_id") String str4, @Field("sec_author_id") String str5, @Field("room_id") String str6, @Field("item_id") String str7, @Field("button_type") long j, @Field("scene_type") int i, @Field("action_type") int i2, @Field("use_new_price") Integer num, @Field("address_id") String str8, @Field("marketing_channel") String str9, @Field("gps_on") Integer num2, @Field("entrance_info") String str10, @Field("combination_id") String str11, @Field("default_select") String str12, @Field("select_car_id") String str13, @Field("order_param") String str14, @Field("enter_from") String str15, @Field("extra_params") String str16, @Field("channel_id") String str17, @Field("channel_type") Integer num3, @Field("height_percent") Integer num4, @Field("sku_optimize_type") Integer num5, @Field("spec_mode") Integer num6, @Field("spec_mode_time") Long l, @Field("address_detail") String str18, @Field("biz_campaign_type") String str19, @Field("toutiao_app_id") Integer num7, @Field("ngroup_buy_token") String str20);

    @GET("https://aweme.snssdk.com/aweme/v2/shop/promotion/installment/item/")
    Observable<SkuInstallmentItemResponse> getSkuInstallmentInfo(@Query("promotion_id") String str, @Query("product_id") String str2, @Query("sku_id") String str3, @Query("combo_num") long j, @Query("price") long j2, @Query("author_id") String str4, @Query("sec_author_id") String str5, @Query("marketing_channel") String str6, @Query("ecom_scene_id") String str7, @Query("room_id") String str8, @Query("sku_optimize_type") Integer num);
}
