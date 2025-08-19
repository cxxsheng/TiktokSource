package com.bytedance.android.livesdk.feedback.api;

import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.base.model.feedback.GetFeedbackCardResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface IFeedbackApi {
    @POST("/webcast/distribution/feedback_show/")
    Observable<C941030aUE<Object>> feedbackCardShow(@Query("feedback_id") long j, @Query("room_id") long j2, @Query("flow_type") int i, @Query("feedback_type") int i2, @Query("room_type") String str, @Query("feedback_position") int i3, @Query("bind_room_invalid") boolean z, @Query(Scene.SCENE_SERVICE) int i4);

    @POST("/webcast/distribution/feedback/")
    Observable<C941030aUE<Object>> feedbackRequest(@Query("feedback_id") long j, @Query("room_id") long j2, @Query("option_keys") String str, @Query("request_id") String str2, @Query("enter_from_merge") String str3, @Query("enter_method") String str4, @Query("room_ids") String str5, @Query("trace_log_id") String str6, @Query("recent_room_ids") String str7);

    @POST("/webcast/distribution/feedback_unread/")
    Observable<C941030aUE<Object>> feedbackUnreadRequest(@Query("unread_extra") String str, @Query("feed_ids") String str2);

    @GET("/webcast/distribution/get_feedback_card/")
    Observable<C12M5<GetFeedbackCardResponse.Data>> getLiveRoomFeedbackCard(@Query("feedback_id") long j, @Query("room_id") long j2);

    /* renamed from: com.bytedance.android.livesdk.feedback.api.IFeedbackApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Observable feedbackCardShow$default(IFeedbackApi iFeedbackApi, long j, long j2, int i, int i2, String str, int i3, boolean z, int i4, int i5, Object obj) {
            if (obj == null) {
                if ((i5 & 8) != 0) {
                    i2 = -1;
                }
                if ((i5 & 16) != 0) {
                    str = "";
                }
                if ((i5 & 32) != 0) {
                    i3 = -1;
                }
                if ((i5 & 64) != 0) {
                    z = false;
                }
                if ((i5 & 128) != 0) {
                    i4 = -1;
                }
                return iFeedbackApi.feedbackCardShow(j, j2, i, i2, str, i3, z, i4);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: feedbackCardShow");
        }

        public static /* synthetic */ Observable feedbackRequest$default(IFeedbackApi iFeedbackApi, long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            String str8 = str6;
            String str9 = str5;
            if (obj == null) {
                String str10 = "";
                if ((i & 64) != 0) {
                    str9 = "";
                }
                if ((i & 128) != 0) {
                    str8 = "";
                }
                if ((i & 256) == 0) {
                    str10 = str7;
                }
                return iFeedbackApi.feedbackRequest(j, j2, str, str2, str3, str4, str9, str8, str10);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: feedbackRequest");
        }
    }
}
