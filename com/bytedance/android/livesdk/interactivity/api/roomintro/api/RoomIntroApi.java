package com.bytedance.android.livesdk.interactivity.api.roomintro.api;

import X.C268420AXd;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface RoomIntroApi {
    @GET("/webcast/anchor/room_intro/get_room_intro/")
    Observable<C941030aUE<C268420AXd>> getRoomIntro(@Query("room_id") Long l, @Query("live_type") String str, @Query("game_type") Long l2);

    @POST("/webcast/anchor/room_intro/update_room_intro/")
    Observable<C941030aUE<C268420AXd>> updateRoomIntro(@Query("room_id") Long l, @Query("intro_switch") boolean z, @Query("labels") String str, @Query("introduction") String str2, @Query("live_type") String str3, @Query("game_type") Long l2, @Query("selected_labels") String str4, @Query("poi_enabled") Boolean bool, @Query("appointment_enabled") Boolean bool2, @Query("anchor_location_poi_id") String str5);
}
