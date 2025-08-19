package com.bytedance.android.live.core.verify.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IOcrVerifyApi {
    @GET("/webcast/certification/query/")
    Observable<C941030aUE<JsonObject>> queryPollingStatus(@Query("verify_channel") String str, @Query("byte_token") String str2, @Query(Scene.SCENE_SERVICE) int i, @Query("enter_from") String str3, @Query("skip_record_verify") boolean z, @Query("cert_type") String str4, @Query("byte_scene") String str5, @Query("children_cert_token") String str6, @Query("youth_cert_scene") int i2, @QueryMap Map<String, String> map);

    @GET("/webcast/certification/query/")
    Observable<C941030aUE<JsonObject>> queryPollingStatus(@Query("verify_channel") String str, @Query("byte_token") String str2, @Query("enter_from") String str3, @Query("skip_record_verify") boolean z, @Query("cert_type") String str4, @Query("byte_scene") String str5, @Query("children_cert_token") String str6, @Query("youth_cert_scene") int i, @QueryMap Map<String, String> map);
}
