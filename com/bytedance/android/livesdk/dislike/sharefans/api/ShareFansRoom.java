package com.bytedance.android.livesdk.dislike.sharefans.api;

import X.C12M5;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface ShareFansRoom {
    @FormUrlEncoded
    @POST("/webcast/distribution/share_room/")
    Observable<C12M5<ShareRoomResponse>> shareFansRoom(@Field("owner_uid") String str, @Field("sec_owner_uid") String str2, @Field("room_id") long j, @Field("enter_from_merge") String str3, @Field("enter_method") String str4, @Field("action_type") int i);
}
