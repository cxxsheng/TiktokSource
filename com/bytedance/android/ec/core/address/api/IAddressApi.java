package com.bytedance.android.ec.core.address.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes47.dex */
public interface IAddressApi {
    @FormUrlEncoded
    @POST("/address/sdk/getAddress/")
    Observable<GetAddressResponse> getAddress(@Header("x-tt-request-tag") String str, @Field("gps_on") boolean z, @Field("change_type") String str2, @Field("address_id") String str3, @Field("address_type") Integer num, @Field("addr_payload") String str4, @Field("extra_payload") String str5, @Field("hit_opt_request") int i);

    @FormUrlEncoded
    @POST("/address/sdk/report/")
    Observable<ReportAddressResponse> reportAddress(@Field("source") String str, @Field("addr_payload") String str2, @Field("channel_type") Integer num);
}
