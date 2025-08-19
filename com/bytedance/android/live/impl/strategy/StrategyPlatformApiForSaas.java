package com.bytedance.android.live.impl.strategy;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface StrategyPlatformApiForSaas {
    @POST("/webcast/openapi/strategy/setting/")
    Observable<C941030aUE<Strategy>> fetchStrategySource(@Header("x-tt-request-tag") String str, @Query("strategy_hash") String str2);
}
