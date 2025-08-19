package com.bytedance.android.live.broadcast.preview.api;

import X.C12M5;
import X.C1440720nUB;
import X.C2524509o8;
import X.C2524709oA;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.api.model.GetExemptionListResponse;
import com.bytedance.android.live.broadcast.api.model.GetGroupListResponse;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.api.model.UserFollowList;
import com.bytedance.android.live.broadcast.api.model.UserFriendsList;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Deprecated;

/* loaded from: classes25.dex */
public interface StartLiveVisibilityApi {
    public static final C1440720nUB LIZ = C1440720nUB.LIZ;

    @Deprecated(message = "not safe")
    @PbRequest("preview")
    @GET("/webcast/user/visible/cancel/")
    Observable<C941030aUE<Object>> cancelVisibilityUser(@Query("invisible_uids") String str, @Query("visible_uids") String str2, @Query("op_user") String str3, @Query("visible_trial_live_uids") String str4);

    @PbRequest("preview")
    @GET("/webcast/user/follow/list/")
    Observable<C941030aUE<UserFollowList>> getFollowList(@Query("cursor") long j, @Query("count") int i, @Query("follow_type") int i2);

    @PbRequest("preview")
    @GET("/webcast/user/friend/list/")
    Observable<C941030aUE<UserFriendsList>> getFriendsList(@Query("cursor") long j, @Query("count") int i);

    @PbRequest("preview")
    @GET("/webcast/distribution/get_group_list/")
    Observable<C941030aUE<GetGroupListResponse>> getGroupList(@Query("cursor") long j);

    @GET("/webcast/user/get_exemption_list/")
    Observable<C12M5<GetExemptionListResponse>> getRoomUserExemptionList(@Query("user_scene") String str);

    @PbRequest("preview")
    @GET("/webcast/user/visible/list/")
    Observable<C941030aUE<StartLiveVisibilityUserList>> getVisibleList(@Query("offset") int i, @Query("count") int i2, @Query("relation_type") int i3, @Query("user_sence") String str, @Query("action") String str2);

    @FormUrlEncoded
    @POST("/webcast/user/visible/full_update/")
    Observable<C941030aUE<C2524709oA>> updateAllVisibilityAudienceList(@Field("update_uid_list") String str, @Field("op_user") String str2, @Field("relation_type") int i, @Field("action") String str3, @Field("update_group_list") String str4);

    @FormUrlEncoded
    @PbRequest("preview")
    @POST("/webcast/show/replay/visibility/update/")
    Observable<C941030aUE<Object>> updateReplayVisibilityType(@Field("episode_id") long j, @Field("visibility") int i, @Field("visibility_available_uids") String str, @Field("visibility_unavailable_uids") String str2);

    @FormUrlEncoded
    @POST("/webcast/user/update_exemption_list/")
    Observable<C12M5<C2524509o8>> updateRoomUserExemptionList(@Field("update_uid_list") String str);

    @FormUrlEncoded
    @Deprecated(message = "pm iteration")
    @PbRequest("preview")
    @POST("/webcast/room/update_setting/")
    Observable<C941030aUE<Object>> updateVisibilityType(@Field("setting_key") int i, @Field("visibility_range") int i2);

    @Deprecated(message = "not safe")
    @PbRequest("preview")
    @GET("/webcast/user/visible/update/")
    Observable<C941030aUE<Object>> updateVisibilityUser(@Query("invisible_uids") String str, @Query("visible_uids") String str2, @Query("op_user") String str3, @Query("visible_trial_live_uids") String str4);
}
