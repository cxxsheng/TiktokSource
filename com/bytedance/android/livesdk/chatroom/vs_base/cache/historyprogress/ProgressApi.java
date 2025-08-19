package com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress;

import X.C288400BBz;
import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes34.dex */
public interface ProgressApi {
    @GET("/webcast/show/mget_episode/?scene=download_list_show_progress")
    Observable<C288400BBz<Episode>> getProgress(@Query("episode_ids") Long l);

    @GET("/webcast/show/episode/leave/")
    Observable<C941030aUE<Object>> leave(@Query("episode_id") Long l, @Query("leave_location") Long l2, @QueryMap HashMap<String, String> map);

    @GET("/webcast/show/ping/")
    Observable<C941030aUE<Object>> ping(@Query("episode_id") Long l, @Query("watch_location") Long l2, @QueryMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST
    Observable<Object> synPlayHistory(@Field("season_id") String str, @Field("episode_id") String str2, @Field("seq") int i, @Url String str3);
}
