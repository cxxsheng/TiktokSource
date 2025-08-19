package com.bytedance.android.livesdk.chatroom.tabliveguide;

import X.C0B22;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface FeedInnerCardApi {
    @GET("/webcast/feed/inner_card/")
    Observable<C0B22> getFeedInnerCardResponse(@Query("source_key") String str, @Query("enter_source") String str2, @Query("need_map") int i, @Query("show_type") int i2, @Query("action_type") String str3);
}
