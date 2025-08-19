package com.bytedance.android.ec.store.api;

import X.C598420NSj;
import com.bytedance.android.ec.store.repository.dto.StoreV2ProductListResponseDTO;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes7.dex */
public interface StoreV2Api {
    public static final C598420NSj LIZ = C598420NSj.LIZ;

    @GET("/aweme/v1/shop/product/list/")
    Observable<StoreV2ProductListResponseDTO> getProductList(@Query("sec_author_id") String str, @Query("material_id") String str2, @Query("goods_type") Long l, @Query("sort_type") Long l2, @Query("key_word") String str3, @Query("cursor") Long l3, @Query("size") long j, @Query("tmp_id") String str4, @Query("token") String str5, @Query("is_custom") Boolean bool, @Query("resource_page") String str6, @Query("pass_through_api") String str7, @Query("custom_ids") String str8, @Query("custom_id_type") Integer num);

    @GET("/aweme/v1/shop/product/list/")
    Observable<StoreV2ProductListResponseDTO> getProductListSearchExp(@Query("sec_author_id") String str, @Query("material_id") String str2, @Query("goods_type") Long l, @Query("sort_type") Long l2, @Query("key_word") String str3, @Query("cursor") Long l3, @Query("size") long j, @Query("tmp_id") String str4, @Query("token") String str5, @Query("is_custom") Boolean bool, @Query("resource_page") String str6, @Query("pass_through_api") String str7, @Query("custom_ids") String str8, @Query("custom_id_type") Integer num, @Query("filter_product_ids") String str9);

    @GET("/window/search/product/")
    Observable<StoreV2ProductListResponseDTO> getProductListSearchNewPath(@Query("sec_author_id") String str, @Query("material_id") String str2, @Query("goods_type") Long l, @Query("sort_type") Long l2, @Query("key_word") String str3, @Query("cursor") Long l3, @Query("size") long j, @Query("tmp_id") String str4, @Query("token") String str5, @Query("is_custom") Boolean bool, @Query("resource_page") String str6, @Query("pass_through_api") String str7, @Query("custom_ids") String str8, @Query("custom_id_type") Integer num, @Query("filter_product_ids") String str9);
}
