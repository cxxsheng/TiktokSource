package com.bytedance.android.ec.core.hybrid.prefetch;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes7.dex */
public interface NativePrefetchApi {
    @GET
    Observable<String> prefetchForGet(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @NaPrefetch
    @GET
    Observable<NativePrefetchResponse> prefetchForGetV2(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @POST
    Observable<String> prefetchForPost(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, @Body JsonObject jsonObject);

    @POST
    @NaPrefetch
    Observable<NativePrefetchResponse> prefetchForPostV2(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, @Body JsonObject jsonObject);
}
