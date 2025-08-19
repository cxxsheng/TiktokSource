package com.bytedance.android.live.broadcast.utils;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface RoomReportApi {
    @FormUrlEncoded
    @POST("/webcast/room/event_report/")
    Observable<C941030aUE<Object>> roomEventReport(@Field("item_type") int i, @Field("item_id") long j, @Field("event_scene_type") int i2, @Field("room_id") long j2, @Field(MiPushMessage.KEY_EXTRA) String str);
}
