package com.bytedance.android.live.broadcast.api;

import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.api.model.CounteractInfo;
import com.bytedance.android.live.broadcast.model.WaitingReviewInfo;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes52.dex */
public interface CoreRoomApi {
    @GET("/webcast/room/anchor_off_blocking/")
    Observable<C12M5<Unit>> anchorOffBlocking(@Query("popup_strategy") String str);

    @FormUrlEncoded
    @POST("/webcast/review/education_block_callback")
    Observable<C12M5<Unit>> cancelEducation(@Field("room_id") String str, @Field("education_task_record_id") String str2, @Field("user_action") int i);

    @GET("/webcast/room/ending_counteract_info/")
    Observable<C941030aUE<CounteractInfo>> fetchEndingBlockingStrategy(@Query("room_id") long j);

    @GET("/webcast/room/auditing/info/")
    Observable<C12M5<WaitingReviewInfo>> getReviewInfo(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/room/event_report/")
    Observable<C941030aUE<Object>> roomEventReport(@Field("item_type") int i, @Field("item_id") long j, @Field("event_scene_type") int i2, @Field("room_id") long j2, @Field(MiPushMessage.KEY_EXTRA) String str);

    @FormUrlEncoded
    @POST("/webcast/room/update_location_info/")
    Observable<C941030aUE<Void>> updateLocationInfo(@Field("room_id") long j);
}
