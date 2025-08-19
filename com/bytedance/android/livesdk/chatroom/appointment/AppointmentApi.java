package com.bytedance.android.livesdk.chatroom.appointment;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes23.dex */
public interface AppointmentApi {
    @POST("/webcast/anchor_appointment/cancel/")
    Observable<C1430760nE7<Object, Extra>> cancelAppointment(@Query("anchor_id") String str, @Query("start_time") long j, @Query("user_count") long j2, @Query("room_id") long j3);

    @POST("/webcast/anchor_appointment/make/")
    Observable<C1430760nE7<Object, Extra>> makeAppointment(@Query("anchor_id") String str, @Query("start_time") long j, @Query("user_count") long j2, @Query("room_id") long j3);

    @GET("/webcast/anchor_appointment/subscribe_count/")
    Observable<C1430760nE7<SubscribeCountData, Extra>> querySubscribeCount(@Query("anchor_id") String str, @Query("start_time") long j);

    @GET("/webcast/anchor_appointment/subscribe_status/")
    Observable<C1430760nE7<SubscribeStatusData, Extra>> querySubscribetStatus(@Query("anchor_id") String str, @Query("start_time") long j);
}
