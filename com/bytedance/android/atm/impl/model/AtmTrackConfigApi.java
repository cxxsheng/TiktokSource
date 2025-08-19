package com.bytedance.android.atm.impl.model;

import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface AtmTrackConfigApi {
    @GET("/api/ad/splash/get_atp_config/")
    Object getAutoTrackConfig(@Query(Constants.APP_ID) int i, @Query(Constants.EXTRA_KEY_APP_VERSION) String str, @Query("platform") int i2, Continuation<? super AtpConfigResponse> continuation);
}
