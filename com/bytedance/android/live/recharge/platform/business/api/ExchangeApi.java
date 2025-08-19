package com.bytedance.android.live.recharge.platform.business.api;

import X.C1430760nE7;
import X.C21198617qn;
import com.bytedance.android.live.recharge.exchange.model.HSExchangeInfoData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface ExchangeApi {
    @GET
    Observable<C1430760nE7<HSExchangeInfoData, C21198617qn>> getHSExchangeInfo(@Url String str, @Query("activity_id") String str2, @Query("category") String str3);
}
