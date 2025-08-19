package com.bytedance.android.livelite.network;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RoomRetrofitApi {
    @GET("/webcast/room/info_by_scene/")
    Observable<Response<Room>> fetchRoomInfo(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str);
}
