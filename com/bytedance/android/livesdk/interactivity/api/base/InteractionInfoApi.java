package com.bytedance.android.livesdk.interactivity.api.base;

import X.C941030aUE;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InteractionInfoResult;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface InteractionInfoApi {
    @GET("/webcast/room/interaction/info/")
    Observable<C941030aUE<InteractionInfoResult>> getInteractionInfo(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str, @Query("emoji_group") String str2, @Header("x-tt-request-tag") String str3);
}
