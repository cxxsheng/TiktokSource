package com.bytedance.android.livesdk.chatroom.end.api;

import X.C941030aUE;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LiveEndApi {
    @GET("/webcast/room/ending/")
    Observable<C941030aUE<LiveEndInfo>> getLiveEndInfo(@Query("room_id") Long l, @Query("sec_anchor_id") String str, @Query("time_zone_offset") Long l2, @Query("enter_source") String str2);

    @GET("/webcast/openapi/room/ending/")
    Observable<C941030aUE<LiveEndInfo>> getLiveEndInfoForOldSaas(@Query("room_id") Long l, @Query("anchor_open_id") String str, @Query("anchor_union_id") String str2, @Query("enter_method") String str3, @Query("enter_from_merge") String str4);
}
