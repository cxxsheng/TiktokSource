package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C260910A4g;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface CouponApi {
    @GET("/open/promotion/show_coupon_entrance/")
    Observable<C12M5<C260910A4g>> fetchSendCouponEntranceInfo(@Query("entrance_way") int i);

    @GET
    Observable<C12M5<C260910A4g>> fetchSendCouponEntranceInfoBOE(@Url String str, @Query("entrance_way") int i);
}
