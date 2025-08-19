package com.bytedance.android.livesdk.commerce.coupon;

import X.C1EQV;
import X.C1EQW;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes25.dex */
public interface LiveCouponApi {
    @GET("https://lianmengapi.snssdk.com/live/coupon/getcurrent/")
    Observable<C1EQV> queryCurCouponInfo(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("https://lianmengapi.snssdk.com/live/coupon/apply/")
    Observable<C1EQW> tryApplyCurCouponInfo(@FieldMap Map<String, String> map);
}
