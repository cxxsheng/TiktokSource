package com.bytedance.android.livesdk.kickout.api;

import X.C1EOK;
import X.C291930BPo;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes46.dex */
public interface BannedApiV2 {
    @GET("/webcast/room/silence/list/")
    Observable<C1EOK> getBannedTalkList(@Query("room_id") long j, @Query("count") int i, @Query("offset") int i2, @Query("sec_user_id") String str);

    @GET("/webcast/room/silence/list/")
    Observable<C291930BPo> getBannedTalkList2(@Query("room_id") long j, @Query("count") int i, @Query("offset") int i2, @Query("sec_user_id") String str);

    @GET("/webcast/room/kick/list/")
    Observable<C1EOK> getKickedOutList(@Query("room_id") long j, @Query("count") int i, @Query("offset") int i2, @Query("sec_user_id") String str);

    @GET("/webcast/room/kick/user/")
    Observable<C941030aUE<Void>> kickOut(@Query("room_id") long j, @Query("kick_uid") String str, @Query("sec_kick_uid") String str2);

    @GET("/webcast/room/unkick/user/")
    Observable<C941030aUE<Void>> unKickOut(@Query("room_id") long j, @Query("kick_uid") String str, @Query("sec_kick_uid") String str2);
}
