package com.bytedance.android.live.liveinteract.api;

import X.C941030aUE;
import com.bytedance.android.livesdk.rank.model.LinkerRankListResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface LinkRankApi {
    @GET("/webcast/ranklist/linker/")
    Observable<C941030aUE<LinkerRankListResponse>> getLinkerRankList(@Query("room_id") long j, @Query("sec_anchor_id") String str, @Query("sec_linker_user_id") String str2, @Query("anchor_open_id") String str3, @Query("linker_open_id") String str4, @Query(Scene.SCENE_SERVICE) long j2);
}
