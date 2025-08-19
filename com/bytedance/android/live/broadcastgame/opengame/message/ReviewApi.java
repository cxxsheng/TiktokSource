package com.bytedance.android.live.broadcastgame.opengame.message;

import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes16.dex */
public interface ReviewApi {
    @POST("/wsos_v2/webcast_interact_open/object_exists/")
    Observable<UploadCheckRsp> preUploadCheck(@Body PreUploadCheckBean preUploadCheckBean);

    @FormUrlEncoded
    @PbRequest("live_game")
    @POST("/webcast/openapi/panel/hide/")
    Observable<C941030aUE<Object>> reportPanelHide(@Field(Constants.APP_ID) String str, @Field("room_id") long j);

    @FormUrlEncoded
    @PbRequest("live_game")
    @POST("/webcast/openapi/panel/show/")
    Observable<C941030aUE<Object>> reportPanelShow(@Field(Constants.APP_ID) String str, @Field("room_id") long j);

    @FormUrlEncoded
    @PbRequest("live_game")
    @POST("/webcast/openapi/screenshot/audit/")
    Observable<C941030aUE<Object>> sendScreenShotAudit(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("recall_id") long j2, @Field("audit_list") String str2);

    @Headers({"Content-Type:image/jpeg"})
    @POST("/wsos_v2/webcast_interact_open/upload/")
    Observable<UploadFileRsp> uploadFiles(@Body RequestBody requestBody);
}
