package com.bytedance.android.livesdk.interactivity.medialink.network;

import X.AbstractC19783912Ly;
import X.C0AMM;
import X.C0ARH;
import X.C0ARV;
import X.C1430760nE7;
import X.C2572309vq;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes39.dex */
public interface LinkCrossRoomApi {
    @PbRequest("multi_link")
    @GET("/webcast/linkmic/get_settings/")
    Single<C941030aUE<C0ARH>> getAnchorLinkSetting(@Query("room_id") long j, @Query("sec_user_id") String str);

    @PbRequest("pk_or_multi")
    @GET("/webcast/linkmic/list/")
    Single<C941030aUE<C2572309vq>> getLinkAnchorList(@Query("channel_id") long j, @Query("link_status") long j2, @Query("offset") long j3, @Query("count") long j4, @Query(Scene.SCENE_SERVICE) int i, @Query("use_local_cache") boolean z, @Query("request_source") String str, @Query("room_id") long j5);

    @GET("/webcast/linkmic/silence/")
    Single<AbstractC19783912Ly> mute(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) int i, @Query("to_user_id") String str, @Query("channel_id") long j2);

    @PbRequest("multi_link")
    @GET("/webcast/linkmic/rivals/")
    Observable<C1430760nE7<C0ARV, C0AMM>> rivalsList(@Query("rivals_type") int i, @Query("use_last_recommend_result") boolean z);

    @PbRequest("multi_link")
    @GET("/webcast/linkmic/update_anchor_layout/")
    Single<AbstractC19783912Ly> updateAnchorLayout(@Query("update_anchor_layout_type") int i, @Query("room_id") long j, @Query("channel_id") long j2, @Query("to_user_id") String str);
}
