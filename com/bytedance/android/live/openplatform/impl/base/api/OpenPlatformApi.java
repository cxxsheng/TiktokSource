package com.bytedance.android.live.openplatform.impl.base.api;

import X.C12M5;
import X.C1475220oNp;
import X.C941030aUE;
import X.C945150aas;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes16.dex */
public interface OpenPlatformApi {
    @GET("/webcast/openapi/bootconfig/")
    Observable<C12M5<C1475220oNp>> getBootConfig(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/room/upload/image/")
    Single<C941030aUE<C945150aas>> uploadImage(@Body TypedOutput typedOutput);
}
