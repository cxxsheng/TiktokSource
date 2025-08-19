package com.bytedance.android.blender.base.core.network.prefetch;

import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes32.dex */
public interface IECBlenderPrefetchApi {
    @GET
    Observable<BlenderResponse> blenderDslPrefetch(@Url String str, @HeaderMap Map<String, String> map, @QueryMap Map<String, String> map2, @ExtraInfo Object obj);

    @GET
    Observable<BlenderResponse> blenderGetPrefetch(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, @ExtraInfo Object obj);

    @POST
    Observable<BlenderResponse> blenderPostPrefetch(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, @Body JsonObject jsonObject, @ExtraInfo Object obj);
}
