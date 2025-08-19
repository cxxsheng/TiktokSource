package com.bytedance.android.livesdk.feed.roomdetector;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.ping.PingResult;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes2.dex */
public interface RoomRetrofitApi {
    @GET("/webcast/room/info/")
    Observable<C941030aUE<Room>> fetchRoom(@QueryMap HashMap<String, String> map);

    @GET("/webcast/room/ping/audience/")
    Observable<C941030aUE<PingResult>> sendPlayingPing(@Query("room_id") long j, @Query("only_status") int i);
}
