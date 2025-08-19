package com.bytedance.android.livesdk.chatroom.model;

import X.C1790106sy;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes34.dex */
public interface ShopGuideApi {
    @GET("/webcast/room/share/link")
    Single<C941030aUE<C1790106sy>> queryShopGuideId(@Query("room_id") long j, @Query("anchor_id") String str, @Query("bcm_chain") String str2, @Query("life_share_id") String str3, @Query("enter_from") String str4, @Query("enter_method") String str5, @Query("enter_from_merge") String str6, @Query("action_type") String str7);
}
