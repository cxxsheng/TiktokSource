package com.bytedance.android.livesdk.interactivity.roomnotice.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface RoomNoticeApi {
    @GET("/webcast/room/announcement/?action=1")
    Observable<C941030aUE<Object>> notice(@Query("room_id") long j, @Query(MiPushMessage.KEY_CONTENT) String str, @Query("pre_content") String str2);
}
