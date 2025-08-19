package com.bytedance.android.live.broadcast.bgbroadcast.game.link.network;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes52.dex */
public interface LinkCrossRoomApiCompat {
    @GET("/webcast/linkmic/update_settings/")
    Single<C941030aUE<Void>> updateAnchorLinkSetting(@Query("room_id") long j, @Query("sec_user_id") String str, @Query("effective_field") int i, @QueryMap Map<String, Object> map);
}
