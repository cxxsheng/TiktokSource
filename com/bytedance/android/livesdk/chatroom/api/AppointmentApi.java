package com.bytedance.android.livesdk.chatroom.api;

import X.C288390BBy;
import X.C941030aUE;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.livesdk.chatroom.model.AppointmentStatusData;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface AppointmentApi {
    @FormUrlEncoded
    @POST("/webcast/appointment/cancel/")
    Observable<C941030aUE<Object>> cancelAppointment(@Field("group_id") long j);

    @FormUrlEncoded
    @POST("/webcast/appointment/cancel/")
    Observable<C941030aUE<Object>> cancelOneAppointment(@Field("appointment_id") long j, @Field("appointment_type") int i, @Field("source") long j2, @Field("group_id") Long l);

    @GET("/webcast/appointment/feed/")
    Observable<C288390BBy<Appointment, FeedExtra>> getAppointment(@Query("time_zone_offset") long j, @Query("offset") long j2, @Query("offset_type") int i);

    @GET("/webcast/appointment/group/status/")
    Observable<C941030aUE<AppointmentStatusData>> getAppointmentStatus(@Query("group_id") long j);

    @FormUrlEncoded
    @POST("/webcast/appointment/make/")
    Observable<C941030aUE<Object>> makeAppointment(@Field("group_id") long j);

    @FormUrlEncoded
    @POST("/webcast/appointment/make/")
    Observable<C941030aUE<Object>> makeOneAppointment(@Field("appointment_id") long j, @Field("appointment_type") int i, @Field("source") long j2, @Field("group_id") Long l);
}
