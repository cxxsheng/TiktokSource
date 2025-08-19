package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1459260ny5;
import X.C1459430nyM;
import X.C941030aUE;
import X.C965770b88;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface GameReportApi {
    @GET("/webcast/openapi/report/reason_list/")
    Observable<C941030aUE<C1459260ny5>> getReportReasonList(@Query(Scene.SCENE_SERVICE) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/report/baseinfo/submit/")
    Observable<C941030aUE<C1459430nyM>> submitReportBaseInfoRequest(@Query(Constants.APP_ID) String str, @Query("reason_id") String str2, @Query("report_desc") String str3, @Query("report_uris") String str4, @Query("room_id") long j, @Query("reason_desc") String str5, @Query("no_extra") Boolean bool, @Query("app_path") String str6, @Query("app_query") String str7);

    @POST("/webcast/openapi/report/extrainfo/submit/")
    Observable<C941030aUE<Object>> submitReportExtraInfoRequest(@Query("report_id") String str, @Query("app_screenshot_oids") String str2, @Query("full_screenshot_oids") String str3, @Query("room_id") String str4);

    @POST("/wsos_v2/webcast_interact_open/upload/")
    Observable<C965770b88> uploadImg(@Body TypedOutput typedOutput);
}
