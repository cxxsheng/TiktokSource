package com.bytedance.android.livesdk.live.api;

import X.C0BVR;
import X.C2501909kU;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface RoomStateApi {
    @FormUrlEncoded
    @POST("/webcast/distribution/check_user_live_status/")
    Observable<C0BVR> checkUserLiveStatus(@Field("user_ids") String str, @Field("distribution_scenes") String str2, @Field("ad_type_flags") String str3, @Field("ad_white_flags") String str4, @Field("relative_logids") String str5, @Field("is_living") String str6, @Header("x-tt-request-tag") String str7, @Field("event_mark") String str8, @Field("item_ids") String str9);

    @FormUrlEncoded
    @POST("/webcast/anchor/gen_create_room_topic/")
    Observable<C2501909kU> genCreateRoomTopic(@Field("creation_id") String str, @Field(MiPushMessage.KEY_TITLE) String str2, @Field("text") String str3, @Field("text_extra") String str4, @Field("anchor_id") String str5, @Field("anchor_tag") String str6, @Field("anchor_content") String str7, @Field("anchor_title") String str8, @Field("anchor_type") String str9);
}
