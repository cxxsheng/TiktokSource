package com.bytedance.android.live.broadcastgame.openplatform.api;

import X.C12M5;
import X.C2462209e5;
import X.C2462409e7;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes25.dex */
public interface MiniAppPreModifyCheckApi {
    @Headers({"Content-Type: application/json"})
    @POST("/webcast/microapp/pre_modify_check/")
    Single<C12M5<C2462409e7>> preCheck(@Body C2462209e5 c2462209e5);
}
