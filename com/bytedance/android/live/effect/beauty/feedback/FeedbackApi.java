package com.bytedance.android.live.effect.beauty.feedback;

import X.C12M5;
import com.bytedance.android.live.base.model.feedback.GetFeedbackCardResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface FeedbackApi {
    @GET("/webcast/distribution/get_feedback_card/")
    Observable<C12M5<GetFeedbackCardResponse.Data>> getLiveRoomFeedbackCard(@Query("feedback_id") long j, @Query("room_id") long j2, @Query("user_id") String str, @Query(Scene.SCENE_SERVICE) String str2);
}
