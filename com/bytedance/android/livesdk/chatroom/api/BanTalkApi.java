package com.bytedance.android.livesdk.chatroom.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface BanTalkApi {
    @GET("/webcast/room/silence/")
    Observable<C941030aUE<Object>> silence(@Query("room_id") long j, @Query("user_id") String str, @Query("sec_user_id") String str2);

    @POST("/webcast/room/anonymous_silence/")
    Observable<C941030aUE<Object>> silenceAnonymousUser(@Query("room_id") long j, @Query("silence") boolean z);

    @GET("/webcast/room/unsilence/")
    Observable<C941030aUE<Object>> unsilence(@Query("room_id") long j, @Query("user_id") String str, @Query("sec_user_id") String str2);
}
