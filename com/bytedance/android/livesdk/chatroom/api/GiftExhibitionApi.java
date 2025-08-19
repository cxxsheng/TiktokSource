package com.bytedance.android.livesdk.chatroom.api;

import X.C266220AOr;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface GiftExhibitionApi {
    @GET("/webcast/gift/exhibition/home/")
    Observable<C941030aUE<C266220AOr>> getGiftExhibitionHome(@Query("anchor_id") long j, @Query("room_id") long j2, @Query("exhibition_source") long j3);
}
