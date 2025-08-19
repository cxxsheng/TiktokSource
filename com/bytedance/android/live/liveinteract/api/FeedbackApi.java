package com.bytedance.android.live.liveinteract.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.rank.model.TalkRoomFeedbackIssues;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes51.dex */
public interface FeedbackApi {
    @FormUrlEncoded
    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/feedback/")
    Observable<AbstractC19783912Ly> feedback(@FieldMap Map<String, Object> map);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_feedback_type/")
    Observable<C12M5<TalkRoomFeedbackIssues>> getFeedbackType(@Query("room_id") long j, @Query("channel_id") long j2, @Query(Scene.SCENE_SERVICE) int i, @Query("third_party_scene") String str, @Query("play_mode") Integer num);

    /* renamed from: com.bytedance.android.live.liveinteract.api.FeedbackApi$-CC, reason: invalid class name */
    /* loaded from: classes52.dex */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Observable getFeedbackType$default(FeedbackApi feedbackApi, long j, long j2, int i, String str, Integer num, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 16) != 0) {
                    num = null;
                }
                return feedbackApi.getFeedbackType(j, j2, i, str, num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeedbackType");
        }
    }
}
