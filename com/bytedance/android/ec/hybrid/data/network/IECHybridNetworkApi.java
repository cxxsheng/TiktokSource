package com.bytedance.android.ec.hybrid.data.network;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

/* loaded from: classes7.dex */
public interface IECHybridNetworkApi {

    @Target(allowedTargets = {AnnotationTarget.FUNCTION})
    @Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes17.dex */
    public @interface ConvertChunkedDataToString {
    }

    @GET
    Observable<String> get(@Url String str, @Header("Cookie") String str2, @HeaderMap Map<String, String> map, @QueryMap Map<String, Object> map2);

    @ConvertChunkedDataToString
    @GET
    @Streaming
    Observable<ChunkDataStream<String>> getChunked(@Url String str, @Header("Cookie") String str2, @HeaderMap Map<String, String> map, @QueryMap Map<String, Object> map2);

    @POST
    Observable<String> post(@Url String str, @Header("Cookie") String str2, @HeaderMap Map<String, String> map, @Body JsonObject jsonObject);

    @ConvertChunkedDataToString
    @POST
    @Streaming
    Observable<ChunkDataStream<String>> postChunked(@Url String str, @Header("Cookie") String str2, @HeaderMap Map<String, String> map, @Body JsonObject jsonObject);
}
