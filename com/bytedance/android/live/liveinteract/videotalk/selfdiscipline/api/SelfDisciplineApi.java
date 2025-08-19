package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api;

import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface SelfDisciplineApi {
    @GET("/webcast/linkmic_audience/get_play_mode_info/")
    Observable<C12M5<IPlayModeInfoResponse>> getPlayModeInfo(@Query("room_id") long j, @Query("use_play_mode_info") boolean z);

    @GET("/webcast/linkmic_profit/self_discipline_config/punch_info/")
    Observable<C12M5<SelfDisciplinePunchInfoResponse>> getPunchInfo(@Query("room_id") long j, @Query("user_ids") String str);

    @GET("/webcast/linkmic_profit/self_discipline_config/send_signal/")
    Observable<C941030aUE<Object>> sendSelfSignal(@Query("room_id") long j, @Query("content_type") int i);

    @GET("/webcast/linkmic_audience/self_discipline_config/")
    Observable<C941030aUE<Object>> setStatus(@Query("room_id") long j, @Query("switch_status") int i, @Query("target") String str);

    @GET("/webcast/linkmic_audience/self_discipline_config/")
    Observable<C941030aUE<Object>> setStatus(@Query("room_id") long j, @Query("switch_status") int i, @Query("target") String str, @Query("punch_duration") long j2);
}
