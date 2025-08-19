package com.bytedance.android.blender.base.core.hybrid.bridge;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Flowable;
import java.util.Map;

/* loaded from: classes35.dex */
public interface EcomShowInfoUploadApi {
    @GET("aweme/sdk/report")
    Flowable<CommerceBaseResponse> requestWithParams(@QueryMap(encode = true) Map<String, String> map, @Query("retry") int i);
}
