package com.bytedance.android.livesdk.chatroom.profile.repository;

import X.C0AI0;
import X.C264480AHz;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes23.dex */
public interface NewProfileApi {
    @GET("/webcast/user/setting/")
    Single<C941030aUE<C264480AHz>> getSetting(@Query("sec_target_uid") String str, @Query("room_id") long j, @Query("anchor_id") String str2);

    @FormUrlEncoded
    @POST("/webcast/user/setting/")
    Single<C941030aUE<C0AI0>> postSetting(@Field("user_id") String str, @Field("has_profile_style") long j, @Field("profile_style") long j2, @Field("room_id") long j3, @Field("anchor_id") String str2, @Field("has_user_gift_switch") long j4, @Field("user_gift_switch") long j5);

    @FormUrlEncoded
    @POST("/webcast/user/setting/")
    Single<C941030aUE<C0AI0>> updateAnchorUserRelationSwitch(@Field("user_id") String str, @Field("room_id") long j, @Field("anchor_id") String str2, @Field("has_anchor_user_relation_switch") long j2, @Field("anchor_user_relation_switch") long j3);
}
