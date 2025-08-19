package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.collect;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface CollectApi {
    @FormUrlEncoded
    @POST("/webcast/show/collect/")
    Observable<C941030aUE<Object>> collect(@Field("episode_id") long j, @Field("season_id") long j2, @Field("action_type") int i);
}
