package com.bytedance.android.livesdk.dynamicstrategy.impl.source;

import X.C1430760nE7;
import X.C1619710s8s;
import X.C1619750s8w;
import X.C2488909iO;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface DynamicStrategyApi {
    @GET("/webcast/strategy/rule")
    Observable<C1430760nE7<C1619750s8w, C2488909iO>> fetchStrategy(@Query("request_scene") int i, @Query("verification_key") String str, @Header("x-tt-request-tag") String str2);

    @PbRequest("dynamic_strategy")
    @GET("/webcast/strategy/feature/")
    Observable<C1430760nE7<C1619710s8s, C2488909iO>> getFeature(@Query("request_scene") int i, @Query("verification_key") String str, @Query("feature_keys") String str2, @Header("x-tt-request-tag") String str3, @Query("raw_data") boolean z);
}
