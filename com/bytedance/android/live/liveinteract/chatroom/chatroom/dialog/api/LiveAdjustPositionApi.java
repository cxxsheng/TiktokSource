package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.GetPositionPanelResponse;
import com.bytedance.android.livesdk.multilink.base.model.IAdjustPositionResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface LiveAdjustPositionApi {
    @GET("/webcast/linkmic_audience/adjust_position/")
    Observable<C12M5<IAdjustPositionResponse>> adjustPosition(@Query("room_id") long j, @Query("user_position_map") String str);

    @GET("/webcast/linkmic_audience/get_position_panel/")
    Observable<C12M5<GetPositionPanelResponse>> getPositionPanel(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_open_id") String str);

    @GET("/webcast/linkmic_audience/adjust_position_ping/")
    Observable<AbstractC19783912Ly> pingAdjustPosition(@Query("room_id") long j, @Query("ping_type") int i);
}
