package com.bytedance.android.livesdk.chatroom.viewmodule.welfare;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes25.dex */
public interface IWelfareApi {
    @FormUrlEncoded
    @POST("/webcast/room/welfare_project_operate/")
    Observable<C941030aUE<Unit>> operateWelfareProject(@Field("op_type") long j, @Field("room_id") long j2, @Field("anchor_id") String str, @Field("project_id") long j3, @Field("show_frequency") long j4);

    @FormUrlEncoded
    @POST("/webcast/room/welfare_report/")
    Observable<C941030aUE<Unit>> reportWelfareClick(@Field("room_id") long j, @Field("scene_type") int i, @Field("report_time") long j2, @Field("count") long j3);
}
