package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C2503509kk;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.request.ModifyShelfRequest;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.ModifyShelfResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.UpdateShelfCardStatusResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface ShelfApi {
    @Headers({"Content-Type: application/json"})
    @POST("/webcast/microapp/shelf/modify/")
    Observable<C12M5<ModifyShelfResponse>> modifyShelf(@Body ModifyShelfRequest modifyShelfRequest);

    @FormUrlEncoded
    @POST("/webcast/microapp/shelf/remove/")
    Observable<C12M5<C2503509kk>> removeShelf(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("start_id") long j2, @Field("open_extra") String str2);

    @FormUrlEncoded
    @POST("/webcast/microapp/shelf_card/status/update/")
    Observable<C12M5<UpdateShelfCardStatusResponse>> updateShelfCardStatus(@Field("room_id") long j, @Field("card_id") long j2, @Field("status") long j3);
}
