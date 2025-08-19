package com.bytedance.android.live.profit.taskcenter.preload;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface ITaskCenterApi {
    @GET
    Observable<JsonObject> getLiveTask(@Url String str, @Query("entrance") String str2, @Query("is_from_task_center") boolean z, @Query("room_id") long j, @Query("anchor_id") String str3, @Query("biz_extra") String str4);

    @GET("/webcast/growth/task_center/")
    Observable<JsonObject> getTaskCenterData(@Query("room_id") long j, @Query("anchor_id") String str, @Query("req_from") int i, @Query("biz_extra") String str2);
}
