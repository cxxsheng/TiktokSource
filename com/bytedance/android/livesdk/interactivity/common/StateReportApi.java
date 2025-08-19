package com.bytedance.android.livesdk.interactivity.common;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface StateReportApi {
    @FormUrlEncoded
    @POST("/webcast/room/event_report/")
    Observable<C941030aUE<Object>> roomEventReport(@Field("item_type") int i, @Field("item_id") long j, @Field("event_scene_type") int i2, @Field("room_id") long j2, @Field("live_id") long j3, @Field("anchor_id") String str);
}
