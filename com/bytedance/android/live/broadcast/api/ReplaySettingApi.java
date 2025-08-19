package com.bytedance.android.live.broadcast.api;

import X.C1443480nYd;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface ReplaySettingApi {
    @GET("/webcast/room/replay/setting/")
    Observable<C941030aUE<C1443480nYd>> getSettingInfo();

    @FormUrlEncoded
    @POST("/webcast/room/replay/setting_update/")
    Observable<C941030aUE<C1443480nYd>> updateRealTimePlaybackSetting(@Field("realtime_replay_enabled") boolean z);

    @FormUrlEncoded
    @POST("/webcast/room/replay/setting_update/")
    Observable<C941030aUE<C1443480nYd>> updateRealTimePlaybackSetting(@Field("realtime_replay_enabled") boolean z, @Field("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/room/replay/setting_update/")
    Observable<C941030aUE<C1443480nYd>> updateSetting(@Field("replay_switch") int i, @Field("enabled") boolean z);

    @FormUrlEncoded
    @POST("/webcast/room/replay/setting_update/")
    Observable<C941030aUE<C1443480nYd>> updateSetting(@Field("replay_switch") int i, @Field("enabled") boolean z, @Field("room_id") long j);
}
