package com.bytedance.android.ec.common.impl.sku.repository.api;

import X.C337970D6q;
import com.bytedance.android.ec.common.impl.sku.repository.dto.PromotionAutoApplyCouponResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuAppointmentResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface NewSkuApi {
    public static final C337970D6q LIZ = C337970D6q.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/shop/coupon/apply/auto/")
    Observable<PromotionAutoApplyCouponResponse> applyCouponAuto(@Field("product_id") String str, @Field("shop_id") String str2, @Field("price") long j, @Field("marketing_channel") String str3, @Field("author_id") String str4, @Field("sec_author_id") String str5, @Field("channel_id") String str6, @Field("channel_type") Integer num);

    @GET("https://ecom.snssdk.com/aweme/v1/promotion/appoint/")
    Observable<SkuAppointmentResponse> appointNoStock(@Query("promotion_id") String str, @Query("aweme_id") String str2, @Query("product_extra") String str3, @Query("sku_extra") String str4, @Query("op_type") int i);
}
