package com.bytedance.android.live.v2.net;

import X.C941030aUE;
import com.bytedance.android.live.v2.StrategyDataModel;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Method;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes16.dex */
public interface StrategyPlatformApiForSaasV2 {
    Observable<C941030aUE<StrategyDataModel>> fetchStrategySource(@Header("x-tt-request-tag") String str, @Method("CUSTOM") String str2, @Url String str3, @HeaderMap Map<String, String> map, @QueryMap(encode = true) Map<String, String> map2, @Body Map<String, Object> map3);
}
